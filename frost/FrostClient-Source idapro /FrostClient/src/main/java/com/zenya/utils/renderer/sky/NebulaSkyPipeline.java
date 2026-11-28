package com.zenya.utils.renderer.sky;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;
import org.joml.Quaternionfc;
import org.lwjgl.system.MemoryUtil;

import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public final class NebulaSkyPipeline {
    private static final int UNIFORM_SIZE = 256;
    private static RenderPipeline pipeline, flowPipeline, juicePipeline, lowPipeline, flowLowPipeline, juiceLowPipeline, composite;
    private static net.minecraft.client.gl.SimpleFramebuffer reduced;
    private static GpuBuffer uniformBuffer;
    private static ByteBuffer scratch;
    private static long startedAt;
    private static float animationTime;

    private NebulaSkyPipeline() {}

    private static void init() {
        if (pipeline != null) return;
        pipeline = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "nebula_sky"))
                .withVertexShader(Identifier.of("zenya", "nebula_sky_vertex"))
                .withFragmentShader(Identifier.of("zenya", "nebula_sky_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("SkyShaderData", UniformType.UNIFORM_BUFFER)
                .withBlend(BlendFunction.TRANSLUCENT)
                .withDepthTestFunction(DepthTestFunction.EQUAL_DEPTH_TEST)
                .withDepthWrite(false)
                .withCull(false)
                .build();
        lowPipeline = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "nebula_low"))
                .withVertexShader(Identifier.of("zenya", "nebula_sky_vertex"))
                .withFragmentShader(Identifier.of("zenya", "nebula_sky_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("SkyShaderData", UniformType.UNIFORM_BUFFER).withoutBlend()
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
        flowPipeline = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "sky_flow"))
                .withVertexShader(Identifier.of("zenya", "nebula_sky_vertex"))
                .withFragmentShader(Identifier.of("zenya", "sky_flow_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("SkyShaderData", UniformType.UNIFORM_BUFFER)
                .withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.EQUAL_DEPTH_TEST)
                .withDepthWrite(false).withCull(false).build();
        flowLowPipeline = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "sky_flow_low"))
                .withVertexShader(Identifier.of("zenya", "nebula_sky_vertex"))
                .withFragmentShader(Identifier.of("zenya", "sky_flow_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("SkyShaderData", UniformType.UNIFORM_BUFFER).withoutBlend()
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
        juicePipeline = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "sky_juice"))
                .withVertexShader(Identifier.of("zenya", "nebula_sky_vertex"))
                .withFragmentShader(Identifier.of("zenya", "sky_juice_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("SkyShaderData", UniformType.UNIFORM_BUFFER)
                .withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.EQUAL_DEPTH_TEST)
                .withDepthWrite(false).withCull(false).build();
        juiceLowPipeline = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "sky_juice_low"))
                .withVertexShader(Identifier.of("zenya", "nebula_sky_vertex"))
                .withFragmentShader(Identifier.of("zenya", "sky_juice_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("SkyShaderData", UniformType.UNIFORM_BUFFER).withoutBlend()
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
        composite = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "nebula_composite"))
                .withVertexShader(Identifier.of("zenya", "nebula_sky_vertex"))
                .withFragmentShader(Identifier.of("zenya", "nebula_composite"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withSampler("Sampler0").withBlend(BlendFunction.TRANSLUCENT)
                .withDepthTestFunction(DepthTestFunction.EQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
        uniformBuffer = RenderSystem.getDevice().createBuffer(
                () -> "Nebula Sky Uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                UNIFORM_SIZE);
        scratch = MemoryUtil.memAlloc(UNIFORM_SIZE);
        startedAt = System.nanoTime();
    }

    public static void draw(Quaternionfc camera, float speed, float intensity, float alpha, float fov,
                            Color zenith, Color horizon, Color nebulaOne, Color nebulaTwo, Color stars, int resolutionDivisor,
                            int shape, float depth, float starDensity, net.minecraft.util.math.Vec3d cameraPosition) {
        if (pipeline == null) init();
        MinecraftClient client = MinecraftClient.getInstance();
        Framebuffer framebuffer = client.getFramebuffer();
        if (framebuffer == null || framebuffer.textureWidth <= 0 || framebuffer.textureHeight <= 0) return;

        int divisor = Math.max(1, Math.min(3, resolutionDivisor));
        boolean reducedResolution = divisor > 1;
        int renderWidth = reducedResolution ? Math.max(1, framebuffer.textureWidth / divisor) : framebuffer.textureWidth;
        int renderHeight = reducedResolution ? Math.max(1, framebuffer.textureHeight / divisor) : framebuffer.textureHeight;
        if (reducedResolution) {
            if (reduced == null) reduced = new net.minecraft.client.gl.SimpleFramebuffer("Nebula low end", renderWidth, renderHeight, false);
            else if (reduced.textureWidth != renderWidth || reduced.textureHeight != renderHeight) reduced.resize(renderWidth, renderHeight);
        } else if (reduced != null) { reduced.delete(); reduced = null; }
        long now = System.nanoTime();
        animationTime += Math.min(.1f, (now - startedAt) / 1_000_000_000.0f) * speed;
        startedAt = now;
        scratch.clear();
        putVec4(renderWidth, renderHeight, animationTime, 1f);
        putVec4(intensity, alpha, fov, divisor);
        putVec4(camera.x(), camera.y(), camera.z(), camera.w());
        putColor(zenith);
        putColor(horizon);
        putColor(nebulaOne);
        putColor(nebulaTwo);
        putColor(stars);
        var aspect = com.zenya.module.modules.render.AspectRatio.INSTANCE;
        float projectionAspect = aspect != null && aspect.isEnabled() && !aspect.fullScreen()
                ? aspect.ratio.getValue() : (float) framebuffer.textureWidth / framebuffer.textureHeight;
        putVec4(shape, depth, starDensity, projectionAspect);
        putVec4((float)(cameraPosition.x * .001), (float)(cameraPosition.y * .001), (float)(cameraPosition.z * .001), 0f);
        scratch.flip();

        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.writeToBuffer(uniformBuffer.slice(), scratch);
        if (reducedResolution) {
            try (RenderPass pass = encoder.createRenderPass(() -> "Nebula reduced resolution", reduced.getColorAttachmentView(), OptionalInt.of(0))) {
                pass.setPipeline(shape == 5 ? juiceLowPipeline : shape >= 1 ? flowLowPipeline : lowPipeline); pass.setUniform("SkyShaderData", uniformBuffer); pass.draw(0, 3);
            }
        }
        try (RenderPass pass = encoder.createRenderPass(
                () -> "Nebula Sky",
                framebuffer.getColorAttachmentView(), OptionalInt.empty(),
                framebuffer.getDepthAttachmentView(), OptionalDouble.empty())) {
            pass.setPipeline(reducedResolution ? composite : (shape == 5 ? juicePipeline : shape >= 1 ? flowPipeline : pipeline));
            if (reducedResolution) pass.bindTexture("Sampler0", reduced.getColorAttachmentView(),
                    RenderSystem.getSamplerCache().get(com.mojang.blaze3d.textures.FilterMode.LINEAR));
            else pass.setUniform("SkyShaderData", uniformBuffer);
            pass.draw(0, 3);
        }
    }

    public static void shutdown() {
        if (reduced != null) reduced.delete(); reduced = null;
        if (uniformBuffer != null) uniformBuffer.close(); uniformBuffer = null;
        if (scratch != null) MemoryUtil.memFree(scratch); scratch = null;
        pipeline = flowPipeline = juicePipeline = lowPipeline = flowLowPipeline = juiceLowPipeline = composite = null;
        animationTime = 0f;
    }

    private static void putColor(Color color) {
        putVec4(color.getRed() / 255.0f, color.getGreen() / 255.0f,
                color.getBlue() / 255.0f, color.getAlpha() / 255.0f);
    }

    private static void putVec4(float x, float y, float z, float w) {
        scratch.putFloat(x).putFloat(y).putFloat(z).putFloat(w);
    }
}
