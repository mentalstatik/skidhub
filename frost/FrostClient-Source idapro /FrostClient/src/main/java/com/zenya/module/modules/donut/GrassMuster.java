package com.zenya.module.modules.donut;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.common.ClientModuleTools;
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
import net.minecraft.world.chunk.WorldChunk;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * GrassMuster — detects chunks with abnormally high counts of tall grass.
 * <p>
 * Tall grass naturally generates sparse and random. A chunk containing
 * 120–150+ tall grass blocks is a strong indicator that the area
 * was not reset after player activity — classic sign of a nearby base.
 * <p>
 * Visualisation: flat 1-block-thick slabs at surface level per flagged chunk.
 * Colour scales from deep blue → bright blue → cyan-white (heatmap).
 */
public final class GrassMuster extends Module {
    // ── Settings ─────────────────────────────────────────────────────────────
    private final Setting<Integer> scanRadius = new Setting<>("Scan Radius", 8, 1, 32);
    private final Setting<Integer> minGrass = new Setting<>("Min Grass", 140, 130, 150);
    private final Setting<Integer> sensitivity = new Setting<>("Sensitivity", 5, 1, 20);
    private final Setting<Boolean> fillChunks = new Setting<>("Fill Chunks", true);
    private final Setting<Boolean> chatNotify = new Setting<>("Chat Alert", false);

    // ── State ─────────────────────────────────────────────────────────────────
    /**
     * chunk → count of tall grass blocks found
     */
    private final Map<ChunkPos, Integer> chunkScores = new ConcurrentHashMap<>();
    private final Set<ChunkPos> scanned = ConcurrentHashMap.newKeySet();
    private final List<ChunkPos> queue = new ArrayList<>();
    private int queueCursor = 0;
    private int tickCounter = 0;

    public GrassMuster() {
        super("Grass Muster", Category.DONUT);
        setDescription("Marks chunks with abnormally dense tall grass — typical base surroundings.");
        addSetting(scanRadius);
        addSetting(minGrass);
        addSetting(sensitivity);
        addSetting(fillChunks);
        addSetting(chatNotify);
    }

    // ── Lifecycle ─────────────────────────────────────────────────────────────

    private static boolean isTallGrass(Block block) {
        return block == Blocks.TALL_GRASS
                || block == Blocks.SHORT_GRASS
                || block == Blocks.FERN
                || block == Blocks.LARGE_FERN;
    }

    private static Color heatmapColor(double t, int baseAlpha) {
        int r = (int) (10 + t * 150);
        int g = (int) (10 + t * 210);
        int b = (int) (60 + t * 195);
        r = Math.min(255, r);
        g = Math.min(255, g);
        b = Math.min(255, b);
        int a = (int) (baseAlpha * (0.5 + 0.5 * t));
        return new Color(r, g, b, Math.min(255, a));
    }

    @Override
    public void onEnable() {
        clear();
    }

    @Override
    public void onDisable() {
        clear();
    }

    // ── Tick ──────────────────────────────────────────────────────────────────

    @Override
    public void onWorldChange() {
        clear();
    }

    // ── Scanning ──────────────────────────────────────────────────────────────

    private void clear() {
        chunkScores.clear();
        scanned.clear();
        queue.clear();
        queueCursor = 0;
        tickCounter = 0;
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) return;

        // Rebuild scan queue every 200 ticks or when empty
        if (++tickCounter >= 200 || queue.isEmpty()) {
            tickCounter = 0;
            queue.clear();
            queueCursor = 0;
            ChunkPos center = mc.player.getChunkPos();
            int r = scanRadius.getValue();
            for (int cx = center.x - r; cx <= center.x + r; cx++) {
                for (int cz = center.z - r; cz <= center.z + r; cz++) {
                    ChunkPos cp = new ChunkPos(cx, cz);
                    if (!scanned.contains(cp)) queue.add(cp);
                }
            }
            // Prune distant results
            int maxR = r + 3;
            scanned.removeIf(cp -> Math.abs(cp.x - center.x) > maxR || Math.abs(cp.z - center.z) > maxR);
            chunkScores.keySet().removeIf(cp -> Math.abs(cp.x - center.x) > maxR || Math.abs(cp.z - center.z) > maxR);
        }

        // Scan a few chunks per tick based on sensitivity
        int chunksPerTick = Math.max(1, sensitivity.getValue() / 4);
        while (chunksPerTick-- > 0 && queueCursor < queue.size()) {
            ChunkPos cp = queue.get(queueCursor++);
            if (!scanned.add(cp)) continue;
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(cp.x, cp.z, false);
            if (chunk != null) scanChunk(chunk, cp);
        }
    }

    // ── Render ────────────────────────────────────────────────────────────────

    private void scanChunk(WorldChunk chunk, ChunkPos cp) {
        if (mc.world == null) return;
        int count = 0;
        BlockPos.Mutable pos = new BlockPos.Mutable();
        int bottom = mc.world.getBottomY();
        int top = mc.world.getTopYInclusive();

        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                for (int y = bottom; y <= top; y++) {
                    pos.set(cp.getStartX() + lx, y, cp.getStartZ() + lz);
                    BlockState state = chunk.getBlockState(pos);
                    if (isTallGrass(state.getBlock())) count++;
                }
            }
        }

        int min = minGrass.getValue();
        if (count >= min) {
            chunkScores.put(cp, count);
            if (chatNotify.getValue()) {
                ClientModuleTools.chat("Grass Muster",
                        "Flagged chunk " + cp.x + "," + cp.z + " — " + count + " tall grass");
            }
        } else {
            chunkScores.remove(cp);
        }
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || chunkScores.isEmpty()) return;

        Camera cam = RenderUtils.getCamera();
        if (cam == null) return;
        Vec3d camPos = RenderUtils.getCameraPos(cam);

        // A stream per frame over every tracked chunk is pure garbage; the same
        // maximum comes out of a plain loop with no allocation.
        int maxScore = minGrass.getValue();
        for (int value : chunkScores.values()) if (value > maxScore) maxScore = value;
        int min = minGrass.getValue();

        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        boolean rendered = false;

        // 5 chunks wide overlay = 2 chunks radius from the center of the chunk
        double halfWidth = (5.0 * 16.0) / 2.0;

        for (Map.Entry<ChunkPos, Integer> entry : chunkScores.entrySet()) {
            ChunkPos cp = entry.getKey();
            int score = entry.getValue();
            if (score < min) continue;

            double t = Math.min(1.0, (double) (score - min) / Math.max(1, maxScore - min));

            // Semi-translucent green scaling with density
            int greenAlpha = (int) (100 + t * 60);
            Color fill = new Color(0, 200, 50, greenAlpha);
            Color outline = new Color(0, 240, 70, 200);

            double centerX = cp.getStartX() + 8.0;
            double centerZ = cp.getStartZ() + 8.0;

            double x1 = centerX - halfWidth - camPos.x;
            double z1 = centerZ - halfWidth - camPos.z;
            double x2 = centerX + halfWidth - camPos.x;
            double z2 = centerZ + halfWidth - camPos.z;

            // Surface Y — sample the centre of the chunk
            double surfY = ClientModuleTools.surfaceY(cp.getCenterX(), cp.getCenterZ()) - camPos.y;
            double y1 = surfY + 0.02;
            double y2 = surfY + 1.02;

            if (fillChunks.getValue()) {
                batch.renderFilledBox(x1, y1, z1, x2, y2, z2, fill);
            }
            batch.renderOutlineBox(x1, y1, z1, x2, y2, z2, outline);
            rendered = true;
        }

        // The batch owns a pooled buffer, so it must always be released even when
        // nothing was drawn this frame.
        batch.flush();
    }
}
