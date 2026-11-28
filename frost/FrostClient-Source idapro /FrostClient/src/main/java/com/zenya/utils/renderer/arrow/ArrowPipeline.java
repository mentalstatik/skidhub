package com.zenya.utils.renderer.arrow;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public class ArrowPipeline {

    // A single uniform buffer was rewritten for every HUD card. Separate command
    // encoders can overlap on the GPU, so a later card occasionally replaced an
    // earlier card's uniforms mid-frame and appeared as a flicker. Rotate through
    // independent buffers while preserving the exact same rounded-rectangle shader.
    private static final int UNIFORM_RING_SIZE = 128;
    private static final GpuBuffer[] uniformBuffers = new GpuBuffer[UNIFORM_RING_SIZE];
    private static final int UNIFORM_SIZE = 256;
    private static RenderPipeline pipeline;
    private static int uniformCursor;

    public static void init() {
        if (pipeline != null)
            return;

        try {
            pipeline = RenderPipeline.builder()
                    .withLocation(Identifier.of("zenya", "locator_arrow"))
                    .withVertexShader(Identifier.of("zenya", "rectangle_vertex"))
                    .withFragmentShader(Identifier.of("zenya", "locator_arrow_fragment"))
                    .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                    .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
                    .withBlend(BlendFunction.TRANSLUCENT)
                    .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                    .withCull(false)
                    .build();

            uniformCursor = 0;
        } catch (Exception e) {
            System.err.println("[Arrow2D] Failed to init: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /** One anti-aliased filled arrow, including its optional soft halo. */

    // Every rounded rect, icon and outline used to malloc and free a native
    // uniform buffer. At a few hundred primitives a frame that allocation cost
    // more than the draw itself, so one buffer is reused for the process. All
    // drawing happens on the render thread, so no synchronisation is needed.
    private static ByteBuffer scratchUniform;

    private static ByteBuffer uniformScratch() {
        if (scratchUniform == null) scratchUniform = MemoryUtil.memAlloc(UNIFORM_SIZE);
        scratchUniform.clear();
        return scratchUniform;
    }

    public static void draw(Matrix4f matrix, float size, int color, boolean glow) {
        float extent = size + 5f;
        draw(matrix, -extent, -extent, extent * 2, extent * 2,
                glow ? 1f : 0f, size, 0f, 0f, 0f, color);
    }

    public static void draw(Matrix4f matrix, float x, float y, float width, float height, float tl, float tr,
                            float br, float bl, float z, int... colors) {
        if (pipeline == null)
            init();
        if (pipeline == null)
            return;

        int bufferIndex = uniformCursor++ & (UNIFORM_RING_SIZE - 1);
        GpuBuffer uniformBuffer = uniformBuffers[bufferIndex];
        if (uniformBuffer == null) {
            uniformBuffer = RenderSystem.getDevice().createBuffer(
                    () -> "Arrow2D Uniforms " + bufferIndex,
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST,
                    UNIFORM_SIZE);
            uniformBuffers[bufferIndex] = uniformBuffer;
        }

        int[] finalColors = normalizeColors(colors);

        ByteBuffer buffer = uniformScratch();
        buffer.putFloat(matrix.m00()).putFloat(matrix.m01()).putFloat(matrix.m02()).putFloat(matrix.m03());
        buffer.putFloat(matrix.m10()).putFloat(matrix.m11()).putFloat(matrix.m12()).putFloat(matrix.m13());
        buffer.putFloat(matrix.m20()).putFloat(matrix.m21()).putFloat(matrix.m22()).putFloat(matrix.m23());
        buffer.putFloat(matrix.m30()).putFloat(matrix.m31()).putFloat(matrix.m32()).putFloat(matrix.m33());

        buffer.position(64);
        buffer.putFloat(x).putFloat(y).putFloat(width).putFloat(height);
        // uRadii: x=top-right, y=bottom-right, z=top-left, w=bottom-left
        buffer.putFloat(tr).putFloat(br).putFloat(tl).putFloat(bl);

        buffer.position(96);
        buffer.putFloat(z).putFloat(0).putFloat(0).putFloat(0);

        buffer.position(112);
        for (int i = 0; i < 9; i++) {
            int color = finalColors[i];
            buffer.putFloat(((color >> 16) & 0xFF) / 255.0f);
            buffer.putFloat(((color >> 8) & 0xFF) / 255.0f);
            buffer.putFloat((color & 0xFF) / 255.0f);
            buffer.putFloat(((color >> 24) & 0xFF) / 255.0f);
        }
        buffer.flip();

        CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
        encoder.writeToBuffer(uniformBuffer.slice(), buffer);

        Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();

        try (RenderPass pass = encoder.createRenderPass(
                () -> "Arrow2D",
                framebuffer.getColorAttachmentView(),
                OptionalInt.empty(),
                framebuffer.getDepthAttachmentView(),
                OptionalDouble.empty())) {
            RenderUtil.applyScissor(pass);
            pass.setPipeline(pipeline);
            pass.setUniform("Uniforms", uniformBuffer);
            pass.draw(0, 6);
        }
    }

    private static int[] normalizeColors(int[] colors) {
        if (colors.length == 1) {
            int c = colors[0];
            return new int[]{c, c, c, c, c, c, c, c, c};
        }
        if (colors.length >= 9)
            return colors;
        int[] result = new int[9];
        for (int i = 0; i < 9; i++) {
            result[i] = i < colors.length ? colors[i] : colors[colors.length - 1];
        }
        return result;
    }

    public static void shutdown() {
        for (int i = 0; i < uniformBuffers.length; i++) {
            if (uniformBuffers[i] != null) {
                uniformBuffers[i].close();
                uniformBuffers[i] = null;
            }
        }
        uniformCursor = 0;
        pipeline = null;
    }
}
