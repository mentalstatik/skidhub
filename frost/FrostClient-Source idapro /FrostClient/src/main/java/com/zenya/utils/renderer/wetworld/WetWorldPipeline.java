package com.zenya.utils.renderer.wetworld;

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
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.util.OptionalInt;

/** Minecraft 1.21.11 framebuffer port of the supplied WetWorld SSR effect. */
public final class WetWorldPipeline {
    private static final int UNIFORM_SIZE = 288;
    private static RenderPipeline pipeline;
    private static GpuBuffer uniform;
    private static ByteBuffer scratch;
    private static SimpleFramebuffer copy;
    private static long lastFrame;
    private static float time;

    private WetWorldPipeline() {}

    private static void init() {
        if (pipeline != null) return;
        pipeline = RenderPipeline.builder().withLocation(Identifier.of("zenya", "wet_world"))
                .withVertexShader(Identifier.of("zenya", "wet_world_vertex"))
                .withFragmentShader(Identifier.of("zenya", "wet_world_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("WetWorldData", UniformType.UNIFORM_BUFFER)
                .withSampler("Sampler0").withSampler("Sampler1").withoutBlend()
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();
        if (!RenderSystem.getDevice().precompilePipeline(pipeline).isValid())
            throw new IllegalStateException("Wet World shader failed: " + RenderSystem.getDevice().getLastDebugMessages());
        uniform = RenderSystem.getDevice().createBuffer(() -> "Wet World uniforms",
                GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, UNIFORM_SIZE);
        scratch = MemoryUtil.memAlloc(UNIFORM_SIZE);
        lastFrame = System.nanoTime();
    }

    public static void draw(float reflection, float darkening, int quality, boolean ripples,
                            float rippleSpeed, float rain) {
        if (pipeline == null) init();
        MinecraftClient client = MinecraftClient.getInstance();
        var target = client.getFramebuffer();
        if (target == null || target.textureWidth < 1 || target.textureHeight < 1
                || target.getDepthAttachment() == null || target.getColorAttachment() == null) return;
        if (copy == null) copy = new SimpleFramebuffer("Wet World frame", target.textureWidth, target.textureHeight, true);
        else if (copy.textureWidth != target.textureWidth || copy.textureHeight != target.textureHeight)
            copy.resize(target.textureWidth, target.textureHeight);

        long now = System.nanoTime();
        time += Math.min(.1f, (now - lastFrame) / 1_000_000_000f);
        lastFrame = now;
        float fov = CustomFovBridge.baseFov(client.options.getFov().getValue().floatValue());
        Matrix4f projection = client.gameRenderer.getBasicProjectionMatrix(fov);
        Matrix4f inverse = new Matrix4f(projection).invert();
        Matrix4f viewRotation = new Matrix4f().rotation(client.gameRenderer.getCamera().getRotation());
        var camera = client.gameRenderer.getCamera().getCameraPos();

        scratch.clear();
        putMatrix(inverse); putMatrix(projection); putMatrix(viewRotation);
        put4((float) camera.x, (float) camera.y, (float) camera.z, fov);
        put4(target.textureWidth, target.textureHeight, 0, 0);
        put4(reflection, darkening, time, 0);
        put4(quality, ripples ? 1 : 0, rippleSpeed, rain);
        float fogEnd = Math.max(32f, client.options.getClampedViewDistance() * 16f);
        put4(fogEnd * .75f, fogEnd, 0, 0);
        put4(0, 0, 0, 0);
        scratch.flip();

        var encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.copyTextureToTexture(target.getColorAttachment(), copy.getColorAttachment(),
                0, 0, 0, 0, 0, target.textureWidth, target.textureHeight);
        encoder.copyTextureToTexture(target.getDepthAttachment(), copy.getDepthAttachment(),
                0, 0, 0, 0, 0, target.textureWidth, target.textureHeight);
        encoder.writeToBuffer(uniform.slice(), scratch);
        try (var pass = encoder.createRenderPass(() -> "Wet World reflections",
                target.getColorAttachmentView(), OptionalInt.empty())) {
            pass.setPipeline(pipeline); pass.setUniform("WetWorldData", uniform);
            pass.bindTexture("Sampler0", copy.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            pass.bindTexture("Sampler1", copy.getDepthAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
            pass.draw(0, 3);
        }
    }

    private static void putMatrix(Matrix4f m) {
        scratch.putFloat(m.m00()).putFloat(m.m01()).putFloat(m.m02()).putFloat(m.m03());
        scratch.putFloat(m.m10()).putFloat(m.m11()).putFloat(m.m12()).putFloat(m.m13());
        scratch.putFloat(m.m20()).putFloat(m.m21()).putFloat(m.m22()).putFloat(m.m23());
        scratch.putFloat(m.m30()).putFloat(m.m31()).putFloat(m.m32()).putFloat(m.m33());
    }
    private static void put4(float x, float y, float z, float w) {
        scratch.putFloat(x).putFloat(y).putFloat(z).putFloat(w);
    }

    public static void shutdown() {
        if (copy != null) copy.delete(); copy = null;
        if (uniform != null) uniform.close(); uniform = null;
        if (scratch != null) MemoryUtil.memFree(scratch); scratch = null;
        pipeline = null; time = 0; lastFrame = 0;
    }

    /** Keeps this renderer independent from package-private Custom FOV settings. */
    private static final class CustomFovBridge {
        static float baseFov(float vanilla) { return com.zenya.module.modules.render.CustomFov.baseFov(vanilla); }
    }
}
