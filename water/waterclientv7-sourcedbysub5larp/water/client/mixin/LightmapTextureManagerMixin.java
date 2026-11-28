package water.client.mixin;

import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import water.client.legacy.module.AmbienceModule;

@org.spongepowered.asm.mixin.Mixin(LightmapTextureManager.class)
public abstract class LightmapTextureManagerMixin {
  @Redirect(
      method = "update",
      at = @At(value = "INVOKE", target = "Ljava/lang/Double;floatValue()F", ordinal = 1),
      require = 0)
  private float waterclient_ambienceBrightness(Double doubleValue) {
    float floatValue = doubleValue.floatValue();
    AmbienceModule instance = AmbienceModule.isInstance();
    if (instance != null && instance.isEnabled()) {
      float brightness = instance.getBrightness();
      return brightness >= 0.0F
          ? Math.max(floatValue, brightness * 10.0F)
          : Math.max(floatValue * (1.0F + brightness), 0.08F);
    } else {
      return floatValue;
    }
  }
}
