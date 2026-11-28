package com.nexonclient.mixin;

import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.util.Keys;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {KeybindSetting.class},
   remap = false
)
public class KeybindNameMixin {
   @Inject(
      method = {"getKeyName"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$mouseName(CallbackInfoReturnable<String> cir) {
      String name = Keys.mouseName(((KeybindSetting)(Object)this).getValue());
      if (name != null) {
         cir.setReturnValue(name);
      }
   }
}
