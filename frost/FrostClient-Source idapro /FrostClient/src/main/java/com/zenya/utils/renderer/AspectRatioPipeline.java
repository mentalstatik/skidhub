package com.zenya.utils.renderer;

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
import org.lwjgl.system.MemoryStack;
import java.util.OptionalInt;

/** Final-frame scaling makes the world, held items, particles and HUD share one transform. */
public final class AspectRatioPipeline {
    private static RenderPipeline pipeline;
    private static SimpleFramebuffer copy;
    private static GpuBuffer uniform;
    private AspectRatioPipeline() {}

    public static void draw(float ratio) {
        var target = MinecraftClient.getInstance().getFramebuffer();
        if (target == null || target.textureWidth < 1 || target.textureHeight < 1) return;
        float scale = ((float)target.textureWidth / target.textureHeight) / Math.clamp(ratio, .5f, 5f);
        if (Math.abs(scale - 1f) < .001f) return;
        if (pipeline == null) {
            pipeline = RenderPipeline.builder().withLocation(Identifier.of("zenya", "aspect_ratio"))
                    .withVertexShader(Identifier.of("zenya", "item_glow_vertex"))
                    .withFragmentShader(Identifier.of("zenya", "aspect_ratio"))
                    .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                    .withUniform("AspectData", UniformType.UNIFORM_BUFFER).withSampler("Sampler0")
                    .withoutBlend().withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                    .withDepthWrite(false).withCull(false).build();
            uniform = RenderSystem.getDevice().createBuffer(() -> "Full-screen aspect ratio", GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, 16);
        }
        if (copy == null) copy = new SimpleFramebuffer("Aspect ratio frame", target.textureWidth, target.textureHeight, false);
        else if (copy.textureWidth != target.textureWidth || copy.textureHeight != target.textureHeight) copy.resize(target.textureWidth, target.textureHeight);
        var encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.copyTextureToTexture(target.getColorAttachment(), copy.getColorAttachment(), 0, 0, 0, 0, 0, target.textureWidth, target.textureHeight);
        try (var memory = MemoryStack.stackPush()) {
            var data = memory.malloc(16).putFloat(scale).putFloat(0).putFloat(0).putFloat(0).flip();
            encoder.writeToBuffer(uniform.slice(), data);
        }
        try (var pass = encoder.createRenderPass(() -> "Stretch whole game view", target.getColorAttachmentView(), OptionalInt.empty())) {
            pass.setPipeline(pipeline); pass.setUniform("AspectData", uniform);
            pass.bindTexture("Sampler0", copy.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            pass.draw(0, 3);
        }
    }

    public static void shutdown() {
        if (copy != null) copy.delete(); copy = null;
        if (uniform != null) uniform.close(); uniform = null; pipeline = null;
    }
}
