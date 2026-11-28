package water.client.mixin;

import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.NoRenderModule;

@org.spongepowered.asm.mixin.Mixin(World.class)
public class WorldMixin {
  @Inject(method = "getRainGradient", at = @At("HEAD"), cancellable = true)
  private void water$hideRainGradient(
      float floatValue, CallbackInfoReturnable<Float> callbackInfoReturnable) {
    if (NoRenderModule.isEnabledForNoRenderModule()) {
      callbackInfoReturnable.setReturnValue(0.0F);
    }
  }

  @Inject(method = "getThunderGradient", at = @At("HEAD"), cancellable = true)
  private void water$hideThunderGradient(
      float floatValue, CallbackInfoReturnable<Float> callbackInfoReturnable) {
    if (NoRenderModule.isEnabledForThunderSetting()) {
      callbackInfoReturnable.setReturnValue(0.0F);
    }
  }

  @Inject(
      method =
          "playSoundClient(DDDLnet/minecraft/sound/SoundEvent;Lnet/minecraft/sound/SoundCategory;FFZ)V",
      at = @At("HEAD"),
      cancellable = true)
  private void water$cancelWeatherPointSound(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      SoundEvent soundEvent,
      SoundCategory soundCategory,
      float floatValue,
      float floatValue2,
      boolean flag,
      CallbackInfo callbackInfo) {
    if (NoRenderModule.isEnabled(soundEvent)) {
      callbackInfo.cancel();
    }
  }

  @Inject(
      method =
          "playSoundAtBlockCenterClient(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/sound/SoundEvent;Lnet/minecraft/sound/SoundCategory;FFZ)V",
      at = @At("HEAD"),
      cancellable = true)
  private void water$cancelWeatherBlockSound(
      BlockPos blockPos,
      SoundEvent soundEvent,
      SoundCategory soundCategory,
      float floatValue,
      float floatValue2,
      boolean flag,
      CallbackInfo callbackInfo) {
    if (NoRenderModule.isEnabled(soundEvent)) {
      callbackInfo.cancel();
    }
  }
}
