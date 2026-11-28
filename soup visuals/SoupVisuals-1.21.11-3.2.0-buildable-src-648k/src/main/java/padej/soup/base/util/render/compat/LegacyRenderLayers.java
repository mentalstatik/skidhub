package padej.soup.base.util.render.compat;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.BuiltBuffer.DrawParameters;
import net.minecraft.util.Identifier;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;

public final class LegacyRenderLayers {
    private static final BlendFunction LEGACY_ADDITIVE = new BlendFunction(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ONE, DestFactor.ZERO);
    private static final BlendFunction LEGACY_SCREEN = new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_COLOR, SourceFactor.ONE, DestFactor.ZERO);
    private static final BlendFunction LEGACY_CONSTANT_ALPHA = new BlendFunction(
        SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA, SourceFactor.ONE, DestFactor.ZERO
    );
    private static final BlendFunction LEGACY_DESTINATION_ALPHA = new BlendFunction(
        SourceFactor.DST_ALPHA, DestFactor.ONE_MINUS_DST_ALPHA, SourceFactor.ONE, DestFactor.ZERO
    );
    private static final BlendFunction LEGACY_INVERT = new BlendFunction(
        SourceFactor.ONE_MINUS_DST_COLOR, DestFactor.ONE_MINUS_SRC_COLOR, SourceFactor.ONE, DestFactor.ZERO
    );
    private static final Map<LegacyRenderLayers.ColorPipelineKey, RenderLayer> COLOR_LAYERS = new HashMap<>();
    private static final Map<LegacyRenderLayers.TexturePipelineKey, RenderPipeline> TEXTURE_PIPELINES = new HashMap<>();
    private static final Map<LegacyRenderLayers.TexturedLayerKey, RenderLayer> TEXTURED_LAYERS = new HashMap<>();
    private static final Map<LegacyRenderLayers.LinePipelineKey, RenderLayer> LINE_LAYERS = new HashMap<>();
    private static final ShaderProgramKey IMMEDIATE_TEXTURE_SHADER = new ShaderProgramKey(
        Identifier.of("minecraft", "core/soup_texture"), VertexFormats.POSITION_TEXTURE_COLOR, Defines.EMPTY
    );
    private static final ShaderProgramKey IMMEDIATE_COLOR_SHADER = new ShaderProgramKey(
        Identifier.of("minecraft", "core/soup_position_color"), VertexFormats.POSITION_COLOR, Defines.EMPTY
    );
    private static boolean worldPass;

    private LegacyRenderLayers() {
    }

    public static void setWorldPass(boolean value) {
        worldPass = value;
    }

    public static RenderLayer colorTriangles() {
        return colorLayer(DrawMode.TRIANGLES, LegacyRenderLayers.BlendMode.TRANSLUCENT, true);
    }

    public static RenderLayer colorQuads() {
        return colorLayer(DrawMode.QUADS, LegacyRenderLayers.BlendMode.TRANSLUCENT, true);
    }

    public static RenderLayer colorQuadsInvert() {
        return colorLayer(DrawMode.QUADS, LegacyRenderLayers.BlendMode.INVERT, false);
    }

    public static RenderLayer colorTrianglesInvert() {
        return colorLayer(DrawMode.TRIANGLES, LegacyRenderLayers.BlendMode.INVERT, false);
    }

    public static RenderLayer texturedQuads(Identifier texture) {
        return texturedLayer(texture, true, LegacyRenderLayers.BlendMode.TRANSLUCENT, true);
    }

    public static RenderLayer lines() {
        return lineLayer(VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, DrawMode.DEBUG_LINES, LegacyRenderLayers.BlendMode.TRANSLUCENT, true);
    }

    public static void draw(BuiltBuffer buffer, Identifier texture) {
        draw(buffer, texture, LegacyRenderLayers.BlendMode.TRANSLUCENT, true);
    }

    public static void draw(BuiltBuffer buffer, Identifier texture, boolean additiveBlend) {
        draw(buffer, texture, additiveBlend ? LegacyRenderLayers.BlendMode.ADDITIVE : LegacyRenderLayers.BlendMode.TRANSLUCENT, true);
    }

    public static void draw(BuiltBuffer buffer, Identifier texture, LegacyRenderLayers.BlendMode blendMode, boolean depthTest) {
        if (buffer != null) {
            if (!worldPass) {
                drawImmediateGui(buffer, texture, blendMode);
            } else {
                try {
                    RenderLayer layer = resolve(buffer, texture, blendMode, depthTest);
                    if (layer != null) {
                        layer.draw(buffer);
                    }
                } finally {
                    buffer.close();
                }
            }
        }
    }

    private static void drawImmediateGui(BuiltBuffer buffer, Identifier texture, LegacyRenderLayers.BlendMode blendMode) {
        DrawParameters params = buffer.getDrawParameters();
        VertexFormat format = params.format();
        boolean textured = format == VertexFormats.POSITION_TEXTURE_COLOR || format == VertexFormats.POSITION_TEXTURE;
        ShaderProgramKey shaderKey;
        if (textured) {
            shaderKey = IMMEDIATE_TEXTURE_SHADER;
        } else {
            if (format != VertexFormats.POSITION_COLOR
                && format != VertexFormats.POSITION_COLOR_NORMAL
                && format != VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH) {
                buffer.close();
                return;
            }

            shaderKey = IMMEDIATE_COLOR_SHADER;
        }

        if (textured && texture != null) {
            GLCompat.setShaderTexture(0, texture);
        }

        GlStateManager._activeTexture(33984);
        GlStateManager._enableBlend();
        applyBlend(blendMode);
        GlStateManager._disableDepthTest();
        GlStateManager._disableCull();
        LegacyShaderProgram.bind(shaderKey);
        if (format == VertexFormats.POSITION_TEXTURE) {
            int program = GL11.glGetInteger(35725);
            int colorLoc = GL20.glGetAttribLocation(program, "Color");
            if (colorLoc >= 0) {
                GL20.glVertexAttrib4f(colorLoc, 1.0F, 1.0F, 1.0F, 1.0F);
            }
        }

        RawShaderDraw.draw(buffer);
    }

    private static void applyBlend(LegacyRenderLayers.BlendMode mode) {
        switch (mode) {
            case TRANSLUCENT:
                GlStateManager._blendFuncSeparate(770, 771, 1, 0);
                break;
            case ADDITIVE:
                GlStateManager._blendFuncSeparate(770, 1, 1, 0);
                break;
            case SCREEN:
                GlStateManager._blendFuncSeparate(1, 769, 1, 0);
                break;
            case CONSTANT_ALPHA:
                GlStateManager._blendFuncSeparate(770, 32772, 1, 0);
                break;
            case DESTINATION_ALPHA:
                GlStateManager._blendFuncSeparate(772, 773, 1, 0);
                break;
            case INVERT:
                GlStateManager._blendFuncSeparate(775, 769, 1, 0);
        }
    }

    private static RenderLayer resolve(BuiltBuffer buffer, Identifier texture, LegacyRenderLayers.BlendMode blendMode, boolean depthTest) {
        DrawParameters params = buffer.getDrawParameters();
        VertexFormat format = params.format();
        DrawMode mode = params.mode();
        if (format == VertexFormats.POSITION_TEXTURE_COLOR && texture != null && mode == DrawMode.QUADS) {
            return texturedLayer(texture, true, blendMode, depthTest);
        }

        if (format == VertexFormats.POSITION_TEXTURE && texture != null && mode == DrawMode.QUADS) {
            return texturedLayer(texture, false, blendMode, depthTest);
        }

        if (format == VertexFormats.POSITION_COLOR) {
            return switch (mode) {
                case QUADS, TRIANGLES, TRIANGLE_STRIP, TRIANGLE_FAN, DEBUG_LINES, DEBUG_LINE_STRIP, LINES -> colorLayer(mode, blendMode, depthTest);
                default -> null;
            };
        } else {
            return format != VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH && format != VertexFormats.POSITION_COLOR_NORMAL
                    || mode != DrawMode.LINES && mode != DrawMode.DEBUG_LINES && mode != DrawMode.DEBUG_LINE_STRIP
                ? null
                : lineLayer(format, mode, blendMode, depthTest);
        }
    }

    private static RenderLayer colorLayer(DrawMode drawMode, LegacyRenderLayers.BlendMode blendMode, boolean depthTest) {
        LegacyRenderLayers.ColorPipelineKey key = new LegacyRenderLayers.ColorPipelineKey(drawMode, blendMode, depthTest);
        return COLOR_LAYERS.computeIfAbsent(
            key,
            ignored -> {
                String suffix = suffix(drawMode, blendMode, depthTest);
                RenderPipeline pipeline = RenderPipeline.builder(new Snippet[0])
                    .withLocation("soupapi/legacy_color_" + suffix)
                    .withVertexShader("core/position_color")
                    .withFragmentShader("core/position_color")
                    .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                    .withBlend(blendFunction(blendMode))
// Sourced by 648k.exe
                    .withDepthTestFunction(depthFunction(depthTest))
                    .withDepthWrite(false)
                    .withCull(false)
                    .withVertexFormat(VertexFormats.POSITION_COLOR, drawMode)
                    .build();
                return RenderLayer.of("soupapi_legacy_color_" + suffix, RenderSetup.builder(pipeline).translucent().expectedBufferSize(8192).build());
            }
        );
    }

    private static RenderLayer texturedLayer(Identifier texture, boolean vertexColor, LegacyRenderLayers.BlendMode blendMode, boolean depthTest) {
        LegacyRenderLayers.TexturePipelineKey pipelineKey = new LegacyRenderLayers.TexturePipelineKey(vertexColor, blendMode, depthTest);
        RenderPipeline pipeline = TEXTURE_PIPELINES.computeIfAbsent(
            pipelineKey,
            ignored -> {
                String suffix = (vertexColor ? "color_" : "plain_") + blendMode.name().toLowerCase(Locale.ROOT) + (depthTest ? "_depth" : "_nodepth");
                return RenderPipeline.builder(new Snippet[0])
                    .withLocation("soupapi/legacy_texture_" + suffix)
// Sourced by 648k.exe
                    .withVertexShader(vertexColor ? "core/position_tex_color" : "core/position_tex")
                    .withFragmentShader(vertexColor ? "core/position_tex_color" : "core/position_tex")
                    .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                    .withSampler("Sampler0")
                    .withBlend(blendFunction(blendMode))
                    .withDepthTestFunction(depthFunction(depthTest))
                    .withDepthWrite(false)
                    .withCull(false)
                    .withVertexFormat(vertexColor ? VertexFormats.POSITION_TEXTURE_COLOR : VertexFormats.POSITION_TEXTURE, DrawMode.QUADS)
                    .build();
            }
        );
        LegacyRenderLayers.TexturedLayerKey layerKey = new LegacyRenderLayers.TexturedLayerKey(texture, pipelineKey);
        return TEXTURED_LAYERS.computeIfAbsent(
            layerKey,
            ignored -> {
                String name = "soupapi_legacy_texture_"
                    + (vertexColor ? "color" : "plain")
                    + "_"
                    + blendMode.name().toLowerCase(Locale.ROOT)
                    + (depthTest ? "_depth" : "_nodepth");
                return RenderLayer.of(name, RenderSetup.builder(pipeline).texture("Sampler0", texture).translucent().expectedBufferSize(4096).build());
            }
        );
    }

    private static RenderLayer lineLayer(VertexFormat format, DrawMode drawMode, LegacyRenderLayers.BlendMode blendMode, boolean depthTest) {
// Sourced by 648k.exe
        LegacyRenderLayers.LinePipelineKey key = new LegacyRenderLayers.LinePipelineKey(format, drawMode, blendMode, depthTest);
        return LINE_LAYERS.computeIfAbsent(
            key,
            ignored -> {
                String suffix = suffix(drawMode, blendMode, depthTest) + (format == VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH ? "_width" : "_normal");
                RenderPipeline pipeline = RenderPipeline.builder(new Snippet[0])
                    .withLocation("soupapi/legacy_lines_" + suffix)
                    .withVertexShader("core/rendertype_lines")
                    .withFragmentShader("core/rendertype_lines")
                    .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                    .withBlend(blendFunction(blendMode))
                    .withDepthTestFunction(depthFunction(depthTest))
                    .withDepthWrite(false)
                    .withCull(false)
                    .withVertexFormat(format, drawMode)
                    .build();
                return RenderLayer.of("soupapi_legacy_lines_" + suffix, RenderSetup.builder(pipeline).translucent().expectedBufferSize(4096).build());
            }
        );
    }

    private static BlendFunction blendFunction(LegacyRenderLayers.BlendMode mode) {
        return switch (mode) {
            case TRANSLUCENT -> BlendFunction.TRANSLUCENT;
            case ADDITIVE -> LEGACY_ADDITIVE;
            case SCREEN -> LEGACY_SCREEN;
            case CONSTANT_ALPHA -> LEGACY_CONSTANT_ALPHA;
            case DESTINATION_ALPHA -> LEGACY_DESTINATION_ALPHA;
            case INVERT -> LEGACY_INVERT;
        };
    }

    private static DepthTestFunction depthFunction(boolean depthTest) {
        return depthTest ? DepthTestFunction.LEQUAL_DEPTH_TEST : DepthTestFunction.NO_DEPTH_TEST;
    }

    private static String suffix(DrawMode mode, LegacyRenderLayers.BlendMode blendMode, boolean depthTest) {
        return mode.name().toLowerCase(Locale.ROOT) + "_" + blendMode.name().toLowerCase(Locale.ROOT) + (depthTest ? "_depth" : "_nodepth");
    }

    public enum BlendMode {
        TRANSLUCENT,
        ADDITIVE,
        SCREEN,
        CONSTANT_ALPHA,
        DESTINATION_ALPHA,
        INVERT;
    }

    private record ColorPipelineKey(DrawMode drawMode, LegacyRenderLayers.BlendMode blendMode, boolean depthTest) {
    }

    private record LinePipelineKey(VertexFormat format, DrawMode drawMode, LegacyRenderLayers.BlendMode blendMode, boolean depthTest) {
    }

    private record TexturePipelineKey(boolean vertexColor, LegacyRenderLayers.BlendMode blendMode, boolean depthTest) {
    }

    private record TexturedLayerKey(Identifier texture, LegacyRenderLayers.TexturePipelineKey pipelineKey) {
    }
}

