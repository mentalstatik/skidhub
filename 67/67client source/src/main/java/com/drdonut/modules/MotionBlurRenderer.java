package com.drdonut.modules;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.opengl.GL33C;

public final class MotionBlurRenderer {

    private static final double WARMUP_RATE;

    private static int historyTextureId;

    private static int historyImageId;

    private static int historyWidth;

    private static int historyHeight;

    private static boolean hasHistory;

    private static long lastFrameTimeNanos;

    private static double retentionWarmup;

    private static int framesRendered;

    private static float lastRetention;

    private MotionBlurRenderer() {
    }

    public static void render(NanoVGRenderer renderer, int mouseX, int mouseY, MotionBlur motionBlur) {
        if (mouseX > 0 && mouseY > 0) {
            long timestamp = System.nanoTime();
            double frameSeconds = lastFrameTimeNanos == 0L ? 0.0 : (timestamp - lastFrameTimeNanos) / 1.0E9;
            lastFrameTimeNanos = timestamp;
            double warmupBlend = 1.0 - Math.exp(-12.0 * Math.max(0.0, frameSeconds));
            retentionWarmup = retentionWarmup + (1.0 - retentionWarmup) * warmupBlend;
            if (retentionWarmup > 0.999) {
                retentionWarmup = 1.0;
            }
            if (historyTextureId == -1 || historyWidth != mouseX || historyHeight != mouseY) {
                allocate(renderer, mouseX, mouseY);
                hasHistory = false;
            }
            double retention = motionBlur.retention();
            if (motionBlur.fpsCompensated.get() && frameSeconds > 0.0) {
                retention = Math.pow(retention, frameSeconds * 60.0);
            }
            double effectiveRetention = Math.clamp(retention * retentionWarmup, 0.0, 0.97);
            lastRetention = (float) effectiveRetention;
            if (!hasHistory) {
                copyToHistory(mouseX, mouseY);
                hasHistory = true;
                framesRendered++;
            } else {
                int tintColor = -1;
                float tintAmount = motionBlur.tintAmount();
                if (tintAmount > 0.0F) {
                    tintColor = ArgbColorMath.lerp(-1, ArgbColorMath.withAlpha(motionBlur.accentColor(), 255), tintAmount);
                }
                renderer.beginFrame(mouseX, mouseY, 1.0F);
                renderer.save();
                renderer.alpha((float) effectiveRetention);
                renderer.image(historyImageId, 0.0F, 0.0F, mouseX, mouseY, tintColor);
                renderer.restore();
                renderer.endFrame();
                copyToHistory(mouseX, mouseY);
                framesRendered++;
            }
        }
    }

    private static void allocate(NanoVGRenderer renderer, int width, int height) {
        long context = renderer.ctx();
        if (historyImageId > 0) {
            NanoVG.nvgDeleteImage(context, historyImageId);
            historyImageId = -1;
        }
        if (historyTextureId != -1) {
            GL33C.glDeleteTextures(historyTextureId);
        }
        historyTextureId = GL33C.glGenTextures();
        GL33C.glActiveTexture(33984);
        GL33C.glBindTexture(3553, historyTextureId);
        GL33C.glTexImage2D(3553, 0, 32856, width, height, 0, 6408, 5121, (ByteBuffer) null);
        GL33C.glTexParameteri(3553, 10241, 9729);
        GL33C.glTexParameteri(3553, 10240, 9729);
        GL33C.glTexParameteri(3553, 10242, 33071);
        GL33C.glTexParameteri(3553, 10243, 33071);
        GL33C.glTexParameteri(3553, 36421, 1);
        historyWidth = width;
        historyHeight = height;
        historyImageId = NanoVGGL3.nvglCreateImageFromHandle(context, historyTextureId, width, height, 65544);
    }

    private static void copyToHistory(int width, int height) {
        GL33C.glActiveTexture(33984);
        GL33C.glBindTexture(3553, historyTextureId);
        GL33C.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, width, height);
    }

    public static void reset() {
        hasHistory = false;
        retentionWarmup = 0.0;
        lastFrameTimeNanos = 0L;
    }

    public static int framesRendered() {
        return framesRendered;
    }

    public static float lastRetention() {
        return lastRetention;
    }

    static {
        WARMUP_RATE = 12.0;
        historyTextureId = -1;
        historyImageId = -1;
    }
}
