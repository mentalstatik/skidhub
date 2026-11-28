package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.FakeElytraModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LivingEntity.class})
public class FakeElytraGlideMixin {
   @Inject(
      method = {"isGliding"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 0
   )
   private void nexon$fakeGlide(CallbackInfoReturnable<Boolean> cir) {
      if ((Object)this == MinecraftClient.getInstance().player) {
         FakeElytraModule elytra = FakeElytraModule.active();
         if (elytra != null && elytra.frozen() && elytra.isGliding()) {
            cir.setReturnValue(true);
         }
      }
   }
}
