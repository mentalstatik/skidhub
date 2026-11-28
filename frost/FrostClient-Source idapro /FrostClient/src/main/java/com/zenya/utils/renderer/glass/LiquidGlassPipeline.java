package com.zenya.utils.renderer.glass;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.zenya.ZenyaClient;
import com.zenya.module.modules.client.GuiSettings;
import com.zenya.utils.renderer.RenderUtil;
import com.zenya.utils.renderer.blur.KawasePipeline;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;

/** Distorted/fresnel glass composite over the shared cached blur texture. */
public final class LiquidGlassPipeline {
    private static final int UNIFORM_SIZE = 176;
    private static final int BUFFER_COUNT = 64;
    private static RenderPipeline pipeline;
    private static final GpuBuffer[] uniformBuffers = new GpuBuffer[BUFFER_COUNT];
    private static int bufferIndex;
    private static boolean valid;
    private static boolean failureLogged;

    private LiquidGlassPipeline() {}

    /** Capture is owned by KawasePipeline so both effects reuse one texture. */
    public static void captureFramebuffer() {}
    public static void endFramebufferCapture() {}

    public static void init() {
        if (pipeline != null) return;
        GpuDevice device = RenderSystem.getDevice();
        try {
            pipeline = RenderPipeline.builder().withLocation(Identifier.of("zenya", "liquidglass"))
                    .withVertexShader(Identifier.of("zenya", "liquidglass_vertex"))
                    .withFragmentShader(Identifier.of("zenya", "liquidglass_fragment"))
                    .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                    .withUniform("Uniforms", UniformType.UNIFORM_BUFFER).withSampler("Sampler0")
                    .withBlend(BlendFunction.TRANSLUCENT)
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false)
                    .withCull(false).build();
            CompiledRenderPipeline compiled = device.precompilePipeline(pipeline);
            valid = compiled != null && compiled.isValid();
            if (!valid) {
                ZenyaClient.LOGGER.warn("[Frost Blur] liquid-glass shader failed to compile/link: {}",
                        String.join(" | ", device.getLastDebugMessages()));
                return;
            }
            for (int i = 0; i < uniformBuffers.length; i++) {
                int slot = i;
                uniformBuffers[i] = device.createBuffer(() -> "Liquid Glass Uniforms " + slot,
                        GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
            }
            if (GuiSettings.blurDebugEnabled()) {
                ZenyaClient.LOGGER.info("[Frost Blur] liquid-glass shader compiled successfully");
            }
        } catch (Throwable error) {
            valid = false;
            ZenyaClient.LOGGER.warn("[Frost Blur] liquid-glass initialization failed; base glass remains active", error);
        }
    }

    public static void draw(Matrix4f projection, float x, float y, float width, float height, float[] radii,
                            int color, float globalAlpha, float fresnelPower, int fresnelColor, float baseAlpha,
                            boolean fresnelInvert, float fresnelMix, float distortStrength, float squirt, float z) {
        if (pipeline == null) init();
        if (!valid || !KawasePipeline.hasCachedBlur()) return;
        Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
        GpuTextureView blurView = KawasePipeline.getBlurTextureView();
        if (framebuffer == null || framebuffer.getColorAttachmentView() == null || blurView == null) return;
        float r0 = radii.length > 0 ? radii[0] : 0;
        float r1 = radii.length > 1 ? radii[1] : r0;
        float r2 = radii.length > 2 ? radii[2] : r0;
        float r3 = radii.length > 3 ? radii[3] : r0;

        try (MemoryStack stack = MemoryStack.stackPush()) {
            GpuBuffer uniform = uniformBuffers[bufferIndex];
            bufferIndex = (bufferIndex + 1) % uniformBuffers.length;
            if (uniform == null) return;
            ByteBuffer data = stack.malloc(UNIFORM_SIZE);
            putMatrix(data, projection);
            data.position(64);
            data.putFloat(x).putFloat(y).putFloat(width).putFloat(height);
            data.putFloat(MinecraftClient.getInstance().getWindow().getScaledWidth())
                    .putFloat(MinecraftClient.getInstance().getWindow().getScaledHeight())
                    .putFloat(framebuffer.textureWidth).putFloat(framebuffer.textureHeight);
            data.putFloat(r0).putFloat(r1).putFloat(r2).putFloat(r3);
            data.putFloat(squirt).putFloat(2).putFloat(globalAlpha).putFloat(fresnelPower);
            data.putFloat(((fresnelColor >> 16) & 255) / 255f)
                    .putFloat(((fresnelColor >> 8) & 255) / 255f)
                    .putFloat((fresnelColor & 255) / 255f)
                    .putFloat(((fresnelColor >>> 24) & 255) / 255f);
            data.putFloat(baseAlpha).putInt(fresnelInvert ? 1 : 0)
                    .putFloat(fresnelMix).putFloat(distortStrength);
            data.putFloat(z).putFloat(0).flip();

            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.writeToBuffer(uniform.slice(), data);
            try (RenderPass pass = encoder.createRenderPass(() -> "LiquidGlass",
                    framebuffer.getColorAttachmentView(), OptionalInt.empty(),
                    framebuffer.getDepthAttachmentView(), OptionalDouble.empty())) {
                RenderUtil.applyScissor(pass);
                pass.setPipeline(pipeline);
                pass.setUniform("Uniforms", uniform);
                pass.bindTexture("Sampler0", blurView, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                pass.draw(0, 6);
            }
        } catch (Throwable error) {
            valid = false;
            if (!failureLogged) {
                failureLogged = true;
                ZenyaClient.LOGGER.warn("[Frost Blur] liquid-glass render failed; using base blur/glass fallback", error);
            }
        }
    }

    private static void putMatrix(ByteBuffer data, Matrix4f matrix) {
        data.putFloat(matrix.m00()).putFloat(matrix.m01()).putFloat(matrix.m02()).putFloat(matrix.m03());
        data.putFloat(matrix.m10()).putFloat(matrix.m11()).putFloat(matrix.m12()).putFloat(matrix.m13());
        data.putFloat(matrix.m20()).putFloat(matrix.m21()).putFloat(matrix.m22()).putFloat(matrix.m23());
        data.putFloat(matrix.m30()).putFloat(matrix.m31()).putFloat(matrix.m32()).putFloat(matrix.m33());
    }

    public static void shutdown() {
        for (int i = 0; i < uniformBuffers.length; i++) {
            if (uniformBuffers[i] != null) {
                try { uniformBuffers[i].close(); }
                catch (Throwable ignored) {}
                uniformBuffers[i] = null;
            }
        }
        pipeline = null;
        bufferIndex = 0;
        valid = false;
        failureLogged = false;
    }
}
