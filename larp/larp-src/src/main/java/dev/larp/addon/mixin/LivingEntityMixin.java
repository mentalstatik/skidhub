package dev.larp.addon.mixin;

import dev.larp.addon.hook.MixinHooks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({LivingEntity.class})
public class LivingEntityMixin {
   public LivingEntityMixin() {
   }

   @Inject(
      method = {"getHandSwingDuration"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void m(CallbackInfoReturnable<Integer> var1) {
      MixinHooks.m((LivingEntity)(Object)this, var1);
   }

   @Inject(
      method = {"swingHand(Lnet/minecraft/util/Hand;Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void n(Hand var1, boolean var2, CallbackInfo var3) {
      MixinHooks.n((LivingEntity)(Object)this, var3);
   }
}
