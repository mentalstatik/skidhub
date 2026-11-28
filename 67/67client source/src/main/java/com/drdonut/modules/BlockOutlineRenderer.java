package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexRendering;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.state.OutlineRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public final class BlockOutlineRenderer {

    private BlockOutlineRenderer() {
    }

    public static void render(Immediate immediate, MatrixStack context, OutlineRenderState outlineRenderState, Vec3d pos, BlockOutline blockOutline) {
        double relX = outlineRenderState.comp_4932().getX() - pos.x;
        double relY = outlineRenderState.comp_4932().getY() - pos.y;
        double relZ = outlineRenderState.comp_4932().getZ() - pos.z;
        double timeSeconds = System.nanoTime() % 1000000000000L / 1.0E9;
        int baseColor = animatedColor(blockOutline, timeSeconds);
        float pulse = pulseFactor(blockOutline, timeSeconds);
        float fillAlpha = blockOutline.fill.getFloat() / 100.0F;
        if (fillAlpha > 0.004F) {
            VertexConsumer fillBuffer = immediate.getBuffer(RenderLayers.debugQuads());
            int fillColor = ArgbColorMath.withAlpha(baseColor, fillAlpha * (0.75F + 0.25F * pulse));
            for (Box box : outlineRenderState.comp_4935().getBoundingBoxes()) {
                emitBox(context, fillBuffer, box.expand(-0.002).offset(relX, relY, relZ), fillColor);
            }
            immediate.drawCurrentLayer();
        }
        float thickness = blockOutline.thickness.getFloat();
        float glowAlpha = blockOutline.glow.getFloat() / 100.0F;
        if (glowAlpha > 0.02F) {
            VertexConsumer glowBuffer = immediate.getBuffer(RenderLayers.secondaryBlockOutline());
            VertexRendering.drawOutline(context, glowBuffer, outlineRenderState.comp_4935(), relX, relY, relZ, ArgbColorMath.withAlpha(baseColor, (0.16F + 0.22F * pulse) * glowAlpha), thickness * 3.2F);
            immediate.drawCurrentLayer();
            VertexConsumer glowLineBuffer = immediate.getBuffer(RenderLayers.lines());
            VertexRendering.drawOutline(context, glowLineBuffer, outlineRenderState.comp_4935(), relX, relY, relZ, ArgbColorMath.withAlpha(baseColor, (0.3F + 0.25F * pulse) * glowAlpha), thickness * 2.0F);
            immediate.drawCurrentLayer();
        }
        VertexConsumer outlineBuffer = immediate.getBuffer(RenderLayers.lines());
        VertexRendering.drawOutline(context, outlineBuffer, outlineRenderState.comp_4935(), relX, relY, relZ, ArgbColorMath.withAlpha(baseColor, 0.85F + 0.15F * pulse), thickness);
        immediate.drawCurrentLayer();
    }

    private static int animatedColor(BlockOutline outline, double timeSeconds) {
        if (outline.rainbow.get()) {
            return ArgbColorMath.hsvToRgb((float) (timeSeconds * 42.0 % 360.0), 0.75F, 1.0F);
        }
        int baseColor = outline.color.get() | 0xFF000000;
        if (outline.animation.is("Gradient Flow")) {
            float[] hsv = ArgbColorMath.rgbToHsv(baseColor);
            float hue = (hsv[0] + (float) (Math.sin(timeSeconds * 1.6) * 28.0)) % 360.0F;
            if (hue < 0.0F) {
                hue += 360.0F;
            }
            return ArgbColorMath.hsvToRgb(hue, Math.max(0.4F, hsv[1]), hsv[2]);
        } else {
            return baseColor;
        }
    }

    private static float pulseFactor(BlockOutline outline, double timeSeconds) {
        return outline.animation.is("Pulse") ? (float) (0.5 + 0.5 * Math.sin(timeSeconds * Math.PI * 2.0 / 1.6)) : 1.0F;
    }

    private static void emitBox(MatrixStack context, VertexConsumer buffer, Box box, int color) {
        Entry pose = context.peek();
        float minX = (float) box.minX;
        float minY = (float) box.minY;
        float minZ = (float) box.minZ;
        float maxX = (float) box.maxX;
        float maxY = (float) box.maxY;
        float maxZ = (float) box.maxZ;
        quad(buffer, pose, color, minX, minY, minZ, maxX, minY, minZ, maxX, minY, maxZ, minX, minY, maxZ);
        quad(buffer, pose, color, minX, maxY, minZ, minX, maxY, maxZ, maxX, maxY, maxZ, maxX, maxY, minZ);
        quad(buffer, pose, color, minX, minY, minZ, minX, maxY, minZ, maxX, maxY, minZ, maxX, minY, minZ);
        quad(buffer, pose, color, minX, minY, maxZ, maxX, minY, maxZ, maxX, maxY, maxZ, minX, maxY, maxZ);
        quad(buffer, pose, color, minX, minY, minZ, minX, minY, maxZ, minX, maxY, maxZ, minX, maxY, minZ);
        quad(buffer, pose, color, maxX, minY, minZ, maxX, maxY, minZ, maxX, maxY, maxZ, maxX, minY, maxZ);
    }

    private static void quad(VertexConsumer buffer, Entry pose, int color, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, float x4, float y4, float z4) {
        buffer.vertex(pose, x1, y1, z1).color(color);
        buffer.vertex(pose, x2, y2, z2).color(color);
        buffer.vertex(pose, x3, y3, z3).color(color);
        buffer.vertex(pose, x4, y4, z4).color(color);
    }
}
