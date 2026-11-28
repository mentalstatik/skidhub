package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

public final class SusChunkRenderer {

    private static final float fadeInSeconds;

    private static final float fadeOutSeconds;

    private static final float positionSmoothingSpeed;

    private static final Map<Long, ChunkHighlightAnimation> chunkAnimations;

    private static final Map<Long, ChunkZoneAnimation> zoneAnimations;

    private static long lastFrameTimeNanos;

    private SusChunkRenderer() {
    }

    public static void reset() {
        chunkAnimations.clear();
        zoneAnimations.clear();
    }

    public static String debugState() {
        StringBuilder builder = new StringBuilder();
        for (Entry entry : chunkAnimations.entrySet()) {
            ChunkHighlightAnimation chunkHighlightAnimation = (ChunkHighlightAnimation) entry.getValue();
            builder.append(new ChunkPos((Long) entry.getKey())).append("{a=").append(chunkHighlightAnimation.visibility).append(",t=").append(chunkHighlightAnimation.confidence).append(",f=").append(chunkHighlightAnimation.present).append("} ");
        }
        for (Entry zoneEntry : zoneAnimations.entrySet()) {
            ChunkZoneAnimation chunkZoneAnimation = (ChunkZoneAnimation) zoneEntry.getValue();
            builder.append("zone").append(new ChunkPos((Long) zoneEntry.getKey())).append("{a=").append(chunkZoneAnimation.visibility).append(",s=").append(chunkZoneAnimation.currentSize).append(",f=").append(chunkZoneAnimation.present).append("} ");
        }
        return builder.toString();
    }

    public static void render(Immediate immediate, MatrixStack context, Vec3d pos, SusChunkFinder susChunkFinder) {
        SuspiciousChunkScanner suspiciousChunkScanner = susChunkFinder.scanner;
        double renderY = susChunkFinder.renderY.get();
        int color = SixSevenClient.themes().current().accent();
        float fillOpacity = susChunkFinder.fillOpacity.getFloat() / 255.0F;
        float outlineOpacity = susChunkFinder.outlineOpacity.getFloat() / 255.0F;
        boolean showOutline = susChunkFinder.outline.get();
        boolean smartMode = susChunkFinder.smartMode.get();
        int threshold = suspiciousChunkScanner.threshold();
        updateTargets(suspiciousChunkScanner, smartMode, threshold);
        float frameSeconds = frameDelta();
        float smoothing = 1.0F - (float) Math.exp(-frameSeconds * 7.0F);
        Iterator chunkIterator = chunkAnimations.entrySet().iterator();
        while (chunkIterator.hasNext()) {
            Entry entry = (Entry) chunkIterator.next();
            ChunkHighlightAnimation animation = (ChunkHighlightAnimation) entry.getValue();
            animation.visibility = animation.visibility + (animation.present ? frameSeconds / 0.3F : -frameSeconds / 0.45F);
            animation.visibility = Math.clamp(animation.visibility, 0.0F, 1.0F);
            if (!animation.present && animation.visibility <= 0.0F) {
                chunkIterator.remove();
            } else {
                double chunkMinX = ChunkPos.getPackedX((Long) entry.getKey()) * 16.0;
                double chunkMinZ = ChunkPos.getPackedZ((Long) entry.getKey()) * 16.0;
                drawQuad(immediate, context, pos, chunkMinX, chunkMinZ, chunkMinX + 16.0, chunkMinZ + 16.0, renderY, color, fillOpacity * animation.confidence * animation.visibility, showOutline ? outlineOpacity * animation.visibility : 0.0F);
            }
        }
        Iterator zoneIterator = zoneAnimations.entrySet().iterator();
        while (zoneIterator.hasNext()) {
            ChunkZoneAnimation zoneAnimation = (ChunkZoneAnimation) ((Entry) zoneIterator.next()).getValue();
            zoneAnimation.visibility = zoneAnimation.visibility + (zoneAnimation.present ? frameSeconds / 0.3F : -frameSeconds / 0.45F);
            zoneAnimation.visibility = Math.clamp(zoneAnimation.visibility, 0.0F, 1.0F);
            if (!zoneAnimation.present && zoneAnimation.visibility <= 0.0F) {
                zoneIterator.remove();
            } else {
                zoneAnimation.currentX = zoneAnimation.currentX + (zoneAnimation.targetX - zoneAnimation.currentX) * smoothing;
                zoneAnimation.currentZ = zoneAnimation.currentZ + (zoneAnimation.targetZ - zoneAnimation.currentZ) * smoothing;
                zoneAnimation.currentSize = zoneAnimation.currentSize + (zoneAnimation.targetSize - zoneAnimation.currentSize) * smoothing;
                double halfSize = zoneAnimation.currentSize / 2.0;
                drawQuad(immediate, context, pos, zoneAnimation.currentX - halfSize, zoneAnimation.currentZ - halfSize, zoneAnimation.currentX + halfSize, zoneAnimation.currentZ + halfSize, renderY, color, fillOpacity * zoneAnimation.confidence * zoneAnimation.visibility, showOutline ? outlineOpacity * zoneAnimation.visibility : 0.0F);
                if (susChunkFinder.centroidMarker.get()) {
                    FlatWorldRenderUtil.marker(immediate, context, pos, zoneAnimation.currentX, zoneAnimation.currentZ, renderY + 0.05, 2.0, ArgbColorMath.withAlpha(color, 0.95F * zoneAnimation.visibility));
                }
            }
        }
        FlatWorldRenderUtil.flush(immediate);
    }

    private static void drawQuad(Immediate immediate, MatrixStack context, Vec3d pos, double minX, double minZ, double maxX, double maxZ, double y, int color, float fillAlpha, float outlineAlpha) {
        FlatWorldRenderUtil.fillQuad(immediate, context, pos, minX, minZ, maxX, maxZ, y, ArgbColorMath.withAlpha(color, fillAlpha));
        if (outlineAlpha > 0.004F) {
            int edgeColor = ArgbColorMath.withAlpha(color, outlineAlpha);
            FlatWorldRenderUtil.edge(immediate, context, pos, minX, minZ, maxX, minZ, y, edgeColor, 2.5F);
            FlatWorldRenderUtil.edge(immediate, context, pos, minX, maxZ, maxX, maxZ, y, edgeColor, 2.5F);
            FlatWorldRenderUtil.edge(immediate, context, pos, minX, minZ, minX, maxZ, y, edgeColor, 2.5F);
            FlatWorldRenderUtil.edge(immediate, context, pos, maxX, minZ, maxX, maxZ, y, edgeColor, 2.5F);
        }
    }

    private static void updateTargets(SuspiciousChunkScanner scanner, boolean smartMode, int threshold) {
        for (ChunkHighlightAnimation animation : chunkAnimations.values()) {
            animation.present = false;
        }
        for (ChunkZoneAnimation zoneAnimation : zoneAnimations.values()) {
            zoneAnimation.present = false;
        }
        if (smartMode) {
            for (SuspiciousZone suspiciousZone : scanner.zones()) {
                if (suspiciousZone.members().size() == 1) {
                    long chunkKey = suspiciousZone.members().iterator().next();
                    ChunkHighlightAnimation animation = chunkAnimations.computeIfAbsent(chunkKey, key -> new ChunkHighlightAnimation());
                    animation.present = true;
                    animation.confidence = confidence(suspiciousZone.maxScore(), threshold);
                } else {
                    long zoneKey = Long.MAX_VALUE;
                    for (long member : suspiciousZone.members()) {
                        zoneKey = Math.min(zoneKey, member);
                    }
                    ChunkZoneAnimation zoneAnimation = zoneAnimations.get(zoneKey);
                    if (zoneAnimation == null) {
                        zoneAnimation = new ChunkZoneAnimation(suspiciousZone.centroidX(), suspiciousZone.centroidZ());
                        zoneAnimations.put(zoneKey, zoneAnimation);
                    }
                    zoneAnimation.present = true;
                    zoneAnimation.targetX = suspiciousZone.centroidX();
                    zoneAnimation.targetZ = suspiciousZone.centroidZ();
                    zoneAnimation.targetSize = Math.min(48.0F, 16.0F + (suspiciousZone.members().size() - 1) * 8.0F);
                    zoneAnimation.confidence = confidence(suspiciousZone.maxScore(), threshold);
                }
            }
        } else {
            for (ScoredChunk scoredChunk : scanner.flags()) {
                ChunkHighlightAnimation animation = chunkAnimations.computeIfAbsent(scoredChunk.chunkKey(), key -> new ChunkHighlightAnimation());
                animation.present = true;
                animation.confidence = 1.0F;
            }
        }
    }

    private static float confidence(double score, int threshold) {
        if (threshold <= 0) {
            return 1.0F;
        }
        float normalized = (float) ((score - threshold) / (threshold * 2.0));
        return 0.55F + 0.45F * Math.clamp(normalized, 0.0F, 1.0F);
    }

    private static float frameDelta() {
        long timestamp = System.nanoTime();
        float elapsed = lastFrameTimeNanos == 0L ? 0.016F : (float) (timestamp - lastFrameTimeNanos) / 1.0E9F;
        lastFrameTimeNanos = timestamp;
        return Math.min(elapsed, 0.1F);
    }

    static {
        positionSmoothingSpeed = 7.0F;
        fadeOutSeconds = 0.45F;
        fadeInSeconds = 0.3F;
        chunkAnimations = new HashMap<>();
        zoneAnimations = new HashMap<>();
    }
}
