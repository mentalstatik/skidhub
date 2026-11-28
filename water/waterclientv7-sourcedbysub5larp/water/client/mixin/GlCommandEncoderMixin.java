package water.client.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gl.GlCommandEncoder;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ColoredWorldMesh;
import water.client.internal.StorageTracerRenderer;

@org.spongepowered.asm.mixin.Mixin(value = GlCommandEncoder.class, priority = 900)
public abstract class GlCommandEncoderMixin {
  @Inject(method = "setPipelineAndApplyState", at = @At("TAIL"))
  private void water$applyTracerRasterization(
      RenderPipeline renderPipeline, CallbackInfo callbackInfo) {
    if (StorageTracerRenderer.matchesRenderPipeline(renderPipeline)
        || ColoredWorldMesh.matchesRenderPipeline(renderPipeline)) {
      GL11.glEnable(2848);
      GL11.glLineWidth(1.0F);
    }
  }
}
