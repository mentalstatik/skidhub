package water.client.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.UniformDescription;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.WorldBorderRendering;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CustomSkyRenderer;
import water.client.legacy.module.AmbienceModule;

@org.spongepowered.asm.mixin.Mixin(WorldBorderRendering.class)
public abstract class WorldBorderRenderingMixin {
  @Unique private static RenderPipeline waterclient_noDepthPipeline;
  @Unique private static boolean waterclient_pipelineFailed;

  @Inject(method = "render", at = @At("HEAD"), require = 0)
  private void waterclient_applySkyBeforeBorder(CallbackInfo callbackInfo) {
    AmbienceModule instance = AmbienceModule.isInstance();
    if (instance != null && instance.isEnabledForCustomSkySetting()) {
      MinecraftClient.getInstance().getFramebuffer();
      CustomSkyRenderer.initialize();
    }
  }

  @Redirect(
      method = "render",
      at =
          @At(
              value = "FIELD",
              target =
                  "Lnet/minecraft/client/gl/RenderPipelines;RENDERTYPE_WORLD_BORDER:Lcom/mojang/blaze3d/pipeline/RenderPipeline;",
              opcode = 178),
      require = 0)
  private RenderPipeline waterclient_borderPipeline() {
    AmbienceModule instance = AmbienceModule.isInstance();
    if (instance != null && instance.isEnabledForCustomSkySetting()) {
      RenderPipeline renderPipeline = waterclient_noDepthWrite();
      return renderPipeline != null ? renderPipeline : RenderPipelines.RENDERTYPE_WORLD_BORDER;
    } else {
      return RenderPipelines.RENDERTYPE_WORLD_BORDER;
    }
  }

  @Unique
  private static RenderPipeline waterclient_noDepthWrite() {
    if (waterclient_pipelineFailed) {
      return null;
    }
    if (waterclient_noDepthPipeline != null) {
      return waterclient_noDepthPipeline;
    }
    try {
      RenderPipeline RENDERTYPE_WORLD_BORDER = RenderPipelines.RENDERTYPE_WORLD_BORDER;
      Builder builder =
          RenderPipeline.builder()
              .withLocation(Identifier.of("waterclient", "pipeline/world_border_no_depth"))
              .withVertexShader(Identifier.of("waterclient", "core/world_border_fade"))
              .withFragmentShader(Identifier.of("waterclient", "core/world_border_fade"))
              .withVertexFormat(
                  RENDERTYPE_WORLD_BORDER.getVertexFormat(),
                  RENDERTYPE_WORLD_BORDER.getVertexFormatMode())
              .withCull(RENDERTYPE_WORLD_BORDER.isCull())
              .withDepthTestFunction(RENDERTYPE_WORLD_BORDER.getDepthTestFunction())
              .withDepthBias(
                  RENDERTYPE_WORLD_BORDER.getDepthBiasScaleFactor(),
                  RENDERTYPE_WORLD_BORDER.getDepthBiasConstant())
              .withDepthWrite(false);
      RENDERTYPE_WORLD_BORDER.getBlendFunction().ifPresent(builder::withBlend);
      for (String sampler : RENDERTYPE_WORLD_BORDER.getSamplers()) {
        builder.withSampler(sampler);
      }
      for (UniformDescription uniformDescription : RENDERTYPE_WORLD_BORDER.getUniforms()) {
        if (uniformDescription.textureFormat() != null) {
          builder.withUniform(
              uniformDescription.name(),
              uniformDescription.type(),
              uniformDescription.textureFormat());
        } else {
          builder.withUniform(uniformDescription.name(), uniformDescription.type());
        }
      }
      waterclient_noDepthPipeline = RenderPipelines.register(builder.build());
    } catch (Throwable failure) {
      waterclient_pipelineFailed = true;
    }
    return waterclient_noDepthPipeline;
  }

  @Unique
  private static Throwable computeThrowable(Throwable throwable) {
    return throwable;
  }

  @Unique
  private static Throwable computeThrowableWithThrowable(Throwable throwable) {
    return throwable;
  }
}
