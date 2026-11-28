package com.zenya.utils.base;

import com.zenya.utils.SpatialComponents;
import com.zenya.utils.base.BaseEvidence.*;
import net.minecraft.block.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.*;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.registry.Registries;
import java.util.*;
import java.util.function.BiConsumer;
import static com.zenya.utils.base.BaseEvidence.Family.*;

/**
 * Passive band scanner: strictly the Y16-63 band, strictly the six natural
 * blocks the module tracks, and no packet activity of its own.
 *
 * Detection is Sus-paradigm: instead of painting every chunk that shows
 * anything, the scanner produces precise SOURCES that the module triangulates
 * into probable base locations:
 * - Vine clusters: connected components of berried cave-vine blocks (same
 *   component idea as Sus's candidate points) of at least a minimum size.
 *   This is the strong growth clue and a source on its own.
 * - Vertical cross veins: at least 7 consecutive blocks of one tracked
 *   material stacked through a different tracked material, sealed on every
 *   side (Y axis only - horizontal runs occur naturally, vertical sealed
 *   stacks practically never do). Counts only when a vine cluster exists in
 *   the chunk group, and becomes a triangulation source.
 * - Singlets: one foreign block isolated 5+ blocks in every direction inside
 *   a vein, also cluster-gated and a source.
 * Plus a passive tally: below-Y8 horizontal deepslate confirmed by later
 * server updates (corroborating evidence only, never a source).
 */
public final class ChunkBandScanner {
    public static final int BAND_MIN_Y = 16, BAND_MAX_Y = 63;
    public static final int LINE_MIN_LENGTH = 7;
    public static final int ISOLATION_RADIUS = 5;
    /** Fallback growth tally when no full cluster exists yet. */
    public static final int GROWTH_STRONG_BERRIES = 12;
    private static final int MAX_LINE_SCAN = 48;
    private static final int MAX_HEADS_PER_CHUNK = 192;
    private static final MinecraftClient mc = MinecraftClient.getInstance();

    private final BiConsumer<ChunkPos, List<Signal>> output;
    private final ArrayDeque<ChunkPos> pending = new ArrayDeque<>();
    private final Map<ChunkPos, Long> completed = new HashMap<>();
    private final Map<ChunkPos, List<BlockPos>> vineHeads = new HashMap<>();
    private final Map<ChunkPos, List<BlockPos>> chunkClusters = new HashMap<>();
    private final Map<ChunkPos, List<Cell>> chunkRockCells = new HashMap<>();
    private final Map<ChunkPos, List<Cell>> chunkLineCells = new HashMap<>();
    private final Map<ChunkPos, Integer> chunkOxidation = new HashMap<>();
    private final Map<ChunkPos, EnumMap<GrowthFamily,Integer>> chunkGrowth = new HashMap<>();
    public enum GrowthFamily { AQUATIC, AMETHYST, CULTIVATION }
    private final Map<ChunkPos, Map<Block,Integer>> growthBlocks = new HashMap<>();
    private final DeepslateEvidence deepslate = new DeepslateEvidence();
    private int clusterMinimum = 12;
    private Scan scan;
    private long tick;

    public ChunkBandScanner(BiConsumer<ChunkPos, List<Signal>> output) { this.output = output; }

    /** Sus-style minimum component size for a berried vine cluster. */
    public void setClusterMinimum(int minimum) { clusterMinimum = Math.max(6, minimum); }

    public void chunkLoaded(ChunkPos pos) { deepslate.loaded(pos, tick); completed.remove(pos); }
    public void chunkUnloaded(ChunkPos pos) {
        growthBlocks.remove(pos);
        deepslate.unload(pos); completed.remove(pos);
        vineHeads.remove(pos); chunkClusters.remove(pos); chunkRockCells.remove(pos);chunkLineCells.remove(pos);chunkOxidation.remove(pos);chunkGrowth.remove(pos);
    }
    /** Packet-fed block updates keep the head cache and deepslate proof current. */
    public void blockUpdate(BlockPos pos, BlockState state) {
        deepslate.update(pos, state, tick);
        ChunkPos chunk = new ChunkPos(pos);
        Block block = state.getBlock();
        boolean berried = (block == Blocks.CAVE_VINES || block == Blocks.CAVE_VINES_PLANT)
                && state.contains(CaveVines.BERRIES) && state.get(CaveVines.BERRIES);
        if (berried) {
            List<BlockPos> heads = vineHeads.computeIfAbsent(chunk, ignored -> new ArrayList<>());
            if (!heads.contains(pos) && heads.size() < MAX_HEADS_PER_CHUNK) heads.add(pos.toImmutable());
        } else if (block == Blocks.CAVE_VINES || block == Blocks.CAVE_VINES_PLANT) {
            List<BlockPos> heads = vineHeads.get(chunk);
            if (heads != null) heads.remove(pos);
        }
    }
    public void clear() {
        growthBlocks.clear();
        pending.clear(); completed.clear(); deepslate.clear();
        vineHeads.clear(); chunkClusters.clear(); chunkRockCells.clear();chunkLineCells.clear();chunkOxidation.clear();chunkGrowth.clear(); scan = null; tick = 0;
    }

    /** Vine cluster centers recorded by the most recent scan of each chunk. */
    public List<BlockPos> vineClusterCenters() {
        ArrayList<BlockPos> out = new ArrayList<>();
        for (List<BlockPos> centers : chunkClusters.values())
            for (BlockPos center : centers) if (!out.contains(center)) out.add(center);
        return out;
    }
    /** Chunks holding cluster-gated vertical cross veins or singlets (source cells). */
    public List<Cell> rockCells() {
        ArrayList<Cell> out = new ArrayList<>();
        for (List<Cell> cells : chunkRockCells.values())
            for (Cell cell : cells) if (!out.contains(cell)) out.add(cell);
        return out;
    }
    /** Exact chunks containing a sealed 7+ cross-vein; these are confirmation evidence. */
    public Set<Cell> lineCells(){
        Set<Cell> out=new HashSet<>();chunkLineCells.values().forEach(out::addAll);return Set.copyOf(out);
    }
    public Map<Cell,Integer> oxidationCells(){
        Map<Cell,Integer> out=new HashMap<>();
        chunkOxidation.forEach((pos,weight)->out.put(new Cell(pos.x,pos.z),weight));
        return Map.copyOf(out);
    }
    public Map<Cell,Integer> growthCells(GrowthFamily family){
        Map<Cell,Integer> out=new HashMap<>();
        chunkGrowth.forEach((pos,counts)->{int count=counts.getOrDefault(family,0);if(count>0)out.put(new Cell(pos.x,pos.z),count);});
        return Map.copyOf(out);
    }

    public Map<Cell,Map<Block,Integer>> growthBlockCounts() {
        Map<Cell,Map<Block,Integer>> result=new HashMap<>();
        growthBlocks.forEach((pos,counts)->result.put(new Cell(pos.x,pos.z),counts));
        return result;
    }

    public void tick(int radius, long nanos) {
        if (mc.world == null || mc.player == null) return;
        tick++;
        ChunkPos center = mc.player.getChunkPos();
        if (tick % 20 == 1) {
            deepslate.prune(center, radius, tick);
            growthBlocks.keySet().removeIf(p -> Math.abs(p.x-center.x)>radius+1||Math.abs(p.z-center.z)>radius+1);
            completed.keySet().removeIf(p -> Math.abs(p.x - center.x) > radius || Math.abs(p.z - center.z) > radius);
            vineHeads.keySet().removeIf(p -> Math.abs(p.x - center.x) > radius + 1 || Math.abs(p.z - center.z) > radius + 1);
            chunkClusters.keySet().removeIf(p -> Math.abs(p.x - center.x) > radius + 1 || Math.abs(p.z - center.z) > radius + 1);
            chunkRockCells.keySet().removeIf(p -> Math.abs(p.x - center.x) > radius + 1 || Math.abs(p.z - center.z) > radius + 1);
            chunkLineCells.keySet().removeIf(p -> Math.abs(p.x - center.x) > radius + 1 || Math.abs(p.z - center.z) > radius + 1);
            chunkOxidation.keySet().removeIf(p -> Math.abs(p.x - center.x) > radius + 1 || Math.abs(p.z - center.z) > radius + 1);
            chunkGrowth.keySet().removeIf(p -> Math.abs(p.x - center.x) > radius + 1 || Math.abs(p.z - center.z) > radius + 1);
            Set<ChunkPos> queued = new HashSet<>(pending);
            ArrayList<ChunkPos> add = new ArrayList<>();
            for (int x = -radius; x <= radius; x++) for (int z = -radius; z <= radius; z++) {
                ChunkPos p = new ChunkPos(center.x + x, center.z + z);
                if ((scan == null || !scan.pos.equals(p)) && !queued.contains(p)
                        && tick - completed.getOrDefault(p, -1000L) >= 200 && loaded(p) != null) add.add(p);
            }
            add.sort(Comparator.<ChunkPos>comparingLong(p -> completed.getOrDefault(p, -1000L))
                    .thenComparingInt(p -> (p.x - center.x) * (p.x - center.x) + (p.z - center.z) * (p.z - center.z)));
            pending.addAll(add);
        }
        long deadline = System.nanoTime() + nanos;
        int reads = 0;
        while (reads < 8192 && System.nanoTime() < deadline) {
            if (scan == null) {
                ChunkPos p = pending.poll();
                if (p == null) break;
                WorldChunk chunk = loaded(p);
                if (chunk == null) continue;
                deepslate.ensureLoaded(p, tick);
                scan = new Scan(p, chunk);
            }
            if (loaded(scan.pos) != scan.chunk || Math.abs(scan.pos.x - center.x) > radius
                    || Math.abs(scan.pos.z - center.z) > radius) { scan = null; continue; }
            var sections = scan.chunk.getSectionArray();
            if (scan.section >= sections.length) {
                finish(scan);
                output.accept(scan.pos, signals(scan));
                completed.put(scan.pos, tick);
                scan = null;
                continue;
            }
            var section = sections[scan.section];
            int bottom = scan.chunk.getBottomY() + scan.section * 16;
            if (scan.index == 0 && (section == null || section.isEmpty() || !section.hasAny(s -> relevant(s, bottom)))) {
                scan.section++;
                continue;
            }
            int stop = Math.min(4096, scan.index + 64);
            for (; scan.index < stop; scan.index++) {
                int x = scan.index & 15, z = (scan.index >> 4) & 15, y = (scan.index >> 8) & 15;
                accept(scan, section.getBlockState(x, y, z), bottom + y, x, z);
                reads++;
            }
            if (scan.index == 4096) { scan.index = 0; scan.section++; }
        }
    }

    private void finish(Scan s) {
        vineHeads.put(s.pos, new ArrayList<>(s.vineHeads));
        chunkGrowth.put(s.pos,new EnumMap<>(s.growth));
        growthBlocks.put(s.pos,Map.copyOf(s.growthBlocks));
    }

    private static boolean relevant(BlockState state, int bottom) {
        Block b = state.getBlock();
        return (bottom < 8 && b == Blocks.DEEPSLATE)
                || b == Blocks.CAVE_VINES || b == Blocks.CAVE_VINES_PLANT
                || growthFamily(b)!=null || isTracked(b) || oxidationStage(b) > 0;
    }

    private void accept(Scan scan, BlockState state, int y, int x, int z) {
        Block b = state.getBlock();
        GrowthFamily growth=growthFamily(b);
        if(growth!=null){scan.growth.merge(growth,1,Integer::sum);scan.growthBlocks.merge(b,1,Integer::sum);}
        int oxidation=oxidationStage(b);
        if(oxidation>0){scan.oxidizedCount++;scan.oxidationScore+=oxidation;}
        if (y < 8 && b == Blocks.DEEPSLATE && DeepslateEvidence.rotated(state, y) && scan.rotated.size() < 128)
            scan.rotated.add(new BlockPos(scan.pos.getStartX() + x, y, scan.pos.getStartZ() + z));
        if ((b == Blocks.CAVE_VINES || b == Blocks.CAVE_VINES_PLANT) && state.contains(CaveVines.BERRIES)) {
            if (state.get(CaveVines.BERRIES)) {
                if (scan.vineHeads.size() < MAX_HEADS_PER_CHUNK)
                    scan.vineHeads.add(new BlockPos(scan.pos.getStartX() + x, y, scan.pos.getStartZ() + z));
            } else scan.berries++;
            if (b == Blocks.CAVE_VINES && state.get(CaveVines.BERRIES)) scan.berryHeads++;
        }
        if (!isTracked(b)) return;
        scan.trackedCount++;
        if (y < BAND_MIN_Y || y > BAND_MAX_Y) return;
        int x0 = scan.pos.getStartX() + x, z0 = scan.pos.getStartZ() + z;
        if (!seenByNeighborChunk(scan, x0, y, z0)) return;
        if (scan.lineStarts.size() < 8 && isLineHead(x0, y, z0, b)) scan.lineStarts.add(new BlockPos(x0, y, z0));
        if (scan.singlets.size() < 4 && isSinglet(x0, y, z0, b)) scan.singlets.add(new BlockPos(x0, y, z0));
    }

    private static boolean isTracked(Block b) {
        return b == Blocks.STONE || b == Blocks.GRAVEL || b == Blocks.DIORITE
                || b == Blocks.ANDESITE || b == Blocks.GRANITE || b == Blocks.DEEPSLATE;
    }

    private static int oxidationStage(Block block) {
        String path=Registries.BLOCK.getId(block).getPath();
        if(!path.contains("copper"))return 0;
        if(path.contains("oxidized"))return 3;
        if(path.contains("weathered"))return 2;
        if(path.contains("exposed"))return 1;
        return 0;
    }

    private static GrowthFamily growthFamily(Block block){
        String path=Registries.BLOCK.getId(block).getPath();
        if(path.equals("kelp")||path.equals("kelp_plant")||path.equals("seagrass")||path.equals("tall_seagrass"))return GrowthFamily.AQUATIC;
        if(path.contains("amethyst"))return GrowthFamily.AMETHYST;
        if(path.equals("vine")||path.equals("glow_lichen")||path.contains("cave_vines")||path.contains("berry")
                ||path.equals("cocoa")||path.equals("bamboo")||path.equals("sugar_cane")||path.equals("cactus")
                ||path.contains("sapling")||path.contains("azalea")||path.contains("mushroom")||path.contains("fungus")
                ||path.contains("roots")||path.contains("dripleaf")||path.contains("propagule")||path.contains("chorus")
                ||path.contains("stem")||path.contains("crop")||path.contains("wheat")||path.contains("carrot")
                ||path.contains("potato")||path.contains("beetroot")||path.contains("nether_wart")
                ||path.contains("pitcher")||path.contains("torchflower"))return GrowthFamily.CULTIVATION;
        return null;
    }

    /** Neighbor chunks must be loaded so boundary stacks and shells are decided on real blocks. */
    private boolean seenByNeighborChunk(Scan scan, int x, int y, int z) {
        return mc.world.getChunkManager().getWorldChunk((x >> 4) + 1, z >> 4, false) != null
                && mc.world.getChunkManager().getWorldChunk((x >> 4) - 1, z >> 4, false) != null
                && mc.world.getChunkManager().getWorldChunk(x >> 4, (z >> 4) + 1, false) != null
                && mc.world.getChunkManager().getWorldChunk(x >> 4, (z >> 4) - 1, false) != null;
    }

    // ---- VERTICAL LINE: sealed 7+ stack of one material through a different one ----

    /** Only the bottom block of a stack evaluates; everything above is continuation. */
    private boolean isLineHead(int x, int y, int z, Block b) { return isSealedLine(x, y, z, b); }

    private boolean isSealedLine(int x, int y, int z, Block vein) {
        Block below = blockAt(x, y - 1, z);
        if (below == vein || !isTracked(below)) return false;
        int length = 1;
        while (length < MAX_LINE_SCAN && blockAt(x, y + length, z) == vein) length++;
        if (length < LINE_MIN_LENGTH) return false;
        if (length == MAX_LINE_SCAN && blockAt(x, y + MAX_LINE_SCAN, z) == vein) return false;
        Block above = blockAt(x, y + length, z);
        if (above == vein || !isTracked(above)) return false;
        // Sealed on every horizontal side along the whole stack: natural blobs
        // are round; a perfectly walled 7+ column through foreign material is not.
        for (int i = 0; i < length; i++) {
            int py = y + i;
            if (!isHost(x, py, z + 1, vein) || !isHost(x, py, z - 1, vein)
                    || !isHost(x + 1, py, z, vein) || !isHost(x - 1, py, z, vein)) return false;
        }
        return true;
    }

    private boolean isHost(int x, int y, int z, Block vein) {
        Block b = blockAt(x, y, z);
        return b != vein && isTracked(b);
    }

    // ---- SINGLET: one foreign block, isolated 5+ blocks in every direction ----

    private boolean isSinglet(int x, int y, int z, Block b) {
        if (countTrackedNeighbors(x, y, z, b) > 0) return false;
        if (y - ISOLATION_RADIUS < scan.chunk.getBottomY()) return false;
        Block host = hostAround(x, y, z);
        if (host == null || host == b) return false;
        // 5 blocks in every horizontal direction must be exactly the host material.
        for (int d = 1; d <= ISOLATION_RADIUS; d++) {
            if (blockAt(x + d, y, z) != host || blockAt(x - d, y, z) != host
                    || blockAt(x, y, z + d) != host || blockAt(x, y, z - d) != host) return false;
        }
        // No tracked material at all in the cube; vertical needs the host too.
        for (int dx = -ISOLATION_RADIUS; dx <= ISOLATION_RADIUS; dx++)
            for (int dz = -ISOLATION_RADIUS; dz <= ISOLATION_RADIUS; dz++) {
                if (dx == 0 && dz == 0) continue;
                Block flat = blockAt(x + dx, y, z + dz);
                if (isTracked(flat)) return false;
                if (blockAt(x + dx, y + 1, z + dz) == b || blockAt(x + dx, y - 1, z + dz) == b) return false;
            }
        for (int dy = 1; dy <= ISOLATION_RADIUS; dy++) {
            if (blockAt(x, y + dy, z) != host || blockAt(x, y - dy, z) != host) return false;
            for (int dx = -ISOLATION_RADIUS; dx <= ISOLATION_RADIUS; dx++)
                for (int dz = -ISOLATION_RADIUS; dz <= ISOLATION_RADIUS; dz++) {
                    if (isTracked(blockAt(x + dx, y + dy, z + dz)) || isTracked(blockAt(x + dx, y - dy, z + dz))) return false;
                }
        }
        return true;
    }

    private Block hostAround(int x, int y, int z) {
        Block[] sides = {blockAt(x + 1, y, z), blockAt(x - 1, y, z), blockAt(x, y, z + 1),
                blockAt(x, y, z - 1), blockAt(x, y + 1, z), blockAt(x, y - 1, z)};
        Block host = null;
        for (Block side : sides) {
            if (!isTracked(side)) return null;
            if (host == null) host = side;
            else if (host != side) return null;
        }
        return host;
    }

    private int countTrackedNeighbors(int x, int y, int z, Block self) {
        int n = 0;
        if (blockAt(x + 1, y, z) == self) n++;
        if (blockAt(x - 1, y, z) == self) n++;
        if (blockAt(x, y, z + 1) == self) n++;
        if (blockAt(x, y, z - 1) == self) n++;
        if (blockAt(x, y + 1, z) == self) n++;
        if (blockAt(x, y - 1, z) == self) n++;
        return n;
    }

    private Block blockAt(int x, int y, int z) {
        return mc.world.getBlockState(new BlockPos(x, y, z)).getBlock();
    }

    // ---- Sus-style vine clusters: connected berried-vine components ----

    private record Cluster(BlockPos center, int size) {}

    /** Berried vine blocks pooled with the 8 neighbor chunks, split into components. */
    private List<Cluster> clusters(Scan s) {
        ArrayList<BlockPos> pool = new ArrayList<>(s.vineHeads);
        for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++) {
            if (dx == 0 && dz == 0) continue;
            List<BlockPos> near = vineHeads.get(new ChunkPos(s.pos.x + dx, s.pos.z + dz));
            if (near != null) pool.addAll(near);
        }
        if (pool.size() < clusterMinimum) return List.of();
        List<Cluster> out = new ArrayList<>();
        for (List<BlockPos> component : SpatialComponents.find(pool, 2.25, clusterMinimum)) {
            long sx = 0, sy = 0, sz = 0;
            for (BlockPos p : component) { sx += p.getX(); sy += p.getY(); sz += p.getZ(); }
            out.add(new Cluster(new BlockPos((int)(sx / component.size()), (int)(sy / component.size()),
                    (int)(sz / component.size())), component.size()));
        }
        return out;
    }

    private List<Signal> signals(Scan s) {
        ArrayList<Signal> out = new ArrayList<>();
        List<Cluster> clusters = clusters(s);
        // Per-chunk replacement on every rescan: harvested clusters drop out.
        ArrayList<BlockPos> mine = new ArrayList<>();
        for (Cluster c : clusters)
            if ((c.center.getX() >> 4) == s.pos.x && (c.center.getZ() >> 4) == s.pos.z) mine.add(c.center);
        chunkClusters.put(s.pos, mine);
        ArrayList<Cell> rock = new ArrayList<>();
        ArrayList<Cell> lines=new ArrayList<>();
        for (BlockPos p : s.lineStarts) {
            var cell=new Cell(p.getX() >> 4, p.getZ() >> 4);
            rock.add(cell);
            Block material=blockAt(p.getX(),p.getY(),p.getZ());
            // Direct confirmation is intentionally narrower than the broad
            // evidence scanner: only the four overworld rock families the UI
            // promises can produce the luminous confirmed plate.
            if(material==Blocks.STONE||material==Blocks.DIORITE
                    ||material==Blocks.ANDESITE||material==Blocks.GRANITE) lines.add(cell);
        }
        for (BlockPos p : s.singlets) rock.add(new Cell(p.getX() >> 4, p.getZ() >> 4));
        chunkRockCells.put(s.pos, rock);
        chunkLineCells.put(s.pos,lines);
        int oxidationWeight=Math.min(40,s.oxidationScore+s.oxidizedCount*2);
        if(s.oxidizedCount>=2)chunkOxidation.put(s.pos,oxidationWeight);else chunkOxidation.remove(s.pos);

        if (!clusters.isEmpty()) {
            Cluster best = clusters.stream().max(Comparator.comparingInt(Cluster::size)).orElseThrow();
            boolean strong = best.size() >= clusterMinimum + 8;
            out.add(new Signal(GROWTH, strong ? 26 : 22,
                    best.size() + "-block connected berried vine cluster (Sus-style component)", strong));
        } else if (s.berryHeads >= GROWTH_STRONG_BERRIES) {
            out.add(new Signal(GROWTH, 18, s.berryHeads + " berried cave vines in chunk", false));
        }
        // Rock geometry needs a real vine cluster in the chunk group before it counts:
        // the sealed 7+ stack or singlet must sit where growth is provably active.
        if (!clusters.isEmpty() && (!s.lineStarts.isEmpty() || !s.singlets.isEmpty())) {
            String reason = (s.lineStarts.isEmpty() ? "" : s.lineStarts.size() + " sealed 7+ vertical rock stack(s) through different material")
                    + (!s.lineStarts.isEmpty() && !s.singlets.isEmpty() ? "; " : "")
                    + (s.singlets.isEmpty() ? "" : s.singlets.size() + " isolated single rock block(s) in foreign vein");
            reason += " near " + String.join(" / ", examples(s));
            boolean strong = s.lineStarts.size() + s.singlets.size() >= 2;
            out.add(new Signal(TERRAIN, strong ? 36 : 26, reason, strong));
        }
        if (s.rotated.size() >= 3 && deepslate.corroborated(s.rotated, tick) >= 2)
            out.add(new Signal(TERRAIN, 16, "Below-Y8 horizontal deepslate persists in chunk data and later server updates", false));
        if(s.oxidizedCount>=2)out.add(new Signal(GROWTH,Math.min(34,10+oxidationWeight/2),
                s.oxidizedCount+" aged copper blocks (oxidation score "+s.oxidationScore+")",
                s.oxidizedCount>=5&&s.oxidationScore>=11));
        return out;
    }

    private static List<String> examples(Scan s) {
        List<String> out = new ArrayList<>();
        for (BlockPos p : s.lineStarts) if (out.size() < 3) out.add(p.toShortString());
        for (BlockPos p : s.singlets) if (out.size() < 3) out.add(p.toShortString());
        return out;
    }

    private WorldChunk loaded(ChunkPos pos) {
        WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(pos.x, pos.z, false);
        return chunk == null || chunk.isEmpty() ? null : chunk;
    }

    private static final class Scan {
        final ChunkPos pos;
        final WorldChunk chunk;
        final List<BlockPos> rotated = new ArrayList<>();
        final List<BlockPos> lineStarts = new ArrayList<>();
        final List<BlockPos> singlets = new ArrayList<>();
        final List<BlockPos> vineHeads = new ArrayList<>();
        final Map<Block,Integer> growthBlocks = new HashMap<>();
        final EnumMap<GrowthFamily,Integer> growth = new EnumMap<>(GrowthFamily.class);
        int section, index, berries, berryHeads, trackedCount, oxidizedCount, oxidationScore;
        Scan(ChunkPos pos, WorldChunk chunk) { this.pos = pos; this.chunk = chunk; }
    }
}
