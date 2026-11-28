package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Vec3d;

public final class WorldGeometryRenderer {

    private WorldGeometryRenderer() {
    }

    public static void outline(Immediate immediate, MatrixStack context, Vec3d pos, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, int color, float lineWidth) {
        int alpha = color >>> 24;
        if (alpha != 0) {
            VertexConsumer vertexConsumer = immediate.getBuffer(FlatWorldRenderUtil.FLAT_LINES_RENDER_TYPE);
            Entry entry = context.peek();
            float relMinX = (float) (minX - pos.x);
            float relMinY = (float) (minY - pos.y);
            float relMinZ = (float) (minZ - pos.z);
            float relMaxX = (float) (maxX - pos.x);
            float relMaxY = (float) (maxY - pos.y);
            float relMaxZ = (float) (maxZ - pos.z);
            outlineEdges(vertexConsumer, entry, relMinX, relMinY, relMinZ, relMaxX, relMaxY, relMaxZ, color, lineWidth);
        }
    }

    private static void outlineEdges(VertexConsumer vertexConsumer, Entry entry, float relMinX, float relMinY, float relMinZ, float relMaxX, float relMaxY, float relMaxZ, int color, float lineWidth) {
        line(vertexConsumer, entry, relMinX, relMinY, relMinZ, relMaxX, relMinY, relMinZ, color, lineWidth);
        line(vertexConsumer, entry, relMaxX, relMinY, relMinZ, relMaxX, relMinY, relMaxZ, color, lineWidth);
        line(vertexConsumer, entry, relMaxX, relMinY, relMaxZ, relMinX, relMinY, relMaxZ, color, lineWidth);
        line(vertexConsumer, entry, relMinX, relMinY, relMaxZ, relMinX, relMinY, relMinZ, color, lineWidth);
        line(vertexConsumer, entry, relMinX, relMaxY, relMinZ, relMaxX, relMaxY, relMinZ, color, lineWidth);
        line(vertexConsumer, entry, relMaxX, relMaxY, relMinZ, relMaxX, relMaxY, relMaxZ, color, lineWidth);
        line(vertexConsumer, entry, relMaxX, relMaxY, relMaxZ, relMinX, relMaxY, relMaxZ, color, lineWidth);
        line(vertexConsumer, entry, relMinX, relMaxY, relMaxZ, relMinX, relMaxY, relMinZ, color, lineWidth);
        line(vertexConsumer, entry, relMinX, relMinY, relMinZ, relMinX, relMaxY, relMinZ, color, lineWidth);
        line(vertexConsumer, entry, relMaxX, relMinY, relMinZ, relMaxX, relMaxY, relMinZ, color, lineWidth);
        line(vertexConsumer, entry, relMaxX, relMinY, relMaxZ, relMaxX, relMaxY, relMaxZ, color, lineWidth);
        line(vertexConsumer, entry, relMinX, relMinY, relMaxZ, relMinX, relMaxY, relMaxZ, color, lineWidth);
    }

    public static void fill(Immediate immediate, MatrixStack context, Vec3d pos, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, int color) {
        if (color >>> 24 != 0) {
            VertexConsumer vertexConsumer = immediate.getBuffer(FlatWorldRenderUtil.FLAT_FILL_RENDER_TYPE);
            Entry entry = context.peek();
            float relMinX = (float) (minX - pos.x);
            float relMinY = (float) (minY - pos.y);
            float relMinZ = (float) (minZ - pos.z);
            float relMaxX = (float) (maxX - pos.x);
            float relMaxY = (float) (maxY - pos.y);
            float relMaxZ = (float) (maxZ - pos.z);
            quad(vertexConsumer, entry, color, relMinX, relMinY, relMinZ, relMaxX, relMinY, relMinZ, relMaxX, relMinY, relMaxZ, relMinX, relMinY, relMaxZ);
            quad(vertexConsumer, entry, color, relMinX, relMaxY, relMinZ, relMinX, relMaxY, relMaxZ, relMaxX, relMaxY, relMaxZ, relMaxX, relMaxY, relMinZ);
            quad(vertexConsumer, entry, color, relMinX, relMinY, relMinZ, relMinX, relMaxY, relMinZ, relMaxX, relMaxY, relMinZ, relMaxX, relMinY, relMinZ);
            quad(vertexConsumer, entry, color, relMinX, relMinY, relMaxZ, relMaxX, relMinY, relMaxZ, relMaxX, relMaxY, relMaxZ, relMinX, relMaxY, relMaxZ);
            quad(vertexConsumer, entry, color, relMinX, relMinY, relMinZ, relMinX, relMinY, relMaxZ, relMinX, relMaxY, relMaxZ, relMinX, relMaxY, relMinZ);
            quad(vertexConsumer, entry, color, relMaxX, relMinY, relMinZ, relMaxX, relMaxY, relMinZ, relMaxX, relMaxY, relMaxZ, relMaxX, relMinY, relMaxZ);
        }
    }

    public static void gradientHole(Immediate immediate, MatrixStack context, Vec3d pos, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, int rgb, int alpha) {
        if (alpha > 0) {
            VertexConsumer vertexConsumer = immediate.getBuffer(FlatWorldRenderUtil.FLAT_FILL_RENDER_TYPE);
            Entry entry = context.peek();
            float relMinX = (float) (minX - pos.x);
            float relMinY = (float) (minY - pos.y);
            float relMinZ = (float) (minZ - pos.z);
            float relMaxX = (float) (maxX - pos.x);
            float relMaxY = (float) (maxY - pos.y);
            float relMaxZ = (float) (maxZ - pos.z);
            int glowColor = Math.min(255, alpha + alpha / 2) << 24 | rgb & 16777215;
            int solidColor = alpha << 24 | rgb & 16777215;
            int clearColor = rgb & 16777215;
            quadDoubleSided(vertexConsumer, entry, relMinX, relMinY, relMinZ, relMinX, relMinY, relMaxZ, relMaxX, relMinY, relMaxZ, relMaxX, relMinY, relMinZ, glowColor);
            gradientQuadDoubleSided(vertexConsumer, entry, relMinX, relMinY, relMinZ, relMaxX, relMinY, relMinZ, relMaxX, relMaxY, relMinZ, relMinX, relMaxY, relMinZ, solidColor, clearColor);
            gradientQuadDoubleSided(vertexConsumer, entry, relMaxX, relMinY, relMinZ, relMaxX, relMinY, relMaxZ, relMaxX, relMaxY, relMaxZ, relMaxX, relMaxY, relMinZ, solidColor, clearColor);
            gradientQuadDoubleSided(vertexConsumer, entry, relMaxX, relMinY, relMaxZ, relMinX, relMinY, relMaxZ, relMinX, relMaxY, relMaxZ, relMaxX, relMaxY, relMaxZ, solidColor, clearColor);
            gradientQuadDoubleSided(vertexConsumer, entry, relMinX, relMinY, relMaxZ, relMinX, relMinY, relMinZ, relMinX, relMaxY, relMinZ, relMinX, relMaxY, relMaxZ, solidColor, clearColor);
        }
    }

    public static void ring(Immediate immediate, MatrixStack context, Vec3d pos, double centerX, double centerY, double centerZ, double radius, int segments, int color, float lineWidth) {
        VertexConsumer vertexConsumer = immediate.getBuffer(FlatWorldRenderUtil.FLAT_LINES_RENDER_TYPE);
        Entry entry = context.peek();
        float relCenterY = (float) (centerY - pos.y);
        double prevX = centerX + radius;
        double prevZ = centerZ;
        for (int index = 1; index <= segments; index++) {
            double angle = (Math.PI * 2) * index / segments;
            double nextX = centerX + Math.cos(angle) * radius;
            double nextZ = centerZ + Math.sin(angle) * radius;
            line(vertexConsumer, entry, (float) (prevX - pos.x), relCenterY, (float) (prevZ - pos.z), (float) (nextX - pos.x), relCenterY, (float) (nextZ - pos.z), color, lineWidth);
            prevX = nextX;
            prevZ = nextZ;
        }
    }

    public static void flush(Immediate immediate) {
        FlatWorldRenderUtil.flush(immediate);
    }

    private static void line(VertexConsumer vertexConsumer, Entry entry, float x1, float y1, float z1, float x2, float y2, float z2, int color, float lineWidth) {
        gradientLine(vertexConsumer, entry, x1, y1, z1, x2, y2, z2, color, color, lineWidth);
    }

    private static void gradientLine(VertexConsumer vertexConsumer, Entry entry, float x1, float y1, float z1, float x2, float y2, float z2, int startColor, int endColor, float lineWidth) {
        float dirX = x2 - x1;
        float dirY = y2 - y1;
        float dirZ = z2 - z1;
        float lengthSq = dirX * dirX + dirY * dirY + dirZ * dirZ;
        if (lengthSq > 1.0E-9F) {
            float invLength = 1.0F / (float) Math.sqrt(lengthSq);
            dirX *= invLength;
            dirY *= invLength;
            dirZ *= invLength;
        } else {
            dirX = 0.0F;
            dirY = 1.0F;
            dirZ = 0.0F;
        }
        vertexConsumer.vertex(entry, x1, y1, z1).color(startColor).normal(entry, dirX, dirY, dirZ).lineWidth(lineWidth);
        vertexConsumer.vertex(entry, x2, y2, z2).color(endColor).normal(entry, dirX, dirY, dirZ).lineWidth(lineWidth);
    }

    private static void quad(VertexConsumer vertexConsumer, Entry entry, int color, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4) {
        vertexConsumer.vertex(entry, x1, y1, z1).color(color);
        vertexConsumer.vertex(entry, x2, y2, z2).color(color);
        vertexConsumer.vertex(entry, x3, y3, z3).color(color);
        vertexConsumer.vertex(entry, x4, y4, z4).color(color);
    }

    private static void quadDoubleSided(VertexConsumer vertexConsumer, Entry entry, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4, int color) {
        quad(vertexConsumer, entry, color, x1, y1, z1, x2, y2, z2, x3, y3, z3, x4, y4, z4);
        quad(vertexConsumer, entry, color, x1, y1, z1, x4, y4, z4, x3, y3, z3, x2, y2, z2);
    }

    private static void gradientQuadDoubleSided(VertexConsumer vertexConsumer, Entry entry, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4, int startColor, int endColor) {
        vertexConsumer.vertex(entry, x1, y1, z1).color(startColor);
        vertexConsumer.vertex(entry, x2, y2, z2).color(startColor);
        vertexConsumer.vertex(entry, x3, y3, z3).color(endColor);
        vertexConsumer.vertex(entry, x4, y4, z4).color(endColor);
        vertexConsumer.vertex(entry, x1, y1, z1).color(startColor);
        vertexConsumer.vertex(entry, x4, y4, z4).color(endColor);
        vertexConsumer.vertex(entry, x3, y3, z3).color(endColor);
        vertexConsumer.vertex(entry, x2, y2, z2).color(startColor);
    }
}
