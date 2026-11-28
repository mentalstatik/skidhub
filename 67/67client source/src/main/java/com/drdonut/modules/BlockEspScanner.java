package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class BlockEspScanner {

    private static final int maxRadiusChunks;

    private static final int maxCachedBlocks;

    private static final double boxExpansion;

    private static final ChunkScanCache<MatchedBlock> blockCache;

    private static Set<Block> targetBlocks;

    private BlockEspScanner() {
    }

    public static void clear() {
        blockCache.clear();
        targetBlocks = Set.of();
    }

    public static int cachedCount() {
        return blockCache.get().size();
    }

    public static void scan(BlockEsp blockEsp) {
        HashSet<Block> targets = new HashSet<>();
        for (BlockHighlightEntry entry : blockEsp.targets.targets()) {
            if (entry.enabled.get() && entry.block() != null) {
                targets.add(entry.block());
            }
        }
        if (targets.isEmpty()) {
            blockCache.clear();
            targetBlocks = Set.of();
        } else {
            if (!targets.equals(targetBlocks)) {
                targetBlocks = Set.copyOf(targets);
                blockCache.markDirty();
            }
            int extraChunks = blockEsp.rangeExtraChunks.getInt();
            int radiusChunks = Math.min(12, (Integer) MinecraftClient.getInstance().options.getViewDistance().getValue() + extraChunks);
            blockCache.tick(radiusChunks, (chunk, out, budget) -> scanChunk(chunk, targets, out, budget));
        }
    }

    private static int scanChunk(WorldChunk worldChunk, Set<Block> targets, List<MatchedBlock> out, int maxCount) {
        if (out.size() >= maxCount) {
            return 0;
        }
        ChunkSection[] sections = worldChunk.getSectionArray();
        int bottomSectionY = worldChunk.getBottomSectionCoord();
        int startX = worldChunk.getPos().getStartX();
        int startZ = worldChunk.getPos().getStartZ();
        short visitedBlocks = 0;
        for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
            ChunkSection section = sections[sectionIndex];
            if (!section.isEmpty() && section.hasAny(state -> targets.contains(state.getBlock()))) {
                int sectionY = bottomSectionY + sectionIndex << 4;
                visitedBlocks = (short) (visitedBlocks + 4096);
                for (int y = 0; y < 16; y++) {
                    for (int z = 0; z < 16; z++) {
                        for (int x = 0; x < 16; x++) {
                            Block block = section.getBlockState(x, y, z).getBlock();
                            if (targets.contains(block)) {
                                out.add(new MatchedBlock(startX + x, sectionY + y, startZ + z, block));
                                if (out.size() >= maxCount) {
                                    return visitedBlocks;
                                }
                            }
                        }
                    }
                }
            }
        }
        return visitedBlocks;
    }

    public static void render(Immediate immediate, MatrixStack context, Vec3d pos, BlockEsp blockEsp) {
        List<MatchedBlock> matches = blockCache.get();
        if (!matches.isEmpty()) {
            MinecraftClient client = MinecraftClient.getInstance();
            ClientWorld world = client.world;
            if (world != null) {
                HashMap<Block, Integer> map = new HashMap<>();
                for (BlockHighlightEntry entry : blockEsp.targets.targets()) {
                    if (entry.enabled.get() && entry.block() != null) {
                        map.put(entry.block(), entry.color.get());
                    }
                }
                if (!map.isEmpty()) {
                    int highlightAlpha = Math.clamp(blockEsp.highlightAlpha.getInt(), 0, 255);
                    boolean fullMode = blockEsp.mode.is("Full");
                    boolean showTracers = blockEsp.tracers.get();
                    float tracerRange = ((Integer) client.options.getViewDistance().getValue() + blockEsp.rangeExtraChunks.getInt()) * 16.0F;
                    Mutable mutable = new Mutable();
                    long lastChunkKey = Long.MIN_VALUE;
                    boolean chunkLoaded = false;
                    for (MatchedBlock matchedBlock : matches) {
                        Integer integer = (Integer) map.get(matchedBlock.block());
                        if (integer != null) {
                            long chunkKey = ChunkPos.toLong(matchedBlock.x() >> 4, matchedBlock.z() >> 4);
                            if (chunkKey != lastChunkKey) {
                                lastChunkKey = chunkKey;
                                chunkLoaded = world.getChunkManager().isChunkLoaded(matchedBlock.x() >> 4, matchedBlock.z() >> 4);
                            }
                            if (chunkLoaded) {
                                BlockState blockState = world.getBlockState(mutable.set(matchedBlock.x(), matchedBlock.y(), matchedBlock.z()));
                                if (blockState.getBlock() != matchedBlock.block()) {
                                    continue;
                                }
                            }
                            int rgb = integer & 16777215;
                            int argb = rgb | highlightAlpha << 24;
                            if (fullMode) {
                                WorldGeometryRenderer.fill(immediate, context, pos, matchedBlock.x() - 0.002, matchedBlock.y() - 0.002, matchedBlock.z() - 0.002, matchedBlock.x() + 1 + 0.002, matchedBlock.y() + 1 + 0.002, matchedBlock.z() + 1 + 0.002, argb);
                            } else {
                                WorldGeometryRenderer.outline(immediate, context, pos, matchedBlock.x(), matchedBlock.y(), matchedBlock.z(), matchedBlock.x() + 1, matchedBlock.y() + 1, matchedBlock.z() + 1, argb, 1.0F);
                            }
                            if (showTracers) {
                                TracerRenderer.add(matchedBlock.x() + 0.5, matchedBlock.y() + 0.5, matchedBlock.z() + 0.5, -1275068416 | rgb, 1.0F, tracerRange);
                            }
                        }
                    }
                    WorldGeometryRenderer.flush(immediate);
                }
            }
        }
    }

    static {
        boxExpansion = 0.002;
        maxCachedBlocks = 8000;
        maxRadiusChunks = 12;
        blockCache = new ChunkScanCache<>(48, 80000, 20, 8000);
        targetBlocks = Set.of();
    }
}
