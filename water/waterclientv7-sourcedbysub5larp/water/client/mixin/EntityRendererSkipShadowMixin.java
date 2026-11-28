package water.client.mixin;

import net.minecraft.client.render.entity.EntityRenderer;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.OptimizationModule;

@org.spongepowered.asm.mixin.Mixin(EntityRenderer.class)
public abstract class EntityRendererSkipShadowMixin {
  @Inject(method = "updateShadow", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_skipShadow(CallbackInfo callbackInfo) {
    if (OptimizationModule.isEnabledAndEnabledForINSTANCE()) {
      callbackInfo.cancel();
    }
  }
}
