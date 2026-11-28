package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector4f;

public final class TracerRenderer {

    private static final int MAX_TRACERS;

    private static final float BASE_LINE_WIDTH;

    private static final float GLOW_LINE_WIDTH_MULTIPLIER;

    private static final float GLOW_ALPHA_FACTOR;

    private static final float MARKER_RADIUS;

    private static final float MARKER_GLOW_RADIUS_MULTIPLIER;

    private static final float MARKER_GLOW_ALPHA;

    private static final float CENTER_FADE_RADIUS;

    private static final float SCREEN_MARGIN;

    private static final float DISTANCE_FADE_END_FRACTION;

    private static final float MIN_CLIP_W;

    private static final float MIN_PROJECTED_W;

    private static final double[] worldXs;

    private static final double[] worldYs;

    private static final double[] worldZs;

    private static final int[] rgbColors;

    private static final float[] lineWidths;

    private static final float[] maxDistances;

    private static final Vector4f projectedPoint;

    private static int tracerCount;

    private TracerRenderer() {
    }

    public static void newFrame() {
        tracerCount = 0;
    }

    public static void add(double x, double y, double z, int color, float lineWidth, float maxDistance) {
        if (tracerCount < 1024 && color >>> 24 != 0 && Double.isFinite(x) && Double.isFinite(y) && Double.isFinite(z)) {
            worldXs[tracerCount] = x;
            worldYs[tracerCount] = y;
            worldZs[tracerCount] = z;
            rgbColors[tracerCount] = color;
            lineWidths[tracerCount] = lineWidth;
            maxDistances[tracerCount] = maxDistance;
            tracerCount++;
        }
    }

    public static boolean shouldRender(MinecraftClient client) {
        return tracerCount > 0 && WorldScreenProjection.isValid() && client.player != null && client.world != null && (client.currentScreen == null || client.currentScreen instanceof ChatScreen);
    }

    public static void render(NanoVGRenderer nanoVGRenderer, MinecraftClient client, float screenWidth, float screenHeight) {
        Vec3d cameraPos = WorldScreenProjection.cameraPosition();
        float centerX = screenWidth * 0.5F;
        float centerY = screenHeight * 0.5F;
        float projM00 = WorldScreenProjection.projectionM00();
        float projM11 = WorldScreenProjection.projectionM11();
        float invM00 = projM00 > 1.0E-6F ? 1.0F / projM00 : 0.0F;
        float invM11 = projM11 > 1.0E-6F ? 1.0F / projM11 : 0.0F;
        for (int tracerIndex = 0; tracerIndex < tracerCount; tracerIndex++) {
            double relX = worldXs[tracerIndex] - cameraPos.x;
            double relY = worldYs[tracerIndex] - cameraPos.y;
            double relZ = worldZs[tracerIndex] - cameraPos.z;
            float alpha = 1.0F;
            float maxDistance = maxDistances[tracerIndex];
            if (maxDistance > 0.0F) {
                double distance = Math.sqrt(relX * relX + relY * relY + relZ * relZ);
                if (distance >= maxDistance) {
                    continue;
                }
                double fadeStartDistance = maxDistance * 0.85F;
                if (distance > fadeStartDistance) {
                    alpha = (float) ((maxDistance - distance) / (maxDistance - fadeStartDistance));
                }
            }
            projectedPoint.set((float) relX, (float) relY, (float) relZ, 1.0F);
            projectedPoint.mul(WorldScreenProjection.viewMatrix());
            float viewX = projectedPoint.x();
            float viewY = projectedPoint.y();
            float viewZ = projectedPoint.z();
            projectedPoint.mul(WorldScreenProjection.projectionMatrix());
            float screenX = 0.0F;
            float screenY = 0.0F;
            boolean onScreen = false;
            if (projectedPoint.w() > 0.05F) {
                float invW = 1.0F / projectedPoint.w();
                float projectedX = (projectedPoint.x() * invW * 0.5F + 0.5F) * screenWidth;
                float projectedY = (1.0F - (projectedPoint.y() * invW * 0.5F + 0.5F)) * screenHeight;
                if (projectedX >= 8.0F && projectedX <= screenWidth - 8.0F && projectedY >= 8.0F && projectedY <= screenHeight - 8.0F) {
                    screenX = projectedX;
                    screenY = projectedY;
                    onScreen = true;
                }
            }
            if (!onScreen) {
                float dirX = projectedPoint.x() * screenWidth;
                float dirY = -projectedPoint.y() * screenHeight;
                float dirLength = (float) Math.sqrt(dirX * dirX + dirY * dirY);
                if (dirLength < 0.001F) {
                    dirX = 0.0F;
                    dirY = 1.0F;
                } else {
                    dirX /= dirLength;
                    dirY /= dirLength;
                }
                float edgeT = Float.MAX_VALUE;
                if (dirX > 0.0F) {
                    edgeT = Math.min(edgeT, (screenWidth - 8.0F - centerX) / dirX);
                } else if (dirX < 0.0F) {
                    edgeT = Math.min(edgeT, (8.0F - centerX) / dirX);
                }
                if (dirY > 0.0F) {
                    edgeT = Math.min(edgeT, (screenHeight - 8.0F - centerY) / dirY);
                } else if (dirY < 0.0F) {
                    edgeT = Math.min(edgeT, (8.0F - centerY) / dirY);
                }
                if (edgeT == Float.MAX_VALUE) {
                    continue;
                }
                screenX = centerX + dirX * edgeT;
                screenY = centerY + dirY * edgeT;
                float viewDepth = (float) Math.sqrt(viewX * viewX + viewY * viewY + viewZ * viewZ);
                if (viewDepth > 1.0E-4F && invM00 > 0.0F && invM11 > 0.0F) {
                    float depthCosine = Math.max(-1.0F, Math.min(1.0F, -viewZ / viewDepth));
                    float viewAngle = (float) Math.acos(depthCosine);
                    float ndcX = (screenX / screenWidth * 2.0F - 1.0F) * invM00;
                    float ndcY = (1.0F - screenY / screenHeight * 2.0F) * invM11;
                    float edgeAngle = (float) Math.atan(Math.sqrt(ndcX * ndcX + ndcY * ndcY));
                    float maxAngle = (float) Math.PI - edgeAngle;
                    if (maxAngle > 0.001F && viewAngle > edgeAngle) {
                        float curveFade = (float) Math.sqrt(Math.min(1.0F, (viewAngle - edgeAngle) / maxAngle));
                        float clipScale = 1.0F - curveFade * 0.95F;
                        screenX = centerX + dirX * edgeT * clipScale;
                        screenY = centerY + dirY * edgeT * clipScale;
                    }
                }
            }
            float clipX = screenX - centerX;
            float clipY = screenY - centerY;
            float clipDistance = (float) Math.sqrt(clipX * clipX + clipY * clipY);
            alpha *= Math.min(1.0F, Math.max(0.0F, clipDistance / 24.0F));
            int alphaByte = (int) ((rgbColors[tracerIndex] >>> 24) * alpha);
            if (alphaByte > 2) {
                int rgb = rgbColors[tracerIndex] & 16777215;
                int lineColor = alphaByte << 24 | rgb;
                int glowColor = (int) (alphaByte * 0.22F) << 24 | rgb;
                float lineWidth = 0.9F * lineWidths[tracerIndex];
                nanoVGRenderer.line(centerX, centerY, screenX, screenY, lineWidth * 2.5F, glowColor);
                nanoVGRenderer.line(centerX, centerY, screenX, screenY, lineWidth, lineColor);
                if (onScreen) {
                    float markerRadius = 1.8F * Math.max(1.0F, lineWidths[tracerIndex]);
                    nanoVGRenderer.circle(screenX, screenY, markerRadius * 2.0F, (int) (alphaByte * 0.2F) << 24 | rgb);
                    nanoVGRenderer.circle(screenX, screenY, markerRadius, lineColor);
                }
            }
        }
        tracerCount = 0;
    }

    static {
        MIN_PROJECTED_W = 0.05F;
        MIN_CLIP_W = 0.05F;
        DISTANCE_FADE_END_FRACTION = 0.15F;
        SCREEN_MARGIN = 8.0F;
        CENTER_FADE_RADIUS = 24.0F;
        MARKER_GLOW_ALPHA = 0.2F;
        MARKER_GLOW_RADIUS_MULTIPLIER = 2.0F;
        MARKER_RADIUS = 1.8F;
        GLOW_ALPHA_FACTOR = 0.22F;
        GLOW_LINE_WIDTH_MULTIPLIER = 2.5F;
        BASE_LINE_WIDTH = 0.9F;
        MAX_TRACERS = 1024;
        worldXs = new double[1024];
        worldYs = new double[1024];
        worldZs = new double[1024];
        rgbColors = new int[1024];
        lineWidths = new float[1024];
        maxDistances = new float[1024];
        projectedPoint = new Vector4f();
    }
}
