package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.Deque;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

public final class JumpCirclesRenderer {

    private static final Identifier decalTexture;

    private static final Identifier shockwaveTexture;

    private static final float spawnDurationSeconds;

    private static final float fadeDurationSeconds;

    private static final float shockwaveDurationSeconds;

    private static final float pulseSpeed;

    private static final int whiteRgb;

    private JumpCirclesRenderer() {
    }

    public static void render(Immediate immediate, MatrixStack context, Vec3d pos, JumpCircles jumpCircles) {
        Deque<JumpCircle> circles = jumpCircles.circles();
        if (!circles.isEmpty()) {
            long timestamp = System.nanoTime();
            float lifetime = Math.max(0.1F, jumpCircles.lifetime.getFloat());
            while (!circles.isEmpty() && circles.peekFirst().ageSeconds(timestamp) > lifetime) {
                circles.removeFirst();
            }
            if (!circles.isEmpty()) {
                float size = jumpCircles.size.getFloat();
                int baseRgb = currentBaseRgb(jumpCircles);
                VertexConsumer decalBuffer = immediate.getBuffer(RenderLayers.entityTranslucentEmissive(decalTexture));
                for (JumpCircle jumpCircle : circles) {
                    renderDecal(context, decalBuffer, jumpCircle, pos, timestamp, lifetime, size, baseRgb);
                }
                if (jumpCircles.shockwave.get()) {
                    VertexConsumer shockwaveBuffer = immediate.getBuffer(RenderLayers.entityTranslucentEmissive(shockwaveTexture));
                    for (JumpCircle circle : circles) {
                        renderShockwave(context, shockwaveBuffer, circle, pos, timestamp, size, baseRgb);
                    }
                }
            }
        }
    }

    private static void renderDecal(MatrixStack context, VertexConsumer buffer, JumpCircle circle, Vec3d cameraPos, long nowNanos, float lifetime, float size, int baseRgb) {
        float age = circle.ageSeconds(nowNanos);
        float scale;
        float alpha;
        if (age < 0.25F) {
            float spawnProgress = age / 0.25F;
            scale = easeOutBack(spawnProgress);
            alpha = easeOutCubic(Math.min(1.0F, spawnProgress * 2.0F));
        } else if (age > lifetime - 0.4F) {
            float fadeProgress = (age - (lifetime - 0.4F)) / 0.4F;
            scale = lerp(easeOutCubic(fadeProgress), 1.0F, 1.3F);
            alpha = 1.0F - easeInQuad(fadeProgress);
        } else {
            scale = 1.0F;
            alpha = 1.0F;
        }
        float pulse = 0.5F + 0.5F * MathHelper.sin(age * 10.0F);
        alpha *= 0.82F + 0.18F * pulse;
        int pulseRgb = lerpRgb(baseRgb, 16761566, pulse * 0.35F);
        int color = withAlpha(pulseRgb, alpha);
        context.push();
        context.translate(circle.x - cameraPos.x, circle.y + circle.heightOffset - cameraPos.y, circle.z - cameraPos.z);
        context.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - circle.yaw));
        emitQuad(context.peek(), buffer, 0.5F * size * scale, color);
        context.pop();
    }

    private static void renderShockwave(MatrixStack context, VertexConsumer buffer, JumpCircle circle, Vec3d cameraPos, long nowNanos, float size, int baseRgb) {
        float age = circle.ageSeconds(nowNanos);
        if (!(age >= 0.45F)) {
            float progress = age / 0.45F;
            float radius = lerp(easeOutCubic(progress), 0.35F, 2.2F) * size;
            float alpha = 0.85F * (1.0F - easeInQuad(progress));
            int color = withAlpha(baseRgb, alpha);
            context.push();
            context.translate(circle.x - cameraPos.x, circle.y + circle.heightOffset * 0.5F + 0.004F - cameraPos.y, circle.z - cameraPos.z);
            emitQuad(context.peek(), buffer, radius, color);
            context.pop();
        }
    }

    private static int currentBaseRgb(JumpCircles jumpCircles) {
        if (jumpCircles.rainbow.get()) {
            float cycleFraction = (float) (System.currentTimeMillis() % 4000L) / 4000.0F;
            return MathHelper.hsvToRgb(cycleFraction, 0.75F, 1.0F) & 16777215;
        } else {
            return jumpCircles.baseRgb();
        }
    }

    private static void emitQuad(Entry entry, VertexConsumer buffer, float halfSize, int color) {
        vertex(entry, buffer, -halfSize, -halfSize, 0.0F, 0.0F, color);
        vertex(entry, buffer, -halfSize, halfSize, 0.0F, 1.0F, color);
        vertex(entry, buffer, halfSize, halfSize, 1.0F, 1.0F, color);
        vertex(entry, buffer, halfSize, -halfSize, 1.0F, 0.0F, color);
    }

    private static void vertex(Entry pose, VertexConsumer buffer, float x, float z, float u, float v, int color) {
        buffer.vertex(pose, x, 0.0F, z).color(color).texture(u, v).overlay(OverlayTexture.DEFAULT_UV).light(15728880).normal(pose, 0.0F, 1.0F, 0.0F);
    }

    private static int withAlpha(int rgb, float alpha) {
        int alphaByte = (int) (clamp01(alpha) * 255.0F);
        return alphaByte << 24 | rgb & 16777215;
    }

    private static int lerpRgb(int fromRgb, int toRgb, float t) {
        int red = (int) MathHelper.lerp(t, fromRgb >> 16 & 0xFF, toRgb >> 16 & 0xFF);
        int green = (int) MathHelper.lerp(t, fromRgb >> 8 & 0xFF, toRgb >> 8 & 0xFF);
        int blue = (int) MathHelper.lerp(t, fromRgb & 0xFF, toRgb & 0xFF);
        return red << 16 | green << 8 | blue;
    }

    private static float clamp01(float raw) {
        return raw < 0.0F ? 0.0F : (raw > 1.0F ? 1.0F : raw);
    }

    private static float lerp(float t, float from, float to) {
        return from + (to - from) * t;
    }

    private static float easeOutCubic(float progress) {
        progress = clamp01(progress);
        float inverse = 1.0F - progress;
        return 1.0F - inverse * inverse * inverse;
    }

    private static float easeInQuad(float progress) {
        progress = clamp01(progress);
        return progress * progress;
    }

    private static float easeOutBack(float progress) {
        progress = clamp01(progress);
        float overshoot = 2.2F;
        float overshootPlusOne = overshoot + 1.0F;
        float shifted = progress - 1.0F;
        return 1.0F + overshootPlusOne * shifted * shifted * shifted + overshoot * shifted * shifted;
    }

    static {
        whiteRgb = 16761566;
        pulseSpeed = 10.0F;
        shockwaveDurationSeconds = 0.45F;
        fadeDurationSeconds = 0.4F;
        spawnDurationSeconds = 0.25F;
        decalTexture = Identifier.of("sixsevenclient", "textures/misc/67.png");
        shockwaveTexture = Identifier.of("sixsevenclient", "textures/misc/ring.png");
    }
}
