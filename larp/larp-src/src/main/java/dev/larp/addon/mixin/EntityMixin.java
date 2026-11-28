package dev.larp.addon.mixin;

import dev.larp.addon.hook.MixinHooks;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Entity.class})
public class EntityMixin {
   public EntityMixin() {
   }

   @Inject(
      method = {"isTouchingWaterOrRain"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void l(CallbackInfoReturnable<Boolean> var1) {
      MixinHooks.l((Entity)(Object)this, var1);
   }
}
