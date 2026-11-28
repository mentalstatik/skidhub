package padej.soup.base.util.render.compat;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
// Sourced by 648k.exe
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.resource.Resource;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

public final class GuiTextureRenderer {
    private static final Identifier PIPELINE_ID = Identifier.of("soupapi", "gui_texture_uv");
    private static final Identifier VERTEX_SHADER_ID = Identifier.of("soupapi", "gui_texture_uv_vertex");
    private static final Identifier FRAGMENT_SHADER_ID = Identifier.of("soupapi", "gui_texture_uv_fragment");
    private static final Identifier VERTEX_SHADER_RESOURCE = Identifier.of("soupapi", "shaders/gui_texture_uv_vertex.vsh");
    private static final Identifier FRAGMENT_SHADER_RESOURCE = Identifier.of("soupapi", "shaders/gui_texture_uv_fragment.fsh");
    private static final int UNIFORM_SIZE = 256;
    private static final Matrix4f PROJECTION = new Matrix4f();
    private static int projectionWidth = -1;
    private static int projectionHeight = -1;
    private static RenderPipeline pipeline;
    private static GpuBuffer uniformBuffer;

    private GuiTextureRenderer() {
    }

    public static void draw(
        Object matrices,
        Identifier texture,
        float x,
        float y,
        float width,
        float height,
        float u0,
        float v0,
        float u1,
        float v1,
        int color,
        float radius,
        FilterMode filterMode
    ) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client != null && texture != null) {
            AbstractTexture abstractTexture = client.getTextureManager().getTexture(texture);
            if (abstractTexture != null) {
                Matrix4f model = new Matrix4f(GuiMatrixCompat.positionMatrix(matrices));
                Matrix4f projectionModel = projection(client).mul(model, new Matrix4f());
                draw(projectionModel, x, y, width, height, abstractTexture.getGlTextureView(), u0, v0, u1, v1, color, radius, 0.0F, filterMode);
            }
        }
    }

    public static void draw(Object matrices, Identifier texture, float x, float y, float width, float height, int color, float radius, FilterMode filterMode) {
        draw(matrices, texture, x, y, width, height, 0.0F, 0.0F, 1.0F, 1.0F, color, radius, filterMode);
    }

    private static void init() {
        if (pipeline == null) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client != null && client.getResourceManager() != null) {
                Optional<Resource> vertexShader = client.getResourceManager().getResource(VERTEX_SHADER_RESOURCE);
                Optional<Resource> fragmentShader = client.getResourceManager().getResource(FRAGMENT_SHADER_RESOURCE);
                if (!vertexShader.isEmpty() && !fragmentShader.isEmpty()) {
                    pipeline = RenderPipeline.builder(new Snippet[0])
                        .withLocation(PIPELINE_ID)
                        .withVertexShader(VERTEX_SHADER_ID)
                        .withFragmentShader(FRAGMENT_SHADER_ID)
                        .withVertexFormat(VertexFormat.builder().build(), DrawMode.TRIANGLES)
                        .withUniform("Uniforms", UniformType.UNIFORM_BUFFER)
                        .withSampler("Sampler0")
                        .withBlend(BlendFunction.TRANSLUCENT)
                        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                        .withCull(false)
                        .build();
                    uniformBuffer = RenderSystem.getDevice().createBuffer(() -> "Soup GUI Texture Uniforms", 136, 256L);
                }
            }
        }
    }

    private static void draw(
        Matrix4f matrix,
        float x,
        float y,
        float width,
        float height,
        GpuTextureView textureView,
        float u0,
        float v0,
        float u1,
        float v1,
        int color,
        float radius,
        float z,
        FilterMode filterMode
    ) {
        RenderSystem.assertOnRenderThread();
        if (pipeline == null) {
            init();
        }

        if (pipeline != null && uniformBuffer != null && textureView != null) {
            float globalR = GLCompat.getShaderRed();
            float globalG = GLCompat.getShaderGreen();
            float globalB = GLCompat.getShaderBlue();
            float globalA = GLCompat.getShaderAlpha();
            float r = (color >> 16 & 0xFF) / 255.0F * globalR;
            float g = (color >> 8 & 0xFF) / 255.0F * globalG;
            float b = (color & 0xFF) / 255.0F * globalB;
            float a = (color >>> 24 & 0xFF) / 255.0F * globalA;
            ByteBuffer data = MemoryUtil.memAlloc(256);

            try {
                data.putFloat(matrix.m00()).putFloat(matrix.m01()).putFloat(matrix.m02()).putFloat(matrix.m03());
                data.putFloat(matrix.m10()).putFloat(matrix.m11()).putFloat(matrix.m12()).putFloat(matrix.m13());
                data.putFloat(matrix.m20()).putFloat(matrix.m21()).putFloat(matrix.m22()).putFloat(matrix.m23());
                data.putFloat(matrix.m30()).putFloat(matrix.m31()).putFloat(matrix.m32()).putFloat(matrix.m33());
                data.position(64);
                data.putFloat(x).putFloat(y).putFloat(width).putFloat(height);
                data.putFloat(r).putFloat(g).putFloat(b).putFloat(a);
                data.putFloat(radius).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
// Sourced by 648k.exe
                data.putFloat(u0).putFloat(v0).putFloat(u1).putFloat(v1);
                data.putFloat(z).putFloat(0.0F).putFloat(0.0F).putFloat(0.0F);
                data.flip();
                CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
                encoder.writeToBuffer(uniformBuffer.slice(), data);
                GpuSampler sampler = RenderSystem.getSamplerCache().get(filterMode);
                Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
                RenderPass pass = encoder.createRenderPass(
                    () -> "Soup GUI Texture",
                    framebuffer.getColorAttachmentView(),
                    OptionalInt.empty(),
                    framebuffer.getDepthAttachmentView(),
                    OptionalDouble.empty()
                );

                try {
                    pass.setPipeline(pipeline);
                    pass.setUniform("Uniforms", uniformBuffer);
                    pass.bindTexture("Sampler0", textureView, sampler);
                    pass.draw(0, 6);
                } catch (Throwable var34) {
                    if (pass != null) {
                        try {
                            pass.close();
                        } catch (Throwable var33) {
                            var34.addSuppressed(var33);
                        }
                    }

                    throw var34;
                }

                if (pass != null) {
                    pass.close();
                }
            } finally {
                MemoryUtil.memFree(data);
            }
        }
    }

    private static Matrix4f projection(MinecraftClient client) {
        int width = client.getWindow().getScaledWidth();
        int height = client.getWindow().getScaledHeight();
        if (width != projectionWidth || height != projectionHeight) {
            projectionWidth = width;
            projectionHeight = height;
            PROJECTION.setOrtho(0.0F, width, height, 0.0F, -1000.0F, 1000.0F);
        }

        return PROJECTION;
    }

    public static void shutdown() {
        if (uniformBuffer != null) {
            uniformBuffer.close();
            uniformBuffer = null;
        }

        pipeline = null;
    }
}

