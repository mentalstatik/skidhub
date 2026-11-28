package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.HitAnimationModule;
import water.client.module.features.SwingSpeedModule;

@org.spongepowered.asm.mixin.Mixin(LivingEntity.class)
public class LivingEntityOnGetHandSwingDurationMixin {
  @Inject(method = "getHandSwingDuration", at = @At("HEAD"), cancellable = true)
  private void onGetHandSwingDuration(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
    if (HitAnimationModule.isEnabledForINSTANCE()) {
      this.setSwingDuration(
          callbackInfoReturnable, HitAnimationModule.isEnabledForSwingSpeedSetting());
    } else {
      SwingSpeedModule INSTANCE = SwingSpeedModule.INSTANCE;
      if (INSTANCE != null && INSTANCE.isEnabled()) {
        this.setSwingDuration(callbackInfoReturnable, INSTANCE.getAmount());
      }
    }
  }

  private void setSwingDuration(
      CallbackInfoReturnable<Integer> callbackInfoReturnable, float floatValue) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if ((instance.player != null) && (Object) this == instance.player) {
      LivingEntity entity =
          ((net.minecraft.entity.LivingEntity)
              (net.minecraft.entity.LivingEntity)
                  (net.minecraft.entity.LivingEntity)
                      (net.minecraft.entity.LivingEntity) (Object) this);
      ItemStack stackInHand = entity.getStackInHand(Hand.MAIN_HAND);
      int intValue = stackInHand.getSwingAnimation().duration();
      if (StatusEffectUtil.hasHaste(entity)) {
        intValue -= 1 + StatusEffectUtil.getHasteAmplifier(entity);
      } else if (entity.hasStatusEffect(StatusEffects.MINING_FATIGUE)) {
        intValue += (1 + entity.getStatusEffect(StatusEffects.MINING_FATIGUE).getAmplifier()) * 2;
      }
      int returnValue = Math.max(1, Math.round(intValue / floatValue));
      callbackInfoReturnable.setReturnValue(returnValue);
    }
  }
}
