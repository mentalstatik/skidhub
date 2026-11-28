package water.client.internal;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.util.Identifier;

public final class RenderPipelineRegistry {
  private static final RenderPipeline[] RENDER_PIPELINE_ARRAY = new RenderPipeline[11];
  private static final Map<RenderPipelineRegistry.TextureKey, RenderLayer>
      RENDER_LAYERS_BY_TEXTURE_KEY = new HashMap<>();

  private RenderPipelineRegistry() {}

  public static RenderLayer get(Identifier texture2, int intValue) {
    int level2 = Math.clamp(intValue, 1, 10);
    var map = RENDER_LAYERS_BY_TEXTURE_KEY;
    RenderPipelineRegistry.TextureKey textureKey =
        new RenderPipelineRegistry.TextureKey(texture2, level2);
    Identifier id = texture2;
    return map.computeIfAbsent(
        textureKey,
        textureKey2 -> {
          StorageRenderer.ensureInitialized();
          if (RENDER_PIPELINE_ARRAY[level2] == null) {
            RenderPipeline[] renderPipelineArray = RENDER_PIPELINE_ARRAY;
            RenderPipeline pipeline =
                RenderPipeline.builder(RenderPipelines.ENTITY_SNIPPET)
                    .withLocation(Identifier.of("waterclient", "pipeline/totem_color_" + level2))
                    .withFragmentShader(Identifier.of("waterclient", "core/totem_color"))
                    .withSampler("Sampler1")
                    .withShaderDefine("GLOW_STRENGTH", level2 / 10.0F)
                    .withBlend(BlendFunction.TRANSLUCENT)
                    .withCull(false)
                    .build();
            renderPipelineArray[level2] = RenderPipelines.register(pipeline);
          }
          return RenderLayer.of(
              "waterclient/totem_color_" + level2,
              RenderSetup.builder(RENDER_PIPELINE_ARRAY[level2])
                  .texture("Sampler0", id)
                  .useLightmap()
                  .useOverlay()
                  .build());
        });
  }

  private record TextureKey(Identifier texture, int level) {
    public Identifier texture() {
      return this.texture;
    }

    public int level() {
      return this.level;
    }
  }
}
