package com.zenya.mixin;

import com.zenya.module.modules.render.*;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public abstract class VisualAttackMixin {
  @Inject(method = "attackEntity", at = @At("HEAD"))
  private void frost$feedback(PlayerEntity player, Entity target, CallbackInfo ci) {
    if (player.isSpectator() || !(target instanceof LivingEntity living)) return;
    // Selection feedback is immediate; damage effects wait for a server packet.
    TargetESP.onAttack(living);
    Indicator.recordHit();
  }
}
