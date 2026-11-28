package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class GeodeCrystalScanner {

    private static final int MAX_CRYSTAL_LIGHT;

    private static final int MIN_CRYSTAL_LIGHT;

    private static final int FOREIGN_LIGHT_RADIUS;

    private static final int MAX_CRYSTAL_CANDIDATES;

    private static final Direction[] DIRECTIONS;

    private GeodeCrystalScanner() {
    }

    public static List<BlockPos> scanChunk(MinecraftClient client, WorldChunk worldChunk) {
        if (client.world != null && worldChunk != null && hasAnchor(worldChunk)) {
            ChunkPos pos = worldChunk.getPos();
            List<LightRungEntry> lightEntries = ServerLightCache.get().lightRungPositions(pos.x, pos.z, -60, 31);
            if (lightEntries.isEmpty()) {
                return List.of();
            }
            boolean westLoaded = chunkLoaded(client, pos.x - 1, pos.z);
            boolean eastLoaded = chunkLoaded(client, pos.x + 1, pos.z);
            boolean northLoaded = chunkLoaded(client, pos.x, pos.z - 1);
            boolean southLoaded = chunkLoaded(client, pos.x, pos.z + 1);
            Mutable mutablePos = new Mutable();
            HashSet crystalPositions = new HashSet();
            ArrayList<PackedLightSample> samples = new ArrayList<>();
            HashSet<Long> samplePositions = new HashSet<>();
            for (LightRungEntry lightEntry : lightEntries) {
                BlockPos entryPos = lightEntry.pos();
                int localX = entryPos.getX() & 15;
                int localZ = entryPos.getZ() & 15;
                if ((localX != 0 || westLoaded) && (localX != 15 || eastLoaded) && (localZ != 0 || northLoaded) && (localZ != 15 || southLoaded)) {
                    switch(classify(client, mutablePos, entryPos.getX(), entryPos.getY(), entryPos.getZ(), lightEntry.light())) {
                        case VISIBLE_CLUSTER:
                        case INFERRED_CLUSTER:
                            crystalPositions.add(entryPos.toImmutable());
                            break;
                        case LARGE_BUD:
                            long packedPos = entryPos.asLong();
                            if (samples.size() < 768 && samplePositions.add(packedPos)) {
                                samples.add(new PackedLightSample(packedPos, lightEntry.light()));
                            }
                    }
                }
            }
            for (long packedPos : deduceCrystals(client, samples, samplePositions)) {
                crystalPositions.add(BlockPos.fromLong(packedPos));
            }
            return crystalPositions.isEmpty() ? List.of() : List.copyOf(crystalPositions);
        } else {
            return List.of();
        }
    }

    private static boolean hasAnchor(WorldChunk chunk) {
        ChunkSection[] sections = chunk.getSectionArray();
        int bottomSectionY = chunk.getBottomSectionCoord();
        for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
            int sectionY = bottomSectionY + sectionIndex << 4;
            if (sectionY <= 31 && sectionY + 15 >= -60) {
                ChunkSection section = sections[sectionIndex];
                if (!section.isEmpty() && section.getBlockStateContainer().hasAny(GeodeCrystalScanner::isAnchorBlock)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static AmethystLightKind classify(MinecraftClient client, Mutable mutablePos, int x, int y, int z, int light) {
        if (light < 4 || light > 5) {
            return AmethystLightKind.NONE;
        } else if (!isLocalMax(client, mutablePos, x, y, z, light)) {
            return AmethystLightKind.NONE;
        } else {
            mutablePos.set(x, y, z);
            BlockState blockState = client.world.getBlockState(mutablePos);
            if (blockState.isOf(Blocks.field_27161)) {
                return AmethystLightKind.VISIBLE_CLUSTER;
            } else if (blockState.getLuminance() >= light) {
                return AmethystLightKind.NONE;
            } else if (light == 5) {
                return foreignLit(client, mutablePos, x, y, z) ? AmethystLightKind.NONE : AmethystLightKind.INFERRED_CLUSTER;
            } else {
                return AmethystLightKind.LARGE_BUD;
            }
        }
    }

    private static Set<Long> deduceCrystals(MinecraftClient client, List<PackedLightSample> samples, Set<Long> excludedPositions) {
        HashSet crystals = new HashSet();
        if (samples.isEmpty()) {
            return crystals;
        }
        Mutable probePos = new Mutable();
        Mutable checkPos = new Mutable();
        HashMap<Long, Integer> candidateCounts = new HashMap<>();
        for (PackedLightSample sample : samples) {
            BlockPos samplePos = BlockPos.fromLong(sample.packedPos());
            for (Direction direction : DIRECTIONS) {
                int neighborX = samplePos.getX() + direction.getOffsetX();
                int neighborY = samplePos.getY() + direction.getOffsetY();
                int neighborZ = samplePos.getZ() + direction.getOffsetZ();
                long packedNeighbor = BlockPos.asLong(neighborX, neighborY, neighborZ);
                if (!excludedPositions.contains(packedNeighbor)) {
                    probePos.set(neighborX, neighborY, neighborZ);
                    if (blockLight(client, probePos) <= sample.light() - 2) {
                        BlockState neighborState = client.world.getBlockState(probePos);
                        if (neighborState.getLuminance() <= 0 && !isGeodeBody(neighborState)) {
                            candidateCounts.merge(packedNeighbor, 1, Integer::sum);
                        }
                    }
                }
            }
        }
        for (long packedCandidate : candidateCounts.keySet()) {
            BlockPos candidatePos = BlockPos.fromLong(packedCandidate);
            if (anchorAdjacent(client, checkPos, candidatePos.getX(), candidatePos.getY(), candidatePos.getZ()) && !foreignLit(client, checkPos, candidatePos.getX(), candidatePos.getY(), candidatePos.getZ())) {
                crystals.add(packedCandidate);
            }
        }
        return crystals;
    }

    private static boolean isLocalMax(MinecraftClient client, Mutable mutablePos, int x, int y, int z, int light) {
        for (Direction direction : DIRECTIONS) {
            mutablePos.set(x + direction.getOffsetX(), y + direction.getOffsetY(), z + direction.getOffsetZ());
            if (blockLight(client, mutablePos) > light) {
                return false;
            }
        }
        return true;
    }

    private static int blockLight(MinecraftClient client, BlockPos pos) {
        int serverLight = ServerLightCache.get().serverBlockLight(pos.getX(), pos.getY(), pos.getZ());
        return serverLight >= 0 ? serverLight : client.world.getLightLevel(LightType.field_9282, pos);
    }

    private static boolean foreignLit(MinecraftClient client, Mutable mutablePos, int x, int y, int z) {
        for (int dy = -6; dy <= 6; dy++) {
            int zRange = 6 - Math.abs(dy);
            for (int dz = -zRange; dz <= zRange; dz++) {
                int xRange = zRange - Math.abs(dz);
                for (int dx = -xRange; dx <= xRange; dx++) {
                    int distance = Math.abs(dy) + Math.abs(dz) + Math.abs(dx);
                    if (distance != 0) {
                        mutablePos.set(x + dy, y + dz, z + dx);
                        BlockState probeState = client.world.getBlockState(mutablePos);
                        int luminance = probeState.getLuminance();
                        if (luminance > 0 && !isGeodeBody(probeState) && luminance - distance >= 4) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private static boolean anchorAdjacent(MinecraftClient client, Mutable mutablePos, int x, int y, int z) {
        for (Direction direction : DIRECTIONS) {
            mutablePos.set(x + direction.getOffsetX(), y + direction.getOffsetY(), z + direction.getOffsetZ());
            if (isAnchorBlock(client.world.getBlockState(mutablePos))) {
                return true;
            }
        }
        return false;
    }

    private static boolean isAnchorBlock(BlockState state) {
        return state.isOf(Blocks.field_27159) || state.isOf(Blocks.field_27160);
    }

    private static boolean isGeodeBody(BlockState state) {
        return state.isOf(Blocks.field_27159) || state.isOf(Blocks.field_27160) || state.isOf(Blocks.field_27114) || state.isOf(Blocks.field_29032) || state.isOf(Blocks.field_27161) || state.isOf(Blocks.field_27162) || state.isOf(Blocks.field_27163) || state.isOf(Blocks.field_27164);
    }

    private static boolean chunkLoaded(MinecraftClient client, int chunkX, int chunkZ) {
        return client.world.getChunkManager().getWorldChunk(chunkX, chunkZ, false) != null;
    }

    static {
        MAX_CRYSTAL_CANDIDATES = 768;
        FOREIGN_LIGHT_RADIUS = 6;
        MIN_CRYSTAL_LIGHT = 4;
        MAX_CRYSTAL_LIGHT = 5;
        DIRECTIONS = Direction.values();
    }
}
