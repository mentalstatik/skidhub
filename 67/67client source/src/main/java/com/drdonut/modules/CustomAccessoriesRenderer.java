package com.drdonut.modules;

import com.drdonut.mixin.RenderPipelinesAccessor;
import com.drdonut.mixin.RenderTypeInvoker;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import java.nio.charset.StandardCharsets;
import java.util.Deque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class CustomAccessoriesRenderer {

    private static final Identifier BRAND_TEXTURE;

    private static final float CAPE_WIDTH;

    private static final float CAPE_LENGTH;

    private static final RenderPipeline CAPE_FILL_PIPELINE;

    private static final RenderLayer CAPE_FILL_RENDER_TYPE;

    private CustomAccessoriesRenderer() {
    }

    public static void render(Immediate immediate, MatrixStack context, Vec3d pos, CustomAccessories customAccessories) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = client.player;
        if (player != null && client.world != null) {
            boolean hideInFirstPerson = client.options.getPerspective().isFirstPerson() && !customAccessories.firstPerson.get();
            float tickProgress = client.getRenderTickCounter().getTickProgress(false);
            double playerX = MathHelper.lerp(tickProgress, player.lastX, player.getX());
            double playerY = MathHelper.lerp(tickProgress, player.lastY, player.getY());
            double playerZ = MathHelper.lerp(tickProgress, player.lastZ, player.getZ());
            float bodyYaw = MathHelper.lerpAngleDegrees(tickProgress, player.lastBodyYaw, player.bodyYaw);
            float playerHeight = player.getHeight();
            float movementSpeed = (float) Math.hypot(player.getX() - player.lastX, player.getZ() - player.lastZ);
            long timestamp = System.nanoTime();
            float timeSeconds = (float) (timestamp % 1000000000000L) / 1.0E9F;
            int themeRgb = customAccessories.currentRgb();
            float glowStrength = customAccessories.glowStrength();
            Camera camera = client.gameRenderer.getCamera();
            Vector3f facing = new Vector3f(camera.getHorizontalPlane());
            Vector3f right = new Vector3f();
            facing.cross(new Vector3f(0.0F, 1.0F, 0.0F), right);
            if (right.lengthSquared() < 1.0E-6F) {
                right.set(1.0F, 0.0F, 0.0F);
            }
            right.normalize();
            Vector3f up = new Vector3f();
            right.cross(facing, up);
            up.normalize();
            Entry matrixEntry = context.peek();
            boolean capeEnabled = customAccessories.cape.get() && !hideInFirstPerson;
            boolean capeBranded = capeEnabled && customAccessories.capeStyle.is("67");
            float[] capeX = null;
            float[] capeY = null;
            float[] capeZ = null;
            if (capeEnabled) {
                int capeVertexCount = 80;
                capeX = new float[capeVertexCount];
                capeY = new float[capeVertexCount];
                capeZ = new float[capeVertexCount];
                buildCape(capeX, capeY, capeZ, playerX, playerY, playerZ, playerHeight, bodyYaw, movementSpeed, timeSeconds, customAccessories.capePhysics.get(), pos);
            }
            VertexConsumer lineConsumer = immediate.getBuffer(FlatWorldRenderUtil.FLAT_LINES_RENDER_TYPE);
            if (!hideInFirstPerson && customAccessories.trail.get() && customAccessories.trailStyle.is("Echo")) {
                renderTrailEcho(lineConsumer, matrixEntry, pos, customAccessories, timestamp, themeRgb);
            }
            if (customAccessories.aura.get() && customAccessories.auraStyle.is("Ring")) {
                renderAuraRing(lineConsumer, matrixEntry, pos, playerX, playerY, playerZ, timeSeconds, themeRgb, glowStrength);
            }
            if (capeEnabled && !capeBranded) {
                VertexConsumer capeConsumer = immediate.getBuffer(CAPE_FILL_RENDER_TYPE);
                fillCape(capeConsumer, matrixEntry, capeX, capeY, capeZ, customAccessories.capeStyle.get(), timeSeconds, themeRgb);
                immediate.draw(CAPE_FILL_RENDER_TYPE);
            }
            VertexConsumer fillConsumer = immediate.getBuffer(FlatWorldRenderUtil.FLAT_FILL_RENDER_TYPE);
            if (!hideInFirstPerson && customAccessories.trail.get() && customAccessories.trailStyle.is("Ribbon")) {
                renderTrailRibbon(fillConsumer, matrixEntry, pos, right, customAccessories, timestamp, themeRgb, glowStrength);
            }
            if (!hideInFirstPerson && customAccessories.trail.get() && customAccessories.trailStyle.is("Sparkle")) {
                renderTrailSparkle(fillConsumer, matrixEntry, pos, right, up, customAccessories, timestamp, themeRgb, glowStrength);
            }
            if (customAccessories.aura.get() && customAccessories.auraStyle.is("Orbit")) {
                renderAuraOrbit(fillConsumer, matrixEntry, pos, right, up, playerX, playerY, playerZ, timeSeconds, themeRgb, glowStrength);
            }
            FlatWorldRenderUtil.flush(immediate);
            boolean crownEnabled = customAccessories.crown.get() && !hideInFirstPerson;
            if (capeBranded || crownEnabled) {
                VertexConsumer brandConsumer = immediate.getBuffer(RenderLayers.entityTranslucentEmissive(BRAND_TEXTURE));
                if (capeBranded) {
                    texCape(brandConsumer, matrixEntry, capeX, capeY, capeZ, facing, themeRgb);
                }
                if (crownEnabled) {
                    renderCrown(brandConsumer, matrixEntry, pos, right, up, facing, playerX, playerY, playerZ, playerHeight, timeSeconds, themeRgb);
                }
            }
        }
    }

    private static void buildCape(float[] capeX, float[] capeY, float[] capeZ, double playerX, double playerY, double playerZ, float playerHeight, float bodyYaw, float movementSpeed, float timeSeconds, boolean physics, Vec3d pos) {
        float yawRadians = bodyYaw * (float) (Math.PI / 180.0);
        float sinYaw = -MathHelper.sin(yawRadians);
        float cosYaw = MathHelper.cos(yawRadians);
        float lateralX = cosYaw;
        float lateralZ = -sinYaw;
        float depthX = -sinYaw;
        float depthZ = -cosYaw;
        float shoulderY = (float) playerY + playerHeight * 0.78F;
        float originX = (float) playerX + depthX * 0.14F;
        float originZ = (float) playerZ + depthZ * 0.14F;
        float sway = physics ? Math.min(movementSpeed * 5.0F, 1.05F) : 0.0F;
        float baseOffset = 0.1F;
        float waveAmplitude = physics ? 0.06F + sway * 0.14F : 0.02F;
        for (int row = 0; row <= 9; row++) {
            float t = row / 9.0F;
            float tSquared = t * t;
            float drop = (baseOffset + sway) * tSquared;
            for (int column = 0; column <= 7; column++) {
                float u = column / 7.0F;
                float lateral = (u - 0.5F) * 0.62F;
                float waveA = physics ? MathHelper.sin(timeSeconds * 6.5F - t * 4.2F + column * 0.7F) * waveAmplitude * t : 0.0F;
                float waveB = physics ? MathHelper.sin(timeSeconds * 5.0F + t * 3.5F) * 0.03F * t : 0.0F;
                float depth = drop + waveA;
                int vertexIndex = row * 8 + column;
                capeX[vertexIndex] = originX + lateralX * (lateral + waveB) + depthX * depth - (float) pos.x;
                capeY[vertexIndex] = shoulderY - t * 1.05F - (float) pos.y;
                capeZ[vertexIndex] = originZ + lateralZ * (lateral + waveB) + depthZ * depth - (float) pos.z;
            }
        }
    }

    private static void fillCape(VertexConsumer consumer, Entry entry, float[] capeX, float[] capeY, float[] capeZ, String style, float timeSeconds, int baseColor) {
        boolean gridStyle = style.equals("Grid");
        boolean waveStyle = style.equals("Wave");
        int lightColor = ArgbColorMath.lighten(baseColor, 0.22F);
        int darkColor = darkenRgb(baseColor, 0.18F);
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 7; column++) {
                int v0 = row * 8 + column;
                int v1 = v0 + 1;
                int v2 = v0 + 8;
                int v3 = v2 + 1;
                if (gridStyle) {
                    boolean checker = (row + column & 1) == 0;
                    int panelColor = checker ? ArgbColorMath.lighten(baseColor, 0.35F) : darkenRgb(baseColor, 0.5F);
                    int panelArgb = checker ? withA(panelColor, 0.9F) : withA(panelColor, 0.6F);
                    colorVertex(consumer, entry, capeX[v0], capeY[v0], capeZ[v0], panelArgb);
                    colorVertex(consumer, entry, capeX[v2], capeY[v2], capeZ[v2], panelArgb);
                    colorVertex(consumer, entry, capeX[v3], capeY[v3], capeZ[v3], panelArgb);
                    colorVertex(consumer, entry, capeX[v1], capeY[v1], capeZ[v1], panelArgb);
                } else {
                    float startT = row / 9.0F;
                    float endT = (row + 1) / 9.0F;
                    int startArgb = lerpRgb(lightColor, darkColor, startT);
                    int endArgb = lerpRgb(lightColor, darkColor, endT);
                    if (waveStyle) {
                        startArgb = lerpRgb(startArgb, 16777215, highlight(startT, timeSeconds));
                        endArgb = lerpRgb(endArgb, 16777215, highlight(endT, timeSeconds));
                    }
                    int startShaded = withA(startArgb, 0.86F - 0.08F * startT);
                    int endShaded = withA(endArgb, 0.86F - 0.08F * endT);
                    colorVertex(consumer, entry, capeX[v0], capeY[v0], capeZ[v0], startShaded);
                    colorVertex(consumer, entry, capeX[v2], capeY[v2], capeZ[v2], endShaded);
                    colorVertex(consumer, entry, capeX[v3], capeY[v3], capeZ[v3], endShaded);
                    colorVertex(consumer, entry, capeX[v1], capeY[v1], capeZ[v1], startShaded);
                }
            }
        }
    }

    private static void texCape(VertexConsumer consumer, Entry entry, float[] capeX, float[] capeY, float[] capeZ, Vector3f facing, int baseColor) {
        int argb = withA(baseColor, 0.98F);
        float normalX = -facing.x;
        float normalY = -facing.y;
        float normalZ = -facing.z;
        for (int row = 0; row < 9; row++) {
            float v0 = row / 9.0F;
            float v1 = (row + 1) / 9.0F;
            for (int column = 0; column < 7; column++) {
                float u0 = column / 7.0F;
                float u1 = (column + 1) / 7.0F;
                int corner0 = row * 8 + column;
                int corner1 = corner0 + 1;
                int corner2 = corner0 + 8;
                int corner3 = corner2 + 1;
                tex(consumer, entry, capeX[corner0], capeY[corner0], capeZ[corner0], u0, v0, argb, normalX, normalY, normalZ);
                tex(consumer, entry, capeX[corner2], capeY[corner2], capeZ[corner2], u0, v1, argb, normalX, normalY, normalZ);
                tex(consumer, entry, capeX[corner3], capeY[corner3], capeZ[corner3], u1, v1, argb, normalX, normalY, normalZ);
                tex(consumer, entry, capeX[corner1], capeY[corner1], capeZ[corner1], u1, v0, argb, normalX, normalY, normalZ);
            }
        }
    }

    private static float highlight(float position, float time) {
        float wave = MathHelper.sin((position - time * 0.35F % 1.0F) * (float) (Math.PI * 2));
        return Math.max(0.0F, wave) * 0.5F;
    }

    private static void renderTrailRibbon(VertexConsumer consumer, Entry entry, Vec3d pos, Vector3f right, CustomAccessories accessories, long timestamp, int baseColor, float glowStrength) {
        Deque<TrailNode> nodes = accessories.trailNodes();
        if (nodes.size() >= 2) {
            float maxAge = Math.max(0.2F, accessories.trailLength.getFloat());
            float halfWidth = 0.28F * (0.7F + 0.6F * glowStrength);
            TrailNode previous = null;
            float previousFade = 0.0F;
            float previousAlpha = 0.0F;
            float prevLeftX = 0.0F;
            float prevLeftY = 0.0F;
            float prevLeftZ = 0.0F;
            float prevRightX = 0.0F;
            float prevRightY = 0.0F;
            float prevRightZ = 0.0F;
            for (TrailNode node : nodes) {
                float age = node.ageSeconds(timestamp);
                if (age > maxAge) {
                    previous = null;
                } else {
                    float t = age / maxAge;
                    float width = halfWidth * (1.0F - t);
                    float fade = (1.0F - t) * (1.0F - t);
                    float nodeX = (float) (node.x - pos.x);
                    float nodeY = (float) (node.y - pos.y);
                    float nodeZ = (float) (node.z - pos.z);
                    float leftX = nodeX - right.x * width;
                    float leftY = nodeY - right.y * width;
                    float leftZ = nodeZ - right.z * width;
                    float rightX = nodeX + right.x * width;
                    float rightY = nodeY + right.y * width;
                    float rightZ = nodeZ + right.z * width;
                    if (previous != null) {
                        int previousArgb = withA(baseColor, previousAlpha * 0.85F);
                        int fadeArgb = withA(ArgbColorMath.lighten(baseColor, 0.25F), fade * 0.85F);
                        colorVertex(consumer, entry, prevLeftX, prevLeftY, prevLeftZ, previousArgb);
                        colorVertex(consumer, entry, leftX, leftY, leftZ, fadeArgb);
                        colorVertex(consumer, entry, rightX, rightY, rightZ, fadeArgb);
                        colorVertex(consumer, entry, prevRightX, prevRightY, prevRightZ, previousArgb);
                    }
                    previous = node;
                    previousAlpha = fade;
                    prevLeftX = leftX;
                    prevLeftY = leftY;
                    prevLeftZ = leftZ;
                    prevRightX = rightX;
                    prevRightY = rightY;
                    prevRightZ = rightZ;
                }
            }
        }
    }

    private static void renderTrailSparkle(VertexConsumer consumer, Entry entry, Vec3d pos, Vector3f right, Vector3f up, CustomAccessories accessories, long timestamp, int baseColor, float glowStrength) {
        Deque<TrailNode> nodes = accessories.trailNodes();
        float maxAge = Math.max(0.2F, accessories.trailLength.getFloat());
        int nodeIndex = 0;
        for (TrailNode node : nodes) {
            int visitIndex = nodeIndex++;
            if ((visitIndex & 1) != 1) {
                float age = node.ageSeconds(timestamp);
                if (!(age > maxAge)) {
                    float t = age / maxAge;
                    float fade = 1.0F - t;
                    if (!(fade <= 0.02F)) {
                        float fadeIn = t < 0.15F ? t / 0.15F : 1.0F;
                        float jitterX = (hash(node.createdAtNanos, 1) - 0.5F) * 0.5F;
                        float jitterY = (hash(node.createdAtNanos, 2) - 0.5F) * 0.4F + t * 0.35F;
                        float jitterZ = (hash(node.createdAtNanos, 3) - 0.5F) * 0.5F;
                        float sparkX = (float) (node.x - pos.x) + jitterX;
                        float sparkY = (float) (node.y - pos.y) + jitterY;
                        float sparkZ = (float) (node.z - pos.z) + jitterZ;
                        float size = 0.05F * fadeIn * (0.7F + 0.6F * glowStrength) * (0.6F + 0.8F * (1.0F - t));
                        int argb = withA(ArgbColorMath.lighten(baseColor, 0.5F), fade);
                        diamond(consumer, entry, right, up, sparkX, sparkY, sparkZ, size, argb);
                        if (glowStrength > 0.01F) {
                            diamond(consumer, entry, right, up, sparkX, sparkY, sparkZ, size * 2.0F, withA(baseColor, fade * 0.25F * glowStrength));
                        }
                    }
                }
            }
        }
    }

    private static void renderTrailEcho(VertexConsumer consumer, Entry entry, Vec3d pos, CustomAccessories accessories, long timestamp, int baseColor) {
        Deque<TrailNode> nodes = accessories.trailNodes();
        float maxAge = Math.max(0.2F, accessories.trailLength.getFloat());
        int nodeIndex = 0;
        for (TrailNode node : nodes) {
            int visitIndex = nodeIndex++;
            if (visitIndex % 5 == 0) {
                float age = node.ageSeconds(timestamp);
                if (!(age > maxAge)) {
                    float t = age / maxAge;
                    float fade = (1.0F - t) * 0.8F;
                    if (!(fade <= 0.02F)) {
                        int argb = withA(baseColor, fade);
                        float minX = (float) (node.x - 0.32 - pos.x);
                        float maxX = (float) (node.x + 0.32 - pos.x);
                        float minY = (float) (node.y - 0.9 - pos.y);
                        float maxY = (float) (node.y + 0.9 - pos.y);
                        float minZ = (float) (node.z - 0.32 - pos.z);
                        float maxZ = (float) (node.z + 0.32 - pos.z);
                        box(consumer, entry, minX, minY, minZ, maxX, maxY, maxZ, argb, 1.6F);
                    }
                }
            }
        }
    }

    private static void box(VertexConsumer consumer, Entry entry, float minX, float minY, float minZ, float maxX, float maxY, float maxZ, int color, float lineWidth) {
        line(consumer, entry, minX, minY, minZ, maxX, minY, minZ, color, lineWidth);
        line(consumer, entry, maxX, minY, minZ, maxX, minY, maxZ, color, lineWidth);
        line(consumer, entry, maxX, minY, maxZ, minX, minY, maxZ, color, lineWidth);
        line(consumer, entry, minX, minY, maxZ, minX, minY, minZ, color, lineWidth);
        line(consumer, entry, minX, maxY, minZ, maxX, maxY, minZ, color, lineWidth);
        line(consumer, entry, maxX, maxY, minZ, maxX, maxY, maxZ, color, lineWidth);
        line(consumer, entry, maxX, maxY, maxZ, minX, maxY, maxZ, color, lineWidth);
        line(consumer, entry, minX, maxY, maxZ, minX, maxY, minZ, color, lineWidth);
        line(consumer, entry, minX, minY, minZ, minX, maxY, minZ, color, lineWidth);
        line(consumer, entry, maxX, minY, minZ, maxX, maxY, minZ, color, lineWidth);
        line(consumer, entry, maxX, minY, maxZ, maxX, maxY, maxZ, color, lineWidth);
        line(consumer, entry, minX, minY, maxZ, minX, maxY, maxZ, color, lineWidth);
    }

    private static void renderAuraOrbit(VertexConsumer consumer, Entry entry, Vec3d pos, Vector3f right, Vector3f up, double playerX, double playerY, double playerZ, float timeSeconds, int baseColor, float glowStrength) {
        int gemCount = 8;
        float orbitRadius = 0.72F;
        float orbitY = (float) (playerY - pos.y) + 0.12F;
        float centerX = (float) (playerX - pos.x);
        float centerZ = (float) (playerZ - pos.z);
        for (int step = 0; step < gemCount; step++) {
            float angle = timeSeconds * 1.7F + step * ((float) (Math.PI * 2) / gemCount);
            float armX = MathHelper.cos(angle) * orbitRadius;
            float armZ = MathHelper.sin(angle) * orbitRadius;
            float gemY = orbitY + MathHelper.sin(timeSeconds * 2.4F + step) * 0.18F + 0.25F;
            float gemX = centerX + armX;
            float gemDrawY = gemY;
            float gemZ = centerZ + armZ;
            float size = 0.07F * (0.75F + 0.5F * glowStrength);
            int argb = withA(ArgbColorMath.lighten(baseColor, 0.45F), 0.95F);
            diamond(consumer, entry, right, up, gemX, gemDrawY, gemZ, size, argb);
            if (glowStrength > 0.01F) {
                diamond(consumer, entry, right, up, gemX, gemDrawY, gemZ, size * 2.1F, withA(baseColor, 0.22F * glowStrength));
            }
        }
    }

    private static void renderAuraRing(VertexConsumer consumer, Entry entry, Vec3d pos, double playerX, double playerY, double playerZ, float timeSeconds, int baseColor, float glowStrength) {
        float centerX = (float) (playerX - pos.x);
        float centerZ = (float) (playerZ - pos.z);
        for (int ringIndex = 0; ringIndex < 2; ringIndex++) {
            float phase = timeSeconds * 0.9F + ringIndex * 0.5F;
            float cycle = phase - (float) Math.floor(phase);
            float radius = 0.4F + cycle * 1.1F;
            float alpha = (1.0F - cycle) * (0.7F + 0.3F * glowStrength);
            if (!(alpha <= 0.02F)) {
                int argb = withA(ArgbColorMath.lighten(baseColor, 0.2F), alpha);
                float ringY = (float) (playerY - pos.y) + 0.04F + ringIndex * 0.02F;
                ring(consumer, entry, centerX, ringY, centerZ, radius, 40, argb, 2.4F);
            }
        }
    }

    private static void renderCrown(VertexConsumer consumer, Entry entry, Vec3d pos, Vector3f right, Vector3f up, Vector3f facing, double playerX, double playerY, double playerZ, float playerHeight, float timeSeconds, int baseColor) {
        float bob = MathHelper.sin(timeSeconds * 2.0F) * 0.06F;
        float crownX = (float) (playerX - pos.x);
        float crownY = (float) (playerY - pos.y) + playerHeight + 0.55F + bob;
        float crownZ = (float) (playerZ - pos.z);
        float crownRadius = 0.34F;
        float angle = timeSeconds * 1.4F;
        float cos = MathHelper.cos(angle);
        float sin = MathHelper.sin(angle);
        Vector3f axisA = axis(right, up, cos * crownRadius, sin * crownRadius);
        Vector3f axisB = axis(right, up, -sin * crownRadius, cos * crownRadius);
        int argb = withA(baseColor, 0.98F);
        float normalX = -facing.x;
        float normalY = -facing.y;
        float normalZ = -facing.z;
        tex(consumer, entry, crownX - axisA.x - axisB.x, crownY - axisA.y - axisB.y, crownZ - axisA.z - axisB.z, 0.0F, 0.0F, argb, normalX, normalY, normalZ);
        tex(consumer, entry, crownX - axisA.x + axisB.x, crownY - axisA.y + axisB.y, crownZ - axisA.z + axisB.z, 0.0F, 1.0F, argb, normalX, normalY, normalZ);
        tex(consumer, entry, crownX + axisA.x + axisB.x, crownY + axisA.y + axisB.y, crownZ + axisA.z + axisB.z, 1.0F, 1.0F, argb, normalX, normalY, normalZ);
        tex(consumer, entry, crownX + axisA.x - axisB.x, crownY + axisA.y - axisB.y, crownZ + axisA.z - axisB.z, 1.0F, 0.0F, argb, normalX, normalY, normalZ);
    }

    private static Vector3f axis(Vector3f directionA, Vector3f directionB, float weightA, float weightB) {
        return new Vector3f(directionA.x * weightA + directionB.x * weightB, directionA.y * weightA + directionB.y * weightB, directionA.z * weightA + directionB.z * weightB);
    }

    private static void diamond(VertexConsumer consumer, Entry entry, Vector3f axisA, Vector3f axisB, float centerX, float centerY, float centerZ, float size, int color) {
        Vector3f offsetA = axis(axisA, axisB, size, size);
        Vector3f offsetB = axis(axisA, axisB, -size, size);
        colorVertex(consumer, entry, centerX - offsetA.x, centerY - offsetA.y, centerZ - offsetA.z, color);
        colorVertex(consumer, entry, centerX + offsetB.x, centerY + offsetB.y, centerZ + offsetB.z, color);
        colorVertex(consumer, entry, centerX + offsetA.x, centerY + offsetA.y, centerZ + offsetA.z, color);
        colorVertex(consumer, entry, centerX - offsetB.x, centerY - offsetB.y, centerZ - offsetB.z, color);
    }

    private static void ring(VertexConsumer consumer, Entry entry, float centerX, float centerY, float centerZ, float radius, int segments, int color, float lineWidth) {
        float prevX = centerX + radius;
        float prevZ = centerZ;
        for (int segment = 1; segment <= segments; segment++) {
            float angle = (float) segment / segments * (float) (Math.PI * 2);
            float nextX = centerX + MathHelper.cos(angle) * radius;
            float nextZ = centerZ + MathHelper.sin(angle) * radius;
            line(consumer, entry, prevX, centerY, prevZ, nextX, centerY, nextZ, color, lineWidth);
            prevX = nextX;
            prevZ = nextZ;
        }
    }

    private static void colorVertex(VertexConsumer consumer, Entry entry, float x, float y, float z, int color) {
        consumer.vertex(entry, x, y, z).color(color);
    }

    private static void line(VertexConsumer consumer, Entry entry, float fromX, float fromY, float fromZ, float toX, float toY, float toZ, int color, float lineWidth) {
        Vector3f direction = new Vector3f(toX - fromX, toY - fromY, toZ - fromZ);
        if (direction.lengthSquared() > 1.0E-9F) {
            direction.normalize();
        } else {
            direction.set(0.0F, 1.0F, 0.0F);
        }
        consumer.vertex(entry, fromX, fromY, fromZ).color(color).normal(entry, direction).lineWidth(lineWidth);
        consumer.vertex(entry, toX, toY, toZ).color(color).normal(entry, direction).lineWidth(lineWidth);
    }

    private static void tex(VertexConsumer consumer, Entry entry, float x, float y, float z, float u, float v, int color, float normalX, float normalY, float normalZ) {
        consumer.vertex(entry, x, y, z).color(color).texture(u, v).overlay(OverlayTexture.DEFAULT_UV).light(15728880).normal(entry, normalX, normalY, normalZ);
    }

    private static int withA(int argb, float alpha) {
        return ArgbColorMath.withAlpha(argb, alpha);
    }

    private static int lerpRgb(int fromRgb, int toRgb, float t) {
        t = t < 0.0F ? 0.0F : (t > 1.0F ? 1.0F : t);
        int r = (int) MathHelper.lerp(t, fromRgb >> 16 & 0xFF, toRgb >> 16 & 0xFF);
        int g = (int) MathHelper.lerp(t, fromRgb >> 8 & 0xFF, toRgb >> 8 & 0xFF);
        int b = (int) MathHelper.lerp(t, fromRgb & 0xFF, toRgb & 0xFF);
        return r << 16 | g << 8 | b;
    }

    private static int darkenRgb(int rgb, float amount) {
        return lerpRgb(rgb, 0, amount);
    }

    private static float hash(long seed, int salt) {
        float noise = MathHelper.sin((float) (seed % 100000L) * 0.0131F + salt * 12.9898F) * 43758.547F;
        return noise - MathHelper.floor(noise);
    }

    static {
        CAPE_LENGTH = 1.05F;
        CAPE_WIDTH = 0.62F;
        BRAND_TEXTURE = Identifier.of("sixsevenclient", "textures/misc/67.png");
        CAPE_FILL_PIPELINE = RenderPipeline.builder(new Snippet[] { RenderPipelinesAccessor.sixsevenclient$getSnippet56860() }).withLocation("sixsevenclient/pipeline/cape_fill").withCull(false).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).build();
        CAPE_FILL_RENDER_TYPE = RenderTypeInvoker.sixsevenclient$create("sixsevenclient:cape_fill", RenderSetup.builder(CAPE_FILL_PIPELINE).translucent().build());
    }
}
