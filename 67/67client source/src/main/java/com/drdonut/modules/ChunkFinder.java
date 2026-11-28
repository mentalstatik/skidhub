package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class ChunkFinder extends Module {

    private static final int MIN_CHUNK_AGE_TICKS;

    private static final int CHUNKS_PER_TICK;

    public final NumberSetting mergeRadius = this.addSetting(new NumberSetting("Merge Radius", "Hives within this many chunks of each other merge to one middle flag", 4.0, 1.0, 8.0, 1.0, " ch"));

    private final Set<Long> beehiveChunks = ConcurrentHashMap.newKeySet();

    private final Set<Long> notifiedChunks = ConcurrentHashMap.newKeySet();

    private final Map<Long, Integer> firstLoadedTicks = new ConcurrentHashMap<>();

    private volatile Set<Long> displayChunks = Set.of();

    private int scanCursor;

    private int tickCounter;

    private boolean displayDirty;

    private int lastMergeRadius;

    public ChunkFinder() {
        super("Chunk Finder", "Highlights Donut SMP chunks that match a rare world signal worth checking.", Category.RENDER);
    }

    @Override
    protected void onEnable() {
        this.clear();
    }

    @Override
    protected void onDisable() {
        this.clear();
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null && client.player != null) {
            this.tickCounter++;
            int viewDistance = (Integer) client.options.getViewDistance().getValue();
            ChunkPos playerChunk = client.player.getChunkPos();
            int chunkDiameter = viewDistance * 2 + 1;
            int visibleChunkCount = chunkDiameter * chunkDiameter;
            if (visibleChunkCount > 0) {
                for (int scanStep = 0; scanStep < 8; scanStep++) {
                    int scanIndex = this.scanCursor % visibleChunkCount;
                    this.scanCursor = (this.scanCursor + 1) % visibleChunkCount;
                    int chunkOffsetX = scanIndex % chunkDiameter - viewDistance;
                    int chunkOffsetZ = scanIndex / chunkDiameter - viewDistance;
                    int chunkX = playerChunk.x + chunkOffsetX;
                    int chunkZ = playerChunk.z + chunkOffsetZ;
                    WorldChunk worldChunk = client.world.getChunkManager().getWorldChunk(chunkX, chunkZ, false);
                    if (worldChunk != null && !worldChunk.isEmpty()) {
                        long chunkKey = ChunkPos.toLong(chunkX, chunkZ);
                        this.firstLoadedTicks.putIfAbsent(chunkKey, this.tickCounter);
                        boolean mature = this.tickCounter - this.firstLoadedTicks.get(chunkKey) >= 200;
                        if (mature && hasTargetSignal(worldChunk)) {
                            if (this.beehiveChunks.add(chunkKey)) {
                                this.displayDirty = true;
                            }
                            if (this.notifiedChunks.add(chunkKey)) {
                                this.showToast(new ChunkPos(chunkX, chunkZ));
                            }
                        } else if (this.beehiveChunks.remove(chunkKey)) {
                            this.displayDirty = true;
                        }
                    }
                }
                if (this.beehiveChunks.removeIf(staleKey -> outOfRange(staleKey, playerChunk, viewDistance))) {
                    this.displayDirty = true;
                }
                this.firstLoadedTicks.keySet().removeIf(staleKey -> outOfRange(staleKey, playerChunk, viewDistance));
                if (this.displayDirty || this.mergeRadius.getInt() != this.lastMergeRadius) {
                    this.rebuildDisplay();
                }
            }
        }
    }

    private void rebuildDisplay() {
        this.displayDirty = false;
        this.lastMergeRadius = this.mergeRadius.getInt();
        HashSet<Long> candidates = new HashSet<>(this.beehiveChunks);
        if (candidates.size() < 2) {
            this.displayChunks = Set.copyOf(candidates);
        } else {
            int mergeRadiusChunks = Math.max(1, this.lastMergeRadius);
            HashSet mergedChunks = new HashSet();
            HashSet visited = new HashSet();
            for (long seedKey : candidates) {
                if (visited.add(seedKey)) {
                    ArrayList<Long> cluster = new ArrayList<>();
                    ArrayDeque pending = new ArrayDeque();
                    pending.add(seedKey);
                    while (!pending.isEmpty()) {
                        long currentKey = (Long) pending.poll();
                        cluster.add(currentKey);
                        int centerX = ChunkPos.getPackedX(currentKey);
                        int centerZ = ChunkPos.getPackedZ(currentKey);
                        for (int offsetX = -mergeRadiusChunks; offsetX <= mergeRadiusChunks; offsetX++) {
                            for (int offsetZ = -mergeRadiusChunks; offsetZ <= mergeRadiusChunks; offsetZ++) {
                                if (offsetX != 0 || offsetZ != 0) {
                                    long neighbourKey = ChunkPos.toLong(centerX + offsetX, centerZ + offsetZ);
                                    if (candidates.contains(neighbourKey) && visited.add(neighbourKey)) {
                                        pending.add(neighbourKey);
                                    }
                                }
                            }
                        }
                    }
                    mergedChunks.add(cluster.size() == 1 ? (Long) cluster.get(0) : middleChunk(cluster));
                }
            }
            this.displayChunks = Set.copyOf(mergedChunks);
        }
    }

    private static long middleChunk(List<Long> cluster) {
        long sumX = 0L;
        long sumZ = 0L;
        for (long chunkKey : cluster) {
            sumX += ChunkPos.getPackedX(chunkKey);
            sumZ += ChunkPos.getPackedZ(chunkKey);
        }
        int centerX = (int) Math.round((double) sumX / cluster.size());
        int centerZ = (int) Math.round((double) sumZ / cluster.size());
        return ChunkPos.toLong(centerX, centerZ);
    }

    private static boolean hasTargetSignal(WorldChunk chunk) {
        for (ChunkSection chunkSection : chunk.getSectionArray()) {
            if (chunkSection != null && !chunkSection.isEmpty() && chunkSection.getBlockStateContainer().hasAny(ChunkFinder::isFullHoney)) {
                for (int blockX = 0; blockX < 16; blockX++) {
                    for (int blockZ = 0; blockZ < 16; blockZ++) {
                        for (int blockY = 0; blockY < 16; blockY++) {
                            if (isFullHoney(chunkSection.getBlockState(blockX, blockY, blockZ))) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private static boolean isFullHoney(BlockState blockState) {
        return (blockState.isOf(Blocks.field_20422) || blockState.isOf(Blocks.field_20421)) && blockState.contains(Properties.HONEY_LEVEL) && (Integer) blockState.get(Properties.HONEY_LEVEL) == 5;
    }

    private static boolean outOfRange(long packedChunk, ChunkPos center, int radius) {
        return Math.abs(ChunkPos.getPackedX(packedChunk) - center.x) > radius || Math.abs(ChunkPos.getPackedZ(packedChunk) - center.z) > radius;
    }

    private void showToast(ChunkPos chunkPos) {
        if (SixSevenClient.notifications() != null) {
            SixSevenClient.notifications().pushInfo("Chunk Finder · X " + chunkPos.getCenterX() + " Z " + chunkPos.getCenterZ());
        }
    }

    public Set<Long> flaggedChunks() {
        return this.displayChunks;
    }

    public void clear() {
        this.beehiveChunks.clear();
        this.notifiedChunks.clear();
        this.firstLoadedTicks.clear();
        this.displayChunks = Set.of();
        this.scanCursor = 0;
        this.tickCounter = 0;
        this.displayDirty = false;
        this.lastMergeRadius = this.mergeRadius.getInt();
    }

    static {
        CHUNKS_PER_TICK = 8;
        MIN_CHUNK_AGE_TICKS = 200;
    }
}
