package water.client.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.FakePlayerModule;

@org.spongepowered.asm.mixin.Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
  @Unique private boolean waterclient_attackingFakePlayer;
  @Unique private boolean waterclient_criticalFakePlayerAttack;
  @Unique private boolean waterclient_vanillaCriticalSound;

  @Inject(method = "attack", at = @At("HEAD"), require = 0)
  private void waterclient_beginFakePlayerAttack(Entity entity, CallbackInfo callbackInfo) {
    this.waterclient_attackingFakePlayer = FakePlayerModule.matchesEntity(entity);
    PlayerEntity playerEntity =
        ((net.minecraft.entity.player.PlayerEntity)
            (net.minecraft.entity.player.PlayerEntity)
                (net.minecraft.entity.player.PlayerEntity)
                    (net.minecraft.entity.player.PlayerEntity) (Object) this);
    boolean flag =
        !playerEntity.isOnGround()
            || playerEntity.fallDistance > 0.0
            || playerEntity.getVelocity().y > 0.05;
    this.waterclient_criticalFakePlayerAttack =
        this.waterclient_attackingFakePlayer
            && flag
            && playerEntity.getAttackCooldownProgress(0.5F) > 0.9F
            && !playerEntity.isClimbing()
            && !playerEntity.isTouchingWater()
            && !playerEntity.hasBlindnessEffect()
            && !playerEntity.hasVehicle()
            && !playerEntity.isSprinting();
    this.waterclient_vanillaCriticalSound = false;
  }

  @Inject(method = "attack", at = @At("RETURN"), require = 0)
  private void waterclient_endFakePlayerAttack(Entity target, CallbackInfo callbackInfo) {
    if (this.waterclient_criticalFakePlayerAttack && !this.waterclient_vanillaCriticalSound) {
      ((net.minecraft.entity.player.PlayerEntity)
              (net.minecraft.entity.player.PlayerEntity)
                  (net.minecraft.entity.player.PlayerEntity)
                      (net.minecraft.entity.player.PlayerEntity) (Object) this)
          .addCritParticles(target);
    }
    this.waterclient_attackingFakePlayer = false;
    this.waterclient_criticalFakePlayerAttack = false;
  }
}
