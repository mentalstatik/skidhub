package water.client.mixin;

import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.IrisCompatibility;

@Pseudo
@org.spongepowered.asm.mixin.Mixin(
    targets = "net/irisshaders/iris/compat/sodium/impl/shader_hand/ShaderHandRenderer",
    remap = false)
public abstract class ShaderHandRendererMixin {
  @Inject(
      method = {"renderSolid", "renderTranslucent"},
      at =
          @At(
              value = "INVOKE",
              target = "Lcom/mojang/blaze3d/systems/RenderSystem;backupProjectionMatrix()V"),
      remap = false,
      require = 0)
  private void waterclient_beginHandsFlameDepthCapture(CallbackInfo callbackInfo) {
    IrisCompatibility.isEnabled();
  }

  @Inject(
      method = {"renderSolid", "renderTranslucent"},
      at = @At("TAIL"),
      remap = false,
      require = 0)
  private void waterclient_endHandsFlameDepthCapture(CallbackInfo callbackInfo) {
    IrisCompatibility.isEnabledAndModLoaded();
  }
}
