package com.zenya.module.modules.donut;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.AreaDetectedToast;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.LightData;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.chunk.WorldChunk;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Looks only for strict terrain/block patterns above Y=16. Entity, storage,
 * ore, cobble, piston, dripstone, stair and generic cave-air evidence is absent.
 */
public final class IdenticalWorldChunks extends Module {
    private static final int MIN_DETECTION_Y = 17;
    private static final int MIN_SCORE = 5;
    private static final long HIGH_FPS_SCAN_BUDGET_NS = 3_000_000L;
    private static final long LOW_FPS_SCAN_BUDGET_NS = 1_000_000L;
    private static final int RESCAN_TICKS = 80;
    private static final int LOCAL_RESCAN_TICKS = 10;
    /** Two chunks each side plus the detected chunk form the main 5x5 core. */
    private static final int MOUNTAIN_RADIUS_CHUNKS = 2;
    private static final int TERRAIN_CACHE_RADIUS_CHUNKS = MOUNTAIN_RADIUS_CHUNKS + 1;
    private static final int IRREGULAR_FRINGE_BLOCKS = 6;
    private static final int MOUNTAIN_Y_OFFSET = -70;
    private static final double MAX_ESP_DISTANCE_SQUARED = 240.0 * 240.0;
    private static final double ESP_FADE_START_SQUARED = 180.0 * 180.0;
    private static final int MAX_CROSS_ARM_SCAN = 32;
    private static final int OCEAN_SIGNATURE_THRESHOLD = 9;
    private static final int LIGHT_SETTLE_TICKS = 100;
    private static final int LIGHT_ACTIVITY_WINDOW_TICKS = 600;
    private static final int LIGHT_ACTIVITY_REQUIRED = 3;
    private static final int[][] OCEAN_RING_OFFSETS = {
            {-3, -3}, {0, -3}, {3, -3}, {-3, 0},
            {3, 0}, {-3, 3}, {0, 3}, {3, 3}
    };
    /** 80% alpha red palette for the terrain reconstruction overlay. */
    private static final Color GREEN_LIGHT = new Color(255, 18, 18, 204);
    private static final Color GREEN_DARK = new Color(196, 4, 12, 204);
    private static final Color SHADOW_GREEN = new Color(118, 2, 8, 204);
    private static final Color BLACK_LIGHT = new Color(48, 1, 4, 204);
    private static final Color BLACK_DARK = new Color(12, 0, 2, 204);

    private final Map<ChunkPos, FlaggedArea> flagged = new ConcurrentHashMap<>();
    private final Map<ChunkPos, Set<BlockPos>> terrainCache = new ConcurrentHashMap<>();
    private final Set<ChunkPos> scanned = ConcurrentHashMap.newKeySet();
    private final Set<ChunkPos> queued = new HashSet<>();
    private final ArrayDeque<ChunkPos> queue = new ArrayDeque<>();
    private final Set<ChunkPos> renderedChunkScratch = new HashSet<>();
    private final Map<ChunkPos, Long> lightReadyTick = new ConcurrentHashMap<>();
    private final Map<ChunkPos, LightActivity> belowZeroLightActivity = new ConcurrentHashMap<>();
    private final Setting<Integer> overlayOpacity = new Setting<>("Overlay Opacity", 140, 10, 255);
    private final Setting<Boolean> toastOnSpotted = new Setting<>("Toast On Spotted", true);
    private final Setting<Boolean> showCoordinates = new Setting<>("Show Coordinates", true);
    private int tickCounter;
    private int rescanCounter;
    private int localRescanCounter;
    private long worldTicks;

    public IdenticalWorldChunks() {
        super("Terrain Anomaly Debug", Category.SMPS);
        setDescription("Maps suspicious terrain patterns detected exclusively at Y17 and above.");
        addSetting(overlayOpacity);
        addSetting(toastOnSpotted);
        addSetting(showCoordinates);
    }

    @Override
    public void onEnable() {
        clear();
    }

    @Override
    public void onDisable() {
        clear();
    }

    @Override
    public void onWorldChange() {
        clear();
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) return;
        worldTicks++;
        if (++rescanCounter >= RESCAN_TICKS) {
            scanned.clear();
            rescanCounter = 0;
        }
        if (++localRescanCounter >= LOCAL_RESCAN_TICKS) {
            ChunkPos center = mc.player.getChunkPos();
            // Add the outer ring first and center last with addFirst(), leaving
            // the player's exact chunk at the front of the queue.
            for (int ring = 1; ring >= 0; ring--) {
                for (int dx = -ring; dx <= ring; dx++) {
                    for (int dz = -ring; dz <= ring; dz++) {
                        if (Math.max(Math.abs(dx), Math.abs(dz)) != ring) continue;
                        ChunkPos local = new ChunkPos(center.x + dx, center.z + dz);
                        scanned.remove(local);
                        if (queued.remove(local)) queue.remove(local);
                        if (mc.world.getChunkManager().getWorldChunk(local.x, local.z, false) != null) {
                            queue.addFirst(local);
                            queued.add(local);
                        }
                    }
                }
            }
            localRescanCounter = 0;
        }
        refreshLoadedChunksEveryTick();

        int fps = mc.getCurrentFps();
        int maxChunks = fps >= 120 ? 8 : fps >= 75 ? 4 : 2;
        long budget = fps >= 60 ? HIGH_FPS_SCAN_BUDGET_NS : LOW_FPS_SCAN_BUDGET_NS;
        long deadline = System.nanoTime() + budget;
        int processed = 0;
        while (processed < maxChunks && !queue.isEmpty()
                && (processed == 0 || System.nanoTime() < deadline)) {
            ChunkPos pos = queue.removeFirst();
            queued.remove(pos);
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(pos.x, pos.z, false);
            if (chunk == null || !scanned.add(pos)) continue;
            analyzeChunk(chunk, pos);
            processed++;
        }
    }

    /** Cheaply visits every chunk in range each tick; heavy scans stay budgeted. */
    private void refreshLoadedChunksEveryTick() {
        ChunkPos center = mc.player.getChunkPos();
        // Covers every chunk the client could currently have loaded. Chunks
        // outside server view distance do not exist client-side and cannot be read.
        int radius = Math.min(32, Math.max(5, mc.options.getClampedViewDistance() + 2));
        for (int ring = 0; ring <= radius; ring++) {
            for (int dx = -ring; dx <= ring; dx++) {
                for (int dz = -ring; dz <= ring; dz++) {
                    if (Math.max(Math.abs(dx), Math.abs(dz)) != ring) continue;
                    int x = center.x + dx;
                    int z = center.z + dz;
                    ChunkPos pos = new ChunkPos(x, z);
                    if (!scanned.contains(pos) && !queued.contains(pos)
                            && mc.world.getChunkManager().getWorldChunk(x, z, false) != null) {
                        queue.addLast(pos);
                        queued.add(pos);
                    }
                }
            }
        }
        if (++tickCounter < 20) return;
        tickCounter = 0;
        int maximum = radius + TERRAIN_CACHE_RADIUS_CHUNKS + 2;
        scanned.removeIf(pos -> Math.abs(pos.x - center.x) > maximum || Math.abs(pos.z - center.z) > maximum);
        queue.removeIf(pos -> Math.abs(pos.x - center.x) > maximum || Math.abs(pos.z - center.z) > maximum);
        queued.removeIf(pos -> Math.abs(pos.x - center.x) > maximum || Math.abs(pos.z - center.z) > maximum);
        lightReadyTick.keySet().removeIf(pos -> Math.abs(pos.x - center.x) > maximum
                || Math.abs(pos.z - center.z) > maximum);
        belowZeroLightActivity.entrySet().removeIf(entry ->
                worldTicks - entry.getValue().lastTick() > LIGHT_ACTIVITY_WINDOW_TICKS
                        || Math.abs(entry.getKey().x - center.x) > maximum
                        || Math.abs(entry.getKey().z - center.z) > maximum);
        boolean removedFlag = flagged.keySet().removeIf(pos -> Math.abs(pos.x - center.x) > maximum
                || Math.abs(pos.z - center.z) > maximum);
        if (removedFlag) pruneTerrainCache();
    }

    private void analyzeChunk(WorldChunk chunk, ChunkPos chunkPos) {
        int startX = chunkPos.getStartX();
        int startZ = chunkPos.getStartZ();
        BlockPos.Mutable cursor = new BlockPos.Mutable();
        int stoneThroughGravel = 0;
        int crossVeins = 0;
        int verticalShafts = 0;
        int verticalSeams = 0;
        int verticalMixedFill = 0;
        List<OceanCandidate> oceanCandidates = new ArrayList<>();
        Map<Long, ColumnHeights> oceanHeightCache = new HashMap<>(512);

        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                int x = startX + localX;
                int z = startZ + localZ;
                int oceanSignature = oceanExcavationSignature(x, z, oceanHeightCache);
                if (oceanSignature >= OCEAN_SIGNATURE_THRESHOLD) {
                    int floorY = columnHeights(x, z, oceanHeightCache).floorY();
                    int surfaceY = columnHeights(x, z, oceanHeightCache).surfaceY();
                    oceanCandidates.add(new OceanCandidate(x, z, oceanSignature,
                            hasVerticalOceanWaterScar(x, z, floorY, surfaceY)));
                }
                // Every anomaly detector is deliberately restricted to Y17+.
                int columnTop = mc.world.getTopY(Heightmap.Type.WORLD_SURFACE, x, z);
                for (int y = MIN_DETECTION_Y; y <= columnTop; y++) {
                    cursor.set(x, y, z);
                    Block block = chunk.getBlockState(cursor).getBlock();
                    if (block == Blocks.STONE && isStoneThroughGravel(cursor)) stoneThroughGravel++;
                    if (isCrossVeinMaterial(block) && isCrossVein(cursor, block)) crossVeins++;
                    VerticalEvidence vertical = verticalNaturalEvidence(cursor, block);
                    if (vertical == VerticalEvidence.SHAFT) verticalShafts++;
                    else if (vertical == VerticalEvidence.SEAM) verticalSeams++;
                    else if (vertical == VerticalEvidence.MIXED_FILL) verticalMixedFill++;
                }
            }
        }

        int score = 0;
        List<String> evidence = new ArrayList<>(6);
        if (stoneThroughGravel > 0) {
            // Each accepted run is already 5+ blocks and fully gravel-sealed,
            // so one is strong enough without bringing back small-pocket spam.
            score += Math.min(stoneThroughGravel * 5, 15);
            evidence.add("stone-through-gravel ×" + stoneThroughGravel);
        }
        if (crossVeins > 0) {
            score += Math.min(crossVeins * 5, 15);
            evidence.add("isolated cross-vein ×" + crossVeins);
        }
        boolean oceanCluster = containsOceanCluster(oceanCandidates);
        int oceanScars = (int) oceanCandidates.stream().filter(OceanCandidate::verticalWaterScar).count();
        int indirectActivity = indirectBelowZeroActivity(chunkPos);
        if (oceanCluster) {
            score += Math.min(8 + oceanCandidates.size() / 2, 12);
            evidence.add("ocean excavation cluster ×" + oceanCandidates.size());
            if (oceanScars > 0) {
                score++;
                evidence.add("vertical ocean scar ×" + oceanScars);
            }
        } else if (oceanCandidates.size() == 1
                && oceanCandidates.getFirst().score() >= 10 && indirectActivity > 0) {
            // One narrow shaft is accepted only when a second, independent
            // signal shows repeated underground activity in the same chunk.
            score += 5;
            evidence.add("ocean excavation + indirect underground activity");
        }
        // Vertical natural fill is supporting evidence only. It can never
        // flag a chunk without a separate primary anomaly above.
        int verticalEvidence = verticalShafts + verticalSeams + verticalMixedFill;
        if (score > 0 && verticalEvidence > 0) {
            score += Math.min(verticalEvidence, 4);
            if (verticalShafts > 0) evidence.add("vertical sediment shaft ×" + verticalShafts);
            if (verticalSeams > 0) evidence.add("vertical restoration seam ×" + verticalSeams);
            if (verticalMixedFill > 0) evidence.add("vertical mixed fill ×" + verticalMixedFill);
        }
        if (score > 0 && indirectActivity > 0) score += indirectActivity;
        if (indirectActivity > 0 && score > indirectActivity) {
            evidence.add("below-zero indirect activity");
        }
        if (score < MIN_SCORE) return;

        // A 5x5 flag extends two chunks from its origin. Suppress any new
        // origin whose core or irregular fringe would overlap an existing result.
        boolean overlapsExisting = flagged.keySet().stream().anyMatch(existing ->
                Math.abs(existing.x - chunkPos.x) <= MOUNTAIN_RADIUS_CHUNKS * 2 + 1
                        && Math.abs(existing.z - chunkPos.z) <= MOUNTAIN_RADIUS_CHUNKS * 2 + 1);
        if (overlapsExisting) return;

        Set<ChunkPos> terrainChunks = buildTerrainMask(chunkPos);
        FlaggedArea area = new FlaggedArea(chunkPos, terrainChunks, String.join(", ", evidence), score);
        FlaggedArea previous = flagged.putIfAbsent(chunkPos, area);
        if (previous == null) notifyDetection(area);
    }

    @Override
    public void onPacketReceive(Packet<?> packet) {
        if (mc.world == null) return;
        if (packet instanceof ChunkDataS2CPacket chunkData) {
            ChunkPos pos = new ChunkPos(chunkData.getChunkX(), chunkData.getChunkZ());
            mc.execute(() -> {
                lightReadyTick.put(pos, worldTicks + LIGHT_SETTLE_TICKS);
                belowZeroLightActivity.remove(pos);
            });
            return;
        }
        if (!(packet instanceof LightUpdateS2CPacket lightUpdate)) return;
        ChunkPos pos = new ChunkPos(lightUpdate.getChunkX(), lightUpdate.getChunkZ());
        LightData data = lightUpdate.getData();
        mc.execute(() -> recordIndirectLightActivity(pos, data));
    }

    private void recordIndirectLightActivity(ChunkPos pos, LightData data) {
        if (mc.world == null) return;
        long ready = lightReadyTick.getOrDefault(pos, Long.MAX_VALUE);
        if (worldTicks < ready || !hasBelowZeroLightChange(data)) return;
        belowZeroLightActivity.compute(pos, (ignored, previous) -> {
            int events = previous == null
                    || worldTicks - previous.lastTick() > LIGHT_ACTIVITY_WINDOW_TICKS
                    ? 1 : previous.events() + 1;
            return new LightActivity(Math.min(events, 16), worldTicks);
        });
        // Re-evaluate promptly, but never flag from the light signal alone.
        scanned.remove(pos);
        if (queued.add(pos)) queue.addFirst(pos);
    }

    private boolean hasBelowZeroLightChange(LightData data) {
        int first = mc.world.sectionCoordToIndex(mc.world.getBottomSectionCoord()) + 1;
        int afterLast = mc.world.sectionCoordToIndex(0) + 1;
        return intersects(data.getInitedBlock(), first, afterLast)
                || intersects(data.getUninitedBlock(), first, afterLast)
                || intersects(data.getInitedSky(), first, afterLast)
                || intersects(data.getUninitedSky(), first, afterLast);
    }

    private static boolean intersects(BitSet bits, int first, int afterLast) {
        int found = bits.nextSetBit(Math.max(0, first));
        return found >= 0 && found < afterLast;
    }

    private int indirectBelowZeroActivity(ChunkPos pos) {
        LightActivity activity = belowZeroLightActivity.get(pos);
        if (activity == null || worldTicks - activity.lastTick() > LIGHT_ACTIVITY_WINDOW_TICKS
                || activity.events() < LIGHT_ACTIVITY_REQUIRED) return 0;
        return activity.events() >= 6 ? 3 : 2;
    }

    /** Reuses each terrain chunk across overlapping flags instead of caching it repeatedly. */
    private Set<ChunkPos> buildTerrainMask(ChunkPos origin) {
        Set<ChunkPos> result = new HashSet<>();
        for (int chunkX = origin.x - TERRAIN_CACHE_RADIUS_CHUNKS;
             chunkX <= origin.x + TERRAIN_CACHE_RADIUS_CHUNKS; chunkX++) {
            for (int chunkZ = origin.z - TERRAIN_CACHE_RADIUS_CHUNKS;
                 chunkZ <= origin.z + TERRAIN_CACHE_RADIUS_CHUNKS; chunkZ++) {
                if (mc.world.getChunkManager().getWorldChunk(chunkX, chunkZ, false) == null) continue;
                ChunkPos terrainChunk = new ChunkPos(chunkX, chunkZ);
                terrainCache.computeIfAbsent(terrainChunk, this::buildTerrainChunk);
                result.add(terrainChunk);
            }
        }
        return result;
    }

    private Set<BlockPos> buildTerrainChunk(ChunkPos chunkPos) {
        Set<BlockPos> result = new HashSet<>(256);
        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                int x = chunkPos.getStartX() + localX;
                int z = chunkPos.getStartZ() + localZ;
                int surface = mc.world.getTopY(Heightmap.Type.WORLD_SURFACE, x, z);
                for (int y = surface; y >= Math.max(MIN_DETECTION_Y, surface - 14); y--) {
                    if (!isTerrainBlock(mc.world.getBlockState(new BlockPos(x, y, z)).getBlock())) continue;
                    result.add(new BlockPos(x, y + MOUNTAIN_Y_OFFSET, z));
                    break;
                }
            }
        }
        return result;
    }

    private void notifyDetection(FlaggedArea area) {
        int x = area.origin().getStartX() + 8;
        int z = area.origin().getStartZ() + 8;
        String coordinates = "X: " + x + "  Z: " + z;
        mc.execute(() -> {
            if (mc.player == null) return;
            if (toastOnSpotted.getValue() && mc.getToastManager() != null) {
                String detail = "Score " + area.score() + " • chunk "
                        + area.origin().x + ", " + area.origin().z;
                mc.getToastManager().add(new AreaDetectedToast(coordinates, detail));
            }
            mc.player.playSound(SoundEvents.BLOCK_NOTE_BLOCK_CHIME.value(), 0.42f, 1.65f);
        });
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || flagged.isEmpty()) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        Vec3d cameraPos = RenderUtils.getCameraPos(camera);
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        renderedChunkScratch.clear();
        boolean drew = false;
        for (FlaggedArea area : flagged.values()) {
            for (ChunkPos terrainChunk : area.terrainChunks()) {
                if (!renderedChunkScratch.add(terrainChunk)) continue;
                for (BlockPos pos : terrainCache.getOrDefault(terrainChunk, Set.of())) {
                    if (!isInsideIrregularFootprint(pos, area.origin())) continue;
                    double x = pos.getX() - cameraPos.x;
                    double y = pos.getY() - cameraPos.y;
                    double z = pos.getZ() - cameraPos.z;
                    double distanceSquared = x * x + z * z;
                    if (distanceSquared > MAX_ESP_DISTANCE_SQUARED) continue;

                    // Only submit exterior faces that point toward the camera.
                    // This removes hidden geometry, avoids the old stacked-box
                    // look and substantially lowers the vertex count in a 5x5 area.
                    boolean north = cameraPos.z <= pos.getZ()
                            && isExposed(pos, 0, -1, area.origin());
                    boolean south = cameraPos.z >= pos.getZ() + 1.0
                            && isExposed(pos, 0, 1, area.origin());
                    boolean west = cameraPos.x <= pos.getX()
                            && isExposed(pos, -1, 0, area.origin());
                    boolean east = cameraPos.x >= pos.getX() + 1.0
                            && isExposed(pos, 1, 0, area.origin());
                    Color color = fadeAtDistance(terrainColor(pos, area.origin()), distanceSquared);
                    color = new Color(color.getRed(), color.getGreen(), color.getBlue(),
                            Math.min(color.getAlpha(), overlayOpacity.getValue()));
                    batch.renderSurfaceBlock(x, y, z, color, north, south, west, east);
                    drew = true;
                }
            }
        }
        // The batch owns a pooled buffer, so it must always be released even when
        // nothing was drawn this frame.
        batch.flush();
    }

    /** True when there is no reconstructed surface cell hiding this side. */
    private boolean isExposed(BlockPos pos, int offsetX, int offsetZ, ChunkPos origin) {
        BlockPos neighbor = pos.add(offsetX, 0, offsetZ);
        if (!isInsideIrregularFootprint(neighbor, origin)) return true;
        ChunkPos neighborChunk = new ChunkPos(neighbor.getX() >> 4, neighbor.getZ() >> 4);
        return !terrainCache.getOrDefault(neighborChunk, Set.of()).contains(neighbor);
    }

    /** Softens the hard render-distance edge without changing the near opacity. */
    private static Color fadeAtDistance(Color color, double distanceSquared) {
        if (distanceSquared <= ESP_FADE_START_SQUARED) return color;
        double remaining = (MAX_ESP_DISTANCE_SQUARED - distanceSquared)
                / (MAX_ESP_DISTANCE_SQUARED - ESP_FADE_START_SQUARED);
        int alpha = Math.max(0, Math.min(255, (int) Math.round(color.getAlpha() * remaining)));
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

    /**
     * A deliberately rare, 5+ block stone tunnel through gravel. Small stone
     * pockets are common in natural generation, so they are rejected outright.
     */
    private boolean isStoneThroughGravel(BlockPos pos) {
        return isSealedStoneThroughGravel(pos, 1, 0)
                || isSealedStoneThroughGravel(pos, 0, 1);
    }

    private boolean isSealedStoneThroughGravel(BlockPos start, int dx, int dz) {
        BlockPos before = start.add(-dx, 0, -dz);
        if (isBlock(before, Blocks.STONE) || !isBlock(before, Blocks.GRAVEL)) return false;

        int length = 1;
        while (length < 12 && isBlock(start.add(dx * length, 0, dz * length), Blocks.STONE)) length++;
        if (length < 5) return false;
        BlockPos after = start.add(dx * length, 0, dz * length);
        if (!isBlock(after, Blocks.GRAVEL)) return false;

        for (int offset = 0; offset < length; offset++) {
            BlockPos point = start.add(dx * offset, 0, dz * offset);
            if (!isBlock(point.up(), Blocks.GRAVEL) || !isBlock(point.down(), Blocks.GRAVEL)) return false;
            if (dx != 0) {
                if (!isBlock(point.north(), Blocks.GRAVEL) || !isBlock(point.south(), Blocks.GRAVEL)) return false;
            } else if (!isBlock(point.west(), Blocks.GRAVEL) || !isBlock(point.east(), Blocks.GRAVEL)) {
                return false;
            }
        }
        return true;
    }

    /** A vertical stone-family column crossing through a different host material. */
    private boolean isCrossVein(BlockPos pos, Block veinBlock) {
        return isIsolatedStraightVein(pos, veinBlock, 0, 1, 0);
    }

    private boolean isIsolatedStraightVein(BlockPos origin, Block veinBlock, int dx, int dy, int dz) {
        // Only the first block evaluates a line, preventing one detection per
        // block. The cheap perpendicular check rejects ordinary rock masses.
        BlockPos before = origin.add(-dx, -dy, -dz);
        if (isBlock(before, veinBlock) || !isCrossHost(mc.world.getBlockState(before).getBlock(), veinBlock)) {
            return false;
        }
        BlockPos perpendicular = dx != 0 ? origin.north() : dz != 0 ? origin.west() : origin.east();
        if (!isCrossHost(mc.world.getBlockState(perpendicular).getBlock(), veinBlock)) return false;

        int length = 1;
        while (length < MAX_CROSS_ARM_SCAN
                && isBlock(origin.add(dx * length, dy * length, dz * length), veinBlock)) length++;
        if (length < 7) return false;
        if (length == MAX_CROSS_ARM_SCAN
                && isBlock(origin.add(dx * length, dy * length, dz * length), veinBlock)) return false;
        BlockPos after = origin.add(dx * length, dy * length, dz * length);
        if (!isCrossHost(mc.world.getBlockState(after).getBlock(), veinBlock)) return false;

        // Vertical columns require every horizontal side to be stone-family
        // host material, but intentionally do not require top/bottom shells.
        for (int offset = 0; offset < length; offset++) {
            BlockPos blockPos = origin.add(dx * offset, dy * offset, dz * offset);
            if (!hasPerpendicularHostShell(blockPos, veinBlock, dx, dy, dz)) return false;
        }
        return true;
    }

    private boolean hasPerpendicularHostShell(BlockPos pos, Block veinBlock, int dx, int dy, int dz) {
        if (dx != 0) {
            return isCrossHost(mc.world.getBlockState(pos.north()).getBlock(), veinBlock)
                    && isCrossHost(mc.world.getBlockState(pos.south()).getBlock(), veinBlock);
        }
        if (dz != 0) {
            return isCrossHost(mc.world.getBlockState(pos.west()).getBlock(), veinBlock)
                    && isCrossHost(mc.world.getBlockState(pos.east()).getBlock(), veinBlock);
        }
        return isCrossHost(mc.world.getBlockState(pos.north()).getBlock(), veinBlock)
                && isCrossHost(mc.world.getBlockState(pos.south()).getBlock(), veinBlock)
                && isCrossHost(mc.world.getBlockState(pos.west()).getBlock(), veinBlock)
                && isCrossHost(mc.world.getBlockState(pos.east()).getBlock(), veinBlock);
    }

    /**
     * Finds a short, buried vertical fill only at the bottom of its run. All
     * horizontal faces and both ends must be solid stone-family blocks, which
     * rejects caves, beaches, exposed slopes and ordinary sediment layers.
     */
    private VerticalEvidence verticalNaturalEvidence(BlockPos start, Block block) {
        if (!isVerticalNaturalMaterial(block) || isVerticalNaturalMaterial(mc.world.getBlockState(start.down()).getBlock())) {
            return VerticalEvidence.NONE;
        }
        int length = 0;
        boolean mixed = false;
        Block first = block;
        BlockPos.Mutable cursor = new BlockPos.Mutable(start.getX(), start.getY(), start.getZ());
        while (length < 9 && isVerticalNaturalMaterial(mc.world.getBlockState(cursor).getBlock())) {
            Block current = mc.world.getBlockState(cursor).getBlock();
            mixed |= current != first;
            if (!hasSolidRockSides(cursor)) return VerticalEvidence.NONE;
            length++;
            cursor.move(0, 1, 0);
        }
        if (length < 3 || length > 8
                || !isStoneFamily(mc.world.getBlockState(start.down()).getBlock())
                || !isStoneFamily(mc.world.getBlockState(cursor).getBlock())) {
            return VerticalEvidence.NONE;
        }
        if (mixed) return VerticalEvidence.MIXED_FILL;
        return length >= 5 ? VerticalEvidence.SHAFT : VerticalEvidence.SEAM;
    }

    private boolean hasSolidRockSides(BlockPos pos) {
        return isStoneFamily(mc.world.getBlockState(pos.north()).getBlock())
                && isStoneFamily(mc.world.getBlockState(pos.south()).getBlock())
                && isStoneFamily(mc.world.getBlockState(pos.west()).getBlock())
                && isStoneFamily(mc.world.getBlockState(pos.east()).getBlock());
    }

    private static boolean isVerticalNaturalMaterial(Block block) {
        return block == Blocks.DIRT || block == Blocks.COARSE_DIRT || block == Blocks.ROOTED_DIRT
                || block == Blocks.SAND || block == Blocks.RED_SAND || block == Blocks.GRAVEL;
    }

    private static boolean isStoneFamily(Block block) {
        return block == Blocks.STONE || block == Blocks.ANDESITE
                || block == Blocks.DIORITE || block == Blocks.GRANITE;
    }

    /**
     * Scores persistent consequences of an underwater excavation. It does not
     * look for a particular placed block: it compares local bathymetry, water
     * continuity, sediment context and compact geometry. Broad natural ravines
     * and rolling seabeds are rejected before they can contribute a score.
     */
    private int oceanExcavationSignature(int x, int z, Map<Long, ColumnHeights> heightCache) {
        ColumnHeights center = columnHeights(x, z, heightCache);
        if (!center.loaded()) return 0;
        int oceanSurfaceY = center.surfaceY();
        int floorY = center.floorY();
        if (floorY < MIN_DETECTION_Y || oceanSurfaceY - floorY < 4) return 0;

        int[] surroundingFloors = new int[OCEAN_RING_OFFSETS.length];
        int sedimentColumns = 0;
        for (int index = 0; index < OCEAN_RING_OFFSETS.length; index++) {
            int sampleX = x + OCEAN_RING_OFFSETS[index][0];
            int sampleZ = z + OCEAN_RING_OFFSETS[index][1];
            ColumnHeights sample = columnHeights(sampleX, sampleZ, heightCache);
            if (!sample.loaded()) return 0;
            int sampleFloor = sample.floorY();
            surroundingFloors[index] = sampleFloor;
            if (isOceanSediment(mc.world.getBlockState(new BlockPos(sampleX, sampleFloor, sampleZ)).getBlock())) {
                sedimentColumns++;
            }
        }
        Arrays.sort(surroundingFloors);
        int medianFloor = (surroundingFloors[3] + surroundingFloors[4]) / 2;
        int depthDrop = medianFloor - floorY;
        if (depthDrop < 4) return 0;

        int waterSamples = 0;
        int waterBlocks = 0;
        for (int y = floorY + 1; y <= Math.min(medianFloor, oceanSurfaceY); y++) {
            waterSamples++;
            if (mc.world.getFluidState(new BlockPos(x, y, z)).isIn(FluidTags.WATER)) waterBlocks++;
        }
        if (waterSamples < 3 || waterBlocks * 5 < waterSamples * 4) return 0;

        // A player shaft is compact. A natural ravine usually occupies many
        // columns in this window and is discarded here.
        int depressedColumns = 0;
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                ColumnHeights sample = columnHeights(x + dx, z + dz, heightCache);
                if (!sample.loaded()) return 0;
                if (sample.floorY() <= medianFloor - 3) depressedColumns++;
            }
        }
        if (depressedColumns > 6) return 0;

        int enclosedSides = 0;
        if (columnHeights(x - 1, z, heightCache).floorY() >= floorY + 3) enclosedSides++;
        if (columnHeights(x + 1, z, heightCache).floorY() >= floorY + 3) enclosedSides++;
        if (columnHeights(x, z - 1, heightCache).floorY() >= floorY + 3) enclosedSides++;
        if (columnHeights(x, z + 1, heightCache).floorY() >= floorY + 3) enclosedSides++;
        if (enclosedSides < 2) return 0;

        Block floorBlock = mc.world.getBlockState(new BlockPos(x, floorY, z)).getBlock();
        int signature = 3; // narrow depth residual
        if (depthDrop >= 7) signature++;
        signature += 3; // continuous water-filled descent
        signature += 2; // compact and enclosed geometry
        if (sedimentColumns >= 5) signature += 2;
        if (isExposedOceanRock(floorBlock)) signature += 2;
        if (enclosedSides == 4) signature++;
        return signature;
    }

    /** A three-block submerged rock/sediment wall, valid only with an ocean signature. */
    private boolean hasVerticalOceanWaterScar(int x, int z, int floorY, int oceanSurfaceY) {
        int top = Math.min(oceanSurfaceY - 1, floorY + 5);
        if (top - floorY + 1 < 3) return false;
        for (int[] direction : new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}}) {
            int rockRun = 0;
            int sedimentRun = 0;
            for (int y = floorY; y <= top; y++) {
                Block side = mc.world.getBlockState(new BlockPos(x + direction[0], y, z + direction[1])).getBlock();
                Block opposite = mc.world.getBlockState(new BlockPos(x - direction[0], y, z - direction[1])).getBlock();
                rockRun = isExposedOceanRock(side) ? rockRun + 1 : 0;
                sedimentRun = isOceanSediment(opposite) ? sedimentRun + 1 : 0;
                if (rockRun >= 3 || sedimentRun >= 3) return true;
            }
        }
        return false;
    }

    private ColumnHeights columnHeights(int x, int z, Map<Long, ColumnHeights> cache) {
        long key = BlockPos.asLong(x, 0, z);
        return cache.computeIfAbsent(key, ignored -> {
            boolean loaded = mc.world.getChunkManager().getWorldChunk(x >> 4, z >> 4, false) != null;
            if (!loaded) return new ColumnHeights(false, Integer.MIN_VALUE, Integer.MIN_VALUE);
            return new ColumnHeights(true,
                    mc.world.getTopY(Heightmap.Type.WORLD_SURFACE, x, z) - 1,
                    mc.world.getTopY(Heightmap.Type.OCEAN_FLOOR, x, z) - 1);
        });
    }

    private static boolean containsOceanCluster(List<OceanCandidate> candidates) {
        for (int first = 0; first < candidates.size(); first++) {
            OceanCandidate a = candidates.get(first);
            for (int second = first + 1; second < candidates.size(); second++) {
                OceanCandidate b = candidates.get(second);
                if (Math.abs(a.x() - b.x()) <= 2 && Math.abs(a.z() - b.z()) <= 2) return true;
            }
        }
        return false;
    }

    private static boolean isOceanSediment(Block block) {
        return block == Blocks.SAND || block == Blocks.RED_SAND || block == Blocks.GRAVEL
                || block == Blocks.DIRT || block == Blocks.COARSE_DIRT || block == Blocks.CLAY;
    }

    private static boolean isExposedOceanRock(Block block) {
        return block == Blocks.STONE || block == Blocks.ANDESITE
                || block == Blocks.DIORITE || block == Blocks.GRANITE;
    }

    private static boolean isCrossVeinMaterial(Block block) {
        return block == Blocks.STONE || block == Blocks.DIORITE
                || block == Blocks.GRANITE || block == Blocks.ANDESITE;
    }

    private static boolean isCrossHost(Block block, Block veinBlock) {
        return block != veinBlock && (block == Blocks.STONE || block == Blocks.DIORITE
                || block == Blocks.GRANITE || block == Blocks.ANDESITE || block == Blocks.GRAVEL);
    }

    private boolean isBlock(BlockPos pos, Block block) {
        return mc.world.getBlockState(pos).isOf(block);
    }

    private static boolean isTerrainBlock(Block block) {
        return block == Blocks.DIRT || block == Blocks.COARSE_DIRT || block == Blocks.ROOTED_DIRT
                || block == Blocks.GRASS_BLOCK || block == Blocks.PODZOL || block == Blocks.MYCELIUM
                || block == Blocks.MUD || block == Blocks.MUDDY_MANGROVE_ROOTS
                || block == Blocks.SAND || block == Blocks.RED_SAND || block == Blocks.GRAVEL
                || block == Blocks.STONE;
    }

    private static boolean isInsideIrregularFootprint(BlockPos pos, ChunkPos origin) {
        int areaStartX = origin.getStartX() - MOUNTAIN_RADIUS_CHUNKS * 16;
        int areaStartZ = origin.getStartZ() - MOUNTAIN_RADIUS_CHUNKS * 16;
        int localX = pos.getX() - areaStartX;
        int localZ = pos.getZ() - areaStartZ;
        int outsideX = localX < 0 ? -localX : Math.max(0, localX - 79);
        int outsideZ = localZ < 0 ? -localZ : Math.max(0, localZ - 79);
        if (outsideX == 0 && outsideZ == 0) return true;
        if (outsideX > IRREGULAR_FRINGE_BLOCKS || outsideZ > IRREGULAR_FRINGE_BLOCKS) return false;

        // Smooth procedural edge noise makes connected coves and protrusions
        // instead of a stepped square or independent random pixels.
        double edgeNoise = valueNoise(pos.getX(), pos.getZ(), 9.0, origin.toLong() ^ 0x4A39B70DL);
        int reach = 1 + (int) Math.floor(edgeNoise * IRREGULAR_FRINGE_BLOCKS);
        if (outsideX > 0 && outsideZ > 0) {
            return outsideX + outsideZ <= Math.max(2, reach);
        }
        return Math.max(outsideX, outsideZ) <= reach;
    }

    private static Color terrainColor(BlockPos pos, ChunkPos origin) {
        long seed = origin.toLong();
        double broad = valueNoise(pos.getX(), pos.getZ(), 31.0, seed ^ 0x632BE59BD9B4E019L);
        double medium = valueNoise(pos.getX() + pos.getZ() * 0.28,
                pos.getZ() - pos.getX() * 0.17, 14.0, seed ^ 0x9E3779B97F4A7C15L);
        double detail = valueNoise(pos.getX(), pos.getZ(), 6.5, seed ^ 0xD1B54A32D192ED03L);
        double organic = broad * 0.55 + medium * 0.32 + detail * 0.13;

        // Multi-scale interpolated noise makes irregular connected shadow
        // fields with green transition bands—never circles or flickering static.
        if (organic > 0.73) return BLACK_DARK;
        if (organic > 0.64) return BLACK_LIGHT;
        if (organic > 0.55) return SHADOW_GREEN;
        return organic > 0.43 ? GREEN_DARK : GREEN_LIGHT;
    }

    private static double valueNoise(double x, double z, double scale, long seed) {
        double scaledX = x / scale;
        double scaledZ = z / scale;
        long x0 = (long) Math.floor(scaledX);
        long z0 = (long) Math.floor(scaledZ);
        double tx = smoothStep(scaledX - x0);
        double tz = smoothStep(scaledZ - z0);
        double north = lerp(noiseUnit(x0, z0, seed), noiseUnit(x0 + 1, z0, seed), tx);
        double south = lerp(noiseUnit(x0, z0 + 1, seed), noiseUnit(x0 + 1, z0 + 1, seed), tx);
        return lerp(north, south, tz);
    }

    private static double noiseUnit(long x, long z, long seed) {
        long value = mix64(seed ^ x * 341873128712L ^ z * 132897987541L);
        return (value >>> 11) * 0x1.0p-53;
    }

    private static double smoothStep(double value) {
        return value * value * (3.0 - 2.0 * value);
    }

    private static double lerp(double from, double to, double amount) {
        return from + (to - from) * amount;
    }

    private static long mix64(long value) {
        value ^= value >>> 30;
        value *= 0xbf58476d1ce4e5b9L;
        value ^= value >>> 27;
        value *= 0x94d049bb133111ebL;
        return value ^ value >>> 31;
    }

    private void clear() {
        flagged.clear();
        terrainCache.clear();
        scanned.clear();
        queued.clear();
        queue.clear();
        renderedChunkScratch.clear();
        lightReadyTick.clear();
        belowZeroLightActivity.clear();
        tickCounter = 0;
        rescanCounter = 0;
        localRescanCounter = 0;
        worldTicks = 0L;
    }

    private void pruneTerrainCache() {
        Set<ChunkPos> used = new HashSet<>();
        for (FlaggedArea area : flagged.values()) used.addAll(area.terrainChunks());
        terrainCache.keySet().retainAll(used);
    }

    private record FlaggedArea(ChunkPos origin, Set<ChunkPos> terrainChunks, String evidence, int score) {
    }

    private record OceanCandidate(int x, int z, int score, boolean verticalWaterScar) {
    }

    private record LightActivity(int events, long lastTick) {
    }

    private record ColumnHeights(boolean loaded, int surfaceY, int floorY) {
    }

    private enum VerticalEvidence {
        NONE,
        SEAM,
        SHAFT,
        MIXED_FILL
    }
}
