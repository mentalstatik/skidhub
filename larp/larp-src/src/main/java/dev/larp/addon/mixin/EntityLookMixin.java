package dev.larp.addon.mixin;

import dev.larp.addon.hook.MixinHooks;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Entity.class})
public class EntityLookMixin {
   public EntityLookMixin() {
   }

   @Inject(
      method = {"changeLookDirection"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void k(double var1, double var3, CallbackInfo var5) {
      MixinHooks.k((Entity)(Object)this, var1, var3, var5);
   }
}
