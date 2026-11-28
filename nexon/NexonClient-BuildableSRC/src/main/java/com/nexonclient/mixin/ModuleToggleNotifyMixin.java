package com.nexonclient.mixin;

import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.Module;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   value = {Module.class},
   remap = false
)
public abstract class ModuleToggleNotifyMixin {
   @Unique
   private boolean nexon$wasOn;

   @Inject(
      method = {"setEnabled(Z)V"},
      at = {@At("HEAD")},
      require = 0
   )
   private void nexon$before(boolean enabled, CallbackInfo ci) {
      this.nexon$wasOn = ((Module)(Object)this).isEnabled();
   }

   @Inject(
      method = {"setEnabled(Z)V"},
      at = {@At("TAIL")},
      require = 0
   )
   private void nexon$after(boolean enabled, CallbackInfo ci) {
      Module m = (Module)(Object)this;
      if (m.isEnabled() != this.nexon$wasOn) {
         Notifications.toggled(m, m.isEnabled());
      }
   }
}
