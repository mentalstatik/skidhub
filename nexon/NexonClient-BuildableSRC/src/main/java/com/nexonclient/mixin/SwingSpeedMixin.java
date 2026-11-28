package com.nexonclient.mixin;

import com.nexonclient.modules.misc.SwingSpeedModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LivingEntity.class})
public class SwingSpeedMixin {
   @Inject(
      method = {"getHandSwingDuration()I"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void nexonclient$scaleSwingDuration(CallbackInfoReturnable<Integer> cir) {
      SwingSpeedModule module = SwingSpeedModule.getActive();
      if (module != null && module.isEnabled()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.player != null && (Object)this == client.player) {
            float multiplier = module.getSpeedMultiplier();
            if (!(multiplier <= 0.0F)) {
               int original = cir.getReturnValue();
               int scaled = Math.max(1, Math.round(original / multiplier));
               cir.setReturnValue(scaled);
            }
         }
      }
   }
}
