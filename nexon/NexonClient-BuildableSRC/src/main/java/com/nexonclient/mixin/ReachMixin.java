package com.nexonclient.mixin;

import com.nexonclient.modules.combat.ReachModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({PlayerEntity.class})
public class ReachMixin {
   @Inject(
      method = {"getEntityInteractionRange()D"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void nexon$entityReach(CallbackInfoReturnable<Double> cir) {
      ReachModule r = ReachModule.getActive();
      if (r != null && (Object)this == MinecraftClient.getInstance().player) {
         cir.setReturnValue(Math.max(cir.getReturnValue(), (double)r.entityReach.getFloat()));
      }
   }

   @Inject(
      method = {"getBlockInteractionRange()D"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void nexon$blockReach(CallbackInfoReturnable<Double> cir) {
      ReachModule r = ReachModule.getActive();
      if (r != null && (Object)this == MinecraftClient.getInstance().player) {
         cir.setReturnValue(Math.max(cir.getReturnValue(), (double)r.blockReach.getFloat()));
      }
   }
}
