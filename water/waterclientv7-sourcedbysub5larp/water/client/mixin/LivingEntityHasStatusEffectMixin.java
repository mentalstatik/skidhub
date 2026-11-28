package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.AlternateEventManager;
import water.client.internal.ClientBootstrap;
import water.client.internal.PlayerJumpEvent;
import water.client.internal.alternate.NoDelayModule;
import water.client.internal.alternate.SwingAnimationModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(LivingEntity.class)
public abstract class LivingEntityHasStatusEffectMixin {
  @Unique private final MinecraftClient client = MinecraftClient.getInstance();
  @Unique private static int waterclient$jumpTicks = 0;

  @Shadow
  public abstract boolean hasStatusEffect(RegistryEntry<StatusEffect> registryEntry);

  @Shadow
  @Nullable
  public abstract StatusEffectInstance getStatusEffect(RegistryEntry<StatusEffect> registryEntry);

  @Inject(method = "jump", at = @At("HEAD"))
  public void jumpYo(CallbackInfo callbackInfo) {
    LivingEntity livingEntity =
        ((net.minecraft.entity.LivingEntity)
            (net.minecraft.entity.LivingEntity)
                (net.minecraft.entity.LivingEntity)
                    (net.minecraft.entity.LivingEntity) (Object) this);
    if (livingEntity instanceof ClientPlayerEntity) {
      AlternateEventManager.computeGetClass(new PlayerJumpEvent());
    }
  }

  @Inject(method = "getHandSwingDuration", at = @At("HEAD"), cancellable = true)
  private void swingProgressHook(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
    LivingEntity entity =
        ((net.minecraft.entity.LivingEntity)
            (net.minecraft.entity.LivingEntity)
                (net.minecraft.entity.LivingEntity)
                    (net.minecraft.entity.LivingEntity) (Object) this);
    if (entity instanceof ClientPlayerEntity
        && ClientBootstrap.isPrimaryEnabled()
        && this.client != null
        && this.client.player != null
        && entity == this.client.player
        && ClientBootstrap.INSTANCE != null
        && ClientBootstrap.INSTANCE.manager != null) {
      SwingAnimationModule swingAnimationModule =
          (SwingAnimationModule)
              ClientBootstrap.INSTANCE.manager.computeGetClass(SwingAnimationModule.class);
      if (swingAnimationModule != null
          && swingAnimationModule.enabled
          && SwingAnimationModule.canMainHandStack()) {
        float settings = SwingAnimationModule.swingSpeedSetting.getSettings();
        if (!(settings <= 0.0F)) {
          int intValue2 = 6;
          if (StatusEffectUtil.hasHaste(entity)) {
            intValue2 = Math.max(1, 6 - (1 + StatusEffectUtil.getHasteAmplifier(entity)));
          } else if (this.hasStatusEffect(StatusEffects.MINING_FATIGUE)) {
            StatusEffectInstance statusEffect = this.getStatusEffect(StatusEffects.MINING_FATIGUE);
            if (statusEffect != null) {
              intValue2 = 6 + (1 + statusEffect.getAmplifier()) * 2;
            }
          }
          int returnValue = Math.max(1, (int) (intValue2 / settings));
          callbackInfoReturnable.setReturnValue(returnValue);
        }
      }
    }
  }

  @ModifyConstant(method = "tickMovement", constant = @Constant(intValue = 10))
  private int modifyJumpTicks(int intValue2) {
    LivingEntity livingEntity =
        ((net.minecraft.entity.LivingEntity)
            (net.minecraft.entity.LivingEntity)
                (net.minecraft.entity.LivingEntity)
                    (net.minecraft.entity.LivingEntity) (Object) this);
    if (livingEntity instanceof ClientPlayerEntity) {
      NoDelayModule noDelayModule =
          ClientBootstrap.INSTANCE != null && ClientBootstrap.INSTANCE.manager != null
              ? (NoDelayModule)
                  ClientBootstrap.INSTANCE.manager.computeGetClass(NoDelayModule.class)
              : null;
      if (noDelayModule != null && noDelayModule.enabled && NoDelayModule.jumpSetting.isEnabled()) {
        return (int) NoDelayModule.jumpDelaySetting.getSettings();
      }
    }
    return intValue2;
  }
}
