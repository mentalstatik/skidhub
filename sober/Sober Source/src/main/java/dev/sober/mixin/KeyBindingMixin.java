package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.modules.ClickGui;
import dev.sober.modules.CsPickaxe;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyBinding.class)
public abstract class KeyBindingMixin {
   @Inject(method = "onKeyPressed", at = @At("HEAD"), cancellable = true)
   private static void sober$overridePress(Key key, CallbackInfo ci) {
      if (sober$blocks(key)) {
         ci.cancel();
      }
   }

   @Inject(method = "setKeyPressed", at = @At("HEAD"), cancellable = true)
   private static void sober$overrideHold(Key key, boolean pressed, CallbackInfo ci) {
      if (pressed && sober$blocks(key)) {
         ci.cancel();
      }
   }

   private static boolean sober$blocks(Key key) {
      if (key == null || key.getCategory() != Type.KEYSYM) {
         return false;
      }

      if (MinecraftClient.getInstance().currentScreen != null) {
         return false;
      }

      if (CsPickaxe.blocks(key.getCode())) {
         return true;
      }

      ClickGui gui = SoberClient.MODULES.get(ClickGui.class);
      return gui != null && gui.overrideKeys.get() ? SoberClient.MODULES.isBound(key.getCode()) : false;
   }
}
