package com.zenya.module.modules.smps;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.WorldChunk;

import java.awt.Color;
import java.util.*;

/**
 * Clean 1.21.11/Yarn port of the supplied Meteor AmethystESP idea.
 *
 * Important:
 * - Detection uses BLOCK light, not combined/sky light.
 * - Grown geodes are kept confirmed once found.
 * - Standard detection is centered around visible amethyst material.
 * - Light-only fallback reproduces the sphere-fit heuristic.
 * - Sus regions use maximal cliques and subtract ungrown-geode regions.
 *
 * The class intentionally scans on the client tick thread because Minecraft
 * client-world/light access is not generally safe from arbitrary worker threads.
 */
public final class HighlySuspiciousGeodeScanner extends Module {
    private static final int MIN_Y = -64;
    private static final int MAX_Y = 64;
    private static final int MAX_BOXES = 400;
    private static final int MAX_HITS = 9000;
    private static final int RESCAN_INTERVAL_TICKS = 40;
    private static final int SCAN_INTERVAL_TICKS = 1;

    private static final double PLATE_Y = 63.0;
    private static final double PLATE_HEIGHT = 0.12;

    private static final int[][] NEIGHBORS = {
            { 1, 0, 0}, {-1, 0, 0},
            { 0, 1, 0}, { 0,-1, 0},
            { 0, 0, 1}, { 0, 0,-1}
    };


    private final Setting<Integer> threshold =
            new Setting<>("Sensitivity", 12, 1, 100);

    private final Setting<Integer> susDistance =
            new Setting<>("Simulation Distance", 4, 2, 16);

    private final Setting<Integer> scanRadius =
            new Setting<>("Scan Radius", 8, 2, 24);

    private final Setting<Integer> susOpacity =
            new Setting<>("Sus Opacity", 140, 0, 255);

    private final Setting<Color> susSide =
            new Setting<>("Sus Side Color", new Color(240, 25, 25, 140));







    private final ArrayDeque<ChunkPos> queue = new ArrayDeque<>();
    private final Set<ChunkPos> queued = new HashSet<>();
    private final Set<ChunkPos> scanned = new HashSet<>();

    private final Set<ChunkPos> marked = new HashSet<>();
    private final Set<ChunkPos> ungrown = new HashSet<>();
    private final Set<ChunkPos> confirmedGrown = new HashSet<>();

    private final Map<ChunkPos, Integer> hits = new HashMap<>();
    private final Map<ChunkPos, Integer> budding = new HashMap<>();
    private final Map<ChunkPos, Set<BlockPos>> positions = new HashMap<>();

    private final List<AnimatedBox> boxes = new ArrayList<>();

    private ChunkPos activeScan;
    private int centerScanY, lightScanY, scanStage;
    private long centerSumX, centerSumY, centerSumZ;
    private int centerCount;
    private final List<BlockPos> lightCandidates = new ArrayList<>();
    private final Set<Long> lightExcluded = new HashSet<>();
    private boolean lightFinished;
    private ChunkPos center;
    private int ticks;
    private int fingerprint;
    private boolean dirty = true;
    private final boolean evidenceOnly;
    private int evidenceSensitivity = 18, evidenceRadius = 10;
    private int sensitivity() { return evidenceOnly ? evidenceSensitivity : threshold.getValue(); }
    private int radius() { return evidenceOnly ? evidenceRadius : scanRadius.getValue(); }
    private final Set<ChunkPos> visibleGeodes = new HashSet<>();
    private List<GeodeEvidence> geodeEvidence = List.of();
    private Set<Long> evidenceRegionCells = Set.of();
    private int evidenceDistance = 7;
    private final Set<ChunkPos> evidenceRechecks = new HashSet<>();
    public record GeodeEvidence(int minX, int minZ, int maxX, int maxZ, boolean grown, boolean visible) {}

    public List<GeodeEvidence> geodeEvidence() { return geodeEvidence; }
    public Set<Long> evidenceRegionCells() { return evidenceRegionCells; }
    public void configureEvidenceDistance(int distance) {
        if (evidenceDistance != distance) { evidenceDistance = distance; dirty = true; }
    }

    public void configureEvidenceScan(int sensitivity, int radius) {
        if (evidenceSensitivity != sensitivity) {
            for(ChunkPos pos:confirmedGrown) {
                if(pos.equals(activeScan)) continue;
                evidenceRechecks.add(pos);
                if(queued.add(pos)) queue.addLast(pos);
            }
        }
        evidenceSensitivity = sensitivity;
        evidenceRadius = radius;
    }
    private long lastFrame;

    public HighlySuspiciousGeodeScanner() {
        this(false);
    }

    /** Internal scanner mode shares the detector without rendering or clique expansion. */
    public HighlySuspiciousGeodeScanner(boolean evidenceOnly) {
        super("Sus Chunk Finder", Category.DONUT);
        this.evidenceOnly = evidenceOnly;
        setDescription("Finds grown amethyst geodes and intersects possible simulation-distance origin regions.");

        addSetting(threshold);
        addSetting(susDistance);
        addSetting(scanRadius);
        addSetting(susOpacity);
        addSetting(susSide);
    }

    @Override
    public void onEnable() {
        clear();
        enqueue();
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
    public boolean disableAfterFailure() {
        return false;
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) return;
        // The combined finder must revalidate old geodes rather than retaining confirmations forever.
        if (evidenceOnly && ticks > 0 && ticks % 1200 == 0) {
            // Revalidate incrementally; do not erase every displayed hypothesis at once.
            for(ChunkPos pos:confirmedGrown) {
                if(pos.equals(activeScan)) continue;
                evidenceRechecks.add(pos);
                if(queued.add(pos)) queue.addLast(pos);
            }
        }

        ChunkPos now = mc.player.getChunkPos();

        int fp = Objects.hash(
                sensitivity(),
                susDistance.getValue(),
                radius()
        );

        if (!now.equals(center) || fp != fingerprint) {
            center = now;
            fingerprint = fp;
            prune();
            enqueue();
            dirty = true;
        }

        // Full light scans are expensive. Refresh slowly and spread them across
        // frames instead of rescanning the entire radius twice per second.
        ticks++;
        // Discover chunks loaded after enabling, even while standing still.
        // Newly discovered work goes ahead of the periodic refresh backlog.
        if (ticks % 2 == 0) enqueue();
        if (activeScan == null && queue.isEmpty() && ticks % RESCAN_INTERVAL_TICKS == 0) {
            scanned.clear();
            enqueue();
        }

        long scanDeadline = System.nanoTime() + 2_000_000L;
        for (int slice = 0; slice < 32 && System.nanoTime() < scanDeadline; slice++) {
        if (activeScan == null && !queue.isEmpty()) {
            activeScan = queue.removeFirst(); queued.remove(activeScan);
            centerScanY = lightScanY = MIN_Y; scanStage = 0;
            centerSumX = centerSumY = centerSumZ = 0; centerCount = 0;
            lightCandidates.clear(); lightExcluded.clear(); lightFinished = false;
        }
        if (activeScan != null) {
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(activeScan.x, activeScan.z, false);
            if (chunk == null || Math.abs(activeScan.x - now.x) > radius()
                    || Math.abs(activeScan.z - now.z) > radius()) activeScan = null;
            else if (scan(chunk, activeScan)) { scanned.add(activeScan); activeScan = null; }
        }

            if (activeScan == null && queue.isEmpty()) break;
        }
        if (dirty) rebuild();
    }

    private void enqueue() {
        if (mc.world == null || mc.player == null) return;

        ChunkPos origin = mc.player.getChunkPos();
        int r = radius();

        List<ChunkPos> add = new ArrayList<>();

        for (int x = -r; x <= r; x++) {
            for (int z = -r; z <= r; z++) {
                ChunkPos pos = new ChunkPos(origin.x + x, origin.z + z);

                if (pos.equals(activeScan) || confirmedGrown.contains(pos) || scanned.contains(pos) || queued.contains(pos)) continue;
                if (mc.world.getChunkManager().getWorldChunk(pos.x, pos.z, false) == null) continue;

                add.add(pos);
            }
        }

        add.sort(Comparator.comparingLong(p -> distance(p, origin)));

        for (int i = add.size() - 1; i >= 0; i--) {
            ChunkPos pos = add.get(i);
            if (queued.add(pos)) queue.addFirst(pos);
        }
    }

    /** Loading a later chunk must not require toggling the module again. */
    public void onChunkLoaded(WorldChunk chunk) {
        if ((!isEnabled() && !evidenceOnly) || mc.player == null) return;
        ChunkPos pos = chunk.getPos(), origin = mc.player.getChunkPos();
        if (Math.abs(pos.x - origin.x) > radius() || Math.abs(pos.z - origin.z) > radius()) return;
        prioritizeLoadedChunk(pos);
    }

    private void prioritizeLoadedChunk(ChunkPos pos) {
        prioritizeScan(pos, activeScan, confirmedGrown, scanned, queued, queue);
    }

    /** Pure queue operation; independent of world/registry initialization. */
    public static <T> void prioritizeScan(T pos, T active, Set<T> confirmed, Set<T> scanned,
                                         Set<T> queued, Deque<T> queue) {
        scanned.remove(pos);
        if (confirmed.contains(pos) || pos.equals(active)) return;
        queue.remove(pos);
        queued.add(pos);
        queue.addFirst(pos);
    }

    public void onChunkUnloaded(WorldChunk chunk) {
        ChunkPos pos = chunk.getPos();
        if(evidenceOnly) unload(pos);
        scanned.remove(pos);
        queued.remove(pos);
        queue.remove(pos);
        if (pos.equals(activeScan)) activeScan = null;
    }

    /**
     * Same high-level order as the Meteor version:
     *   center -> standard scan -> light-only fallback.
     */
    private boolean scan(WorldChunk chunk, ChunkPos pos) {
        if(evidenceOnly && scanStage==0 && evidenceRechecks.remove(pos)) confirmedGrown.remove(pos);
        if (confirmedGrown.contains(pos)) return true;
        if(evidenceOnly && scanStage==0) {
            hits.remove(pos);budding.remove(pos);positions.remove(pos);
            ungrown.remove(pos);visibleGeodes.remove(pos);dirty=true;
        }
        if (scanStage == 0) {
            BlockPos found = findGeodeCenter(chunk, pos);
            if (centerScanY <= MAX_Y) return false;
            scanStage = 1;
            if (found != null) scanStandardWithCenter(pos, found);
            return confirmedGrown.contains(pos);
        }
        scanLightOnly(pos);
        return lightFinished;
    }

    /**
     * Find an approximate center from real amethyst/geode material that is
     * already present in this loaded client chunk.
     */
    private BlockPos findGeodeCenter(WorldChunk chunk, ChunkPos pos) {
        if (mc.world == null) return null;



        int startX = pos.getStartX();
        int startZ = pos.getStartZ();

        int endY = Math.min(MAX_Y + 1, centerScanY + 16);
        for (int y = centerScanY; y < endY; y++) {
            int sectionIndex = Math.floorDiv(y - chunk.getBottomY(), 16);
            if (sectionIndex < 0 || sectionIndex >= chunk.getSectionArray().length) continue;
            var section = chunk.getSectionArray()[sectionIndex];
            if (section == null || section.isEmpty() || !section.hasAny(state -> isCenterMaterial(state.getBlock()))) continue;
            for (int lx = 0; lx < 16; lx++) {
                int x = startX + lx;

                for (int lz = 0; lz < 16; lz++) {
                    int z = startZ + lz;
                    BlockState state = mc.world.getBlockState(new BlockPos(x, y, z));

                    if (!isCenterMaterial(state.getBlock())) continue;

                    centerSumX += x;
                    centerSumY += y;
                    centerSumZ += z;
                    centerCount++;
                }
            }
        }

        centerScanY = endY;
        if (centerScanY <= MAX_Y || centerCount < 5) return null;

        return new BlockPos(
                (int) (centerSumX / centerCount),
                (int) (centerSumY / centerCount),
                (int) (centerSumZ / centerCount)
        );
    }

    /**
     * Centered detector. It keeps the original important behavior:
     * - direct amethyst-cluster hits count as candidates;
     * - air-like positions with BLOCK light 0 next to BLOCK light 4 are candidates;
     * - candidate points are connected with distance^2 <= 36;
     * - the largest component must meet max(6, sensitivity).
     */
    private void scanStandardWithCenter(ChunkPos chunkPos, BlockPos geodeCenter) {
        if (mc.world == null) return;

        Set<BlockPos> candidates = new HashSet<>();
        Set<BlockPos> visibleBudding = new HashSet<>();

        int chunkStartX = chunkPos.getStartX();
        int chunkStartZ = chunkPos.getStartZ();

        int minX = Math.max(chunkStartX - 2, geodeCenter.getX() - 8);
        int maxX = Math.min(chunkStartX + 17, geodeCenter.getX() + 8);

        int minY = Math.max(MIN_Y, geodeCenter.getY() - 8);
        int maxY = Math.min(MAX_Y, geodeCenter.getY() + 8);

        int minZ = Math.max(chunkStartZ - 2, geodeCenter.getZ() - 8);
        int maxZ = Math.min(chunkStartZ + 17, geodeCenter.getZ() + 8);

        for (int y = minY; y <= maxY; y++) {
            for (int x = minX; x <= maxX; x++) {
                for (int z = minZ; z <= maxZ; z++) {
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState state = mc.world.getBlockState(p);
                    Block block = state.getBlock();

                    // Visible budding blocks are useful evidence but are tracked
                    // separately from the main point-cluster score.
                    if (block == Blocks.BUDDING_AMETHYST && isExposed(p)) {
                        visibleBudding.add(p);
                        continue;
                    }

                    // The Meteor decompile directly accepted AMETHYST_CLUSTER.
                    if (block == Blocks.AMETHYST_CLUSTER) {
                        if (candidates.size() < MAX_HITS) candidates.add(p);
                        continue;
                    }

                    if (candidates.size() >= MAX_HITS) continue;

                    // The light signature is measured in BLOCK light only.
                    if (!isAirLike(state)) continue;

                    int light = blockLight(p);

                    // Exact light 4 positions themselves are not the target.
                    if (light == 4) continue;
                    if (light != 0) continue;

                    int maxNeighborLight = 0;
                    boolean hasLight4AirOrClusterNeighbor = false;

                    for (int[] d : NEIGHBORS) {
                        BlockPos q = p.add(d[0], d[1], d[2]);
                        int nl = blockLight(q);
                        maxNeighborLight = Math.max(maxNeighborLight, nl);

                        BlockState ns = mc.world.getBlockState(q);

                        if (nl == 4 && (isAirLike(ns) || ns.isOf(Blocks.AMETHYST_CLUSTER))) {
                            hasLight4AirOrClusterNeighbor = true;
                        }
                    }

                    if (maxNeighborLight == 4 && hasLight4AirOrClusterNeighbor) {
                        candidates.add(p);
                    }
                }
            }
        }

        int required = Math.max(6, sensitivity());
        Set<BlockPos> best = largestConnectedComponent(candidates, 36.0, required);

        if (best != null && best.size() >= required) {
            hits.put(chunkPos, best.size());
            budding.put(chunkPos, visibleBudding.size());
            visibleGeodes.add(chunkPos);
            positions.put(chunkPos, capPositions(best));

            confirmedGrown.add(chunkPos);
            ungrown.remove(chunkPos);
            dirty = true;
            return;
        }

        if (!confirmedGrown.contains(chunkPos)) {
            hits.put(chunkPos, 0);
            budding.put(chunkPos, Math.max(1, visibleBudding.size()));
            ungrown.add(chunkPos);
            positions.remove(chunkPos);
            dirty = true;
        }
    }

    /**
     * Full-chunk light-only fallback copied from the supplied algorithm:
     * - BLOCK light >= 6 excludes an 8x8 horizontal cell;
     * - BLOCK light 3..5 local maxima become candidates;
     * - candidates connect within distance^2 <= 121;
     * - each component is sphere-fit and filtered.
     */
    private void scanLightOnly(ChunkPos chunkPos) {
        if (mc.world == null) return;

        int startX = chunkPos.getStartX();
        int startZ = chunkPos.getStartZ();

        List<BlockPos> rawCandidates = lightCandidates;
        Set<Long> excluded8x8 = lightExcluded;

        int endY = Math.min(MAX_Y + 1, lightScanY + 8);
        for (int y = lightScanY; y < endY; y++) {
            for (int lx = 0; lx < 16; lx++) {
                int x = startX + lx;

                for (int lz = 0; lz < 16; lz++) {
                    int z = startZ + lz;
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState state = mc.world.getBlockState(p);

                    // These were explicit rejection blocks in the supplied decompile.
                    // They are strong unrelated light sources / Nether noise.
                    if (state.isOf(Blocks.MAGMA_BLOCK) || state.isOf(Blocks.CRYING_OBSIDIAN)) {
                        unload(chunkPos);
                        lightFinished = true; return;
                    }

                    int light = blockLight(p);

                    if (light >= 6) {
                        excluded8x8.add(encodeCell(x >> 3, z >> 3));
                        continue;
                    }

                    if (light < 3 || light > 5) continue;

                    boolean forbiddenNeighbor = false;

                    for (int[] d : NEIGHBORS) {
                        BlockPos q = p.add(d[0], d[1], d[2]);
                        BlockState qs = mc.world.getBlockState(q);

                        if (qs.isOf(Blocks.MAGMA_BLOCK) || qs.isOf(Blocks.CRYING_OBSIDIAN)) {
                            forbiddenNeighbor = true;
                            break;
                        }
                    }

                    if (forbiddenNeighbor) {
                        unload(chunkPos);
                        lightFinished = true; return;
                    }

                    boolean localMaximum = true;

                    for (int[] d : NEIGHBORS) {
                        BlockPos q = p.add(d[0], d[1], d[2]);
                        int neighborLight = blockLight(q);

                        if (neighborLight >= 6) {
                            excluded8x8.add(encodeCell(x >> 3, z >> 3));
                            localMaximum = false;
                            break;
                        }

                        if (neighborLight > light) {
                            localMaximum = false;
                            break;
                        }
                    }

                    if (localMaximum) rawCandidates.add(p);
                }
            }
        }

        lightScanY = endY;
        if (lightScanY <= MAX_Y) return;
        lightFinished = true;

        List<BlockPos> candidates = new ArrayList<>();

        for (BlockPos p : rawCandidates) {
            if (!excluded8x8.contains(encodeCell(p.getX() >> 3, p.getZ() >> 3))) {
                candidates.add(p);
            }
        }

        int required = Math.max(6, sensitivity());

        if (candidates.size() < required) {
            if (!confirmedGrown.contains(chunkPos) && !ungrown.contains(chunkPos)) {
                unload(chunkPos);
            }
            return;
        }

        List<List<BlockPos>> components = connectedComponents(candidates, 121.0, required);

        int bestSize = 0;
        Set<BlockPos> best = null;

        for (List<BlockPos> component : components) {
            int n = component.size();
            if (n < required) continue;

            SphereFit fit = fitSphere(component);
            if (fit == null) continue;

            if (fit.radius < 3.0 || fit.radius > 7.0) continue;

            double radialError = 0.0;
            double dirX = 0.0;
            double dirY = 0.0;
            double dirZ = 0.0;

            Set<Integer> octants = new HashSet<>();

            int minX = Integer.MAX_VALUE;
            int maxX = Integer.MIN_VALUE;
            int minY = Integer.MAX_VALUE;
            int maxY = Integer.MIN_VALUE;
            int minZ = Integer.MAX_VALUE;
            int maxZ = Integer.MIN_VALUE;

            for (BlockPos p : component) {
                double dx = p.getX() - fit.cx;
                double dy = p.getY() - fit.cy;
                double dz = p.getZ() - fit.cz;

                double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (dist < 1.0E-4) dist = 1.0;

                radialError += Math.abs(dist - fit.radius);

                dirX += dx / dist;
                dirY += dy / dist;
                dirZ += dz / dist;

                int ox = dx >= 0.0 ? 1 : 0;
                int oy = dy >= 0.0 ? 1 : 0;
                int oz = dz >= 0.0 ? 1 : 0;
                octants.add(ox | (oy << 1) | (oz << 2));

                minX = Math.min(minX, p.getX());
                maxX = Math.max(maxX, p.getX());
                minY = Math.min(minY, p.getY());
                maxY = Math.max(maxY, p.getY());
                minZ = Math.min(minZ, p.getZ());
                maxZ = Math.max(maxZ, p.getZ());
            }

            double avgRadialError = radialError / n;
            double directionalBias =
                    Math.sqrt(dirX * dirX + dirY * dirY + dirZ * dirZ) / n;

            if (avgRadialError > 1.35) continue;
            if (octants.size() < 3) continue;
            if (directionalBias > 0.72) continue;

            BlockPos fittedCenter = new BlockPos(
                    (int) Math.round(fit.cx),
                    (int) Math.round(fit.cy),
                    (int) Math.round(fit.cz)
            );

            if (blockLight(fittedCenter) > 3) continue;

            int spanX = maxX - minX + 1;
            int spanY = maxY - minY + 1;
            int spanZ = maxZ - minZ + 1;

            if (spanX < 3 && spanZ < 3) continue;
            if (spanX + spanZ < 6) continue;
            if (spanY < 2) continue;

            if (n <= bestSize) continue;

            bestSize = n;
            best = new HashSet<>(component);
        }

        if (bestSize >= required && best != null) {
            hits.put(chunkPos, bestSize);
            budding.put(chunkPos, 0);
            positions.put(chunkPos, capPositions(best));

            confirmedGrown.add(chunkPos);
            ungrown.remove(chunkPos);
            dirty = true;
        } else if (!confirmedGrown.contains(chunkPos) && !ungrown.contains(chunkPos)) {
            unload(chunkPos);
        }
    }

    private SphereFit fitSphere(List<BlockPos> points) {
        int n = points.size();
        if (n < 4) return null;

        double meanX = 0.0;
        double meanY = 0.0;
        double meanZ = 0.0;

        for (BlockPos p : points) {
            meanX += p.getX();
            meanY += p.getY();
            meanZ += p.getZ();
        }

        meanX /= n;
        meanY /= n;
        meanZ /= n;

        double[][] a = new double[4][4];
        double[] b = new double[4];

        for (BlockPos p : points) {
            double x = p.getX() - meanX;
            double y = p.getY() - meanY;
            double z = p.getZ() - meanZ;

            double r2 = x * x + y * y + z * z;
            double[] row = {x, y, z, 1.0};

            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    a[i][j] += row[i] * row[j];
                }
                b[i] += row[i] * r2;
            }
        }

        double[] solution = solve4x4(a, b);
        if (solution == null) return null;

        double ox = solution[0] / 2.0;
        double oy = solution[1] / 2.0;
        double oz = solution[2] / 2.0;

        double radiusSquared =
                solution[3] + ox * ox + oy * oy + oz * oz;

        if (radiusSquared <= 0.0) return null;

        return new SphereFit(
                meanX + ox,
                meanY + oy,
                meanZ + oz,
                Math.sqrt(radiusSquared)
        );
    }

    private static double[] solve4x4(double[][] matrix, double[] rhs) {
        final int n = 4;
        double[][] aug = new double[n][n + 1];

        for (int row = 0; row < n; row++) {
            System.arraycopy(matrix[row], 0, aug[row], 0, n);
            aug[row][n] = rhs[row];
        }

        for (int col = 0; col < n; col++) {
            int pivot = col;

            for (int row = col + 1; row < n; row++) {
                if (Math.abs(aug[row][col]) > Math.abs(aug[pivot][col])) {
                    pivot = row;
                }
            }

            double[] tmp = aug[col];
            aug[col] = aug[pivot];
            aug[pivot] = tmp;

            if (Math.abs(aug[col][col]) < 1.0E-9) return null;

            for (int row = col + 1; row < n; row++) {
                double factor = aug[row][col] / aug[col][col];

                for (int k = col; k <= n; k++) {
                    aug[row][k] -= factor * aug[col][k];
                }
            }
        }

        double[] out = new double[n];

        for (int row = n - 1; row >= 0; row--) {
            double sum = 0.0;

            for (int col = row + 1; col < n; col++) {
                sum += aug[row][col] * out[col];
            }

            out[row] = (aug[row][n] - sum) / aug[row][row];
        }

        return out;
    }

    private Set<BlockPos> largestConnectedComponent(Collection<BlockPos> input, double radius, int minimum) {
        List<BlockPos> best = null;
        for (var component : connectedComponents(new ArrayList<>(input), radius, minimum))
            if (best == null || component.size() > best.size()) best = component;
        return best == null ? null : new HashSet<>(best);
    }

    private List<List<BlockPos>> connectedComponents(List<BlockPos> points, double radius, int minimum) {
        return com.zenya.utils.SpatialComponents.find(points, radius, minimum);
    }

    /**
     * Rebuild geode structures and sus regions.
     *
     * Unlike the simplified port:
     * - structures are limited to a 2x2 chunk span;
     * - confirmed chunks force a structure grown;
     * - maximal cliques are used instead of transitive BFS for grown geodes;
     * - ungrown structures subtract impossible origin cells.
     */
    private void rebuild() {
        int required = sensitivity();

        Set<ChunkPos> allChunks = new HashSet<>(hits.keySet());
        allChunks.addAll(ungrown);
        allChunks.addAll(confirmedGrown);

        List<ChunkPos> all = new ArrayList<>(allChunks);
        List<GeodeStructure> structures = new ArrayList<>();
        Set<ChunkPos> visited = new HashSet<>();

        for (ChunkPos seed : all) {
            if (visited.contains(seed)) continue;

            List<ChunkPos> group = new ArrayList<>();
            ArrayDeque<ChunkPos> work = new ArrayDeque<>();

            visited.add(seed);
            work.add(seed);

            int minX = seed.x;
            int maxX = seed.x;
            int minZ = seed.z;
            int maxZ = seed.z;

            int totalHits = 0;
            int maxHits = 0;
            int visibleBuds = 0;

            while (!work.isEmpty()) {
                ChunkPos current = work.removeFirst();
                group.add(current);

                int h = hits.getOrDefault(current, 0);
                totalHits += h;
                maxHits = Math.max(maxHits, h);
                visibleBuds += budding.getOrDefault(current, 0);

                minX = Math.min(minX, current.x);
                maxX = Math.max(maxX, current.x);
                minZ = Math.min(minZ, current.z);
                maxZ = Math.max(maxZ, current.z);

                for (ChunkPos other : all) {
                    if (visited.contains(other)) continue;

                    if (Math.abs(current.x - other.x) > 1) continue;
                    if (Math.abs(current.z - other.z) > 1) continue;

                    if (Math.max(maxX, other.x) - Math.min(minX, other.x) > 1) continue;
                    if (Math.max(maxZ, other.z) - Math.min(minZ, other.z) > 1) continue;

                    visited.add(other);
                    work.addLast(other);
                }
            }

            boolean grown = maxHits >= required || totalHits >= required;

            if (!grown) {
                for (ChunkPos p : group) {
                    if (confirmedGrown.contains(p)) {
                        grown = true;
                        break;
                    }
                }
            }

            structures.add(new GeodeStructure(
                    minX,
                    maxX,
                    minZ,
                    maxZ,
                    group,
                    totalHits,
                    maxHits,
                    visibleBuds,
                    grown
            ));
        }

        List<GeodeStructure> grown = new ArrayList<>();
        List<GeodeStructure> notGrown = new ArrayList<>();

        marked.clear();
        ungrown.clear();

        for (GeodeStructure structure : structures) {
            if (structure.grown) {
                grown.add(structure);
                marked.addAll(structure.chunks);
                confirmedGrown.addAll(structure.chunks);
            } else {
                notGrown.add(structure);
                ungrown.addAll(structure.chunks);
            }
        }

        geodeEvidence = structures.stream().map(s -> new GeodeEvidence(s.minX, s.minZ, s.maxX, s.maxZ,
                s.grown, s.chunks.stream().anyMatch(visibleGeodes::contains))).toList();
        List<Region> calculated = calculateRegions(grown, notGrown);
        if (evidenceOnly) {
            Set<Long> cells = new HashSet<>();
            for (Region region : calculated) {
                if (region.geodeCount < 2) continue;
                for (int x=region.x1;x<=region.x2;x++) for(int z=region.z1;z<=region.z2;z++)
                    cells.add(encodeCell(x,z));
            }
            evidenceRegionCells = Set.copyOf(cells);
        } else syncRegions(calculated);
        dirty = false;
    }

    private List<Region> calculateRegions(
            List<GeodeStructure> grown,
            List<GeodeStructure> notGrown
    ) {
        if (grown.isEmpty()) return List.of();

        int r = evidenceOnly ? evidenceDistance : susDistance.getValue();

        List<RegionSeed> candidateRegions = new ArrayList<>();

        if (grown.size() == 1) {
            GeodeStructure g = grown.get(0);

            candidateRegions.add(new RegionSeed(
                    g.centerX - r,
                    g.centerZ - r,
                    g.centerX + r,
                    g.centerZ + r,
                    1
            ));
        } else {
            int n = grown.size();
            boolean[][] graph = new boolean[n][n];

            for (int i = 0; i < n; i++) {
                GeodeStructure a = grown.get(i);

                for (int j = i + 1; j < n; j++) {
                    GeodeStructure b = grown.get(j);

                    if (Math.abs(a.centerX - b.centerX) <= 2 * r
                            && Math.abs(a.centerZ - b.centerZ) <= 2 * r) {
                        graph[i][j] = true;
                        graph[j][i] = true;
                    }
                }
            }

            Set<Integer> p = new HashSet<>();
            for (int i = 0; i < n; i++) p.add(i);

            List<Set<Integer>> cliques = new ArrayList<>();
            bronKerbosch(new HashSet<>(), p, new HashSet<>(), graph, cliques);

            Set<Integer> usedByMultiClique = new HashSet<>();

            for (Set<Integer> clique : cliques) {
                if (clique.size() <= 1) continue;

                int minX = Integer.MIN_VALUE;
                int maxX = Integer.MAX_VALUE;
                int minZ = Integer.MIN_VALUE;
                int maxZ = Integer.MAX_VALUE;

                for (int index : clique) {
                    GeodeStructure g = grown.get(index);

                    minX = Math.max(minX, g.centerX - r);
                    maxX = Math.min(maxX, g.centerX + r);
                    minZ = Math.max(minZ, g.centerZ - r);
                    maxZ = Math.min(maxZ, g.centerZ + r);
                }

                if (minX <= maxX && minZ <= maxZ) {
                    candidateRegions.add(new RegionSeed(
                            minX,
                            minZ,
                            maxX,
                            maxZ,
                            clique.size()
                    ));

                    usedByMultiClique.addAll(clique);
                }
            }

            for (int i = 0; i < n; i++) {
                if (usedByMultiClique.contains(i)) continue;

                GeodeStructure g = grown.get(i);

                candidateRegions.add(new RegionSeed(
                        g.centerX - r,
                        g.centerZ - r,
                        g.centerX + r,
                        g.centerZ + r,
                        1
                ));
            }
        }

        List<Region> out = new ArrayList<>();
        Set<String> dedupe = new HashSet<>();

        for (RegionSeed seed : candidateRegions) {
            int width = seed.x2 - seed.x1 + 1;
            int height = seed.z2 - seed.z1 + 1;

            if (width <= 0 || height <= 0) continue;

            List<GeodeStructure> overlappingUngrown = new ArrayList<>();

            for (GeodeStructure u : notGrown) {
                int ux1 = u.centerX - r;
                int ux2 = u.centerX + r;
                int uz1 = u.centerZ - r;
                int uz2 = u.centerZ + r;

                if (ux1 > seed.x2 || ux2 < seed.x1 || uz1 > seed.z2 || uz2 < seed.z1) {
                    continue;
                }

                overlappingUngrown.add(u);
            }

            if (overlappingUngrown.isEmpty()) {
                addRegion(out, dedupe, seed.x1, seed.z1, seed.x2, seed.z2, seed.geodeCount);
                continue;
            }

            boolean[][] valid = new boolean[width][height];
            int validCount = 0;

            for (int dx = 0; dx < width; dx++) {
                int cx = seed.x1 + dx;

                for (int dz = 0; dz < height; dz++) {
                    int cz = seed.z1 + dz;
                    boolean excluded = false;

                    for (GeodeStructure u : overlappingUngrown) {
                        if (cx >= u.centerX - r && cx <= u.centerX + r
                                && cz >= u.centerZ - r && cz <= u.centerZ + r) {
                            excluded = true;
                            break;
                        }
                    }

                    valid[dx][dz] = !excluded;
                    if (!excluded) validCount++;
                }
            }

            if (validCount == 0) continue;

            // Greedily split the remaining true cells into rectangles, mirroring
            // the supplied calculateSusRegions implementation.
            for (int dz = 0; dz < height; dz++) {
                for (int dx = 0; dx < width; dx++) {
                    if (!valid[dx][dz]) continue;

                    int rectWidth = 0;
                    while (dx + rectWidth < width && valid[dx + rectWidth][dz]) {
                        rectWidth++;
                    }

                    int rectHeight = 1;

                    while (dz + rectHeight < height) {
                        boolean wholeRow = true;

                        for (int xx = 0; xx < rectWidth; xx++) {
                            if (!valid[dx + xx][dz + rectHeight]) {
                                wholeRow = false;
                                break;
                            }
                        }

                        if (!wholeRow) break;
                        rectHeight++;
                    }

                    for (int zz = 0; zz < rectHeight; zz++) {
                        for (int xx = 0; xx < rectWidth; xx++) {
                            valid[dx + xx][dz + zz] = false;
                        }
                    }

                    addRegion(
                            out,
                            dedupe,
                            seed.x1 + dx,
                            seed.z1 + dz,
                            seed.x1 + dx + rectWidth - 1,
                            seed.z1 + dz + rectHeight - 1,
                            seed.geodeCount
                    );
                }
            }
        }

        return out;
    }

    private static void addRegion(
            List<Region> out,
            Set<String> dedupe,
            int x1,
            int z1,
            int x2,
            int z2,
            int geodeCount
    ) {
        String key = x1 + ":" + z1 + ":" + x2 + ":" + z2;

        if (dedupe.add(key)) {
            out.add(new Region(x1, z1, x2, z2, geodeCount));
        }
    }

    private static void bronKerbosch(
            Set<Integer> r,
            Set<Integer> p,
            Set<Integer> x,
            boolean[][] graph,
            List<Set<Integer>> out
    ) {
        if (p.isEmpty() && x.isEmpty()) {
            if (!r.isEmpty()) out.add(new HashSet<>(r));
            return;
        }

        List<Integer> candidates = new ArrayList<>(p);
        // Pivoting avoids exploring every subset of a dense overlap graph.
        int pivot = -1, mostNeighbors = -1;
        Set<Integer> pivots = new HashSet<>(p); pivots.addAll(x);
        for (int u : pivots) {
            int neighbors = 0;
            for (int v : p) if (graph[u][v]) neighbors++;
            if (neighbors > mostNeighbors) { mostNeighbors = neighbors; pivot = u; }
        }
        if (pivot >= 0) {
            int chosen = pivot;
            candidates.removeIf(v -> graph[chosen][v]);
        }

        for (int v : candidates) {
            Set<Integer> nextR = new HashSet<>(r);
            nextR.add(v);

            Set<Integer> nextP = new HashSet<>();
            for (int u : p) {
                if (graph[v][u]) nextP.add(u);
            }

            Set<Integer> nextX = new HashSet<>();
            for (int u : x) {
                if (graph[v][u]) nextX.add(u);
            }

            bronKerbosch(nextR, nextP, nextX, graph, out);

            p.remove(v);
            x.add(v);
        }
    }

    private boolean isExposed(BlockPos pos) {
        if (mc.world == null) return false;

        for (int[] d : NEIGHBORS) {
            BlockState state = mc.world.getBlockState(pos.add(d[0], d[1], d[2]));

            if (isAirLike(state) || state.getFluidState().isEmpty()) {
                // isAirLike is the useful part here; the fluid-state test keeps
                // parity with the decompiled "non-solid/exposed" style check.
                if (isAirLike(state) || !state.isOpaque()) return true;
            }
        }

        return false;
    }

    private static boolean isAirLike(BlockState state) {
        return state.isAir()
                || state.isOf(Blocks.CAVE_AIR)
                || state.isOf(Blocks.VOID_AIR);
    }

    private static boolean isCenterMaterial(Block block) {
        return block == Blocks.AMETHYST_BLOCK
                || block == Blocks.BUDDING_AMETHYST
                || block == Blocks.AMETHYST_CLUSTER
                || block == Blocks.LARGE_AMETHYST_BUD
                || block == Blocks.MEDIUM_AMETHYST_BUD
                || block == Blocks.SMALL_AMETHYST_BUD;
    }

    private int blockLight(BlockPos pos) {
        if (mc.world == null) return 0;
        return mc.world.getLightLevel(LightType.BLOCK, pos);
    }

    private static Set<BlockPos> capPositions(Collection<BlockPos> input) {
        Set<BlockPos> out = new LinkedHashSet<>();

        for (BlockPos p : input) {
            if (out.size() >= MAX_BOXES) break;
            out.add(p.toImmutable());
        }

        return out;
    }

    private void syncRegions(List<Region> regions) {
        for (AnimatedBox box : boxes) {
            box.targetAlpha = 0.0;
        }

        for (Region r : regions) {
            double x1 = r.x1 * 16.0;
            double z1 = r.z1 * 16.0;
            double x2 = (r.x2 + 1) * 16.0;
            double z2 = (r.z2 + 1) * 16.0;

            AnimatedBox best = null;
            double bestDistance = Double.MAX_VALUE;

            for (AnimatedBox box : boxes) {
                if (box.targetAlpha != 0.0) continue;

                double dx = (box.tx1 + box.tx2 - x1 - x2) * 0.5;
                double dz = (box.tz1 + box.tz2 - z1 - z2) * 0.5;
                double d = dx * dx + dz * dz;

                if (d < bestDistance) {
                    bestDistance = d;
                    best = box;
                }
            }

            if (best != null && bestDistance < 10000.0) {
                best.target(x1, z1, x2, z2);
            } else {
                boxes.add(new AnimatedBox(x1, z1, x2, z2));
            }
        }
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null) return;

        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;

        Vec3d cam = RenderUtils.getCameraPos(camera);
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);

        boolean drew = false;

        Color sf = susSide.getValue();

        for (Iterator<AnimatedBox> it = boxes.iterator(); it.hasNext();) {
            AnimatedBox box = it.next();

            box.update(0, 0, false);

            if (box.dead) {
                it.remove();
                continue;
            }

            int fillAlpha =
                    clamp((int) Math.round(box.alpha * susOpacity.getValue()));

            if (fillAlpha == 0) continue;

            plate(
                    batch,
                    cam,
                    box.x1,
                    box.z1,
                    box.x2,
                    box.z2,
                    new Color(sf.getRed(), sf.getGreen(), sf.getBlue(), fillAlpha)
            );

            drew = true;
        }

        // The batch owns a pooled buffer, so it must always be released even when
        // nothing was drawn this frame.
        batch.flush();
    }

    private static void plate(
            RenderUtils.WorldBatch batch,
            Vec3d cam,
            double x1,
            double z1,
            double x2,
            double z2,
            Color fill
    ) {
        double y = PLATE_Y - cam.y;

        batch.renderFilledBox(
                x1 - cam.x,
                y,
                z1 - cam.z,
                x2 - cam.x,
                y + PLATE_HEIGHT,
                z2 - cam.z,
                fill
        );
    }

    private void prune() {
        if (center == null) return;

        int r = radius() + 6;

        Set<ChunkPos> all = new HashSet<>();
        all.addAll(hits.keySet());
        all.addAll(confirmedGrown);
        all.addAll(ungrown);
        all.addAll(scanned);
        all.addAll(queued);

        for (ChunkPos p : all) {
            if (Math.max(
                    Math.abs(p.x - center.x),
                    Math.abs(p.z - center.z)
            ) > r) {
                unload(p);
            }
        }
    }

    private void unload(ChunkPos p) {
        visibleGeodes.remove(p);
        hits.remove(p);
        budding.remove(p);
        positions.remove(p);
        marked.remove(p);
        ungrown.remove(p);
        confirmedGrown.remove(p);
        scanned.remove(p);
        queued.remove(p);
        queue.remove(p);
        dirty = true;
    }

    private void clear() {
        evidenceRechecks.clear();
        visibleGeodes.clear();
        geodeEvidence = List.of();
        evidenceRegionCells = Set.of();
        activeScan = null; lightCandidates.clear(); lightExcluded.clear();
        queue.clear();
        queued.clear();
        scanned.clear();

        marked.clear();
        ungrown.clear();
        confirmedGrown.clear();

        hits.clear();
        budding.clear();
        positions.clear();

        boxes.clear();

        center = null;
        ticks = 0;
        fingerprint = 0;
        dirty = true;
        lastFrame = 0;
    }

    private static long encodeCell(int x, int z) {
        return ((long) x << 32) | (z & 0xFFFFFFFFL);
    }

    private static int clamp(int alpha) {
        return Math.max(0, Math.min(255, alpha));
    }

    private static long distance(ChunkPos a, ChunkPos b) {
        long dx = a.x - b.x;
        long dz = a.z - b.z;
        return dx * dx + dz * dz;
    }

    private record SphereFit(
            double cx,
            double cy,
            double cz,
            double radius
    ) {}

    private record RegionSeed(
            int x1,
            int z1,
            int x2,
            int z2,
            int geodeCount
    ) {}

    private record Region(
            int x1,
            int z1,
            int x2,
            int z2,
            int geodeCount
    ) {}

    private static final class GeodeStructure {
        final int minX;
        final int maxX;
        final int minZ;
        final int maxZ;

        final List<ChunkPos> chunks;

        final int totalHits;
        final int maxHits;
        final int visibleBuds;

        final boolean grown;

        final int centerX;
        final int centerZ;

        GeodeStructure(
                int minX,
                int maxX,
                int minZ,
                int maxZ,
                List<ChunkPos> chunks,
                int totalHits,
                int maxHits,
                int visibleBuds,
                boolean grown
        ) {
            this.minX = minX;
            this.maxX = maxX;
            this.minZ = minZ;
            this.maxZ = maxZ;

            this.chunks = new ArrayList<>(chunks);

            this.totalHits = totalHits;
            this.maxHits = maxHits;
            this.visibleBuds = visibleBuds;

            this.grown = grown;

            this.centerX = (minX + maxX) / 2;
            this.centerZ = (minZ + maxZ) / 2;
        }
    }

    private static final class AnimatedBox {
        double x1;
        double z1;
        double x2;
        double z2;

        double tx1;
        double tz1;
        double tx2;
        double tz2;

        double alpha;
        double targetAlpha = 1.0;

        boolean dead;

        AnimatedBox(double x1, double z1, double x2, double z2) {
            double centerX = (x1 + x2) * 0.5;
            double centerZ = (z1 + z2) * 0.5;
            this.x1 = this.x2 = centerX;
            this.z1 = this.z2 = centerZ;
            this.tx1 = x1;
            this.tz1 = z1;
            this.tx2 = x2;
            this.tz2 = z2;
        }

        void target(double x1, double z1, double x2, double z2) {
            this.tx1 = x1;
            this.tz1 = z1;
            this.tx2 = x2;
            this.tz2 = z2;
            this.targetAlpha = 1.0;
            this.dead = false;
        }

        void update(double dt, double speed, boolean animate) {
            double factor = animate
                    ? 1.0 - Math.exp(-Math.max(1.0, speed) * dt * 1.35)
                    : 1.0;

            x1 += (tx1 - x1) * factor;
            z1 += (tz1 - z1) * factor;
            x2 += (tx2 - x2) * factor;
            z2 += (tz2 - z2) * factor;

            alpha += (targetAlpha - alpha) * factor;

            if (targetAlpha == 0.0 && alpha < 0.01) {
                dead = true;
            }
        }
    }
}
