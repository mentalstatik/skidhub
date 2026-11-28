package com.nexonclient.mixin;

import com.nexonclient.modules.combat.HitBoxModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Entity.class})
public class HitBoxMixin {
   @Inject(
      method = {"getTargetingMargin()F"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void nexon$hitbox(CallbackInfoReturnable<Float> cir) {
      HitBoxModule h = HitBoxModule.getInstance();
      if (h != null && h.isEnabled()) {
         Entity self = (Entity)(Object)this;
         if (self instanceof LivingEntity && self != MinecraftClient.getInstance().player) {
            cir.setReturnValue(cir.getReturnValue() + h.expand.getFloat());
         }
      }
   }
}
