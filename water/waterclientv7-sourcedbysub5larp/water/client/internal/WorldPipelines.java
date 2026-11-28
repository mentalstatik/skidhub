package water.client.internal;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public final class WorldPipelines {
  private static final RenderPipeline pipelineWorldPositionColorQuadsRenderPipeline;
  private static final RenderPipeline pipelineWorldPositionColorQuadsNoDepthRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
              .withLocation(
                  Identifier.of("waterclient", "pipeline/world/position_color_quads_no_depth"))
              .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
              .withCull(false)
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .build());
  private static final RenderPipeline pipelineWorldPositionColorQuadsNoDepthBlendRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
              .withLocation(
                  Identifier.of(
                      "waterclient", "pipeline/world/position_color_quads_no_depth_blend"))
              .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
              .withCull(false)
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withBlend(BlendFunction.LIGHTNING)
              .build());
  private static final RenderPipeline pipelineWorldLinesRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.RENDERTYPE_LINES_SNIPPET)
              .withLocation(Identifier.of("waterclient", "pipeline/world/lines"))
              .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL, DrawMode.LINES)
              .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
              .withDepthWrite(true)
              .build());
  private static final RenderPipeline pipelineWorldLinesNoDepthRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.RENDERTYPE_LINES_SNIPPET)
              .withLocation(Identifier.of("waterclient", "pipeline/world/lines_no_depth"))
              .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL, DrawMode.LINES)
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .build());
  private static final RenderPipeline pipelineWorldTexturedQuadsRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.POSITION_TEX_COLOR_SNIPPET)
              .withLocation(Identifier.of("waterclient", "pipeline/world/textured_quads"))
              .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
              .withCull(false)
              .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
              .withDepthWrite(false)
              .withBlend(BlendFunction.TRANSLUCENT)
              .build());
  private static final RenderPipeline pipelineWorldTexturedQuadsAdditiveRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.POSITION_TEX_COLOR_SNIPPET)
              .withLocation(Identifier.of("waterclient", "pipeline/world/textured_quads_additive"))
              .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
              .withCull(false)
              .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
              .withDepthWrite(false)
              .withBlend(BlendFunction.ADDITIVE)
              .build());
  private static final RenderPipeline pipelineWorldTexturedQuadsNoDepthAdditiveRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.POSITION_TEX_COLOR_SNIPPET)
              .withLocation(
                  Identifier.of("waterclient", "pipeline/world/textured_quads_no_depth_additive"))
              .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
              .withCull(false)
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withBlend(BlendFunction.ADDITIVE)
              .build());
  private static final RenderPipeline pipelineWorldTexturedQuadsNoDepthRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.POSITION_TEX_COLOR_SNIPPET)
              .withLocation(Identifier.of("waterclient", "pipeline/world/textured_quads_no_depth"))
              .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
              .withCull(false)
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withBlend(BlendFunction.TRANSLUCENT)
              .build());
  private static final RenderLayer RENDER_LAYER;
  private static final RenderLayer RENDER_LAYERRenderLayer =
      RenderLayer.of(
          "waterclient/world/position_color_quads_no_depth",
          RenderSetup.builder(pipelineWorldPositionColorQuadsNoDepthRenderPipeline)
              .expectedBufferSize(1024)
              .translucent()
              .build());
  private static final RenderLayer primaryRENDER_LAYER =
      RenderLayer.of(
          "waterclient/world/position_color_quads_no_depth_blend",
          RenderSetup.builder(pipelineWorldPositionColorQuadsNoDepthBlendRenderPipeline)
              .expectedBufferSize(1024)
              .translucent()
              .build());
  private static final RenderLayer secondaryRENDER_LAYER =
      RenderLayer.of(
          "waterclient/world/textured_quads",
          RenderSetup.builder(pipelineWorldTexturedQuadsRenderPipeline)
              .expectedBufferSize(1024)
              .translucent()
              .build());
  private static final RenderLayer tertiaryRENDER_LAYER =
      RenderLayer.of(
          "waterclient/world/textured_quads_additive",
          RenderSetup.builder(pipelineWorldTexturedQuadsAdditiveRenderPipeline)
              .expectedBufferSize(1024)
              .translucent()
              .build());
  private static final RenderLayer quaternaryRENDER_LAYER =
      RenderLayer.of(
          "waterclient/world/textured_quads_no_depth_additive",
          RenderSetup.builder(pipelineWorldTexturedQuadsNoDepthAdditiveRenderPipeline)
              .expectedBufferSize(1024)
              .translucent()
              .build());
  private static final RenderLayer quinaryRENDER_LAYER =
      RenderLayer.of(
          "waterclient/world/textured_quads_no_depth",
          RenderSetup.builder(pipelineWorldTexturedQuadsNoDepthRenderPipeline)
              .expectedBufferSize(1024)
              .translucent()
              .build());
  private static final Map<Double, RenderLayer> RENDER_LAYERS_BY_DOUBLE = new ConcurrentHashMap<>();
  private static final Map<Double, RenderLayer> RENDER_LAYERS_BY_DOUBLEMap =
      new ConcurrentHashMap<>();

  private WorldPipelines() {}

  public static RenderLayer getRENDER_LAYER() {
    return RENDER_LAYER;
  }

  public static RenderLayer getRENDER_LAYERRenderLayer() {
    return RENDER_LAYERRenderLayer;
  }

  public static RenderLayer getPrimaryRENDER_LAYER() {
    return primaryRENDER_LAYER;
  }

  public static RenderLayer getSecondaryRENDER_LAYER() {
    return secondaryRENDER_LAYER;
  }

  public static RenderLayer of(Identifier id) {
    return RenderLayer.of(
        id.toString(),
        RenderSetup.builder(pipelineWorldTexturedQuadsNoDepthRenderPipeline)
            .expectedBufferSize(1024)
            .translucent()
            .texture("Sampler0", id)
            .build());
  }

  public static RenderLayer ofWithIdentifier(Identifier id) {
    return RenderLayer.of(
        id.toString(),
        RenderSetup.builder(pipelineWorldTexturedQuadsRenderPipeline)
            .expectedBufferSize(1024)
            .translucent()
            .texture("Sampler0", id)
            .build());
  }

  public static RenderLayer ofAndBuilder(Identifier id) {
    return RenderLayer.of(
        id.toString(),
        RenderSetup.builder(pipelineWorldTexturedQuadsAdditiveRenderPipeline)
            .expectedBufferSize(1024)
            .translucent()
            .texture("Sampler0", id)
            .build());
  }

  public static RenderLayer ofAndExpectedBufferSize(Identifier id) {
    return RenderLayer.of(
        id.toString(),
        RenderSetup.builder(pipelineWorldTexturedQuadsNoDepthAdditiveRenderPipeline)
            .expectedBufferSize(1024)
            .translucent()
            .texture("Sampler0", id)
            .build());
  }

  public static RenderLayer LINES(double doubleValue) {
    double doubleValue2 = isFinite(doubleValue);
    return RENDER_LAYERS_BY_DOUBLE.computeIfAbsent(
        doubleValue2,
        doubleValue3 -> {
          double doubleValue4 = doubleValue3;
          RenderPipeline renderPipeline = pipelineWorldLinesRenderPipeline;
          return of(doubleValue4, "waterclient/world/lines", renderPipeline);
        });
  }

  public static RenderLayer LINES_NO_DEPTH(double doubleValue) {
    double doubleValue2 = isFinite(doubleValue);
    return RENDER_LAYERS_BY_DOUBLEMap.computeIfAbsent(
        doubleValue2,
        doubleValue3 -> {
          double doubleValue4 = doubleValue3;
          RenderPipeline renderPipeline = pipelineWorldLinesNoDepthRenderPipeline;
          return of(doubleValue4, "waterclient/world/lines_no_depth", renderPipeline);
        });
  }

  private static RenderLayer of(double doubleValue, String text, RenderPipeline renderPipeline) {
    return RenderLayer.of(
        text + "/" + (doubleValue == 0.0 ? "default" : Double.toHexString(doubleValue)),
        RenderSetup.builder(renderPipeline).expectedBufferSize(256).translucent().build());
  }

  public static RenderLayer computeWorldLayerAccess(
      RenderLayer renderLayer, Consumer<RenderPass> consumer) {
    Objects.requireNonNull(renderLayer, "renderLayer");
    WorldLayerAccess.computeWorldLayerAccess(renderLayer).withRenderPassSetup(consumer);
    return renderLayer;
  }

  private static double isFinite(double doubleValue) {
    if (!Double.isFinite(doubleValue)) {
      throw new IllegalArgumentException("Line width must be finite.");
    } else if (doubleValue < 0.0) {
      throw new IllegalArgumentException("Line width cannot be negative.");
    } else {
      return doubleValue == 0.0 ? 0.0 : doubleValue;
    }
  }

  static {
    Snippet[] snippetArray;
    Snippet[] snippets = snippetArray = new Snippet[1];
    snippetArray[0] = RenderPipelines.POSITION_COLOR_SNIPPET;
    pipelineWorldPositionColorQuadsRenderPipeline =
        RenderPipelines.register(
            RenderPipeline.builder(snippets)
                .withLocation(Identifier.of("waterclient", "pipeline/world/position_color_quads"))
                .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
                .withCull(false)
                .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                .withDepthWrite(true)
                .build());
    RENDER_LAYER =
        RenderLayer.of(
            "waterclient/world/position_color_quads",
            RenderSetup.builder(pipelineWorldPositionColorQuadsRenderPipeline)
                .expectedBufferSize(1024)
                .translucent()
                .build());
  }
}
