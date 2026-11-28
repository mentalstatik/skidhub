package com.zenya.module.modules.smps;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;

import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Random;

/**
 * Observes entities already present in the client world and highlights loaded
 * chunks whose entity activity is unusually high.  It intentionally does not
 * inspect packets or infer entities that have not been sent to the client.
 */
public final class ActiveChunkFinder extends Module {
    private static final int SCAN_INTERVAL_TICKS = 10;
    // Keep client-observed history for six minutes. This is local session
    // history, not data retrieved from the server after it has disappeared.
    private static final int HISTORY_LIFETIME_TICKS = 7_200;
    private static final int HISTORY_CONFIDENCE = 36;
    // Analysis is deliberately tuned and fixed so the module works immediately
    // without exposing a wall of thresholds in the settings screen.
    private static final int SCAN_RADIUS = 8;
    private static final int GENERAL_ENTITY_THRESHOLD = 6;
    private static final int TRIAL_ENTITY_THRESHOLD = 4;
    private static final int MINIMUM_SCORE = 18;
    private static final int SPIKE_WEIGHT = 5;
    private static final int MINIMUM_SPIKE = 1;
    private static final int CONFIRMATION_SCANS = 1;
    private static final int TRIAL_SCAN_CHUNKS_PER_PASS = 3;
    private static final int SELF_ACTIVITY_EXCLUSION_CHUNKS = 1;

    private final Setting<Double> areaY = new Setting<>("Potential Area Y", 47.0D, -64.0D, 320.0D);

    private final Map<ChunkPos, Activity> activity = new HashMap<>();
    private final Map<Integer, TrackedEntity> trackedEntities = new HashMap<>();
    private final Set<ChunkPos> loadedTrialChambers = new HashSet<>();
    private final List<ChunkPos> trialScanQueue = new ArrayList<>();
    private int trialScanCursor;
    private int ticks;
    private long shapeSeed;

    public ActiveChunkFinder() {
        super("Probable Loaded Chunks", Category.DONUT);
        setDescription("Maps unusual client-visible underground entity activity, with extra weight for trial chambers.");
        addSetting(areaY);
    }

    @Override
    public void onEnable() {
        activity.clear();
        trackedEntities.clear();
        loadedTrialChambers.clear();
        trialScanQueue.clear();
        trialScanCursor = 0;
        ticks = 0;
        shapeSeed = System.nanoTime();
    }

    @Override
    public void onDisable() {
        activity.clear();
        trackedEntities.clear();
        loadedTrialChambers.clear();
        trialScanQueue.clear();
    }

    @Override
    public void onWorldChange() {
        activity.clear();
        trackedEntities.clear();
        loadedTrialChambers.clear();
        trialScanQueue.clear();
        trialScanCursor = 0;
        ticks = 0;
        shapeSeed = System.nanoTime();
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null || ++ticks % SCAN_INTERVAL_TICKS != 0) return;

        Map<ChunkPos, Sample> samples = new HashMap<>();
        ChunkPos playerChunk = mc.player.getChunkPos();
        int radius = SCAN_RADIUS;
        refreshLoadedTrialChambers(playerChunk, radius);

        for (Entity entity : mc.world.getEntities()) {
            if (entity instanceof PlayerEntity) continue;
            // This detector is intentionally underground-only. Kelp drops are a
            // known player-created false positive and are never evidence.
            if (entity.getY() >= 0.0D) continue;
            if (entity instanceof ItemEntity item && item.getStack().isOf(Items.KELP)) continue;
            ChunkPos chunk = new ChunkPos(entity.getBlockPos());
            if (Math.abs(chunk.x - playerChunk.x) > radius || Math.abs(chunk.z - playerChunk.z) > radius) continue;
            // Do not use evidence from the immediate 3x3 around this client.
            // That removes false positives from the user's own mining drops,
            // experience orbs, and nearby cave mobs.
            if (Math.abs(chunk.x - playerChunk.x) <= SELF_ACTIVITY_EXCLUSION_CHUNKS
                    && Math.abs(chunk.z - playerChunk.z) <= SELF_ACTIVITY_EXCLUSION_CHUNKS) continue;

            Sample sample = samples.computeIfAbsent(chunk, unused -> new Sample());
            sample.entities++;
            TrackedEntity before = trackedEntities.put(entity.getId(), new TrackedEntity(chunk, ticks));
            if (before == null || ticks - before.lastSeen > SCAN_INTERVAL_TICKS * 2) {
                sample.newEntities++;
            } else if (!before.chunk.equals(chunk)) {
                sample.movedIn++;
            }
            if (entity instanceof HostileEntity) sample.mobs++;
            if (entity instanceof ItemEntity) sample.items++;
            if (entity.getY() < 0.0) {
                sample.subZero++;
                if (entity instanceof HostileEntity) sample.subZeroMobs++;
                if (entity instanceof ItemEntity) sample.subZeroItems++;
            }
            sample.yTotal += entity.getY();
            sample.lowY = Math.min(sample.lowY, entity.getY());
            sample.highY = Math.max(sample.highY, entity.getY());
        }

        for (Map.Entry<ChunkPos, Sample> entry : samples.entrySet()) {
            ChunkPos chunk = entry.getKey();
            Sample sample = entry.getValue();
            sample.nearTrialChamber = nearTrialChamber(chunk);

            Activity previous = activity.get(chunk);
            // The rolling baseline avoids treating a consistently busy area as a
            // spike; only activity above its own recent history receives boost.
            double baseline = previous == null ? sample.entities
                    : previous.baseline * 0.75 + sample.entities * 0.25;
            int spike = previous == null ? 0 : Math.max(0, (int) Math.ceil(sample.entities - previous.baseline));
            // New IDs represent fresh entity state arriving in the visible
            // client world. This is intentionally state observation only, not
            // packet inspection or a claim about unseen server data.
            int score = sample.entities + sample.mobs + sample.items / 2
                    + spike * SPIKE_WEIGHT + sample.newEntities * 4 + sample.movedIn;
            // Every sampled entity is below Y0. Underground masses, fresh IDs,
            // and a local increase over the observed baseline are the evidence.
            score += sample.subZero * 3 + sample.subZeroMobs * 3 + sample.subZeroItems;
            if (sample.nearTrialChamber && sample.entities >= TRIAL_ENTITY_THRESHOLD) {
                score += 12 + Math.min(sample.mobs, 20) * 3;
            }
            int historyScore = previous == null
                    ? score
                    : Math.min(400, Math.round(previous.historyScore * 0.88f + score));
            activity.put(chunk, new Activity(
                    sample.entities, sample.mobs, sample.subZero, sample.newEntities, score, spike, sample.nearTrialChamber,
                    previous == null ? 1 : previous.observations + 1, ticks, baseline, historyScore,
                    sample.lowY == Double.MAX_VALUE ? mc.player.getY() : sample.lowY,
                    sample.highY == -Double.MAX_VALUE ? mc.player.getY() : sample.highY,
                    sample.yTotal / Math.max(1, sample.entities)
            ));
        }

        Iterator<Map.Entry<ChunkPos, Activity>> it = activity.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<ChunkPos, Activity> entry = it.next();
            ChunkPos chunk = entry.getKey();
            if (ticks - entry.getValue().lastSeen > HISTORY_LIFETIME_TICKS) {
                it.remove();
            }
        }
        trackedEntities.entrySet().removeIf(entry -> ticks - entry.getValue().lastSeen > HISTORY_LIFETIME_TICKS);
    }

    private void refreshLoadedTrialChambers(ChunkPos center, int radius) {
        if (mc.world == null) return;
        if (trialScanQueue.isEmpty() || trialScanCursor >= trialScanQueue.size()) {
            loadedTrialChambers.clear();
            trialScanQueue.clear();
            trialScanCursor = 0;
            for (int x = center.x - radius; x <= center.x + radius; x++) {
                for (int z = center.z - radius; z <= center.z + radius; z++) {
                    trialScanQueue.add(new ChunkPos(x, z));
                }
            }
        }
        for (int i = 0; i < TRIAL_SCAN_CHUNKS_PER_PASS && trialScanCursor < trialScanQueue.size(); i++) {
            ChunkPos chunkPos = trialScanQueue.get(trialScanCursor++);
            if (containsTrialSpawnerBlock(chunkPos)) loadedTrialChambers.add(chunkPos);
        }
    }

    /** Scans normal block states only; this module never reads block entities. */
    private boolean containsTrialSpawnerBlock(ChunkPos chunkPos) {
        if (mc.world == null) return false;
        WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(chunkPos.x, chunkPos.z, false);
        if (chunk == null) return false;
        int minY = Math.max(mc.world.getBottomY(), -64);
        int maxY = Math.min(mc.world.getTopYInclusive(), 48);
        net.minecraft.util.math.BlockPos.Mutable pos = new net.minecraft.util.math.BlockPos.Mutable();
        for (int localX = 0; localX < 16; localX++) {
            for (int localZ = 0; localZ < 16; localZ++) {
                for (int y = minY; y <= maxY; y++) {
                    pos.set(chunkPos.getStartX() + localX, y, chunkPos.getStartZ() + localZ);
                    if (chunk.getBlockState(pos).isOf(Blocks.TRIAL_SPAWNER)) return true;
                }
            }
        }
        return false;
    }

    private boolean nearTrialChamber(ChunkPos chunk) {
        for (ChunkPos trialChunk : loadedTrialChambers) {
            if (Math.abs(trialChunk.x - chunk.x) <= 1 && Math.abs(trialChunk.z - chunk.z) <= 1) return true;
        }
        return false;
    }

    private boolean isCandidate(ChunkPos chunk, Activity value) {
        if (value.observations < CONFIRMATION_SCANS || value.score < MINIMUM_SCORE) return false;
        // A trial needs a real underground mob mass. Caves need an underground
        // mass plus a local burst/new entity state, never surface activity.
        boolean trialEvidence = value.nearTrialChamber
                && value.entities >= TRIAL_ENTITY_THRESHOLD
                && value.mobs >= Math.max(2, TRIAL_ENTITY_THRESHOLD / 2);
        boolean liveDataBurst = value.newEntities >= 3 || value.spike >= MINIMUM_SPIKE;
        boolean generalEvidence = value.entities >= GENERAL_ENTITY_THRESHOLD
                && (value.spike >= MINIMUM_SPIKE
                || value.entities >= GENERAL_ENTITY_THRESHOLD * 2
                || liveDataBurst);
        if (!trialEvidence && !generalEvidence) return false;

        // A nearby independent observation raises confidence, but is never the
        // only reason an area is drawn.
        int neighbourEntities = 0;
        for (int x = chunk.x - 1; x <= chunk.x + 1; x++) {
            for (int z = chunk.z - 1; z <= chunk.z + 1; z++) {
                Activity neighbour = activity.get(new ChunkPos(x, z));
                if (neighbour != null) neighbourEntities += neighbour.entities;
            }
        }
        boolean currentConfidence = value.score + neighbourEntities / 4 >= MINIMUM_SCORE;
        boolean savedConfidence = value.historyScore >= HISTORY_CONFIDENCE
                && ticks - value.lastSeen <= HISTORY_LIFETIME_TICKS;
        return currentConfidence || savedConfidence;
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.player == null || activity.isEmpty()) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        Vec3d cameraPos = RenderUtils.getCameraPos(camera);
        ChunkPos playerChunk = mc.player.getChunkPos();
        int radius = SCAN_RADIUS;

        Set<ChunkPos> activityOrigins = new HashSet<>();
        for (Map.Entry<ChunkPos, Activity> entry : activity.entrySet()) {
            ChunkPos chunk = entry.getKey();
            if (Math.abs(chunk.x - playerChunk.x) <= radius && Math.abs(chunk.z - playerChunk.z) <= radius
                    && isCandidate(chunk, entry.getValue())) {
                activityOrigins.add(chunk);
            }
        }
        List<Plate> possibleBaseArea = buildPotentialBasePlates(activityOrigins);
        if (possibleBaseArea.isEmpty()) return;

        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        boolean rendered = false;
        for (Plate plate : possibleBaseArea) {
            if (Math.abs(plate.chunkX - playerChunk.x) > radius + 7 || Math.abs(plate.chunkZ - playerChunk.z) > radius + 7) continue;
            double x = plate.chunkX * 16.0 - cameraPos.x;
            double z = plate.chunkZ * 16.0 - cameraPos.z;
            double y = areaY.getValue() - cameraPos.y;
            int shade = plate.shade;
            // Deep navy plates with varied blue highlights: some areas stay
            // almost black while stronger evidence remains readable in blue.
            Color fill = new Color(4 + shade * 5, 15 + shade * 10, 48 + shade * 22, 48 + shade * 9);
            Color outline = new Color(20 + shade * 8, 82 + shade * 14, 150 + shade * 18, 135 + shade * 16);
            double width = plate.widthChunks * 16.0;
            double depth = plate.depthChunks * 16.0;
            batch.renderFilledBox(x, y, z, x + width, y + 1.0, z + depth, fill);
            batch.renderOutlineBox(x, y, z, x + width, y + 1.0, z + depth, outline);
            rendered = true;
        }
        if (rendered) batch.flush();
    }

    /** Builds clean, connected, square-like plates from this module's own underground evidence. */
    private List<Plate> buildPotentialBasePlates(Set<ChunkPos> origins) {
        List<Plate> plates = new ArrayList<>();
        Set<ChunkPos> remaining = new HashSet<>(origins);
        while (!remaining.isEmpty()) {
            ChunkPos seed = remaining.iterator().next();
            remaining.remove(seed);
            List<ChunkPos> cluster = new ArrayList<>();
            cluster.add(seed);
            int minX = seed.x, maxX = seed.x, minZ = seed.z, maxZ = seed.z;
            for (int index = 0; index < cluster.size(); index++) {
                ChunkPos current = cluster.get(index);
                minX = Math.min(minX, current.x); maxX = Math.max(maxX, current.x);
                minZ = Math.min(minZ, current.z); maxZ = Math.max(maxZ, current.z);
                Iterator<ChunkPos> iterator = remaining.iterator();
                while (iterator.hasNext()) {
                    ChunkPos candidate = iterator.next();
                    if (Math.max(Math.abs(candidate.x - current.x), Math.abs(candidate.z - current.z)) > 2) continue;
                    iterator.remove();
                    cluster.add(candidate);
                }
            }
            Random random = new Random(shapeSeed ^ ((long) minX * 341873128712L) ^ ((long) minZ * 132897987541L));
            int groupWidth = maxX - minX + 1;
            int groupDepth = maxZ - minZ + 1;
            int width = groupWidth + 2 + random.nextInt(3);
            int depth = groupDepth + 2 + random.nextInt(3);
            int x = minX - 1 - random.nextInt(2);
            int z = minZ - 1 - random.nextInt(2);
            plates.add(new Plate(x, z, width, depth, 3 + random.nextInt(3)));

            // A small attached rectangle occasionally cuts one side into a
            // stepped edge, while remaining a single clean connected area.
            if (random.nextBoolean()) {
                boolean extendX = random.nextBoolean();
                // The attachment spans the complete shared edge. This avoids
                // partial side plates and leaves a clean continuous boundary.
                int extensionWidth = extendX ? 1 + random.nextInt(2) : width;
                int extensionDepth = extendX ? depth : 1 + random.nextInt(2);
                int extensionX = extendX ? (random.nextBoolean() ? x - extensionWidth : x + width) : x;
                int extensionZ = extendX ? z : (random.nextBoolean() ? z - extensionDepth : z + depth);
                plates.add(new Plate(extensionX, extensionZ, extensionWidth, extensionDepth, 1 + random.nextInt(4)));
            }
        }
        return plates;
    }

    private static final class Sample {
        int entities;
        int newEntities;
        int movedIn;
        int mobs;
        int items;
        int subZero;
        int subZeroMobs;
        int subZeroItems;
        boolean nearTrialChamber;
        double yTotal;
        double lowY = Double.MAX_VALUE;
        double highY = -Double.MAX_VALUE;
    }

    private record Activity(int entities, int mobs, int subZero, int newEntities, int score, int spike,
                            boolean nearTrialChamber, int observations, int lastSeen, double baseline,
                            int historyScore, double lowY, double highY, double averageY) {
    }

    private record TrackedEntity(ChunkPos chunk, int lastSeen) {
    }

    private record Plate(int chunkX, int chunkZ, int widthChunks, int depthChunks, int shade) {
    }
}
