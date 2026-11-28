package com.nexonclient.mixin;

import com.nexonclient.util.Keys;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({InputUtil.class})
public class MouseKeyMixin {
   @Inject(
      method = {"isKeyPressed"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private static void nexon$mouseButtons(Window window, int code, CallbackInfoReturnable<Boolean> cir) {
      if (Keys.isMouse(code)) {
         cir.setReturnValue(Keys.isDown(window.getHandle(), code));
      }
   }
}
