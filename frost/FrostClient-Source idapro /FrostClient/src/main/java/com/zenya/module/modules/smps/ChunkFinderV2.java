package com.zenya.module.modules.smps;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.Hud;
import com.zenya.setting.Setting;
import com.zenya.setting.SectionSetting;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.LightData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.text.Text;
import net.minecraft.state.property.Properties;
import net.minecraft.world.chunk.WorldChunk;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Lightweight plant-height chunk finder. Detection thresholds are deliberately
 * internal: the module exposes only scan/render controls so its heuristics stay
 * consistent between installations.
 */
public final class ChunkFinderV2 extends Module {
    private static final int SCAN_CHUNKS_PER_TICK = 3;
    private static final int DEFAULT_RADIUS = 16;
    private static final int OVERLAY_Y = 63;
    private static final Color DEFAULT_FILL = new Color(80, 205, 120, 48);
    private static final Color DEFAULT_OUTLINE = new Color(110, 235, 150, 220);

    private final Setting<Integer> radius = new Setting<>("Scan Radius", DEFAULT_RADIUS, 1, 32);
    private final Setting<Integer> opacity = new Setting<>("Overlay Alpha", 90, 10, 220);
    private final Setting<Boolean> fill = new Setting<>("Filled Overlay", true);
    private final Setting<Color> outlineColor = new Setting<>("Outline Color", DEFAULT_OUTLINE);
    private final Setting<Boolean> chatNotifications = new Setting<>("Chat Notifications", false);
    private final Setting<Boolean> smartDetection = new Setting<>("Smart Detection", true);
    private final SectionSetting detectionSection = new SectionSetting("Detection Toggles");

    // Detection toggles. Thresholds remain fixed so scans stay predictable.
    private final Setting<Boolean> detectTallGrass = new Setting<>("Detect Tall Grass", true);
    private final Setting<Boolean> detectFlowers = new Setting<>("Detect Flowers", true);
    private final Setting<Boolean> detectSeagrass = new Setting<>("Detect Seagrass", true);
    private final Setting<Boolean> detectVines = new Setting<>("Detect Vines", true);
    private final Setting<Boolean> detectCobbledDeepslate = new Setting<>("Detect Cobbled Deepslate", true);
    private final Setting<Boolean> detectCobblestone = new Setting<>("Detect Cobblestone", true);
    private final Setting<Boolean> detectRepeaters = new Setting<>("Detect Repeaters", true);
    private final Setting<Boolean> detectPoweredRepeaters = new Setting<>("Detect Powered Repeaters", true);
    private final Setting<Boolean> detectBeehives = new Setting<>("Detect Occupied Beehives", true);
    private final Setting<Boolean> detectLightActivity = new Setting<>("Detect Light Activity", true);
    private final Setting<Boolean> detectCobbleLines = new Setting<>("Detect Cobble Lines", true);
    private final Setting<Boolean> detectObsidian = new Setting<>("Detect Obsidian", true);
    private final Setting<Boolean> detectAirPockets = new Setting<>("Detect Air Pockets", true);
    private final Setting<Boolean> detectNeedles = new Setting<>("Detect Deep Air Needles", true);
    private final Setting<Boolean> detectPistons = new Setting<>("Detect Piston Arrays", true);
    private final Setting<Boolean> detectMobClusters = new Setting<>("Detect Mob Clusters", true);
    private final Setting<Boolean> detectSugarCane = new Setting<>("Detect Sugar Cane", true);
    private final Setting<Boolean> detectGlowBerries = new Setting<>("Detect Glow Berries", true);
    private final Setting<Boolean> detectSweetBerries = new Setting<>("Detect Sweet Berries", true);

    private final Set<Long> flaggedChunks = ConcurrentHashMap.newKeySet();
    private final Map<Long, LightStats> lightActivity = new ConcurrentHashMap<>();
    private final Set<Long> queued = new HashSet<>();
    private final ArrayDeque<Long> scanQueue = new ArrayDeque<>();
    private final Object queueLock = new Object();
    private ChunkPos lastCenter;
    private long smartNextScan;

    public ChunkFinderV2() {
        super("Chunk Finder", Category.SMPS);
        setDescription("Finds unusual terrain, vegetation, and activity in loaded chunks.");
        addSetting(radius);
        addSetting(opacity);
        addSetting(fill);
        addSetting(outlineColor);
        addSetting(chatNotifications);
        addSetting(smartDetection);
        addSetting(detectionSection);
        addSetting(detectTallGrass);
        addSetting(detectFlowers);
        addSetting(detectSeagrass);
        addSetting(detectVines);
        addSetting(detectCobbledDeepslate);
        addSetting(detectCobblestone);
        addSetting(detectRepeaters);
        addSetting(detectPoweredRepeaters);
        addSetting(detectBeehives);
        addSetting(detectLightActivity);
        addSetting(detectCobbleLines);
        addSetting(detectObsidian);
        addSetting(detectAirPockets);
        addSetting(detectNeedles);
        addSetting(detectPistons);
        addSetting(detectMobClusters);
        addSetting(detectSugarCane);
        addSetting(detectGlowBerries);
        addSetting(detectSweetBerries);
    }

    @Override public void onEnable() { clear(); }
    @Override public void onDisable() { clear(); }
    @Override public void onWorldChange() { clear(); }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) return;
        ChunkPos center = mc.player.getChunkPos();
        if (smartDetection.getValue() && System.currentTimeMillis() >= smartNextScan) {
            // Tuff-style periodic rescans catch changes that do not generate a
            // block packet (redstone/light/entity activity) without scanning
            // the whole radius every tick.
            queueLoadedChunks(center);
            smartNextScan = System.currentTimeMillis() + 200L;
        }
        if (!center.equals(lastCenter)) {
            lastCenter = center;
            queueLoadedChunks(center);
            pruneOutside(center);
        }
        if (scanQueue.isEmpty()) queueLoadedChunks(center);
        int scanBudget = smartDetection.getValue() ? SCAN_CHUNKS_PER_TICK * 2 : SCAN_CHUNKS_PER_TICK;
        for (int i = 0; i < scanBudget; i++) {
            Long key;
            synchronized (queueLock) {
                key = scanQueue.pollFirst();
                if (key != null) queued.remove(key);
            }
            if (key == null) break;
            ChunkPos pos = new ChunkPos(key);
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(pos.x, pos.z, false);
            if (chunk != null) {
                Detection detection = scanChunk(chunk);
                if (detection != null) flag(pos, detection);
            }
        }
    }

    @Override
    public void onPacketReceive(Packet<?> packet) {
        if (packet instanceof ChunkDataS2CPacket data) {
            queueChunk(ChunkPos.toLong(data.getChunkX(), data.getChunkZ()));
        } else if (packet instanceof BlockUpdateS2CPacket update) {
            queueChunk(new ChunkPos(update.getPos()).toLong());
        } else if (packet instanceof ChunkDeltaUpdateS2CPacket delta) {
            delta.visitUpdates((pos, state) -> queueChunk(new ChunkPos(pos).toLong()));
        } else if (packet instanceof LightUpdateS2CPacket light) {
            long key = ChunkPos.toLong(light.getChunkX(), light.getChunkZ());
            LightData data = light.getData();
            lightActivity.computeIfAbsent(key, ignored -> new LightStats()).record(
                    data.getInitedBlock().cardinality() + data.getUninitedBlock().cardinality(),
                    data.getInitedSky().cardinality() + data.getUninitedSky().cardinality());
            queueChunk(key);
        }
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || flaggedChunks.isEmpty()) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        ChunkPos center = mc.player.getChunkPos();
        Vec3d cameraPos = RenderUtils.getCameraPos(camera);
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        boolean rendered = false;
        Color outline = outlineColor.getValue();
        Color plate = new Color(outline.getRed(), outline.getGreen(), outline.getBlue(), opacity.getValue());
        for (long key : flaggedChunks) {
            ChunkPos pos = new ChunkPos(key);
            if (Math.abs(pos.x - center.x) > radius.getValue() || Math.abs(pos.z - center.z) > radius.getValue()) continue;
            if (mc.world.getChunkManager().getWorldChunk(pos.x, pos.z, false) == null) continue;
            double x = pos.getStartX() - cameraPos.x;
            double z = pos.getStartZ() - cameraPos.z;
            double y = OVERLAY_Y - cameraPos.y;
            if (fill.getValue()) batch.renderFilledBox(x, y, z, x + 16.0, y + 0.10, z + 16.0, plate);
            batch.renderOutlineBox(x, y, z, x + 16.0, y + 0.10, z + 16.0, outline);
            rendered = true;
        }
        if (rendered) batch.flush();
    }

    private Detection scanChunk(WorldChunk chunk) {
        int cobbledDeepslate = 0;
        int cobblestone = 0;
        int poweredRepeaters = 0;
        int repeaters = 0;
        int vines = 0;
        int seagrass = 0;
        int flowers = 0;
        int glowBerries = 0;
        int sweetBerries = 0;
        int tallGrass = 0;
        int maxTallGrassY = -1;
        int maxFlowerY = -1;
        int maxSeagrassY = -1;
        int cobbleLines = 0;
        int obsidian = 0;
        int pistons = 0;
        int airPocket = 0;
        int needles = 0;
        int mobs = 0;
        int droppedItems = 0;
        int polarBearScore = 0;
        int maxSugarCaneRun = 0;
        int sugarCaneRun;
        boolean occupiedBeehive = false;
        BlockPos.Mutable pos = new BlockPos.Mutable();
        int minY = mc.world.getBottomY();
        int maxY = mc.world.getTopYInclusive();
        for (int x = 0; x < 16; x++) for (int z = 0; z < 16; z++) {
            sugarCaneRun = 0;
            int airRun = 0;
            int deepAirRun = 0;
            for (int y = minY; y <= maxY; y++) {
                pos.set(chunk.getPos().getStartX() + x, y, chunk.getPos().getStartZ() + z);
                var state = chunk.getBlockState(pos);
                Block block = state.getBlock();
                if (block == Blocks.AIR || block == Blocks.CAVE_AIR) {
                    airRun++;
                    if (y < 0) deepAirRun++;
                } else {
                    if (airRun >= 12 && y < 20) airPocket += airRun / 4;
                    airRun = 0;
                    if (y < 0) deepAirRun = 0;
                }
                if (y <= 20 && block == Blocks.COBBLED_DEEPSLATE) cobbledDeepslate++;
                if (y <= 20 && block == Blocks.COBBLESTONE) cobblestone++;
                if (y < 0 && isCobbleLineBlock(block) && x < 15) {
                    pos.set(chunk.getPos().getStartX() + x + 1, y, chunk.getPos().getStartZ() + z);
                    if (chunk.getBlockState(pos).getBlock() == block) cobbleLines++;
                    pos.set(chunk.getPos().getStartX() + x, y, chunk.getPos().getStartZ() + z);
                }
                if (y < 20 && block == Blocks.OBSIDIAN) obsidian++;
                if (y < 20 && isPiston(block)) pistons++;
                if (block == Blocks.REPEATER) {
                    repeaters++;
                    if (state.contains(Properties.POWERED) && state.get(Properties.POWERED)) poweredRepeaters++;
                }
                if (block == Blocks.VINE) vines++;
                if (block == Blocks.TALL_GRASS && y >= 125 && y <= 170) {
                    tallGrass++;
                    maxTallGrassY = Math.max(maxTallGrassY, y);
                }
                if (y <= 70 && (block == Blocks.SEAGRASS || block == Blocks.TALL_SEAGRASS)) {
                    seagrass++;
                    maxSeagrassY = Math.max(maxSeagrassY, y);
                }
                if (y >= 15 && y <= 40 && isFlower(block)) {
                    flowers++;
                    maxFlowerY = Math.max(maxFlowerY, y);
                }
                if ((block == Blocks.BEE_NEST || block == Blocks.BEEHIVE)
                        && state.contains(Properties.HONEY_LEVEL) && state.get(Properties.HONEY_LEVEL) >= 4) {
                    occupiedBeehive = true;
                }
                if (block == Blocks.SUGAR_CANE) sugarCaneRun++;
                else sugarCaneRun = 0;
                maxSugarCaneRun = Math.max(maxSugarCaneRun, sugarCaneRun);
                if (y >= 100 && (block == Blocks.CAVE_VINES || block == Blocks.CAVE_VINES_PLANT)
                        && state.contains(Properties.BERRIES) && state.get(Properties.BERRIES)) glowBerries++;
                if (block == Blocks.SWEET_BERRY_BUSH && state.contains(SweetBerryBushBlock.AGE)
                        && state.get(SweetBerryBushBlock.AGE) >= 3) sweetBerries++;
            }
            if (deepAirRun >= 10) needles++;
        }
        Box chunkBox = new Box(chunk.getPos().getStartX(), mc.world.getBottomY(), chunk.getPos().getStartZ(),
                chunk.getPos().getStartX() + 16.0D, mc.world.getTopYInclusive() + 1.0D,
                chunk.getPos().getStartZ() + 16.0D);
        for (Entity entity : mc.world.getOtherEntities(null, chunkBox, Entity::isAlive)) {
            if (entity instanceof net.minecraft.entity.ItemEntity item && item.getY() < 0.0D) {
                droppedItems++;
            }
            if (entity instanceof net.minecraft.entity.passive.PolarBearEntity) {
                polarBearScore += 3;
            }
            if (!(entity instanceof net.minecraft.entity.player.PlayerEntity)) {
                mobs++;
            }
        }
        LightStats lights = lightActivity.get(chunk.getPos().toLong());
        for (BlockEntity entity : chunk.getBlockEntities().values()) {
            if (entity instanceof BeehiveBlockEntity hive && hive.getBeeCount() > 0) {
                occupiedBeehive = true;
                break;
            }
        }
        int signals = 0;
        if (detectTallGrass.getValue() && tallGrass >= 125) signals++;
        if (detectFlowers.getValue() && flowers >= 6) signals++;
        if (detectSeagrass.getValue() && seagrass >= 200) signals++;
        if (detectVines.getValue() && vines >= 1200) signals++;
        if (detectCobbledDeepslate.getValue() && cobbledDeepslate >= 50) signals++;
        if (detectCobblestone.getValue() && cobblestone >= 50) signals++;
        if (detectRepeaters.getValue() && repeaters >= 3) signals++;
        if (signals >= 3) return new Detection("3+ Signals In Chunk", 2);
        if (detectLightActivity.getValue() && lights != null && lights.blockPackets >= 12 && lights.blockSections > lights.skySections)
            return new Detection("Repeated Underground Light Activity", 0);
        // Powered repeaters are intentionally checked first as the strongest signal.
        if (detectPoweredRepeaters.getValue() && poweredRepeaters >= 3) return new Detection("3+ Powered Repeaters", 0);
        if (detectBeehives.getValue() && occupiedBeehive) return new Detection("Beehive/Nest With Bees", 0);
        if (detectCobbledDeepslate.getValue() && cobbledDeepslate >= 50) return new Detection("50+ Cobbled Deepslate (Y0-20)", 0);
        if (detectCobblestone.getValue() && cobblestone >= 50) return new Detection("50+ Cobblestone (Y0-20)", 4);
        if (detectVines.getValue() && vines >= 1200) return new Detection("1200+ Vines", 0);
        if (detectSeagrass.getValue() && seagrass >= 200) return new Detection("200+ Seagrass (highest Y" + maxSeagrassY + ")", 0);
        if (detectFlowers.getValue() && flowers >= 6) return new Detection("6+ Flowers (highest Y" + maxFlowerY + ")", 0);
        if (detectTallGrass.getValue() && tallGrass >= 125) return new Detection("125+ Tall Grass (highest Y" + maxTallGrassY + ")", 0);
        if (detectRepeaters.getValue() && repeaters >= 3) return new Detection("3+ Repeaters", 0);
        int mobCluster = mobs > 20 ? mobs / 5 : 0;
        if (detectMobClusters.getValue() && mobCluster >= 2) return new Detection("MobCluster(" + (mobCluster * 5) + ")", 3);
        if (detectCobbleLines.getValue() && cobbleLines >= 3) return new Detection("CobbleLine(" + cobbleLines + ")", 0);
        if (detectObsidian.getValue() && obsidian >= 3) return new Detection("Obsidian(" + obsidian + ")", 0);
        if (detectAirPockets.getValue() && airPocket >= 3) return new Detection("AirPocket(" + airPocket + ")", 0);
        if (detectNeedles.getValue() && needles >= 2) return new Detection("Needle(" + needles + ")", 0);
        if (detectPistons.getValue() && pistons >= 3) return new Detection("PistonArray(" + pistons + ")", 0);
        if (detectSugarCane.getValue() && maxSugarCaneRun >= 20) return new Detection("20-Tall Sugar Cane", 4);
        if (detectGlowBerries.getValue() && glowBerries >= 20) return new Detection("20+ Glow Berries/Cave Vines (Y100+)", 0);
        if (detectSweetBerries.getValue() && sweetBerries >= 20) return new Detection("20+ Mature Sweet Berries", 5);
        return null;
    }

    private static boolean isFlower(Block block) {
        return block == Blocks.DANDELION || block == Blocks.POPPY || block == Blocks.BLUE_ORCHID
                || block == Blocks.ALLIUM || block == Blocks.AZURE_BLUET || block == Blocks.ORANGE_TULIP
                || block == Blocks.PINK_TULIP || block == Blocks.RED_TULIP || block == Blocks.WHITE_TULIP
                || block == Blocks.OXEYE_DAISY || block == Blocks.CORNFLOWER || block == Blocks.LILY_OF_THE_VALLEY
                || block == Blocks.WITHER_ROSE || block == Blocks.SUNFLOWER || block == Blocks.LILAC
                || block == Blocks.ROSE_BUSH || block == Blocks.PEONY;
    }

    private static boolean isCobbleLineBlock(Block block) {
        return block == Blocks.COBBLESTONE || block == Blocks.COBBLED_DEEPSLATE
                || block == Blocks.MOSSY_COBBLESTONE;
    }

    private static boolean isPiston(Block block) {
        return block == Blocks.PISTON || block == Blocks.STICKY_PISTON
                || block == Blocks.MOVING_PISTON || block == Blocks.PISTON_HEAD;
    }

    private void flag(ChunkPos pos, Detection detection) {
        if (mc.player != null) {
            ChunkPos playerChunk = mc.player.getChunkPos();
            int distance = Math.max(Math.abs(pos.x - playerChunk.x), Math.abs(pos.z - playerChunk.z));
            if (distance < detection.minDistanceChunks()) return;
        }
        ChunkPos overlay = pos;
        if (flaggedChunks.add(overlay.toLong())) {
            Hud.pushDetectionNotification("Chunk Found",
                    "X: " + (overlay.x * 16 + 8) + " Y: 63 Z: " + (overlay.z * 16 + 8),
                    Blocks.GRASS_BLOCK.asItem());
            if (chatNotifications.getValue() && mc.player != null) {
                mc.player.sendMessage(Text.literal("§e[Chunk Finder] §f" + detection.type()
                        + " detected"), false);
            }
        }
    }

    private record Detection(String type, int minDistanceChunks) {}

    private static final class LightStats {
        private int blockPackets;
        private int skyPackets;
        private int blockSections;
        private int skySections;

        private void record(int blockSections, int skySections) {
            blockPackets++;
            if (skySections > 0) skyPackets++;
            this.blockSections += blockSections;
            this.skySections += skySections;
        }
    }

    private void queueLoadedChunks(ChunkPos center) {
        int r = radius.getValue();
        for (int dx = -r; dx <= r; dx++) for (int dz = -r; dz <= r; dz++) {
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(center.x + dx, center.z + dz, false);
            if (chunk != null) queueChunk(chunk.getPos().toLong());
        }
    }

    private void queueChunk(long key) {
        ChunkPos pos = new ChunkPos(key);
        if (mc.player == null) return;
        ChunkPos center = mc.player.getChunkPos();
        if (Math.abs(pos.x - center.x) > radius.getValue() || Math.abs(pos.z - center.z) > radius.getValue()) return;
        if (flaggedChunks.contains(key)) return;
        synchronized (queueLock) { if (queued.add(key)) scanQueue.addLast(key); }
    }

    private void pruneOutside(ChunkPos center) {
        flaggedChunks.removeIf(key -> {
            ChunkPos p = new ChunkPos(key);
            return Math.abs(p.x - center.x) > radius.getValue() || Math.abs(p.z - center.z) > radius.getValue();
        });
    }

    private void clear() {
        flaggedChunks.clear();
        lightActivity.clear();
        synchronized (queueLock) { queued.clear(); scanQueue.clear(); }
        lastCenter = null;
        smartNextScan = 0L;
    }
}
