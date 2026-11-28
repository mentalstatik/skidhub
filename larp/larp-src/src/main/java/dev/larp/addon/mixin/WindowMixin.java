package dev.larp.addon.mixin;

import dev.larp.addon.util.LastValue;
import net.minecraft.client.util.Window;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Window.class})
public class WindowMixin {
   public WindowMixin() {
   }

   @Inject(
      method = {"setTitle"},
      at = {@At("HEAD")}
   )
   private void larp$onTitle(String var1, CallbackInfo var2) {
      LastValue.set(var1);
   }
}
