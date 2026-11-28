package water.client.mixin;

import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.legacy.module.CameraSettingsModule;

@org.spongepowered.asm.mixin.Mixin(Camera.class)
public abstract class CameraSmoothF5Mixin {
  @ModifyArg(
      method = "update",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;clipToSpace(F)F"),
      index = 0,
      require = 0)
  private float waterclient_smoothF5(float floatValue) {
    float enabledForSmoothF5SettingBooleanSetting =
        CameraSettingsModule.isEnabledForSmoothF5SettingBooleanSetting();
    return enabledForSmoothF5SettingBooleanSetting >= 1.0F
        ? floatValue
        : floatValue * enabledForSmoothF5SettingBooleanSetting;
  }
}
