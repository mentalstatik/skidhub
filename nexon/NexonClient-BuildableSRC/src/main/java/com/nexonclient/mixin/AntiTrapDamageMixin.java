package com.nexonclient.mixin;

import com.nexonclient.modules.combat.AntiTrapModule;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.server.world.ServerWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LivingEntity.class})
public class AntiTrapDamageMixin {
   @Inject(
      method = {"damage(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/entity/damage/DamageSource;F)Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$ignoreEnvironmentalDamage(ServerWorld world, DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
      if (AntiTrapModule.isActive()) {
         LivingEntity self = (LivingEntity)(Object)this;
         if (AntiTrapModule.isLocalPlayer(self)) {
            if (AntiTrapModule.isEnvironmental(source)) {
               cir.setReturnValue(false);
            }
         }
      }
   }
}
