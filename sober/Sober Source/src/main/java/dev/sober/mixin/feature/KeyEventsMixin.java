package dev.sober.mixin.feature;

import dev.sober.event.impl.KeyInputEvent;
import net.minecraft.client.Keyboard;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public abstract class KeyEventsMixin {
   @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
   private void sober$onKeyPress(long window, int action, KeyInput event, CallbackInfo ci) {
      if (KeyInputEvent.dispatch(event.key(), event.scancode(), action, event.modifiers())) {
         ci.cancel();
      }
   }
}
