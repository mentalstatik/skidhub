package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.world.ClientWorld.Properties;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.AmbienceModule;

@org.spongepowered.asm.mixin.Mixin(ClientWorld.class)
public abstract class ClientWorldFlatBlockFacesMixin {
  @Shadow @Final private Properties clientWorldProperties;

  @ModifyReturnValue(method = "getBrightness", at = @At("RETURN"))
  private float waterclient_flatBlockFaces(float floatValue) {
    AmbienceModule instance = AmbienceModule.isInstance();
    return instance != null && instance.isEnabledForNoBlockShadingSetting() ? 1.0F : floatValue;
  }

  @Inject(method = "tickTime", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_tickAmbienceTime(CallbackInfo callbackInfo) {
    AmbienceModule instance = AmbienceModule.isInstance();
    if (instance != null && instance.isEnabled()) {
      ClientWorld clientWorld =
          ((net.minecraft.client.world.ClientWorld)
              (net.minecraft.client.world.ClientWorld)
                  (net.minecraft.client.world.ClientWorld)
                      (net.minecraft.client.world.ClientWorld) (Object) this);
      this.clientWorldProperties.setTimeOfDay(instance.isForModeSetting());
      instance.isRaining(clientWorld, this.clientWorldProperties);
      callbackInfo.cancel();
    }
  }
}
