package com.nexonclient.mixin;

import com.nexonclient.NexonClient;
import com.nexonclient.combat.AttackHooks;
import com.nexonclient.modules.render.TargetHudModule;
import com.nexonclient.modules.visuals.HitBubblesModule;
import com.nexonclient.modules.visuals.HitParticlesModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPlayerInteractionManager.class})
public class MultiPlayerGameModeAttackMixin {
   @Inject(
      method = {"attackEntity(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/Entity;)V"},
      at = {@At("HEAD")}
   )
   private void nexon$onAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
      if (target != null && player != null) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (player == mc.player) {
            AttackHooks.beforeAttack(target);
            HitParticlesModule module = (HitParticlesModule)NexonClient.moduleManager.find("Hit Particles").orElse(null);
            if (module != null && module.isEnabled()) {
               module.onHit(target);
            }

            HitBubblesModule.onHit(target);
            TargetHudModule.onAttack(target);
         }
      }
   }
}
