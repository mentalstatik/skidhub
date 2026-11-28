package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class BlockPositionScanner {

    private static final int CHUNK_SECTION_SIZE;

    private static final int MAX_SCAN_RESULTS;

    private final Predicate<BlockState> blockPredicate;

    private final int maxY;

    private final double maxDistanceSquared;

    private final ChunkScanCache<BlockPos> scanCache;

    public BlockPositionScanner(Predicate<BlockState> predicate, int rescanCooldownTicks, int maxY, int maxResults, double maxDistance) {
        this.blockPredicate = predicate;
        this.maxY = maxY;
        this.maxDistanceSquared = maxDistance * maxDistance;
        this.scanCache = new ChunkScanCache<>(16, 32768, rescanCooldownTicks, maxResults);
    }

    public List<BlockPos> get() {
        return this.scanCache.get();
    }

    public void clear() {
        this.scanCache.clear();
    }

    public void scan() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null && client.player != null) {
            int scanRange = Math.min(this.maxY, (Integer) client.options.getViewDistance().getValue());
            this.scanCache.tick(scanRange, this::scanChunk);
        }
    }

    private int scanChunk(WorldChunk chunk, List<BlockPos> results, int limit) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player != null && results.size() < limit) {
            ChunkSection[] sections = chunk.getSectionArray();
            int bottomSectionCoord = chunk.getBottomSectionCoord();
            int chunkStartX = chunk.getPos().getStartX();
            int chunkStartZ = chunk.getPos().getStartZ();
            short checkedBlocks = 0;
            for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
                ChunkSection section = sections[sectionIndex];
                if (!section.isEmpty() && section.hasAny(this.blockPredicate)) {
                    int sectionBaseY = bottomSectionCoord + sectionIndex << 4;
                    checkedBlocks = (short) (checkedBlocks + 4096);
                    for (int localY = 0; localY < 16; localY++) {
                        for (int localZ = 0; localZ < 16; localZ++) {
                            for (int localX = 0; localX < 16; localX++) {
                                if (this.blockPredicate.test(section.getBlockState(localX, localY, localZ))) {
                                    int worldX = chunkStartX + localX;
                                    int worldY = sectionBaseY + localY;
                                    int worldZ = chunkStartZ + localZ;
                                    if (!(player.squaredDistanceTo(worldX + 0.5, worldY + 0.5, worldZ + 0.5) > this.maxDistanceSquared)) {
                                        results.add(new BlockPos(worldX, worldY, worldZ));
                                        if (results.size() >= limit) {
                                            return checkedBlocks;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return checkedBlocks;
        } else {
            return 0;
        }
    }

    static {
        MAX_SCAN_RESULTS = 32768;
        CHUNK_SECTION_SIZE = 16;
    }
}
