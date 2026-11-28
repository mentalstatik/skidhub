package water.client.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.client.render.SkyRendering;
import net.minecraft.client.render.state.SkyRenderState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.AmbienceModule;
import water.client.legacy.module.KillEffectModule;

@org.spongepowered.asm.mixin.Mixin(SkyRendering.class)
public abstract class SkyRenderingMixin {
  @Inject(method = "updateRenderState", at = @At("RETURN"), require = 0)
  private void waterclient_ambienceSkyColor(
      ClientWorld clientWorld,
      float floatValue,
      Camera camera,
      SkyRenderState skyRenderState,
      CallbackInfo callbackInfo) {
    AmbienceModule instance = AmbienceModule.isInstance();
    float floatValue2;
    if (instance != null
        && instance.isEnabled()
        && Float.isFinite(
            floatValue2 = KillEffectModule.clampForChangeSaturationSetting() * instance.clamp())
        && Math.abs(floatValue2 - 1.0F) > 5.0E-4F) {
      skyRenderState.skyColor = applySaturation(skyRenderState.skyColor, floatValue2);
      skyRenderState.sunriseAndSunsetColor =
          applySaturation(skyRenderState.sunriseAndSunsetColor, floatValue2);
    }
  }

  private static int applySaturation(int intValue, float floatValue) {
    float floatValue2 = (intValue >> 16 & 0xFF) / 255.0F;
    float floatValue3 = (intValue >> 8 & 0xFF) / 255.0F;
    float floatValue4 = (intValue & 0xFF) / 255.0F;
    float floatValue5 = floatValue2 * 0.2126F + floatValue3 * 0.7152F + floatValue4 * 0.0722F;
    floatValue2 =
        MathHelper.clamp(floatValue5 + (floatValue2 - floatValue5) * floatValue, 0.0F, 1.0F);
    floatValue3 =
        MathHelper.clamp(floatValue5 + (floatValue3 - floatValue5) * floatValue, 0.0F, 1.0F);
    floatValue4 =
        MathHelper.clamp(floatValue5 + (floatValue4 - floatValue5) * floatValue, 0.0F, 1.0F);
    return (intValue >> 24 & 0xFF) << 24
        | (int) (floatValue2 * 255.0F) << 16
        | (int) (floatValue3 * 255.0F) << 8
        | (int) (floatValue4 * 255.0F);
  }
}
