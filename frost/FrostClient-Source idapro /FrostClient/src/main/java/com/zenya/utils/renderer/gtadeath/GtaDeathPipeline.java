package com.zenya.utils.renderer.gtadeath;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.util.OptionalInt;

public final class GtaDeathPipeline {
    private static RenderPipeline pipeline;
    private static GpuBuffer uniform;
    private static ByteBuffer data;
    private static SimpleFramebuffer source;
    private GtaDeathPipeline() {}

    private static void init() {
        if (pipeline != null) return;
        pipeline = RenderPipeline.builder().withLocation(Identifier.of("zenya", "gta_death"))
                .withVertexShader(Identifier.of("zenya", "wet_world_vertex"))
                .withFragmentShader(Identifier.of("zenya", "gta_death_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("DeathData", UniformType.UNIFORM_BUFFER).withSampler("Sampler0")
                .withoutBlend().withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                .withDepthWrite(false).withCull(false).build();
        if (!RenderSystem.getDevice().precompilePipeline(pipeline).isValid())
            throw new IllegalStateException("GTA Death shader failed: " + RenderSystem.getDevice().getLastDebugMessages());
        uniform = RenderSystem.getDevice().createBuffer(() -> "GTA Death uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 32);
        data = MemoryUtil.memAlloc(32);
    }

    public static void draw(float strength, float blur, boolean grain, float progress) {
        init();
        var target = MinecraftClient.getInstance().getFramebuffer();
        if (target == null || target.getColorAttachment() == null) return;
        if (source == null) source = new SimpleFramebuffer("GTA Death source", target.textureWidth, target.textureHeight, false);
        else if (source.textureWidth != target.textureWidth || source.textureHeight != target.textureHeight)
            source.resize(target.textureWidth, target.textureHeight);
        data.clear();
        data.putFloat(target.textureWidth).putFloat(target.textureHeight).putFloat(strength).putFloat(blur);
        data.putFloat(grain ? 1 : 0).putFloat(progress).putFloat((System.nanoTime()%10_000_000_000L)/1e9f).putFloat(0).flip();
        var encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.copyTextureToTexture(target.getColorAttachment(), source.getColorAttachment(), 0,0,0,0,0,target.textureWidth,target.textureHeight);
        encoder.writeToBuffer(uniform.slice(), data);
        try (var pass = encoder.createRenderPass(() -> "GTA Wasted post effect", target.getColorAttachmentView(), OptionalInt.empty())) {
            pass.setPipeline(pipeline); pass.setUniform("DeathData", uniform);
            pass.bindTexture("Sampler0", source.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            pass.draw(0, 3);
        }
    }

    public static void shutdown() {
        if (source != null) source.delete(); source = null;
        if (uniform != null) uniform.close(); uniform = null;
        if (data != null) MemoryUtil.memFree(data); data = null; pipeline = null;
    }
}
