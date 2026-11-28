package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.features.SpawnerProtectModule;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public class MinecraftClientProtectBreakingMixin {
  @Inject(method = "handleBlockBreaking", at = @At("HEAD"), cancellable = true)
  private void water$protectBreaking(boolean flag, CallbackInfo callbackInfo) {
    if (SpawnerProtectModule.isEnabledAndEnabledForINSTANCE()) {
      callbackInfo.cancel();
    }
  }
}
