package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.Deque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

public final class HitParticlesRenderer {

    private static final Identifier style67Texture;

    private static final int heartSegmentCount;

    private static final float[] heartXPoints;

    private static final float[] heartYPoints;

    private static final float shockwaveLifetimeSeconds;

    private HitParticlesRenderer() {
    }

    public static void render(Immediate immediate, MatrixStack context, Vec3d cameraPos, HitParticles hitParticles) {
        Deque<HitParticle> particles = hitParticles.particles();
        Deque<Shockwave> shockwaves = hitParticles.shocks();
        if (!particles.isEmpty() || !shockwaves.isEmpty()) {
            long timestamp = System.nanoTime();
            while (!particles.isEmpty() && particles.peekFirst().ageSeconds(timestamp) > particles.peekFirst().lifetimeSeconds) {
                particles.removeFirst();
            }
            while (!shockwaves.isEmpty() && shockwaves.peekFirst().ageSeconds(timestamp) > 0.5F) {
                shockwaves.removeFirst();
            }
            if (!particles.isEmpty() || !shockwaves.isEmpty()) {
                Camera camera = MinecraftClient.getInstance().gameRenderer.getCamera();
                Vector3f forwardAxis = new Vector3f(camera.getHorizontalPlane());
                Vector3f rightAxis = new Vector3f();
                forwardAxis.cross(new Vector3f(0.0F, 1.0F, 0.0F), rightAxis);
                if (rightAxis.lengthSquared() < 1.0E-6F) {
                    rightAxis.set(1.0F, 0.0F, 0.0F);
                }
                rightAxis.normalize();
                Vector3f upAxis = new Vector3f();
                rightAxis.cross(forwardAxis, upAxis);
                upAxis.normalize();
                float glowStrength = hitParticles.glowStrength();
                Entry pose = context.peek();
                VertexConsumer lineBuffer = immediate.getBuffer(FlatWorldRenderUtil.FLAT_LINES_RENDER_TYPE);
                for (Shockwave shockwave : shockwaves) {
                    renderShock(lineBuffer, pose, cameraPos, rightAxis, upAxis, shockwave, timestamp);
                }
                boolean has67 = false;
                for (HitParticle particle : particles) {
                    float particleAge = particle.ageSeconds(timestamp);
                    if (!(particleAge < 0.0F) && !(particleAge > particle.lifetimeSeconds)) {
                        if (particle.style == 2) {
                            renderLightning(lineBuffer, pose, cameraPos, rightAxis, upAxis, particle, particleAge);
                        } else if (particle.style == 3) {
                            has67 = true;
                        }
                    }
                }
                VertexConsumer fillBuffer = immediate.getBuffer(FlatWorldRenderUtil.FLAT_FILL_RENDER_TYPE);
                for (HitParticle fillParticle : particles) {
                    float fillAge = fillParticle.ageSeconds(timestamp);
                    if (!(fillAge < 0.0F) && !(fillAge > fillParticle.lifetimeSeconds)) {
                        if (fillParticle.style == 1) {
                            renderHeart(fillBuffer, pose, cameraPos, rightAxis, upAxis, fillParticle, fillAge, glowStrength);
                        } else if (fillParticle.style == 0) {
                            renderSpark(fillBuffer, pose, cameraPos, rightAxis, upAxis, fillParticle, fillAge, glowStrength);
                        }
                    }
                }
                FlatWorldRenderUtil.flush(immediate);
                if (has67) {
                    VertexConsumer textureBuffer = immediate.getBuffer(RenderLayers.entityTranslucentEmissive(style67Texture));
                    for (HitParticle style67Particle : particles) {
                        if (style67Particle.style == 3) {
                            float style67Age = style67Particle.ageSeconds(timestamp);
                            if (!(style67Age < 0.0F) && !(style67Age > style67Particle.lifetimeSeconds)) {
                                render67(textureBuffer, pose, cameraPos, rightAxis, upAxis, forwardAxis, style67Particle, style67Age);
                            }
                        }
                    }
                }
            }
        }
    }

    private static void renderSpark(VertexConsumer buffer, Entry pose, Vec3d cameraPos, Vector3f rightAxis, Vector3f upAxis, HitParticle particle, float ageSeconds, float glowStrength) {
        float lifeFraction = ageSeconds / particle.lifetimeSeconds;
        float alpha = fadeAlpha(lifeFraction);
        if (!(alpha <= 0.01F)) {
            float relX = (float) (particle.xAt(ageSeconds) - cameraPos.x);
            float relY = (float) (particle.yAt(ageSeconds) - cameraPos.y);
            float relZ = (float) (particle.zAt(ageSeconds) - cameraPos.z);
            float currentVelocityY = particle.velocityY - particle.gravity * ageSeconds;
            float velocityAlongRight = particle.velocityX * rightAxis.x + currentVelocityY * rightAxis.y + particle.velocityZ * rightAxis.z;
            float velocityAlongUp = particle.velocityX * upAxis.x + currentVelocityY * upAxis.y + particle.velocityZ * upAxis.z;
            float planarSpeed = MathHelper.sqrt(velocityAlongRight * velocityAlongRight + velocityAlongUp * velocityAlongUp);
            float dirRight;
            float dirUp;
            if (planarSpeed > 1.0E-4F) {
                dirRight = velocityAlongRight / planarSpeed;
                dirUp = velocityAlongUp / planarSpeed;
            } else {
                dirRight = 0.0F;
                dirUp = 1.0F;
            }
            float scale = 0.35F + 0.65F * (1.0F - lifeFraction);
            float halfLength = 0.28F * particle.size * scale;
            float halfThickness = 0.055F * particle.size * scale;
            Vector3f lengthAxis = axis(rightAxis, upAxis, dirRight * halfLength, dirUp * halfLength);
            Vector3f thicknessAxis = axis(rightAxis, upAxis, -dirUp * halfThickness, dirRight * halfThickness);
            int sparkColor = ArgbColorMath.withAlpha(ArgbColorMath.lighten(particle.color, 0.55F), alpha);
            quad(buffer, pose, relX, relY, relZ, lengthAxis, thicknessAxis, sparkColor);
            if (glowStrength > 0.01F) {
                float glowRadius = 0.06F * particle.size * scale * (1.0F + 0.6F * glowStrength);
                Vector3f glowLengthAxis = axis(rightAxis, upAxis, glowRadius, glowRadius);
                Vector3f glowThicknessAxis = axis(rightAxis, upAxis, -glowRadius, glowRadius);
                int glowColor = ArgbColorMath.withAlpha(particle.color, alpha * 0.22F * glowStrength);
                quad(buffer, pose, relX, relY, relZ, glowLengthAxis, glowThicknessAxis, glowColor);
            }
        }
    }

    private static void renderHeart(VertexConsumer buffer, Entry pose, Vec3d cameraPos, Vector3f rightAxis, Vector3f upAxis, HitParticle particle, float ageSeconds, float glowStrength) {
        float lifeFraction = ageSeconds / particle.lifetimeSeconds;
        float alpha = fadeAlpha(lifeFraction);
        if (!(alpha <= 0.01F)) {
            float popScale = lifeFraction < 0.2F ? easeOutBack(lifeFraction / 0.2F) : 1.0F;
            float heartRadius = 0.16F * particle.size * popScale;
            float relX = (float) (particle.xAt(ageSeconds) - cameraPos.x);
            float relY = (float) (particle.yAt(ageSeconds) - cameraPos.y);
            float relZ = (float) (particle.zAt(ageSeconds) - cameraPos.z);
            float wobble = 0.18F * MathHelper.sin(ageSeconds * 6.0F + particle.rotation);
            int uniformColor = ArgbColorMath.withAlpha(ArgbColorMath.lighten(particle.color, 0.25F), alpha);
            fanHeart(buffer, pose, rightAxis, upAxis, relX, relY, relZ, heartRadius, wobble, uniformColor);
            if (glowStrength > 0.01F) {
                int glowColor = ArgbColorMath.withAlpha(particle.color, alpha * 0.3F * glowStrength);
                fanHeart(buffer, pose, rightAxis, upAxis, relX, relY, relZ, heartRadius * (1.35F + 0.35F * glowStrength), wobble, glowColor);
            }
        }
    }

    private static void fanHeart(VertexConsumer buffer, Entry pose, Vector3f rightAxis, Vector3f upAxis, float centerX, float centerY, float centerZ, float radius, float wobble, int color) {
        for (int segment = 0; segment < 20; segment++) {
            float alongRight = (heartXPoints[segment] + wobble * heartYPoints[segment]) * radius;
            float alongUp = heartYPoints[segment] * radius;
            float nextAlongRight = (heartXPoints[segment + 1] + wobble * heartYPoints[segment + 1]) * radius;
            float nextAlongUp = heartYPoints[segment + 1] * radius;
            colorVertex(buffer, pose, centerX, centerY, centerZ, color);
            colorVertex(buffer, pose, centerX + rightAxis.x * alongRight + upAxis.x * alongUp, centerY + rightAxis.y * alongRight + upAxis.y * alongUp, centerZ + rightAxis.z * alongRight + upAxis.z * alongUp, color);
            colorVertex(buffer, pose, centerX + rightAxis.x * nextAlongRight + upAxis.x * nextAlongUp, centerY + rightAxis.y * nextAlongRight + upAxis.y * nextAlongUp, centerZ + rightAxis.z * nextAlongRight + upAxis.z * nextAlongUp, color);
            colorVertex(buffer, pose, centerX, centerY, centerZ, color);
        }
    }

    private static void renderLightning(VertexConsumer buffer, Entry pose, Vec3d cameraPos, Vector3f rightAxis, Vector3f upAxis, HitParticle particle, float ageSeconds) {
        float lifeFraction = ageSeconds / particle.lifetimeSeconds;
        float alpha = fadeAlpha(lifeFraction);
        if (!(alpha <= 0.01F)) {
            float flicker = 0.45F + 0.55F * MathHelper.abs(MathHelper.sin(ageSeconds * 42.0F + particle.rotation));
            alpha *= flicker;
            float relOriginX = (float) (particle.originX - cameraPos.x);
            float relOriginY = (float) (particle.originY - cameraPos.y);
            float relOriginZ = (float) (particle.originZ - cameraPos.z);
            float relEndX = (float) (particle.xAt(ageSeconds) - cameraPos.x);
            float relEndY = (float) (particle.yAt(ageSeconds) - cameraPos.y);
            float relEndZ = (float) (particle.zAt(ageSeconds) - cameraPos.z);
            float spanX = relEndX - relOriginX;
            float spanY = relEndY - relOriginY;
            float spanZ = relEndZ - relOriginZ;
            float spanAlongRight = spanX * rightAxis.x + spanY * rightAxis.y + spanZ * rightAxis.z;
            float spanAlongUp = spanX * upAxis.x + spanY * upAxis.y + spanZ * upAxis.z;
            float spanLength = MathHelper.sqrt(spanAlongRight * spanAlongRight + spanAlongUp * spanAlongUp);
            float perpRight;
            float perpUp;
            if (spanLength > 1.0E-4F) {
                perpRight = -spanAlongUp / spanLength;
                perpUp = spanAlongRight / spanLength;
            } else {
                perpRight = 1.0F;
                perpUp = 0.0F;
            }
            float jitterRadius = 0.16F * particle.size;
            int boltColor = ArgbColorMath.withAlpha(ArgbColorMath.lighten(particle.color, 0.6F), alpha);
            float lineWidth = 2.4F * particle.size;
            byte segmentCount = 4;
            float prevX = relOriginX;
            float prevY = relOriginY;
            float prevZ = relOriginZ;
            for (int segment = 1; segment <= segmentCount; segment++) {
                float segmentProgress = (float) segment / segmentCount;
                float taper = MathHelper.sin(segmentProgress * (float) Math.PI);
                float jitterOffset = segment == segmentCount ? 0.0F : (hash(particle, segment) * 2.0F - 1.0F) * jitterRadius * taper;
                float pointX = relOriginX + spanX * segmentProgress + (rightAxis.x * perpRight + upAxis.x * perpUp) * jitterOffset;
                float pointY = relOriginY + spanY * segmentProgress + (rightAxis.y * perpRight + upAxis.y * perpUp) * jitterOffset;
                float pointZ = relOriginZ + spanZ * segmentProgress + (rightAxis.z * perpRight + upAxis.z * perpUp) * jitterOffset;
                line(buffer, pose, prevX, prevY, prevZ, pointX, pointY, pointZ, boltColor, lineWidth);
                prevX = pointX;
                prevY = pointY;
                prevZ = pointZ;
            }
        }
    }

    private static void render67(VertexConsumer buffer, Entry pose, Vec3d cameraPos, Vector3f rightAxis, Vector3f upAxis, Vector3f forwardAxis, HitParticle particle, float ageSeconds) {
        float lifeFraction = ageSeconds / particle.lifetimeSeconds;
        float alpha = fadeAlpha(lifeFraction);
        if (!(alpha <= 0.01F)) {
            float popScale = lifeFraction < 0.22F ? easeOutBack(lifeFraction / 0.22F) : 1.0F;
            float halfSize = 0.16F * particle.size * popScale;
            float angle = particle.rotation + particle.rotationSpeed * ageSeconds * 0.5F;
            float cosAngle = MathHelper.cos(angle);
            float sinAngle = MathHelper.sin(angle);
            Vector3f widthAxis = axis(rightAxis, upAxis, cosAngle * halfSize, sinAngle * halfSize);
            Vector3f heightAxis = axis(rightAxis, upAxis, -sinAngle * halfSize, cosAngle * halfSize);
            float relX = (float) (particle.xAt(ageSeconds) - cameraPos.x);
            float relY = (float) (particle.yAt(ageSeconds) - cameraPos.y);
            float relZ = (float) (particle.zAt(ageSeconds) - cameraPos.z);
            int spriteColor = ArgbColorMath.withAlpha(particle.color, alpha);
            float normalX = -forwardAxis.x;
            float normalY = -forwardAxis.y;
            float normalZ = -forwardAxis.z;
            texVertex(buffer, pose, relX - widthAxis.x - heightAxis.x, relY - widthAxis.y - heightAxis.y, relZ - widthAxis.z - heightAxis.z, 0.0F, 0.0F, spriteColor, normalX, normalY, normalZ);
            texVertex(buffer, pose, relX - widthAxis.x + heightAxis.x, relY - widthAxis.y + heightAxis.y, relZ - widthAxis.z + heightAxis.z, 0.0F, 1.0F, spriteColor, normalX, normalY, normalZ);
            texVertex(buffer, pose, relX + widthAxis.x + heightAxis.x, relY + widthAxis.y + heightAxis.y, relZ + widthAxis.z + heightAxis.z, 1.0F, 1.0F, spriteColor, normalX, normalY, normalZ);
            texVertex(buffer, pose, relX + widthAxis.x - heightAxis.x, relY + widthAxis.y - heightAxis.y, relZ + widthAxis.z - heightAxis.z, 1.0F, 0.0F, spriteColor, normalX, normalY, normalZ);
        }
    }

    private static void renderShock(VertexConsumer buffer, Entry pose, Vec3d cameraPos, Vector3f rightAxis, Vector3f upAxis, Shockwave shockwave, long nowNanos) {
        float elapsed = shockwave.ageSeconds(nowNanos);
        if (!(elapsed < 0.0F) && !(elapsed >= 0.5F)) {
            float lifeFraction = elapsed / 0.5F;
            float radius = 0.15F + easeOutCubic(lifeFraction) * 1.15F;
            float alpha = 0.8F * (1.0F - easeInQuad(lifeFraction));
            int ringColor = ArgbColorMath.withAlpha(ArgbColorMath.lighten(shockwave.rgb, 0.2F), alpha);
            float relCenterX = (float) (shockwave.x - cameraPos.x);
            float relCenterY = (float) (shockwave.y - cameraPos.y);
            float relCenterZ = (float) (shockwave.z - cameraPos.z);
            int segmentCount = 28;
            float prevX = 0.0F;
            float prevY = 0.0F;
            float prevZ = 0.0F;
            for (int segment = 0; segment <= segmentCount; segment++) {
                float angle = (float) segment / segmentCount * (float) (Math.PI * 2);
                float rightOffset = MathHelper.cos(angle) * radius;
                float upOffset = MathHelper.sin(angle) * radius;
                float pointX = relCenterX + rightAxis.x * rightOffset + upAxis.x * upOffset;
                float pointY = relCenterY + rightAxis.y * rightOffset + upAxis.y * upOffset;
                float pointZ = relCenterZ + rightAxis.z * rightOffset + upAxis.z * upOffset;
                if (segment > 0) {
                    line(buffer, pose, prevX, prevY, prevZ, pointX, pointY, pointZ, ringColor, 2.2F);
                }
                prevX = pointX;
                prevY = pointY;
                prevZ = pointZ;
            }
        }
    }

    private static Vector3f axis(Vector3f rightAxis, Vector3f upAxis, float rightScale, float upScale) {
        return new Vector3f(rightAxis.x * rightScale + upAxis.x * upScale, rightAxis.y * rightScale + upAxis.y * upScale, rightAxis.z * rightScale + upAxis.z * upScale);
    }

    private static void quad(VertexConsumer buffer, Entry pose, float centerX, float centerY, float centerZ, Vector3f halfWidthAxis, Vector3f halfHeightAxis, int color) {
        colorVertex(buffer, pose, centerX - halfWidthAxis.x - halfHeightAxis.x, centerY - halfWidthAxis.y - halfHeightAxis.y, centerZ - halfWidthAxis.z - halfHeightAxis.z, color);
        colorVertex(buffer, pose, centerX + halfWidthAxis.x - halfHeightAxis.x, centerY + halfWidthAxis.y - halfHeightAxis.y, centerZ + halfWidthAxis.z - halfHeightAxis.z, color);
        colorVertex(buffer, pose, centerX + halfWidthAxis.x + halfHeightAxis.x, centerY + halfWidthAxis.y + halfHeightAxis.y, centerZ + halfWidthAxis.z + halfHeightAxis.z, color);
        colorVertex(buffer, pose, centerX - halfWidthAxis.x + halfHeightAxis.x, centerY - halfWidthAxis.y + halfHeightAxis.y, centerZ - halfWidthAxis.z + halfHeightAxis.z, color);
    }

    private static void colorVertex(VertexConsumer buffer, Entry pose, float x, float y, float z, int color) {
        buffer.vertex(pose, x, y, z).color(color);
    }

    private static void line(VertexConsumer buffer, Entry pose, float startX, float startY, float startZ, float endX, float endY, float endZ, int color, float width) {
        Vector3f direction = new Vector3f(endX - startX, endY - startY, endZ - startZ);
        if (direction.lengthSquared() > 1.0E-9F) {
            direction.normalize();
        } else {
            direction.set(0.0F, 1.0F, 0.0F);
        }
        buffer.vertex(pose, startX, startY, startZ).color(color).normal(pose, direction).lineWidth(width);
        buffer.vertex(pose, endX, endY, endZ).color(color).normal(pose, direction).lineWidth(width);
    }

    private static void texVertex(VertexConsumer buffer, Entry pose, float x, float y, float z, float u, float v, int color, float normalX, float normalY, float normalZ) {
        buffer.vertex(pose, x, y, z).color(color).texture(u, v).overlay(OverlayTexture.DEFAULT_UV).light(15728880).normal(pose, normalX, normalY, normalZ);
    }

    private static float hash(HitParticle particle, int segmentIndex) {
        float rawHash = MathHelper.sin((float) (particle.originX * 12.9898 + particle.originZ * 78.233 + particle.rotation * 3.17 + segmentIndex * 43.123)) * 43758.547F;
        return rawHash - MathHelper.floor(rawHash);
    }

    private static float fadeAlpha(float progress) {
        progress = clamp01(progress);
        return progress < 0.12F ? progress / 0.12F : 1.0F - easeInQuad((progress - 0.12F) / 0.88F);
    }

    private static float clamp01(float raw) {
        return raw < 0.0F ? 0.0F : (raw > 1.0F ? 1.0F : raw);
    }

    private static float easeInQuad(float progress) {
        progress = clamp01(progress);
        return progress * progress;
    }

    private static float easeOutCubic(float progress) {
        progress = clamp01(progress);
        float inverse = 1.0F - progress;
        return 1.0F - inverse * inverse * inverse;
    }

    private static float easeOutBack(float progress) {
        progress = clamp01(progress);
        float overshoot = 2.4F;
        float overshootPlusOne = overshoot + 1.0F;
        float shifted = progress - 1.0F;
        return 1.0F + overshootPlusOne * shifted * shifted * shifted + overshoot * shifted * shifted;
    }

    static {
        shockwaveLifetimeSeconds = 0.5F;
        heartSegmentCount = 20;
        style67Texture = Identifier.of("sixsevenclient", "textures/misc/67.png");
        heartXPoints = new float[21];
        heartYPoints = new float[21];
        for (int segment = 0; segment <= 20; segment++) {
            double angle = segment / 20.0 * Math.PI * 2.0;
            double heartX = 16.0 * Math.pow(Math.sin(angle), 3.0);
            double heartY = 13.0 * Math.cos(angle) - 5.0 * Math.cos(2.0 * angle) - 2.0 * Math.cos(3.0 * angle) - Math.cos(4.0 * angle);
            heartXPoints[segment] = (float) (heartX / 17.0);
            heartYPoints[segment] = (float) (heartY / 17.0);
        }
    }
}
