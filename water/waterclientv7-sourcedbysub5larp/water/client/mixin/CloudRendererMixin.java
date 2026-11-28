package water.client.mixin;

import net.minecraft.client.render.CloudRenderer;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.AmbienceModule;

@org.spongepowered.asm.mixin.Mixin(CloudRenderer.class)
public abstract class CloudRendererMixin {
  @Inject(method = "renderClouds", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_cutCloudsForCustomSky(CallbackInfo callbackInfo) {
    AmbienceModule instance = AmbienceModule.isInstance();
    if (instance != null && instance.isEnabledForCustomSkySetting()) {
      callbackInfo.cancel();
    }
  }
}
