package com.zenya.module.modules.smps;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;

import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Conservative deepslate-change detector. It never treats a chunk snapshot
 * or a single block packet as proof of player placement; it only raises a
 * confidence score when a change is correlated with a local player action.
 */
public final class DeepslateDetector extends Module {
    private static final int DEFAULT_RADIUS = 16;
    private static final int SCAN_CHUNKS_PER_TICK = 2;
    private static final int ACTION_WINDOW_TICKS = 8;
    private static final double ACTION_RANGE_SQ = 9.0D;
    private static final int OVERLAY_Y = 63;

    private final Setting<Integer> radius = new Setting<>("Radius (Chunks)", DEFAULT_RADIUS, 1, 32);
    private final Setting<Integer> minConfidence = new Setting<>("Minimum Confidence", 26, 0, 100);
    private final Setting<Integer> opacity = new Setting<>("Overlay Opacity", 180, 20, 255);
    private final Setting<Boolean> trackRelated = new Setting<>("Related Underground Blocks", true);
    private final Setting<Boolean> baseDetection = new Setting<>("Base Candidate Detection", true);
    private final Setting<Boolean> heatmap = new Setting<>("Modification Heatmap", true);
    private final Setting<Integer> baseMinScore = new Setting<>("Base Minimum Score", 41, 0, 100);
    private final Setting<Boolean> seedBaseline = new Setting<>("Seed Baseline (Supporting)", true);
    private final Setting<String> manualSeed = new Setting<>("DonutSMP Seed", "6608149111735331168");
    private final Setting<String> seedAlias = new Setting<>("Seed Alias", "Neon (2424310)");
    private final Setting<Boolean> debug = new Setting<>("Debug Logging", false);

    private final Map<Long, ChunkSnapshot> chunks = new ConcurrentHashMap<>();
    private final Map<Long, Finding> findings = new ConcurrentHashMap<>();
    private final Map<Long, ChunkStats> chunkStats = new ConcurrentHashMap<>();
    private final ArrayDeque<Long> scanQueue = new ArrayDeque<>();
    private final Set<Long> queued = new HashSet<>();
    private final Object queueLock = new Object();
    private volatile int tick;
    private volatile BlockPos lastActionPos;
    private volatile int lastActionTick;

    public DeepslateDetector() {
        super("Deepslate Detector", Category.SMPS);
        setDescription("Tracks suspicious deepslate changes with conservative confidence scoring.");
        addSetting(radius);
        addSetting(minConfidence);
        addSetting(opacity);
        addSetting(trackRelated);
        addSetting(baseDetection);
        addSetting(heatmap);
        addSetting(baseMinScore);
        addSetting(seedBaseline);
        addSetting(manualSeed);
        addSetting(seedAlias);
        addSetting(debug);
    }

    @Override
    public void onEnable() {
        clear();
        queueLoadedChunks();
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
        tick++;
        queueLoadedChunks();
        for (int i = 0; i < SCAN_CHUNKS_PER_TICK; i++) {
            Long key;
            synchronized (queueLock) {
                key = scanQueue.pollFirst();
                if (key != null) queued.remove(key);
            }
            if (key == null) break;
            int cx = ChunkPos.getPackedX(key);
            int cz = ChunkPos.getPackedZ(key);
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(cx, cz, false);
            if (chunk != null) scanChunk(chunk);
        }
        pruneOutsideRadius();
    }

    @Override
    public void onPacketReceive(Packet<?> packet) {
        if (mc.world == null) return;
        if (packet instanceof ChunkDataS2CPacket chunk) {
            queueChunk(ChunkPos.toLong(chunk.getChunkX(), chunk.getChunkZ()));
        } else if (packet instanceof ChunkDeltaUpdateS2CPacket delta) {
            delta.visitUpdates((pos, state) -> recordChange(pos, state));
        } else if (packet instanceof BlockUpdateS2CPacket update) {
            recordChange(update.getPos(), update.getState());
        }
    }

    @Override
    public boolean onPacketSend(Packet<?> packet) {
        if (packet instanceof PlayerActionC2SPacket action) {
            lastActionPos = action.getPos().toImmutable();
            lastActionTick = tick;
        }
        return false;
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || findings.isEmpty()) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        ChunkPos center = mc.player.getChunkPos();
        int range = radius.getValue();
        Vec3d cam = RenderUtils.getCameraPos(camera);
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        int alpha = opacity.getValue();
        Set<Long> renderedChunks = new HashSet<>();
        for (Finding finding : findings.values()) {
            if (finding.confidence < minConfidence.getValue()) continue;
            ChunkPos chunk = new ChunkPos(finding.pos);
            if (Math.abs(chunk.x - center.x) > range || Math.abs(chunk.z - center.z) > range) continue;
            if (!isLoaded(chunk)) continue;
            if (!renderedChunks.add(chunk.toLong())) continue;
            ChunkStats stats = chunkStats.get(chunk.toLong());
            int score = baseScore(stats, finding.confidence);
            if (baseDetection.getValue() && score < baseMinScore.getValue()) continue;
            Color color = heatmap.getValue() ? confidenceColor(score, alpha)
                    : confidenceColor(finding.confidence, alpha);
            double x = chunk.getStartX() - cam.x;
            double z = chunk.getStartZ() - cam.z;
            double y = OVERLAY_Y - cam.y;
            // Thin, one-pixel-style chunk footprint at Y=63.
            batch.renderOutlineBox(x + 0.03D, y, z + 0.03D,
                    x + 15.97D, y + 0.08D, z + 15.97D, color);
        }
        batch.flush();
    }

    private void scanChunk(WorldChunk chunk) {
        long key = chunk.getPos().toLong();
        Set<BlockPos> deepslate = new HashSet<>();
        int containers = 0;
        int bottom = Math.max(mc.world.getBottomY(), 0);
        int top = Math.min(mc.world.getTopYInclusive(), OVERLAY_Y);
        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int x = 0; x < 16; x++) {
            for (int z = 0; z < 16; z++) {
                for (int y = bottom; y <= top; y++) {
                    pos.set(chunk.getPos().getStartX() + x, y, chunk.getPos().getStartZ() + z);
                    Block block = chunk.getBlockState(pos).getBlock();
                    if (isDeepslate(block)) deepslate.add(pos.toImmutable());
                    if (isContainer(block)) containers++;
                }
            }
        }
        chunks.put(key, new ChunkSnapshot(deepslate));
        chunkStats.computeIfAbsent(key, ignored -> new ChunkStats()).containers = containers;
        if (debug.getValue()) log("initialized chunk " + chunk.getPos() + " deepslate=" + deepslate.size());
    }

    private void recordChange(BlockPos pos, BlockState newState) {
        if (pos == null || newState == null || mc.world == null) return;
        ChunkPos chunk = new ChunkPos(pos);
        if (!isWithinRadius(chunk)) return;
        long chunkKey = chunk.toLong();
        ChunkSnapshot snapshot = chunks.get(chunkKey);
        BlockState oldState = mc.world.getBlockState(pos);
        boolean wasKnownDeepslate = snapshot != null && snapshot.deepslate.contains(pos);
        if (!isMonitored(oldState.getBlock()) && !isMonitored(newState.getBlock())) return;
        if (oldState.isOf(newState.getBlock()) && wasKnownDeepslate == isDeepslate(newState.getBlock())) return;

        int score = 20; // changed after a snapshot exists: supporting evidence only
        List<String> evidence = new ArrayList<>();
        evidence.add("deepslate-related state transition after initialization");
        if (lastActionPos != null && tick - lastActionTick <= ACTION_WINDOW_TICKS
                && lastActionPos.getSquaredDistance(pos) <= ACTION_RANGE_SQ) {
            score += 35;
            evidence.add("correlated player action");
        }
        long findingKey = pos.asLong();
        Finding previous = findings.get(findingKey);
        if (previous != null) {
            score += 11;
            evidence.add("repeated modification history");
        }
        score = Math.max(0, Math.min(100, score));
        findings.put(findingKey, new Finding(pos.toImmutable(), score, oldState, newState, tick, List.copyOf(evidence)));
        chunkStats.computeIfAbsent(chunkKey, ignored -> new ChunkStats()).modifications++;
        if (snapshot != null) {
            if (isDeepslate(newState.getBlock())) snapshot.deepslate.add(pos.toImmutable());
            else snapshot.deepslate.remove(pos);
        }
        if (debug.getValue()) log("deepslate " + pos + " confidence=" + score + " evidence=" + evidence);
    }

    private void queueLoadedChunks() {
        if (mc.world == null || mc.player == null) return;
        ChunkPos center = mc.player.getChunkPos();
        int range = radius.getValue();
        for (int x = center.x - range; x <= center.x + range; x++) {
            for (int z = center.z - range; z <= center.z + range; z++) {
                if (mc.world.getChunkManager().getWorldChunk(x, z, false) != null) queueChunk(ChunkPos.toLong(x, z));
            }
        }
    }

    private void queueChunk(long key) {
        if (chunks.containsKey(key)) return;
        synchronized (queueLock) {
            if (queued.add(key)) scanQueue.addLast(key);
        }
    }

    private void pruneOutsideRadius() {
        if (mc.player == null) return;
        ChunkPos center = mc.player.getChunkPos();
        int range = radius.getValue() + 1;
        chunks.keySet().removeIf(key -> Math.abs(ChunkPos.getPackedX(key) - center.x) > range
                || Math.abs(ChunkPos.getPackedZ(key) - center.z) > range
                || mc.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key), false) == null);
        findings.entrySet().removeIf(entry -> {
            ChunkPos pos = new ChunkPos(entry.getValue().pos);
            return Math.abs(pos.x - center.x) > range || Math.abs(pos.z - center.z) > range
                    || mc.world.getChunkManager().getWorldChunk(pos.x, pos.z, false) == null;
        });
    }

    private boolean isLoaded(ChunkPos pos) {
        return mc.world.getChunkManager().getWorldChunk(pos.x, pos.z, false) != null;
    }

    private boolean isWithinRadius(ChunkPos pos) {
        if (mc.player == null) return false;
        ChunkPos center = mc.player.getChunkPos();
        return Math.abs(pos.x - center.x) <= radius.getValue() && Math.abs(pos.z - center.z) <= radius.getValue();
    }

    private static boolean isDeepslate(Block block) {
        return block == Blocks.DEEPSLATE || block == Blocks.COBBLED_DEEPSLATE
                || Registries.BLOCK.getId(block).getPath().contains("deepslate");
    }

    private boolean isMonitored(Block block) {
        if (isDeepslate(block)) return true;
        if (!trackRelated.getValue()) return false;
        String path = Registries.BLOCK.getId(block).getPath();
        return block == Blocks.STONE || block == Blocks.TUFF || block == Blocks.CALCITE
                || block == Blocks.BEDROCK || block == Blocks.OBSIDIAN || block == Blocks.CRYING_OBSIDIAN
                || path.contains("ore") || block == Blocks.ANCIENT_DEBRIS;
    }

    private static Color confidenceColor(int confidence, int alpha) {
        if (confidence >= 86) return new Color(255, 55, 55, alpha);
        if (confidence >= 61) return new Color(255, 150, 30, alpha);
        if (confidence >= 26) return new Color(255, 220, 55, alpha);
        return new Color(100, 210, 120, alpha);
    }

    private static int baseScore(ChunkStats stats, int findingConfidence) {
        if (stats == null) return findingConfidence;
        int score = findingConfidence + Math.min(35, stats.modifications * 7)
                + Math.min(25, stats.containers * 3);
        return Math.max(0, Math.min(100, score));
    }

    private static boolean isContainer(Block block) {
        String path = Registries.BLOCK.getId(block).getPath();
        return path.contains("chest") || path.contains("barrel") || path.contains("shulker")
                || path.contains("furnace") || path.contains("hopper") || path.contains("dropper")
                || path.contains("dispenser") || path.contains("crafting_table") || path.contains("anvil");
    }

    private void clear() {
        chunks.clear();
        findings.clear();
        chunkStats.clear();
        synchronized (queueLock) {
            scanQueue.clear();
            queued.clear();
        }
        lastActionPos = null;
        tick = 0;
    }

    private void log(String message) {
        com.zenya.ZenyaClient.LOGGER.info("[Deepslate Detector] {}", message);
    }

    private static final class ChunkSnapshot {
        private final Set<BlockPos> deepslate;

        private ChunkSnapshot(Set<BlockPos> deepslate) {
            this.deepslate = ConcurrentHashMap.newKeySet();
            this.deepslate.addAll(deepslate);
        }
    }

    private static final class ChunkStats {
        private int modifications;
        private int containers;
    }

    private record Finding(BlockPos pos, int confidence, BlockState previous, BlockState current,
                           int tick, List<String> evidence) {
    }
}
