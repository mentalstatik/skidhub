package water.client.mixin;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldView;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.Biome.Precipitation;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.legacy.module.AmbienceModule;

@org.spongepowered.asm.mixin.Mixin(Biome.class)
public abstract class BiomeMixin {
  @Inject(method = "hasPrecipitation()Z", at = @At("HEAD"), cancellable = true)
  private void waterclient_hasAmbiencePrecipitation(
      CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    AmbienceModule instance = AmbienceModule.isInstance();
    Precipitation precipitation = instance != null ? instance.is() : null;
    if (precipitation != null) {
      callbackInfoReturnable.setReturnValue(precipitation != Precipitation.NONE);
    }
  }

  @Inject(
      method =
          "getPrecipitation(Lnet/minecraft/util/math/BlockPos;I)Lnet/minecraft/world/biome/Biome$Precipitation;",
      at = @At("HEAD"),
      cancellable = true)
  private void waterclient_getAmbiencePrecipitationAtPos(
      BlockPos blockPos,
      int intValue,
      CallbackInfoReturnable<Precipitation> callbackInfoReturnable) {
    AmbienceModule instance = AmbienceModule.isInstance();
    Precipitation returnValue = instance != null ? instance.is() : null;
    if (returnValue != null) {
      callbackInfoReturnable.setReturnValue(returnValue);
    }
  }

  @Inject(
      method = "isCold(Lnet/minecraft/util/math/BlockPos;I)Z",
      at = @At("HEAD"),
      cancellable = true)
  private void waterclient_coldEnoughForAmbienceSnow(
      BlockPos blockPos, int intValue, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    AmbienceModule instance = AmbienceModule.isInstance();
    Precipitation precipitation = instance != null ? instance.is() : null;
    if (precipitation == Precipitation.SNOW) {
      callbackInfoReturnable.setReturnValue(true);
    } else if (precipitation == Precipitation.RAIN || precipitation == Precipitation.NONE) {
      callbackInfoReturnable.setReturnValue(false);
    }
  }

  @Inject(
      method = "canSetIce(Lnet/minecraft/world/WorldView;Lnet/minecraft/util/math/BlockPos;)Z",
      at = @At("HEAD"),
      cancellable = true)
  private void waterclient_warmEnoughForAmbienceRain(
      WorldView worldView,
      BlockPos blockPos,
      CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    AmbienceModule instance = AmbienceModule.isInstance();
    Precipitation precipitation = instance != null ? instance.is() : null;
    if (precipitation == Precipitation.SNOW) {
      callbackInfoReturnable.setReturnValue(false);
    } else if (precipitation == Precipitation.RAIN) {
      callbackInfoReturnable.setReturnValue(true);
    }
  }
}
