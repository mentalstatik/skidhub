package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.EventBus;
import water.client.internal.PlayerAttackEvent;
import water.client.legacy.module.KillEffectModule;
import water.client.legacy.module.SwingAnimationModule;

@org.spongepowered.asm.mixin.Mixin(LivingEntity.class)
public abstract class LivingEntityJumpEventMixin {
  @Inject(method = "jump", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_jumpEvent(CallbackInfo callbackInfo) {
    if (this.waterclient_isLocalPlayer()) {
      PlayerAttackEvent enabled =
          EventBus.getINSTANCE()
              .isEnabled(new PlayerAttackEvent(MinecraftClient.getInstance().player));
      if (enabled.isEnabled()) {
        callbackInfo.cancel();
      }
    }
  }

  @Inject(method = "getHandSwingDuration", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_swingDuration(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
    ClientPlayerEntity player = MinecraftClient.getInstance().player;
    if ((player != null) && (Object) this == player) {
      Integer instanceForSwingTypeSetting = SwingAnimationModule.getINSTANCEForSwingTypeSetting();
      if (instanceForSwingTypeSetting != null) {
        callbackInfoReturnable.setReturnValue(instanceForSwingTypeSetting);
      }
    }
  }

  @Inject(method = "onDeath", at = @At("HEAD"), require = 0)
  private void waterclient_onDeath(DamageSource damageSource, CallbackInfo callbackInfo) {
    LivingEntity livingEntity =
        ((net.minecraft.entity.LivingEntity)
            (net.minecraft.entity.LivingEntity)
                (net.minecraft.entity.LivingEntity)
                    (net.minecraft.entity.LivingEntity) (Object) this);
    KillEffectModule.isInstance(livingEntity, damageSource);
  }

  @Inject(method = "setHealth", at = @At("HEAD"), require = 0)
  private void waterclient_onSetHealth(float floatValue, CallbackInfo callbackInfo) {
    if (!(floatValue > 0.0F)) {
      LivingEntity livingEntity =
          ((net.minecraft.entity.LivingEntity)
              (net.minecraft.entity.LivingEntity)
                  (net.minecraft.entity.LivingEntity)
                      (net.minecraft.entity.LivingEntity) (Object) this);
      if (livingEntity.getHealth() > 0.0F) {
        KillEffectModule.isInstance(livingEntity, null);
      }
    }
  }

  @Unique
  private boolean waterclient_isLocalPlayer() {
    ClientPlayerEntity player = MinecraftClient.getInstance().player;
    return (player != null) && (Object) this == player;
  }
}
