package com.nexonclient.mixin;

import com.nexonclient.modules.Module;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {Module.class},
   remap = false
)
public abstract class MaintenanceLockMixin {
   @Inject(
      method = {"setEnabled"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$locked(boolean enabled, CallbackInfo ci) {
      if (enabled && ((Module)(Object)this).isUnderMaintenance()) {
         ci.cancel();
      }
   }
}
