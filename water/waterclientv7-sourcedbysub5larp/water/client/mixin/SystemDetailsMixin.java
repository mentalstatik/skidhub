package water.client.mixin;

import net.minecraft.util.SystemDetails;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@org.spongepowered.asm.mixin.Mixin(SystemDetails.class)
public abstract class SystemDetailsMixin {
  @Inject(method = "tryAddGroup", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_skipOshiHardwareReport(
      String msdfFont, Runnable runnable, CallbackInfo callbackInfo) {
    if ("hardware".equals(msdfFont)) {
      callbackInfo.cancel();
    }
  }
}
