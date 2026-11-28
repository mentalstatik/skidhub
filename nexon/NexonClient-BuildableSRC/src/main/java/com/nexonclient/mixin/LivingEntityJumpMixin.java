package com.nexonclient.mixin;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.client.JumpCirclesModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({LivingEntity.class})
public class LivingEntityJumpMixin {
   @Inject(
      method = {"jump()V"},
      at = {@At("HEAD")}
   )
   private void nexon$onJump(CallbackInfo ci) {
      if ((Object)this instanceof PlayerEntity player) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (player == mc.player) {
            JumpCirclesModule module = (JumpCirclesModule)NexonClient.moduleManager.find("Jump Circles").orElse(null);
            if (module != null && module.isEnabled()) {
               module.onPlayerJump(player);
            }
         }
      }
   }
}
