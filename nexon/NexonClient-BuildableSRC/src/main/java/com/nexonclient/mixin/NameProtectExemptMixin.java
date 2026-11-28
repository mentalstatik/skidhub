package com.nexonclient.mixin;

import com.nexonclient.modules.misc.NameProtectModule;
import com.nexonclient.modules.render.StaffHudModule;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {NameProtectModule.class},
   remap = false
)
public abstract class NameProtectExemptMixin {
   @Inject(
      method = {"filter"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void legion$exemptStaffHud(String text, CallbackInfoReturnable<String> cir) {
      if (StaffHudModule.rendering) {
         cir.setReturnValue(text);
      }
   }
}
