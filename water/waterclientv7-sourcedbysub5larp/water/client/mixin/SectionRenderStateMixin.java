package water.client.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.render.BlockRenderLayerGroup;
import net.minecraft.client.render.SectionRenderState;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.FogBlurRenderer;
import water.client.internal.TerrainWaveRenderer;
import water.client.legacy.module.FogBlurModule;

@org.spongepowered.asm.mixin.Mixin(SectionRenderState.class)
public class SectionRenderStateMixin {
  @Inject(method = "renderSection", at = @At("HEAD"), require = 0)
  private void waterclient_captureOpaqueDepth(
      BlockRenderLayerGroup blockRenderLayerGroup,
      GpuSampler gpuSampler,
      CallbackInfo callbackInfo) {
    try {
      if (blockRenderLayerGroup != BlockRenderLayerGroup.TRANSLUCENT) {
        return;
      }
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      FogBlurModule instanceForINSTANCE = FogBlurModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null
          && instanceForINSTANCE.isEnabled()
          && !FogBlurRenderer.isEnabled()) {
        FogBlurRenderer.captureOpaqueDepth(framebuffer);
      }
    } catch (Throwable failure) {
    }
  }

  @Redirect(
      method = "renderSection",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"),
      require = 0)
  private void waterclient_swapWavePipeline(RenderPass renderPass, RenderPipeline pipeline) {
    try {
      RenderPipeline closed = TerrainWaveRenderer.isClosed(pipeline);
      if (closed != pipeline) {
        renderPass.setPipeline(closed);
        TerrainWaveRenderer.isClosed(renderPass);
        return;
      }
    } catch (Throwable failure) {
    }
    renderPass.setPipeline(pipeline);
  }

  @Unique
  private static Throwable computeThrowable(Throwable throwable) {
    return throwable;
  }
}
