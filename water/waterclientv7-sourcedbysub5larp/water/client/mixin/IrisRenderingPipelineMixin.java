package water.client.mixin;

import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.IrisCompatibility;

@Pseudo
@org.spongepowered.asm.mixin.Mixin(
    targets = "net/irisshaders/iris/pipeline/IrisRenderingPipeline",
    remap = false)
public abstract class IrisRenderingPipelineMixin {
  @Inject(method = "finalizeLevelRendering", at = @At("TAIL"), remap = false, require = 0)
  private void waterclient_renderHandsFlameAfterIrisFinalPass(CallbackInfo callbackInfo) {
    IrisCompatibility.getFramebuffer();
  }
}
