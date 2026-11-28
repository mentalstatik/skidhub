package com.zenya.module.modules.smps;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.setting.ModeSetting;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.client.render.Camera;
import net.minecraft.client.toast.SystemToast;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

import java.util.*;
import java.awt.Color;

/** Detection-only port of the supplied clustered chunk snapshot detector. */
public final class ChunkAnomalyPulse extends Module {
    private static final int DETECTION_RADIUS = 8;
    private static final int MIN_SIGNAL_COUNT = 3_000;
    private static final int MAX_SIGNAL_COUNT = 5_000;
    private static final int MIN_CLUSTER_DETECTIONS = 3;
    private static final int CLUSTER_RADIUS_CHUNKS = 8;
    private static final long CLUSTER_QUIET_TIME_MS = 2_500L;
    private static final int FINAL_SUPPRESSION_RADIUS_CHUNKS = 8;
    private static final long FINAL_DETECTION_COOLDOWN_MS = 20_000L;
    private static final long MARKER_LIFETIME_MS = 120_000L;
    private static final long POP_DURATION_MS = 650L;
    private static final long BASE_SWEEP_DURATION_MS = 3_200L;

    private static final Set<Block> BLACKLISTED_OLD_STATE = Set.of(
            Blocks.AMETHYST_BLOCK, Blocks.STONE, Blocks.FROSTED_ICE,
            Blocks.GRASS_BLOCK, Blocks.SHORT_GRASS, Blocks.TALL_GRASS,
            Blocks.FERN, Blocks.LARGE_FERN, Blocks.DIRT, Blocks.MYCELIUM, Blocks.PODZOL,
            Blocks.MOSS_BLOCK, Blocks.MOSS_CARPET, Blocks.PALE_MOSS_BLOCK, Blocks.PALE_MOSS_CARPET,
            Blocks.OAK_SAPLING, Blocks.SPRUCE_SAPLING, Blocks.BIRCH_SAPLING,
            Blocks.JUNGLE_SAPLING, Blocks.ACACIA_SAPLING, Blocks.DARK_OAK_SAPLING,
            Blocks.CHERRY_SAPLING, Blocks.PALE_OAK_SAPLING, Blocks.MANGROVE_PROPAGULE,
            Blocks.WHEAT, Blocks.CARROTS, Blocks.POTATOES, Blocks.BEETROOTS,
            Blocks.PUMPKIN_STEM, Blocks.ATTACHED_PUMPKIN_STEM, Blocks.PUMPKIN,
            Blocks.MELON_STEM, Blocks.ATTACHED_MELON_STEM, Blocks.MELON,
            Blocks.SUGAR_CANE, Blocks.CACTUS, Blocks.BAMBOO, Blocks.BAMBOO_SAPLING,
            Blocks.KELP, Blocks.KELP_PLANT, Blocks.SEAGRASS, Blocks.TALL_SEAGRASS,
            Blocks.SWEET_BERRY_BUSH, Blocks.COCOA, Blocks.NETHER_WART,
            Blocks.CHORUS_FLOWER, Blocks.CHORUS_PLANT,
            Blocks.BROWN_MUSHROOM, Blocks.RED_MUSHROOM,
            Blocks.BROWN_MUSHROOM_BLOCK, Blocks.RED_MUSHROOM_BLOCK, Blocks.MUSHROOM_STEM,
            Blocks.VINE, Blocks.WEEPING_VINES, Blocks.WEEPING_VINES_PLANT,
            Blocks.TWISTING_VINES, Blocks.TWISTING_VINES_PLANT,
            Blocks.CAVE_VINES, Blocks.CAVE_VINES_PLANT,
            Blocks.HANGING_ROOTS, Blocks.MANGROVE_ROOTS, Blocks.MUDDY_MANGROVE_ROOTS,
            Blocks.AZALEA, Blocks.FLOWERING_AZALEA,
            Blocks.AZALEA_LEAVES, Blocks.FLOWERING_AZALEA_LEAVES,
            Blocks.OAK_LEAVES, Blocks.SPRUCE_LEAVES, Blocks.BIRCH_LEAVES,
            Blocks.JUNGLE_LEAVES, Blocks.ACACIA_LEAVES, Blocks.DARK_OAK_LEAVES,
            Blocks.CHERRY_LEAVES, Blocks.PALE_OAK_LEAVES, Blocks.MANGROVE_LEAVES,
            Blocks.FIREFLY_BUSH, Blocks.LEAF_LITTER, Blocks.PINK_PETALS, Blocks.WILDFLOWERS,
            Blocks.TORCHFLOWER_CROP, Blocks.TORCHFLOWER, Blocks.PITCHER_CROP, Blocks.PITCHER_PLANT,
            Blocks.SMALL_DRIPLEAF, Blocks.BIG_DRIPLEAF, Blocks.BIG_DRIPLEAF_STEM,
            Blocks.SPORE_BLOSSOM, Blocks.GLOW_LICHEN, Blocks.SCULK, Blocks.SCULK_VEIN
    );

    private static final Set<Block> IGNORED_NEW_STATE = Set.of(
            Blocks.FIRE, Blocks.SOUL_FIRE, Blocks.FROSTED_ICE,
            Blocks.WATER, Blocks.LAVA, Blocks.SNOW, Blocks.SNOW_BLOCK, Blocks.POWDER_SNOW, Blocks.ICE,
            Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE, Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE,
            Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE, Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE,
            Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE,
            Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE,
            Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE,
            Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE,
            Blocks.OAK_LEAVES, Blocks.ACACIA_LEAVES, Blocks.BIRCH_LEAVES,
            Blocks.JUNGLE_LEAVES, Blocks.DARK_OAK_LEAVES, Blocks.PALE_OAK_LEAVES,
            Blocks.CHERRY_LEAVES, Blocks.AZALEA_LEAVES, Blocks.FLOWERING_AZALEA_LEAVES,
            Blocks.MOSSY_COBBLESTONE, Blocks.RAW_COPPER_BLOCK, Blocks.STONE,
            Blocks.OBSERVER, Blocks.REPEATER, Blocks.COMPARATOR, Blocks.REDSTONE_TORCH,
            Blocks.REDSTONE_LAMP, Blocks.REDSTONE_WIRE, Blocks.DROPPER
    );

    private static final Set<Block> ORE_BLOCKS = Set.of(
            Blocks.COAL_ORE, Blocks.DEEPSLATE_COAL_ORE, Blocks.IRON_ORE, Blocks.DEEPSLATE_IRON_ORE,
            Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE, Blocks.GOLD_ORE, Blocks.DEEPSLATE_GOLD_ORE,
            Blocks.REDSTONE_ORE, Blocks.DEEPSLATE_REDSTONE_ORE,
            Blocks.EMERALD_ORE, Blocks.DEEPSLATE_EMERALD_ORE,
            Blocks.LAPIS_ORE, Blocks.DEEPSLATE_LAPIS_ORE,
            Blocks.DIAMOND_ORE, Blocks.DEEPSLATE_DIAMOND_ORE,
            Blocks.NETHER_GOLD_ORE, Blocks.NETHER_QUARTZ_ORE, Blocks.ANCIENT_DEBRIS
    );

    private static final Set<Block> IGNORED_ANY_STATE = Set.of(
            Blocks.REDSTONE_WIRE, Blocks.REDSTONE_TORCH, Blocks.REDSTONE_WALL_TORCH,
            Blocks.REDSTONE_LAMP, Blocks.REPEATER, Blocks.COMPARATOR, Blocks.OBSERVER,
            Blocks.PISTON, Blocks.STICKY_PISTON, Blocks.PISTON_HEAD, Blocks.MOVING_PISTON,
            Blocks.DISPENSER, Blocks.DROPPER, Blocks.HOPPER, Blocks.TARGET,
            Blocks.DAYLIGHT_DETECTOR, Blocks.LIGHTNING_ROD, Blocks.LEVER,
            Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST, Blocks.BARREL,
            Blocks.SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX,
            Blocks.MAGENTA_SHULKER_BOX, Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX,
            Blocks.LIME_SHULKER_BOX, Blocks.PINK_SHULKER_BOX, Blocks.GRAY_SHULKER_BOX,
            Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX,
            Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX,
            Blocks.RED_SHULKER_BOX, Blocks.BLACK_SHULKER_BOX
    );

    private final Map<Long, int[][]> snapshots = new HashMap<>();
    private Set<Long> previousChunks = new HashSet<>();
    private ChunkPos lastPlayerChunk;
    private final List<PendingDetection> pendingDetections = new ArrayList<>();
    private long lastPendingDetectionTime;
    private final Set<ChunkPos> detectedChunks = new LinkedHashSet<>();
    private final Map<Long, Long> recentFinalDetections = new HashMap<>();
    private final Map<Long, Long> markerTimes = new HashMap<>();
    private boolean pausedBelowZero;

    private final ModeSetting overlayStyle = new ModeSetting("Overlay Style", "Scanner",
            "Scanner", "Thin Plate", "Rings", "Core Pulse", "Orbit");
    private final Setting<Color> overlayColor = new Setting<>("Overlay Color", new Color(90, 205, 255, 210));
    private final Setting<Integer> overlayWidth = new Setting<>("Overlay Width %", 100, 50, 150);
    private final Setting<Integer> overlayHeight = new Setting<>("Overlay Height %", 100, 20, 100);
    private final Setting<Integer> fillOpacity = new Setting<>("Fill Opacity", 14, 0, 90);
    private final Setting<Integer> circleSize = new Setting<>("Circle Size %", 78, 25, 120);
    private final Setting<Integer> circleCount = new Setting<>("Circle Count", 3, 1, 6);
    private final Setting<Integer> animationSpeed = new Setting<>("Animation Speed %", 100, 25, 250);
    private final Setting<Integer> ringThickness = new Setting<>("Ring Thickness", 7, 2, 20);
    private final Setting<Integer> scannerSize = new Setting<>("Scanner Size %", 65, 20, 100);
    private final Setting<Integer> scannerThickness = new Setting<>("Scanner Thickness", 35, 10, 100);
    private final Setting<Boolean> detectionToast = new Setting<>("Minecraft Toast", true);
    private final Setting<Boolean> detectionSound = new Setting<>("Detection Sound", true);

    public ChunkAnomalyPulse() {
        super("Chunk Anomaly Pulse", Category.SMPS);
        setDescription("Detects suspicious player-caused chunk changes and merges nearby detections.");
        addSetting(overlayStyle);
        addSetting(overlayColor);
        addSetting(overlayWidth);
        addSetting(overlayHeight);
        addSetting(fillOpacity);
        addSetting(circleSize);
        addSetting(circleCount);
        addSetting(animationSpeed);
        addSetting(ringThickness);
        addSetting(scannerSize);
        addSetting(scannerThickness);
        addSetting(detectionToast);
        addSetting(detectionSound);
    }

    @Override public void onEnable() { clear(); }
    @Override public void onDisable() { clear(); }
    @Override public void onWorldChange() { clear(); }
    @Override public boolean disableAfterFailure() { return false; }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) return;
        if (mc.player.getY() < 0.0) {
            if (!pausedBelowZero) pauseScanningBelowZero();
            return;
        }
        if (pausedBelowZero) {
            resumeScanningAboveZero();
        }
        long now = System.currentTimeMillis();
        flushPendingDetections(now);
        recentFinalDetections.entrySet().removeIf(e -> now - e.getValue() > FINAL_DETECTION_COOLDOWN_MS);
        ChunkPos playerChunk = mc.player.getChunkPos();
        if (playerChunk.equals(lastPlayerChunk)) return;
        Set<Long> current = getChunksInRange(playerChunk);
        for (long key : current) if (!previousChunks.contains(key)) storeSnapshot(unpackX(key), unpackZ(key));
        snapshots.keySet().removeIf(key -> !current.contains(key));
        previousChunks = current;
        lastPlayerChunk = playerChunk;
    }

    @Override
    public void onPacketReceive(Packet<?> packet) {
        if (!(packet instanceof ChunkDataS2CPacket data) || mc.world == null || mc.player == null
                || mc.player.getY() < 0.0 || pausedBelowZero) return;
        int x = data.getChunkX(), z = data.getChunkZ();
        long key = pack(x, z);
        if (!previousChunks.contains(key) || !snapshots.containsKey(key)) return;
        // This callback is at packet HEAD; defer until Minecraft installs the fresh chunk.
        mc.execute(() -> processFreshChunk(x, z));
    }

    private void processFreshChunk(int chunkX, int chunkZ) {
        if (mc.world == null) return;
        int[][] oldSections = snapshots.remove(pack(chunkX, chunkZ));
        if (oldSections == null) return;
        WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(chunkX, chunkZ, false);
        if (chunk == null) return;
        List<BlockChange> changes = compareSections(chunkX, chunkZ, mc.world.getBottomSectionCoord(),
                oldSections, extractSections(chunk));
        List<BlockChange> validSignals = new ArrayList<>();
        for (BlockChange change : changes) {
            BlockState oldState = Block.getStateFromRawId(change.oldState());
            BlockState newState = Block.getStateFromRawId(change.newState());
            if (oldState == null || newState == null) continue;
            Block oldBlock = oldState.getBlock(), newBlock = newState.getBlock();
            if (BLACKLISTED_OLD_STATE.contains(oldBlock)) continue;
            if (IGNORED_NEW_STATE.contains(newBlock)) continue;
            if (IGNORED_ANY_STATE.contains(oldBlock) || IGNORED_ANY_STATE.contains(newBlock)) continue;
            if (ORE_BLOCKS.contains(oldBlock) || ORE_BLOCKS.contains(newBlock)) continue;
            if (oldBlock == newBlock) continue;
            validSignals.add(change);
        }
        int signalCount = validSignals.size();
        if (signalCount < MIN_SIGNAL_COUNT || signalCount > MAX_SIGNAL_COUNT) return;
        BlockChange representative = chooseRepresentativeChange(validSignals);
        BlockState oldState = Block.getStateFromRawId(representative.oldState());
        BlockState newState = Block.getStateFromRawId(representative.newState());
        if (oldState != null && newState != null) {
            queueDetection(new ChunkPos(chunkX, chunkZ), representative, oldState, newState, signalCount);
        }
    }

    private void queueDetection(ChunkPos chunk, BlockChange change, BlockState oldState,
                                BlockState newState, int evidenceCount) {
        if (recentlyDetected(chunk)) return;
        long now = System.currentTimeMillis();
        for (int i = 0; i < pendingDetections.size(); i++) {
            PendingDetection pending = pendingDetections.get(i);
            if (!pending.chunk().equals(chunk)) continue;
            if (evidenceCount > pending.evidenceCount()) {
                pendingDetections.set(i, new PendingDetection(chunk, change, oldState, newState, evidenceCount, now));
            }
            lastPendingDetectionTime = now;
            return;
        }
        pendingDetections.add(new PendingDetection(chunk, change, oldState, newState, evidenceCount, now));
        lastPendingDetectionTime = now;
    }

    private void flushPendingDetections(long now) {
        if (pendingDetections.isEmpty()) return;
        if (now - lastPendingDetectionTime < CLUSTER_QUIET_TIME_MS) return;
        List<PendingDetection> batch = new ArrayList<>(pendingDetections);
        pendingDetections.clear();
        lastPendingDetectionTime = 0L;
        if (batch.size() < MIN_CLUSTER_DETECTIONS) return;

        List<PendingDetection> bestCluster = null;
        int bestEvidence = -1;
        for (List<PendingDetection> cluster : buildClusters(batch)) {
            if (cluster.size() < MIN_CLUSTER_DETECTIONS) continue;
            int evidence = cluster.stream().mapToInt(PendingDetection::evidenceCount).sum();
            if (bestCluster == null || evidence > bestEvidence) {
                bestCluster = cluster;
                bestEvidence = evidence;
            }
        }
        if (bestCluster == null) return;
        PendingDetection finalDetection = chooseCenter(bestCluster);
        if (!recentlyDetected(finalDetection.chunk())) emit(finalDetection);
    }

    private static List<List<PendingDetection>> buildClusters(List<PendingDetection> detections) {
        List<List<PendingDetection>> result = new ArrayList<>();
        boolean[] used = new boolean[detections.size()];
        for (int i = 0; i < detections.size(); i++) {
            if (used[i]) continue;
            List<PendingDetection> cluster = new ArrayList<>();
            List<Integer> queue = new ArrayList<>(List.of(i));
            used[i] = true;
            for (int q = 0; q < queue.size(); q++) {
                PendingDetection current = detections.get(queue.get(q));
                cluster.add(current);
                for (int j = 0; j < detections.size(); j++) {
                    if (!used[j] && nearby(current.chunk(), detections.get(j).chunk())) {
                        used[j] = true;
                        queue.add(j);
                    }
                }
            }
            result.add(cluster);
        }
        return result;
    }

    private static boolean nearby(ChunkPos a, ChunkPos b) {
        return Math.abs(a.x - b.x) <= CLUSTER_RADIUS_CHUNKS && Math.abs(a.z - b.z) <= CLUSTER_RADIUS_CHUNKS;
    }

    private static PendingDetection chooseCenter(List<PendingDetection> detections) {
        double ax = detections.stream().mapToInt(d -> d.chunk().x).average().orElse(0);
        double az = detections.stream().mapToInt(d -> d.chunk().z).average().orElse(0);
        return detections.stream().min(Comparator
                .comparingInt(PendingDetection::evidenceCount).reversed()
                .thenComparingDouble(d -> Math.pow(d.chunk().x - ax, 2) + Math.pow(d.chunk().z - az, 2)))
                .orElseThrow();
    }

    private void emit(PendingDetection detection) {
        ChunkPos chunk = detection.chunk();
        detectedChunks.add(new ChunkPos(chunk.x, chunk.z));
        markerTimes.putIfAbsent(pack(chunk.x, chunk.z), System.currentTimeMillis());
        recentFinalDetections.put(pack(chunk.x, chunk.z), System.currentTimeMillis());
        showMinecraftDetectionToast(chunk);
    }

    private void showMinecraftDetectionToast(ChunkPos chunk) {
        mc.execute(() -> {
            if (mc.player == null) return;
            if (detectionToast.getValue() && mc.getToastManager() != null) {
                SystemToast.show(
                        mc.getToastManager(),
                        SystemToast.Type.PERIODIC_NOTIFICATION,
                        Text.literal("Chunk Anomaly Pulse"),
                        Text.literal("Chunk detected at X: " + (chunk.x * 16 + 8)
                                + " Z: " + (chunk.z * 16 + 8))
                );
            }
            if (detectionSound.getValue()) {
                mc.player.playSound(SoundEvents.BLOCK_NOTE_BLOCK_CHIME.value(), 1.0F, 1.1F);
            }
        });
    }

    private boolean recentlyDetected(ChunkPos chunk) {
        long now = System.currentTimeMillis();
        for (int dx = -FINAL_SUPPRESSION_RADIUS_CHUNKS; dx <= FINAL_SUPPRESSION_RADIUS_CHUNKS; dx++)
            for (int dz = -FINAL_SUPPRESSION_RADIUS_CHUNKS; dz <= FINAL_SUPPRESSION_RADIUS_CHUNKS; dz++) {
            Long previous = recentFinalDetections.get(pack(chunk.x + dx, chunk.z + dz));
            if (previous != null && now - previous < FINAL_DETECTION_COOLDOWN_MS) return true;
        }
        return false;
    }

    public Set<ChunkPos> getDetectedChunks() { return Collections.unmodifiableSet(detectedChunks); }
    public void clearDetectedChunks() { detectedChunks.clear(); markerTimes.clear(); }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || detectedChunks.isEmpty()) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        Vec3d cam = RenderUtils.getCameraPos(camera);
        long now = System.currentTimeMillis();
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        boolean rendered = false;

        Iterator<ChunkPos> iterator = detectedChunks.iterator();
        while (iterator.hasNext()) {
            ChunkPos chunk = iterator.next();
            long key = pack(chunk.x, chunk.z);
            long createdAt = markerTimes.getOrDefault(key, now);
            if (now - createdAt > MARKER_LIFETIME_MS) {
                iterator.remove();
                markerTimes.remove(key);
                continue;
            }

            double progress = Math.min(1.0, (now - createdAt) / (double) POP_DURATION_MS);
            double eased = 1.0 - Math.pow(1.0 - progress, 3.0);
            double breathe = 1.0 + Math.sin((now - createdAt) / 520.0) * 0.012;
            double scale = (0.72 + 0.28 * eased) * breathe;
            Color color = overlayColor.getValue();
            double centerX = chunk.x * 16.0 + 8.0;
            double centerZ = chunk.z * 16.0 + 8.0;
            double worldMinY = mc.world.getBottomY();
            double worldMaxY = mc.world.getTopYInclusive() + 1.0;
            double middleY = (worldMinY + worldMaxY) * 0.5;
            double halfHeight = (worldMaxY - worldMinY) * 0.5
                    * (overlayHeight.getValue() / 100.0) * scale;
            double minY = middleY - halfHeight;
            double maxY = middleY + halfHeight;
            double widthScale = overlayWidth.getValue() / 100.0;
            double half = 8.0 * widthScale * scale;
            double radius = 8.0 * widthScale * (circleSize.getValue() / 100.0) * scale;

            int fillAlpha = Math.max(0, Math.min(90,
                    (int) Math.round(fillOpacity.getValue() * eased
                            + Math.sin((now - createdAt) / 430.0) * 2.0)));
            boolean fullVolume = !overlayStyle.is("Thin Plate") && !overlayStyle.is("Rings");
            if (fillAlpha > 0 && fullVolume) {
                batch.renderFilledBox(
                        centerX - half - cam.x, minY - cam.y, centerZ - half - cam.z,
                        centerX + half - cam.x, maxY - cam.y, centerZ + half - cam.z,
                        new Color(color.getRed(), color.getGreen(), color.getBlue(), fillAlpha));
            }

            long duration = Math.max(500L,
                    Math.round(BASE_SWEEP_DURATION_MS * 100.0 / animationSpeed.getValue()));
            double basePhase = ((now - createdAt) % duration) / (double) duration;
            if (overlayStyle.is("Scanner")) {
                renderScanner(batch, cam, centerX, centerZ, minY, maxY, half,
                        color, eased, basePhase, false);
            } else if (overlayStyle.is("Thin Plate")) {
                double plateY = Math.max(minY, Math.min(maxY, 63.0
                        + Math.sin(basePhase * Math.PI * 2.0) * 0.35));
                int plateAlpha = Math.max(10, Math.min(110,
                        (int) Math.round(fillOpacity.getValue() * eased * 2.2)));
                batch.renderFilledBox(
                        centerX - half - cam.x, plateY - cam.y, centerZ - half - cam.z,
                        centerX + half - cam.x, plateY + 0.065 - cam.y, centerZ + half - cam.z,
                        new Color(color.getRed(), color.getGreen(), color.getBlue(), plateAlpha));
                double scanX = centerX - half + (half * 2.0)
                        * (0.5 - 0.5 * Math.cos(basePhase * Math.PI * 2.0));
                batch.renderFilledBox(
                        scanX - 0.09 - cam.x, plateY + 0.07 - cam.y, centerZ - half * 0.72 - cam.z,
                        scanX + 0.09 - cam.x, plateY + 0.16 - cam.y, centerZ + half * 0.72 - cam.z,
                        new Color(color.getRed(), color.getGreen(), color.getBlue(),
                                Math.max(24, (int) Math.round(color.getAlpha() * eased * 0.82))));
            } else if (overlayStyle.is("Core Pulse")) {
                double pulse = 0.65 + 0.35 * Math.sin(basePhase * Math.PI * 2.0);
                double coreHalf = Math.max(0.35, half * 0.10 * pulse);
                int coreAlpha = Math.max(20, (int) Math.round(color.getAlpha() * eased * 0.82));
                batch.renderFilledBox(
                        centerX - coreHalf - cam.x, middleY - 2.0 - cam.y, centerZ - coreHalf - cam.z,
                        centerX + coreHalf - cam.x, middleY + 2.0 - cam.y, centerZ + coreHalf - cam.z,
                        new Color(color.getRed(), color.getGreen(), color.getBlue(), coreAlpha));
            } else if (overlayStyle.is("Orbit")) {
                double angle = basePhase * Math.PI * 2.0;
                double orbitRadius = Math.max(1.0, half * 0.52);
                double orbHalf = Math.max(0.16, half * 0.035);
                int orbAlpha = Math.max(22, (int) Math.round(color.getAlpha() * eased * 0.88));
                Color orbColor = new Color(color.getRed(), color.getGreen(), color.getBlue(), orbAlpha);
                for (int orb = 0; orb < 4; orb++) {
                    double orbAngle = angle + orb * Math.PI * 0.5;
                    double x = centerX + Math.cos(orbAngle) * orbitRadius;
                    double z = centerZ + Math.sin(orbAngle) * orbitRadius;
                    double y = middleY + Math.sin(orbAngle * 2.0) * Math.min(3.0, halfHeight * 0.18);
                    batch.renderFilledBox(
                            x - orbHalf - cam.x, y - orbHalf - cam.y, z - orbHalf - cam.z,
                            x + orbHalf - cam.x, y + orbHalf - cam.y, z + orbHalf - cam.z,
                            orbColor);
                }
            } else {
                int rings = circleCount.getValue();
                for (int ring = 0; ring < rings; ring++) {
                    double phase = (basePhase + ring / (double) rings) % 1.0;
                    double travel = 0.5 - 0.5 * Math.cos(phase * Math.PI * 2.0);
                    double y = minY + (maxY - minY) * travel - cam.y;
                    int ringAlpha = Math.max(12, (int) Math.round(color.getAlpha() * eased
                            * (0.62 + 0.38 * Math.sin(phase * Math.PI))));
                    batch.renderHorizontalRing(centerX - cam.x, y, centerZ - cam.z,
                            radius, ringThickness.getValue() / 100.0,
                            new Color(color.getRed(), color.getGreen(), color.getBlue(), ringAlpha), 64);
                }
            }
            rendered = true;
        }
        // The batch owns a pooled buffer, so it must always be released even when
        // nothing was drawn this frame.
        batch.flush();
    }

    private void renderScanner(RenderUtils.WorldBatch batch, Vec3d cam,
                               double centerX, double centerZ, double minY, double maxY, double half,
                               Color color, double eased, double phase, boolean cross) {
        double travel = 0.5 - 0.5 * Math.cos(phase * Math.PI * 2.0);
        double inset = half * 0.12;
        double movingX = centerX - half + inset + (half * 2.0 - inset * 2.0) * travel;
        double length = half * 2.0 * (scannerSize.getValue() / 100.0);
        double thickness = scannerThickness.getValue() / 100.0;
        double y = (minY + maxY) * 0.5;
        int scannerAlpha = Math.max(24, (int) Math.round(color.getAlpha() * eased * 0.9));
        Color scannerColor = new Color(color.getRed(), color.getGreen(), color.getBlue(), scannerAlpha);
        batch.renderFilledBox(
                movingX - thickness - cam.x, y - thickness - cam.y, centerZ - length * 0.5 - cam.z,
                movingX + thickness - cam.x, y + thickness - cam.y, centerZ + length * 0.5 - cam.z,
                scannerColor);
        if (cross) {
            double movingZ = centerZ - half + inset + (half * 2.0 - inset * 2.0) * (1.0 - travel);
            batch.renderFilledBox(
                    centerX - length * 0.5 - cam.x, y - thickness - cam.y, movingZ - thickness - cam.z,
                    centerX + length * 0.5 - cam.x, y + thickness - cam.y, movingZ + thickness - cam.z,
                    scannerColor);
        }
    }

    private void storeSnapshot(int x, int z) {
        if (mc.world == null) return;
        WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(x, z, false);
        if (chunk != null) snapshots.put(pack(x, z), extractSections(chunk));
    }

    private static int[][] extractSections(WorldChunk chunk) {
        ChunkSection[] sections = chunk.getSectionArray();
        int[][] result = new int[sections.length][];
        for (int s = 0; s < sections.length; s++) {
            ChunkSection section = sections[s];
            if (section == null || section.isEmpty()) continue;
            int[] states = new int[4096];
            int i = 0;
            for (int y = 0; y < 16; y++) for (int z = 0; z < 16; z++) for (int x = 0; x < 16; x++)
                states[i++] = Block.getRawIdFromState(section.getBlockState(x, y, z));
            result[s] = states;
        }
        return result;
    }

    private static List<BlockChange> compareSections(int cx, int cz, int bottom,
                                                      int[][] oldSections, int[][] newSections) {
        List<BlockChange> out = new ArrayList<>();
        int count = Math.max(oldSections.length, newSections.length);
        int air = Block.getRawIdFromState(Blocks.AIR.getDefaultState());
        for (int s = 0; s < count; s++) {
            int[] oldS = s < oldSections.length ? oldSections[s] : null;
            int[] newS = s < newSections.length ? newSections[s] : null;
            if (oldS == null && newS == null) continue;
            for (int i = 0; i < 4096; i++) {
                int oldId = oldS == null ? air : oldS[i], newId = newS == null ? air : newS[i];
                if (oldId == newId) continue;
                out.add(new BlockChange((cx << 4) + (i & 15),
                        ((bottom + s) << 4) + ((i >> 8) & 15),
                        (cz << 4) + ((i >> 4) & 15), oldId, newId));
            }
        }
        return out;
    }

    private static BlockChange chooseRepresentativeChange(List<BlockChange> changes) {
        double ax = changes.stream().mapToInt(BlockChange::worldX).average().orElse(0);
        double ay = changes.stream().mapToInt(BlockChange::worldY).average().orElse(0);
        double az = changes.stream().mapToInt(BlockChange::worldZ).average().orElse(0);
        return changes.stream().min(Comparator.comparingDouble(c ->
                Math.pow(c.worldX() - ax, 2) + Math.pow(c.worldY() - ay, 2) + Math.pow(c.worldZ() - az, 2)))
                .orElseThrow();
    }

    private static Set<Long> getChunksInRange(ChunkPos center) {
        Set<Long> chunks = new HashSet<>();
        for (int dz = -DETECTION_RADIUS; dz <= DETECTION_RADIUS; dz++) {
            int maxX = DETECTION_RADIUS - Math.max(0, 3 - (DETECTION_RADIUS - Math.abs(dz)));
            for (int dx = -maxX; dx <= maxX; dx++) chunks.add(pack(center.x + dx, center.z + dz));
        }
        return chunks;
    }

    private static long pack(int x, int z) { return ((long) x << 32) | (z & 0xFFFFFFFFL); }
    private static int unpackX(long key) { return (int) (key >> 32); }
    private static int unpackZ(long key) { return (int) key; }

    private void clear() {
        snapshots.clear(); previousChunks.clear(); pendingDetections.clear();
        detectedChunks.clear(); recentFinalDetections.clear(); markerTimes.clear();
        lastPendingDetectionTime = 0L; lastPlayerChunk = null; pausedBelowZero = false;
    }

    private void pauseScanningBelowZero() {
        pausedBelowZero = true;
        // Discard partial evidence so underground travel cannot later be
        // compared against a stale surface snapshot and create a false flag.
        snapshots.clear();
        previousChunks.clear();
        pendingDetections.clear();
        lastPendingDetectionTime = 0L;
        lastPlayerChunk = null;
    }

    private void resumeScanningAboveZero() {
        pausedBelowZero = false;
        // onTick immediately creates a clean baseline around the current chunk.
        snapshots.clear();
        previousChunks.clear();
        pendingDetections.clear();
        lastPendingDetectionTime = 0L;
        lastPlayerChunk = null;
    }

    private record BlockChange(int worldX, int worldY, int worldZ, int oldState, int newState) {}
    private record PendingDetection(ChunkPos chunk, BlockChange change,
                                    BlockState oldState, BlockState newState,
                                    int evidenceCount, long time) {}
}
