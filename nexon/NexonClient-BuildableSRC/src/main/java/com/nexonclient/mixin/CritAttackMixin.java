package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.CriticalHitFxModule;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPlayerInteractionManager.class})
public class CritAttackMixin {
   @Inject(
      method = {"attackEntity"},
      at = {@At("HEAD")},
      require = 0
   )
   private void nexon$noteAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
      CriticalHitFxModule.noteAttack(target);
   }
}
