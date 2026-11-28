package water.client.internal;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public final class LowFireRenderer {
  private static final RenderPipeline pipelineLowFireRenderPipeline;
  private static final Map<Identifier, RenderLayer> RENDER_LAYERS_BY_IDENTIFIER = new HashMap<>();

  private LowFireRenderer() {}

  public static RenderLayer get(Identifier identifier) {
    return RENDER_LAYERS_BY_IDENTIFIER.computeIfAbsent(
        identifier,
        id ->
            RenderLayer.of(
                "waterclient/low_fire",
                RenderSetup.builder(pipelineLowFireRenderPipeline)
                    .texture("Sampler0", id)
                    .build()));
  }

  static {
    Snippet[] snippetArray;
    Snippet[] snippets = snippetArray = new Snippet[1];
    snippetArray[0] = RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET;
    RenderPipeline pipeline =
        RenderPipeline.builder(snippets)
            .withLocation(Identifier.of("waterclient", "pipeline/low_fire"))
            .withVertexShader(Identifier.ofVanilla("core/position_tex_color"))
            .withFragmentShader(Identifier.of("waterclient", "core/low_fire"))
            .withSampler("Sampler0")
            .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .build();
    pipelineLowFireRenderPipeline = RenderPipelines.register(pipeline);
  }
}
