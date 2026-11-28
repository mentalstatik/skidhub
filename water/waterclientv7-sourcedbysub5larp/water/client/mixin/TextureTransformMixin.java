package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.TextureTransform;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.CustomGlintModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(TextureTransform.class)
public class TextureTransformMixin {
  @Redirect(
      method = "getGlintTransformation",
      at = @At(value = "INVOKE", target = "Ljava/lang/Double;doubleValue()D"))
  private static double water$customGlintSpeed(Double doubleValue) {
    return CustomGlintModule.isEnabledForINSTANCE()
        ? CustomGlintModule.isEnabledForSpeedSetting()
        : doubleValue;
  }

  @Inject(method = "getGlintTransformation", at = @At("RETURN"), cancellable = true)
  private static void water$scaleGlint(
      float floatValue, CallbackInfoReturnable<Matrix4f> callbackInfoReturnable) {
    if (CustomGlintModule.isEnabledForINSTANCE()) {
      callbackInfoReturnable.setReturnValue(
          callbackInfoReturnable
              .getReturnValue()
              .scale(1.0F / CustomGlintModule.isEnabledForGlintScaleSetting()));
    }
  }
}
