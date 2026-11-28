package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class ClusterEsp extends Module {

    private static final int GEODE_MIN_Y;

    private static final int GEODE_MAX_Y;

    private static final int SEARCH_RADIUS;

    private static final int DARK_LIGHT_LEVEL;

    private static final int BRIGHT_LIGHT_LEVEL;

    private static final int MAX_SLOTS_PER_CHUNK;

    private static final int PRUNE_EXTRA_CHUNKS;

    private static final int MAX_BLOCK_LIGHT;

    private static final Direction[] DIRECTIONS;

    public final NumberSetting simulationDistance = this.addSetting(new NumberSetting("Sim Distance", "Chunk radius searched around the player", 8.0, 1.0, 32.0, 1.0, " ch"));

    public final NumberSetting threshold = this.addSetting(new NumberSetting("Threshold", "Open slots needed before the geode's chunk is marked", 12.0, 1.0, 100.0, 1.0));

    public final BoolSetting showTracers = this.addSetting(new BoolSetting("Show Tracers", "Draw screen-space tracers to detected slots", true));

    public final BoolSetting onlyLookingDirection = this.addSetting(new BoolSetting("Only Looking Dir", "Only render detections in front of the camera", true));

    public final BoolSetting renderChunkOverlay = this.addSetting(new BoolSetting("Render Chunk Overlay", "Mark chunks that pass the threshold at Y 55", true));

    public final NumberSetting espAlpha = this.addSetting(new NumberSetting("ESP Alpha", "Opacity of detected-slot boxes", 180.0, 0.0, 255.0, 1.0));

    public final NumberSetting tracerAlpha = this.addSetting(new NumberSetting("Tracer Alpha", "Opacity of tracer lines", 220.0, 0.0, 255.0, 1.0));

    public final NumberSetting chunkAlpha = this.addSetting(new NumberSetting("Chunk Alpha", "Opacity of marked chunk overlays", 200.0, 0.0, 255.0, 1.0));

    private final Map<Long, Set<BlockPos>> detections = new ConcurrentHashMap<>();

    private final Set<Long> markedChunks = ConcurrentHashMap.newKeySet();

    private final Set<Long> notifiedChunks = ConcurrentHashMap.newKeySet();

    private final ConcurrentLinkedQueue<Long> scanQueue = new ConcurrentLinkedQueue<>();

    private final Set<Long> queuedChunks = ConcurrentHashMap.newKeySet();

    private ChunkPos lastPlayerChunk;

    private int ticksUntilRescan;

    public ClusterEsp() {
        super("Cluster ESP", "Finds dark open crystal slots around amethyst geodes", Category.RENDER);
        ServerLightCache.get().addDirtyListener(chunkKey -> {
            if (this.isEnabled()) {
                this.enqueueChunk(chunkKey);
            }
        });
    }

    @Override
    protected void onEnable() {
        this.clear();
        this.enqueueFullScan();
    }

    @Override
    protected void onDisable() {
        this.clear();
        ClusterEspRenderer.reset();
    }

    public void clear() {
        this.detections.clear();
        this.markedChunks.clear();
        this.notifiedChunks.clear();
        this.scanQueue.clear();
        this.queuedChunks.clear();
        this.lastPlayerChunk = null;
        this.ticksUntilRescan = 0;
    }

    public void onChunkData(int chunkX, int chunkZ) {
        if (this.isEnabled()) {
            this.enqueueChunk(ChunkPos.toLong(chunkX, chunkZ));
        }
    }

    public void onChunkUnload(int chunkX, int chunkZ) {
        long chunkKey = ChunkPos.toLong(chunkX, chunkZ);
        this.detections.remove(chunkKey);
        this.markedChunks.remove(chunkKey);
        this.notifiedChunks.remove(chunkKey);
        this.queuedChunks.remove(chunkKey);
        this.scanQueue.remove(chunkKey);
    }

    public void onBlockUpdate(BlockPos pos) {
        if (this.isEnabled()) {
            this.enqueueChunk(ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4));
        }
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null && client.player != null) {
            ChunkPos playerChunk = client.player.getChunkPos();
            if (this.lastPlayerChunk == null || !this.lastPlayerChunk.equals(playerChunk)) {
                this.lastPlayerChunk = playerChunk;
                this.enqueueFullScan();
            }
            this.pruneFarClusters(playerChunk);
            int scanned = 0;
            while (scanned < 4) {
                Long packedValue = this.scanQueue.poll();
                if (packedValue == null) {
                    break;
                }
                this.queuedChunks.remove(packedValue);
                int chunkX = ChunkPos.getPackedX(packedValue);
                int chunkZ = ChunkPos.getPackedZ(packedValue);
                if (isChunkWithinRenderDistance(client, playerChunk, chunkX, chunkZ)) {
                    WorldChunk worldChunk = client.world.getChunkManager().getWorldChunk(chunkX, chunkZ, false);
                    if (worldChunk != null) {
                        this.scanChunk(client.world, worldChunk);
                        scanned++;
                    }
                }
            }
            if (++this.ticksUntilRescan % 60 == 0) {
                this.enqueueFullScan();
            }
        }
    }

    private void enqueueFullScan() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null && client.player != null) {
            ChunkPos playerChunk = client.player.getChunkPos();
            int radius = this.simulationDistance.getInt();
            for (int chunkX = playerChunk.x - radius; chunkX <= playerChunk.x + radius; chunkX++) {
                for (int chunkZ = playerChunk.z - radius; chunkZ <= playerChunk.z + radius; chunkZ++) {
                    this.enqueueChunk(ChunkPos.toLong(chunkX, chunkZ));
                }
            }
        }
    }

    private void enqueueChunk(long chunkKey) {
        if (this.queuedChunks.add(chunkKey)) {
            this.scanQueue.offer(chunkKey);
        }
    }

    private void scanChunk(ClientWorld world, WorldChunk chunk) {
        long chunkKey = chunk.getPos().toLong();
        BlockPos geodeCenter = findGeodeCenter(chunk);
        if (geodeCenter == null) {
            this.removeChunk(chunkKey);
        } else {
            HashSet slots = new HashSet();
            Mutable cursorPos = new Mutable();
            Mutable neighborPos = new Mutable();
            Mutable checkPos = new Mutable();
            label95: for (int dx = -8; dx <= 8; dx++) {
                for (int dy = -8; dy <= 8; dy++) {
                    for (int dz = -8; dz <= 8; dz++) {
                        cursorPos.set(geodeCenter.getX() + dx, geodeCenter.getY() + dy, geodeCenter.getZ() + dz);
                        BlockState blockState = world.getBlockState(cursorPos);
                        if ((blockState.isOf(Blocks.field_10124) || blockState.isOf(Blocks.field_27161)) && blockLight(world, cursorPos) == 0) {
                            BlockPos slotPos = null;
                            boolean tooBright = false;
                            for (Direction direction : DIRECTIONS) {
                                neighborPos.set(cursorPos, direction);
                                int lightLevel = blockLight(world, neighborPos);
                                if (lightLevel > 4) {
                                    tooBright = true;
                                    break;
                                }
                                if (slotPos == null && lightLevel == 4 && world.getBlockState(neighborPos).isOf(Blocks.field_10124)) {
                                    slotPos = neighborPos.toImmutable();
                                }
                            }
                            if (!tooBright && slotPos != null) {
                                boolean neighborBright = false;
                                for (Direction direction2 : DIRECTIONS) {
                                    checkPos.set(slotPos, direction2);
                                    if (blockLight(world, checkPos) > 4) {
                                        neighborBright = true;
                                        break;
                                    }
                                }
                                if (!neighborBright) {
                                    slots.add(cursorPos.toImmutable());
                                    if (slots.size() >= 9000) {
                                        break label95;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (slots.isEmpty()) {
                this.removeChunk(chunkKey);
            } else {
                this.detections.put(chunkKey, Set.copyOf(slots));
                int minSlots = this.threshold.getInt();
                if (slots.size() >= minSlots) {
                    this.markedChunks.add(chunkKey);
                    if (this.notifiedChunks.add(chunkKey)) {
                        this.showFoundToast(slots.size());
                    }
                } else {
                    this.markedChunks.remove(chunkKey);
                    this.notifiedChunks.remove(chunkKey);
                }
            }
        }
    }

    private static BlockPos findGeodeCenter(WorldChunk chunk) {
        long sumX = 0L;
        long sumY = 0L;
        long sumZ = 0L;
        int crystalCount = 0;
        int startX = chunk.getPos().getStartX();
        int startZ = chunk.getPos().getStartZ();
        int bottomSectionCoord = chunk.getBottomSectionCoord();
        ChunkSection[] sections = chunk.getSectionArray();
        for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
            int sectionY = bottomSectionCoord + sectionIndex << 4;
            if (sectionY <= 30 && sectionY + 15 >= -58) {
                ChunkSection section = sections[sectionIndex];
                if (!section.isEmpty() && section.hasAny(sectionState -> sectionState.isOf(Blocks.field_27159) || sectionState.isOf(Blocks.field_27160))) {
                    int minY = Math.max(0, -58 - sectionY);
                    int maxY = Math.min(15, 30 - sectionY);
                    for (int y = minY; y <= maxY; y++) {
                        for (int x = 0; x < 16; x++) {
                            for (int z = 0; z < 16; z++) {
                                BlockState state = section.getBlockState(x, y, z);
                                if (state.isOf(Blocks.field_27159) || state.isOf(Blocks.field_27160)) {
                                    sumX += startX + x;
                                    sumY += sectionY + y;
                                    sumZ += startZ + z;
                                    crystalCount++;
                                }
                            }
                        }
                    }
                }
            }
        }
        return crystalCount == 0 ? null : new BlockPos((int) (sumX / crystalCount), (int) (sumY / crystalCount), (int) (sumZ / crystalCount));
    }

    private static int blockLight(ClientWorld world, BlockPos pos) {
        int cachedLight = ServerLightCache.get().serverBlockLight(pos.getX(), pos.getY(), pos.getZ());
        return cachedLight >= 0 ? cachedLight : world.getLightLevel(LightType.field_9282, pos);
    }

    private void removeChunk(long chunkKey) {
        this.detections.remove(chunkKey);
        this.markedChunks.remove(chunkKey);
        this.notifiedChunks.remove(chunkKey);
    }

    private void pruneFarClusters(ChunkPos playerChunk) {
        int maxDistance = this.simulationDistance.getInt() + 6;
        for (long chunkKey : List.copyOf(this.detections.keySet())) {
            if (Math.max(Math.abs(ChunkPos.getPackedX(chunkKey) - playerChunk.x), Math.abs(ChunkPos.getPackedZ(chunkKey) - playerChunk.z)) > maxDistance) {
                this.removeChunk(chunkKey);
            }
        }
    }

    private static boolean isChunkWithinRenderDistance(MinecraftClient client, ChunkPos targetChunk, int chunkX, int chunkZ) {
        int viewDistance = (Integer) client.options.getViewDistance().getValue();
        return Math.abs(chunkX - targetChunk.x) <= viewDistance && Math.abs(chunkZ - targetChunk.z) <= viewDistance;
    }

    private void showFoundToast(int slotCount) {
        if (SixSevenClient.notifications() != null) {
            SixSevenClient.notifications().pushInfo("Cluster ESP · Found " + slotCount + " open slots");
        }
        GuiSoundPlayer.notification(true);
    }

    public Map<Long, Set<BlockPos>> detections() {
        return this.detections;
    }

    public boolean isMarked(long chunkKey) {
        return this.markedChunks.contains(chunkKey);
    }

    public int geodeCount() {
        return this.detections.size();
    }

    public int markedChunkCount() {
        return this.markedChunks.size();
    }

    static {
        MAX_BLOCK_LIGHT = 4;
        PRUNE_EXTRA_CHUNKS = 6;
        MAX_SLOTS_PER_CHUNK = 9000;
        BRIGHT_LIGHT_LEVEL = 4;
        DARK_LIGHT_LEVEL = 0;
        SEARCH_RADIUS = 8;
        GEODE_MAX_Y = 30;
        GEODE_MIN_Y = -58;
        DIRECTIONS = Direction.values();
    }
}
