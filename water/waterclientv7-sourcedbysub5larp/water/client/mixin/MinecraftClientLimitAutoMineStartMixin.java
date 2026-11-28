package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;
import water.client.module.features.AutoMineModule;
import water.client.module.features.SpawnerProtectModule;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public class MinecraftClientLimitAutoMineStartMixin {
  @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
  private void water$limitAutoMineStart(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    MinecraftClient minecraftClient =
        ((net.minecraft.client.MinecraftClient)
            (net.minecraft.client.MinecraftClient)
                (net.minecraft.client.MinecraftClient)
                    (net.minecraft.client.MinecraftClient) (Object) this);
    for (FeatureModule featureModule : ModuleManager.INSTANCE.getFeatureModules()) {
      if (featureModule instanceof AutoMineModule autoMineModule && autoMineModule.isEnabled()) {
        if (minecraftClient.currentScreen != null
            || !(minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult
                && blockHitResult.getType() == Type.BLOCK
                && autoMineModule.canMainHandStack(blockHitResult))) {
          callbackInfoReturnable.setReturnValue(false);
        }
        return;
      }
    }
  }

  @Inject(method = "handleBlockBreaking", at = @At("HEAD"), cancellable = true)
  private void water$limitAutoMine(boolean flag, CallbackInfo callbackInfo) {
    if (SpawnerProtectModule.isEnabledAndEnabledForINSTANCE()) {
      callbackInfo.cancel();
    } else {
      MinecraftClient minecraftClient =
          ((net.minecraft.client.MinecraftClient)
              (net.minecraft.client.MinecraftClient)
                  (net.minecraft.client.MinecraftClient)
                      (net.minecraft.client.MinecraftClient) (Object) this);
      for (FeatureModule featureModule : ModuleManager.INSTANCE.getFeatureModules()) {
        if (featureModule instanceof AutoMineModule autoMineModule && autoMineModule.isEnabled()) {
          if (minecraftClient.currentScreen != null
              || !(minecraftClient.crosshairTarget instanceof BlockHitResult blockHitResult
                  && blockHitResult.getType() == Type.BLOCK
                  && autoMineModule.canMainHandStack(blockHitResult))) {
            if (minecraftClient.interactionManager != null) {
              minecraftClient.interactionManager.cancelBlockBreaking();
            }
            callbackInfo.cancel();
          }
          return;
        }
      }
    }
  }
}
