package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.setting.ModeSetting;
import com.zenya.utils.RenderUtils;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.LightType;
import net.minecraft.world.chunk.WorldChunk;

import java.awt.*;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class LightESP extends Module {
    private final ModeSetting scanMode = new ModeSetting("Scan Mode", "Optimized", "Optimized", "Normal");
    private final Setting<Integer> scanRadius = new Setting<>("Scan Radius", 8, 1, 16);
    private final Setting<Integer> minY = new Setting<>("Min Y", -63, -64, 320);
    private final Setting<Integer> maxY = new Setting<>("Max Y", -30, -64, 320);
    private final Setting<Integer> alpha = new Setting<>("Alpha", 80, 1, 255);
    private final Setting<Color> color = new Setting<>("Color", new Color(255, 255, 0, 255));

    private final Map<ChunkPos, List<LightBlock>> lightBlocks = new ConcurrentHashMap<>();
    private final ArrayDeque<ChunkPos> scanQueue = new ArrayDeque<>();
    private ChunkPos lastPlayerChunk;
    private int scanTimer;
    private String lastMode;
    private final Color[] colorCache = new Color[16];
    private int colorCacheKey = Integer.MIN_VALUE;

    public LightESP() {
        super("Light ESP", Category.RENDER);
        setDescription("Highlights block light sources in nearby loaded chunks for underground base finding.");
        addSetting(scanMode);
        addSetting(scanRadius);
        addSetting(minY);
        addSetting(maxY);
        addSetting(alpha);
        addSetting(color);
    }

    @Override
    public void onEnable() {
        lightBlocks.clear();
        scanTimer = 0;
        lastPlayerChunk = mc.player == null ? null : mc.player.getChunkPos();
        lastMode = scanMode.getValue();
        rebuildScanQueue();
    }

    @Override
    public void onDisable() {
        lightBlocks.clear();
        scanQueue.clear();
        lastPlayerChunk = null;
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) {
            lightBlocks.clear();
            return;
        }

        scanTimer++;
        ChunkPos currentChunk = mc.player.getChunkPos();
        boolean movedChunks = lastPlayerChunk == null || !lastPlayerChunk.equals(currentChunk);
        if (!scanMode.getValue().equals(lastMode)) {
            lightBlocks.clear();
            scanQueue.clear();
            scanTimer = 999;
            lastMode = scanMode.getValue();
        }
        if (scanMode.is("Normal")) {
            if (movedChunks || scanTimer >= 20) {
                scanAllNormal();
                lastPlayerChunk = currentChunk;
                scanTimer = 0;
            }
            return;
        }
        if (movedChunks || scanTimer >= 120 || scanQueue.isEmpty()) {
            rebuildScanQueue();
            lastPlayerChunk = currentChunk;
            scanTimer = 0;
        }
        // One chunk per tick keeps scans off the frame-time critical path.
        ChunkPos next = scanQueue.pollFirst();
        if (next != null) {
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(next.x, next.z, false);
            if (chunk != null) scanChunk(chunk, true);
        }
    }

    /** Original full-volume behavior retained for users who prefer completeness over frame time. */
    private void scanAllNormal() {
        ChunkPos center = mc.player.getChunkPos();
        int radius = scanRadius.getValue();
        for (int dx = -radius; dx <= radius; dx++) for (int dz = -radius; dz <= radius; dz++) {
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(center.x + dx, center.z + dz, false);
            if (chunk != null) scanChunk(chunk, false);
        }
        lightBlocks.keySet().removeIf(pos -> Math.abs(pos.x - center.x) > radius
                || Math.abs(pos.z - center.z) > radius);
    }

    private void rebuildScanQueue() {
        if (mc.world == null || mc.player == null) {
            return;
        }

        ChunkPos center = mc.player.getChunkPos();
        int radius = scanRadius.getValue();
        scanQueue.clear();
        for (int ring = 0; ring <= radius; ring++) {
            for (int dx = -ring; dx <= ring; dx++) for (int dz = -ring; dz <= ring; dz++) {
                if (Math.max(Math.abs(dx), Math.abs(dz)) == ring)
                    scanQueue.addLast(new ChunkPos(center.x + dx, center.z + dz));
            }
        }
        lightBlocks.keySet().removeIf(chunkPos ->
                Math.abs(chunkPos.x - center.x) > radius || Math.abs(chunkPos.z - center.z) > radius);
    }

    private void scanChunk(WorldChunk chunk, boolean optimized) {
        if (mc.world == null || chunk == null) {
            return;
        }

        ChunkPos chunkPos = chunk.getPos();
        int startX = chunkPos.getStartX();
        int startZ = chunkPos.getStartZ();
        int fromY = Math.min(minY.getValue(), maxY.getValue());
        int toY = Math.max(minY.getValue(), maxY.getValue());
        int worldBottom = mc.world.getBottomY();
        int worldTop = mc.world.getBottomY() + mc.world.getHeight() - 1;
        fromY = Math.max(fromY, worldBottom);
        toY = Math.min(toY, worldTop);

        List<LightBlock> found = new ArrayList<>();
        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int lx = 0; lx < 16; lx++) {
            for (int lz = 0; lz < 16; lz++) {
                for (int y = fromY; y <= toY; y++) {
                    pos.set(startX + lx, y, startZ + lz);
                    int lightLevel = mc.world.getLightLevel(LightType.BLOCK, pos);
                    // Render local light peaks instead of every propagated light voxel.
                    if (optimized ? lightLevel >= 4 && isLocalLightPeak(pos, lightLevel) : lightLevel > 0) {
                        found.add(new LightBlock(pos.toImmutable(), lightLevel));
                        if (optimized && found.size() >= 192) break;
                    }
                }
                if (optimized && found.size() >= 192) break;
            }
            if (optimized && found.size() >= 192) break;
        }

        if (found.isEmpty()) {
            lightBlocks.remove(chunkPos);
        } else {
            lightBlocks.put(chunkPos, found);
        }
    }

    private boolean isLocalLightPeak(BlockPos pos, int level) {
        return mc.world.getLightLevel(LightType.BLOCK, pos.up()) <= level
                && mc.world.getLightLevel(LightType.BLOCK, pos.down()) <= level
                && mc.world.getLightLevel(LightType.BLOCK, pos.north()) <= level
                && mc.world.getLightLevel(LightType.BLOCK, pos.south()) <= level
                && mc.world.getLightLevel(LightType.BLOCK, pos.east()) <= level
                && mc.world.getLightLevel(LightType.BLOCK, pos.west()) <= level;
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || lightBlocks.isEmpty()) {
            return;
        }

        Camera camera = RenderUtils.getCamera();
        if (camera == null) {
            return;
        }

        Vec3d camPos = RenderUtils.getCameraPos(camera);
        double maxDistanceSq = Math.pow(scanRadius.getValue() * 16.0 + 24.0, 2.0);
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        boolean rendered = false;
        for (List<LightBlock> blocks : lightBlocks.values()) {
            for (LightBlock block : blocks) {
                BlockPos pos = block.pos();
                if (mc.player.squaredDistanceTo(Vec3d.ofCenter(pos)) > maxDistanceSq) continue;
                double x = pos.getX() - camPos.x;
                double y = pos.getY() - camPos.y;
                double z = pos.getZ() - camPos.z;
                batch.renderFilledBox(x, y, z, x + 1.0, y + 1.0, z + 1.0, interpolateColor(block.lightLevel()));
                rendered = true;
            }
        }
        // The batch owns a pooled buffer, so it must always be released even when
        // nothing was drawn this frame.
        batch.flush();
    }

    private Color interpolateColor(int lightLevel) {
        int key = color.getValue().getRGB() * 31 + alpha.getValue();
        int index = Math.clamp(lightLevel, 0, 15);
        if (key != colorCacheKey) {
            java.util.Arrays.fill(colorCache, null);
            colorCacheKey = key;
        }
        if (colorCache[index] != null) return colorCache[index];
        float t = Math.max(0.0f, Math.min(1.0f, (lightLevel - 1) / 14.0f));
        Color target = color.getValue();
        int red = Math.round(19 + (target.getRed() - 19) * t);
        int green = Math.round(19 + (target.getGreen() - 19) * t);
        int blue = Math.round(50 + (target.getBlue() - 50) * t);
        return colorCache[index] = new Color(red, green, blue, Math.max(1, Math.min(255, alpha.getValue())));
    }

    private record LightBlock(BlockPos pos, int lightLevel) {
    }
}
