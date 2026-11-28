package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public class SuspiciousChunkScanner {

    public static final int scorePerSensitivity;

    private static final int geodeMergeRadius;

    private static final boolean debugLogging;

    private final SusChunkFinder chunkFinder;

    private final Map<Long, SuspiciousChunk> chunkScans = new ConcurrentHashMap<>();

    private final Deque<Long> scanQueue = new ArrayDeque<>();

    private final Set<Long> lightDirtyChunks = ConcurrentHashMap.newKeySet();

    private final Set<Long> alertedChunks = new HashSet<>();

    private volatile List<ScoredChunk> flaggedChunks = List.of();

    private volatile List<SuspiciousZone> suspiciousZones = List.of();

    private ChunkPos lastPlayerChunk;

    private int tickCounter;

    public SuspiciousChunkScanner(SusChunkFinder susChunkFinder) {
        this.chunkFinder = susChunkFinder;
        ServerLightCache.get().addDirtyListener(this.lightDirtyChunks::add);
    }

    public List<ScoredChunk> flags() {
        return this.flaggedChunks;
    }

    public List<SuspiciousZone> zones() {
        return this.suspiciousZones;
    }

    public int threshold() {
        return this.chunkFinder.sensitivity.getInt() * 5;
    }

    public void clear() {
        this.chunkScans.clear();
        this.scanQueue.clear();
        this.lightDirtyChunks.clear();
        this.alertedChunks.clear();
        this.flaggedChunks = List.of();
        this.suspiciousZones = List.of();
        this.lastPlayerChunk = null;
    }

    public void tick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null && client.player != null) {
            try {
                this.refillQueueIfNeeded(client);
                int scanSpeed = this.chunkFinder.scanSpeed.getInt();
                long timestamp = System.nanoTime() + 2000000L;
                int lightScans = this.scanLightRescans(client, scanSpeed, timestamp);
                this.scanQueue(client, scanSpeed - lightScans, timestamp);
                if (++this.tickCounter % 10 == 0) {
                    this.rebuild(client);
                }
            } catch (Exception exception) {
                SixSevenClient.LOGGER.warn("SusChunkFinder scan error: {}", exception.toString());
            }
        }
    }

    private int scanLightRescans(MinecraftClient client, int maxScans, long deadline) {
        if (this.lightDirtyChunks.isEmpty()) {
            return 0;
        }
        int scanned = 0;
        Iterator dirtyIterator = this.lightDirtyChunks.iterator();
        while (dirtyIterator.hasNext() && scanned < maxScans && System.nanoTime() < deadline) {
            long chunkKey = (Long) dirtyIterator.next();
            dirtyIterator.remove();
            WorldChunk chunk = client.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(chunkKey), ChunkPos.getPackedZ(chunkKey), false);
            if (chunk != null && this.chunkScans.containsKey(chunkKey)) {
                this.chunkScans.put(chunkKey, this.scanChunk(client, chunk));
                scanned++;
            }
        }
        return scanned;
    }

    private void scanQueue(MinecraftClient client, int maxScans, long deadline) {
        int scanned = 0;
        int attempts = 0;
        while (scanned < maxScans && attempts < 128 && !this.scanQueue.isEmpty() && System.nanoTime() < deadline) {
            attempts++;
            long chunkKey = this.scanQueue.pollFirst();
            if (!this.chunkScans.containsKey(chunkKey)) {
                WorldChunk chunk = client.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(chunkKey), ChunkPos.getPackedZ(chunkKey), false);
                if (chunk != null) {
                    this.chunkScans.put(chunkKey, this.scanChunk(client, chunk));
                    scanned++;
                }
            }
        }
    }

    private void refillQueueIfNeeded(MinecraftClient client) {
        ChunkPos playerChunk = client.player.getChunkPos();
        if (this.scanQueue.isEmpty() || this.lastPlayerChunk == null || Math.max(Math.abs(playerChunk.x - this.lastPlayerChunk.x), Math.abs(playerChunk.z - this.lastPlayerChunk.z)) >= 3) {
            this.lastPlayerChunk = playerChunk;
            this.scanQueue.clear();
            int radius = Math.min((Integer) client.options.getViewDistance().getValue() + 1, 16);
            ArrayList<Long> pending = new ArrayList<>();
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    long chunkKey = ChunkPos.toLong(playerChunk.x + dx, playerChunk.z + dz);
                    if (!this.chunkScans.containsKey(chunkKey)) {
                        pending.add(chunkKey);
                    }
                }
            }
            pending.sort(Comparator.comparingDouble(chunkKey -> Math.hypot(ChunkPos.getPackedX(chunkKey) - playerChunk.x, ChunkPos.getPackedZ(chunkKey) - playerChunk.z)));
            this.scanQueue.addAll(pending);
        }
    }

    private static boolean isPlantTarget(BlockState blockState) {
        Block block = blockState.getBlock();
        return block == Blocks.field_9993 || block == Blocks.field_10463 || block == Blocks.field_10211 || block == Blocks.field_16999 || block == Blocks.field_10597 || block == Blocks.field_28048;
    }

    private SuspiciousChunk scanChunk(MinecraftClient client, WorldChunk chunk) {
        SuspiciousChunk suspiciousChunk = new SuspiciousChunk(chunk.getPos().toLong());
        if (this.chunkFinder.amethyst.get()) {
            this.detectAmethyst(client, chunk, suspiciousChunk);
        }
        this.detectGrowth(client, chunk, suspiciousChunk);
        suspiciousChunk.computeScore();
        if (debugLogging && suspiciousChunk.score > 0.0) {
            SixSevenClient.LOGGER.info("[sus] chunk {} score={} hits={}", new Object[] { chunk.getPos(), suspiciousChunk.score, suspiciousChunk.hitCounts });
        }
        return suspiciousChunk;
    }

    private void detectAmethyst(MinecraftClient client, WorldChunk chunk, SuspiciousChunk suspicious) {
        for (BlockPos crystalPos : GeodeCrystalScanner.scanChunk(client, chunk)) {
            suspicious.amethystCells.add(crystalPos);
            if (debugLogging) {
                SixSevenClient.LOGGER.info("[sus] AMETHYST grown crystal @{}", crystalPos);
            }
        }
    }

    private void detectGrowth(MinecraftClient client, WorldChunk chunk, SuspiciousChunk suspicious) {
        ChunkSection[] sections = chunk.getSectionArray();
        int bottomSection = chunk.getBottomSectionCoord();
        int minSection = ChunkSectionPos.getSectionCoord(-12);
        int maxSection = ChunkSectionPos.getSectionCoord(80);
        int startX = chunk.getPos().getStartX();
        int startZ = chunk.getPos().getStartZ();
        Mutable cursor = new Mutable();
        for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
            int sectionY = bottomSection + sectionIndex;
            if (sectionY >= minSection && sectionY <= maxSection) {
                ChunkSection section = sections[sectionIndex];
                if (!section.isEmpty() && section.getBlockStateContainer().hasAny(SuspiciousChunkScanner::isPlantTarget)) {
                    int sectionBaseY = sectionY << 4;
                    for (int y = 0; y < 16; y++) {
                        int worldY = sectionBaseY + y;
                        if (worldY >= -12 && worldY <= 80) {
                            for (int z = 0; z < 16; z++) {
                                for (int x = 0; x < 16; x++) {
                                    BlockState state = section.getBlockState(x, y, z);
                                    if (isPlantTarget(state)) {
                                        cursor.set(startX + x, worldY, startZ + z);
                                        this.inspectPlant(client, state, cursor, suspicious);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private void inspectPlant(MinecraftClient client, BlockState state, BlockPos pos, SuspiciousChunk suspicious) {
        Block block = state.getBlock();
        if ((block == Blocks.field_9993 || block == Blocks.field_10463) && this.chunkFinder.kelp.get()) {
            BlockState above = client.world.getBlockState(pos.up());
            if (above.isOf(Blocks.field_9993) || above.isOf(Blocks.field_10463)) {
                return;
            }
            int kelpHeight = columnLength(client, pos, Direction.field_11033, Blocks.field_9993, Blocks.field_10463);
            boolean fullyGrown = block == Blocks.field_9993 && state.contains(Properties.AGE_25) && (Integer) state.get(Properties.AGE_25) == 25;
            if (fullyGrown && kelpHeight >= 8 || kelpHeight >= 14) {
                suspicious.add(SuspiciousFeature.KELP, pos);
                if (debugLogging) {
                    SixSevenClient.LOGGER.info("[sus] KELP @{} height={} maxAge={}", new Object[] { pos, kelpHeight, fullyGrown });
                }
            }
        } else if (block == Blocks.field_10211 && this.chunkFinder.bamboo.get()) {
            if (client.world.getBlockState(pos.down()).isOf(Blocks.field_10211)) {
                return;
            }
            int bambooHeight = columnLength(client, pos, Direction.field_11036, Blocks.field_10211);
            if (bambooHeight >= 12) {
                suspicious.add(SuspiciousFeature.BAMBOO, pos);
                if (debugLogging) {
                    SixSevenClient.LOGGER.info("[sus] BAMBOO @{} height={}", pos, bambooHeight);
                }
            }
        } else if (block == Blocks.field_16999 && this.chunkFinder.berries.get()) {
            if (state.contains(Properties.AGE_3) && (Integer) state.get(Properties.AGE_3) == 3) {
                suspicious.add(SuspiciousFeature.BERRIES, pos);
                if (debugLogging) {
                    SixSevenClient.LOGGER.info("[sus] BERRIES max age @{}", pos);
                }
            }
        } else if (block == Blocks.field_10597 && this.chunkFinder.vines.get()) {
            if (client.world.getBlockState(pos.up()).isOf(Blocks.field_10597)) {
                return;
            }
            int vineLength = columnLength(client, pos, Direction.field_11033, Blocks.field_10597);
            if (vineLength >= 7) {
                suspicious.add(SuspiciousFeature.VINES, pos);
                if (debugLogging) {
                    SixSevenClient.LOGGER.info("[sus] VINES @{} hang={}", pos, vineLength);
                }
            }
        } else if (block == Blocks.field_28048 && this.chunkFinder.dripstone.get()) {
            if (client.world.getBlockState(pos.up()).isOf(Blocks.field_28048) || !client.world.getBlockState(pos.down()).isOf(Blocks.field_28048)) {
                return;
            }
            int dripstoneLength = columnLength(client, pos, Direction.field_11033, Blocks.field_28048);
            if (dripstoneLength >= 5) {
                suspicious.add(SuspiciousFeature.DRIPSTONE, pos);
                if (debugLogging) {
                    SixSevenClient.LOGGER.info("[sus] DRIPSTONE @{} length={}", pos, dripstoneLength);
                }
            }
        }
    }

    private static int columnLength(MinecraftClient client, BlockPos origin, Direction direction, Block... blocks) {
        int length = 1;
        Mutable cursor = origin.mutableCopy();
        label22: while (length < 40) {
            cursor.move(direction);
            BlockState state = client.world.getBlockState(cursor);
            for (Block candidateBlock : blocks) {
                if (state.isOf(candidateBlock)) {
                    length++;
                    continue label22;
                }
            }
            break;
        }
        return length;
    }

    private void rebuild(MinecraftClient client) {
        this.chunkScans.keySet().removeIf(chunkKey -> client.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(chunkKey), ChunkPos.getPackedZ(chunkKey), false) == null);
        int minScore = this.threshold();
        HashMap<Long, ChunkScoreAccumulator> accumulators = new HashMap<>();
        for (SuspiciousChunk chunk : this.chunkScans.values()) {
            if (chunk.score >= minScore) {
                ChunkScoreAccumulator accumulator = accumulators.computeIfAbsent(chunk.chunkKey, ChunkScoreAccumulator::new);
                accumulator.suspicionScore = Math.max(accumulator.suspicionScore, chunk.score);
                accumulator.evidenceWeight = accumulator.evidenceWeight + chunk.totalWeight;
                accumulator.weightedXSum = accumulator.weightedXSum + chunk.weightedXSum;
                accumulator.weightedZSum = accumulator.weightedZSum + chunk.weightedZSum;
            }
        }
        for (GeodeCluster geodeCluster : this.clusterGeodes()) {
            if (!(geodeCluster.score() < minScore)) {
                for (long chunkKey : geodeCluster.chunks()) {
                    ChunkScoreAccumulator accumulator = accumulators.computeIfAbsent(chunkKey, ChunkScoreAccumulator::new);
                    accumulator.suspicionScore = Math.max(accumulator.suspicionScore, geodeCluster.score());
                }
                double geodeWeight = SuspiciousFeature.GEODE.weight;
                for (BlockPos cell : geodeCluster.cells()) {
                    ChunkScoreAccumulator accumulator = accumulators.get(ChunkPos.toLong(cell.getX() >> 4, cell.getZ() >> 4));
                    if (accumulator != null) {
                        accumulator.evidenceWeight += geodeWeight;
                        accumulator.weightedXSum = accumulator.weightedXSum + (cell.getX() + 0.5) * geodeWeight;
                        accumulator.weightedZSum = accumulator.weightedZSum + (cell.getZ() + 0.5) * geodeWeight;
                    }
                }
                if (debugLogging) {
                    SixSevenClient.LOGGER.info("[sus] GEODE {} cells / {} chunks, score {} -> FLAG", new Object[] { geodeCluster.cells().size(), geodeCluster.chunks().size(), geodeCluster.score() });
                }
            }
        }
        ArrayList<ScoredChunk> scored = new ArrayList<>();
        for (ChunkScoreAccumulator accumulator : accumulators.values()) {
            scored.add(new ScoredChunk(accumulator.packedChunkKey, accumulator.suspicionScore));
        }
        this.flaggedChunks = List.copyOf(scored);
        this.suspiciousZones = this.buildZones(scored, accumulators);
        this.fireAlerts(client);
    }

    private List<GeodeCluster> clusterGeodes() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (SuspiciousChunk chunk : this.chunkScans.values()) {
            linkedHashSet.addAll(chunk.amethystCells);
        }
        ArrayList<BlockPos> cells = new ArrayList<>(linkedHashSet);
        int cellCount = cells.size();
        if (cellCount == 0) {
            return List.of();
        }
        int[] parent = new int[cellCount];
        int initIndex = 0;
        while (initIndex < cellCount) {
            parent[initIndex] = initIndex++;
        }
        for (int outerIndex = 0; outerIndex < cellCount; outerIndex++) {
            BlockPos first = (BlockPos) cells.get(outerIndex);
            for (int innerIndex = outerIndex + 1; innerIndex < cellCount; innerIndex++) {
                BlockPos second = (BlockPos) cells.get(innerIndex);
                long dx = first.getX() - second.getX();
                long dz = first.getZ() - second.getZ();
                if (dx * dx + dz * dz <= 576L) {
                    parent[find(parent, outerIndex)] = find(parent, innerIndex);
                }
            }
        }
        HashMap<Integer, List<BlockPos>> groups = new HashMap<>();
        for (int groupIndex = 0; groupIndex < cellCount; groupIndex++) {
            groups.computeIfAbsent(find(parent, groupIndex), key -> new ArrayList<>()).add((BlockPos) cells.get(groupIndex));
        }
        List<GeodeCluster> clusters = new ArrayList<>();
        for (List<BlockPos> groupCells : groups.values()) {
            HashSet chunkKeys = new HashSet();
            double sumX = 0.0;
            double sumZ = 0.0;
            for (BlockPos cell : groupCells) {
                chunkKeys.add(ChunkPos.toLong(cell.getX() >> 4, cell.getZ() >> 4));
                sumX += cell.getX() + 0.5;
                sumZ += cell.getZ() + 0.5;
            }
            double geodeWeight = SuspiciousFeature.GEODE.weight * Math.min(groupCells.size(), SuspiciousFeature.GEODE.countCap);
            clusters.add(new GeodeCluster(List.copyOf(groupCells), Set.copyOf(chunkKeys), geodeWeight, sumX / groupCells.size(), sumZ / groupCells.size()));
        }
        return clusters;
    }

    private static int find(int[] parent, int node) {
        while (parent[node] != node) {
            parent[node] = parent[parent[node]];
            node = parent[node];
        }
        return node;
    }

    private List<SuspiciousZone> buildZones(List<ScoredChunk> scored, Map<Long, ChunkScoreAccumulator> accumulators) {
        int mergeRadius = Math.max(1, this.chunkFinder.mergeRadius.getInt());
        HashMap<Long, ScoredChunk> byChunk = new HashMap<>();
        for (ScoredChunk entry : scored) {
            byChunk.put(entry.chunkKey(), entry);
        }
        ArrayList<SuspiciousZone> zones = new ArrayList<>();
        HashSet visited = new HashSet();
        for (ScoredChunk start : scored) {
            if (visited.add(start.chunkKey())) {
                ArrayList<ScoredChunk> members = new ArrayList<>();
                ArrayDeque queue = new ArrayDeque<>(List.of(start));
                while (!queue.isEmpty()) {
                    ScoredChunk current = (ScoredChunk) queue.poll();
                    members.add(current);
                    int centerX = ChunkPos.getPackedX(current.chunkKey());
                    int centerZ = ChunkPos.getPackedZ(current.chunkKey());
                    for (int dx = -mergeRadius; dx <= mergeRadius; dx++) {
                        for (int dz = -mergeRadius; dz <= mergeRadius; dz++) {
                            if (dx != 0 || dz != 0) {
                                ScoredChunk neighbor = (ScoredChunk) byChunk.get(ChunkPos.toLong(centerX + dx, centerZ + dz));
                                if (neighbor != null && visited.add(neighbor.chunkKey())) {
                                    queue.add(neighbor);
                                }
                            }
                        }
                    }
                }
                zones.add(this.makeZone(members, accumulators));
            }
        }
        zones.sort(Comparator.comparingDouble(SuspiciousZone::totalScore).reversed());
        return zones;
    }

    private SuspiciousZone makeZone(List<ScoredChunk> members, Map<Long, ChunkScoreAccumulator> accumulators) {
        HashSet chunkKeys = new HashSet();
        double totalScore = 0.0;
        double maxScore = 0.0;
        double evidenceWeight = 0.0;
        double weightedX = 0.0;
        double weightedZ = 0.0;
        double scoreWeightedX = 0.0;
        double scoreWeightedZ = 0.0;
        for (ScoredChunk chunk : members) {
            chunkKeys.add(chunk.chunkKey());
            totalScore += chunk.score();
            maxScore = Math.max(maxScore, chunk.score());
            ChunkScoreAccumulator accumulator = accumulators.get(chunk.chunkKey());
            if (accumulator != null && accumulator.evidenceWeight > 0.0) {
                evidenceWeight += accumulator.evidenceWeight;
                weightedX += accumulator.weightedXSum;
                weightedZ += accumulator.weightedZSum;
            }
            scoreWeightedX += (ChunkPos.getPackedX(chunk.chunkKey()) * 16 + 8) * chunk.score();
            scoreWeightedZ += (ChunkPos.getPackedZ(chunk.chunkKey()) * 16 + 8) * chunk.score();
        }
        double centroidX = evidenceWeight > 0.0 ? weightedX / evidenceWeight : scoreWeightedX / totalScore;
        double centroidZ = evidenceWeight > 0.0 ? weightedZ / evidenceWeight : scoreWeightedZ / totalScore;
        return new SuspiciousZone(Set.copyOf(chunkKeys), centroidX, centroidZ, totalScore, maxScore);
    }

    private void fireAlerts(MinecraftClient client) {
        for (SuspiciousZone suspiciousZone : this.suspiciousZones) {
            boolean allAlerted = true;
            for (long chunkKey : suspiciousZone.members()) {
                if (this.alertedChunks.contains(chunkKey)) {
                    allAlerted = false;
                    break;
                }
            }
            if (!allAlerted) {
                this.alertedChunks.addAll(suspiciousZone.members());
            } else {
                this.alertedChunks.addAll(suspiciousZone.members());
                if (!this.chunkFinder.notifications.is("Off")) {
                    int zoneX = (int) Math.round(suspiciousZone.centroidX());
                    int zoneZ = (int) Math.round(suspiciousZone.centroidZ());
                    int distance = (int) Math.hypot(zoneX - client.player.getX(), zoneZ - client.player.getZ());
                    String message = "Sus zone · " + distance + "m · " + zoneX + ", " + zoneZ;
                    if (this.chunkFinder.notifications.is("Toast") && SixSevenClient.notifications() != null) {
                        SixSevenClient.notifications().pushInfo(message);
                        GuiSoundPlayer.notification(true);
                    } else if (this.chunkFinder.notifications.is("Chat")) {
                        client.player.sendMessage(Text.literal("§d[67] §f" + message), false);
                    }
                }
            }
        }
    }

    static {
        geodeMergeRadius = 24;
        scorePerSensitivity = 5;
        debugLogging = Boolean.getBoolean("sixseven.sus.debug");
    }
}
