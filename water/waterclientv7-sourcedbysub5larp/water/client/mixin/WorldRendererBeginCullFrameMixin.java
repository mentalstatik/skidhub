package water.client.mixin;

import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.OcclusionCuller;
import water.client.legacy.module.OptimizationModule;

@org.spongepowered.asm.mixin.Mixin(WorldRenderer.class)
public abstract class WorldRendererBeginCullFrameMixin {
  @Inject(method = "fillEntityRenderStates", at = @At("HEAD"), require = 0)
  private void waterclient_beginCullFrame(CallbackInfo callbackInfo) {
    OcclusionCuller.clear();
  }

  @ModifyArg(
      method = "fillEntityRenderStates",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/entity/Entity;setRenderDistanceMultiplier(D)V"),
      index = 0,
      require = 0)
  private double waterclient_scaleEntityDistance(double doubleValue) {
    return OptimizationModule.isEnabledForINSTANCE(doubleValue);
  }

  @Inject(method = "renderClouds", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_skipClouds(CallbackInfo callbackInfo) {
    if (OptimizationModule.isEnabledAndIs()) {
      callbackInfo.cancel();
    }
  }
}
