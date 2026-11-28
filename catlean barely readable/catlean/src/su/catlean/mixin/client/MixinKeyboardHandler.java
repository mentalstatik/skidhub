package su.catlean.mixin.client;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.input.KeyEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.client.InputEvent;

@Mixin({KeyboardHandler.class})
public class MixinKeyboardHandler {
   public MixinKeyboardHandler() {
   }

   @Inject(
      method = {"keyPress"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onKey(long var1, int var3, KeyEvent var4, CallbackInfo var5) {
      if (var1 == Minecraft.getInstance().getWindow().handle()
         && Minecraft.getInstance().level != null
         && Minecraft.getInstance().player != null
         && InputEvent.INSTANCE
            .call(
               var4.key(), InputEvent.Device.Keyboard, var3 == 0 ? InputEvent.Action.Release : (var3 == 1 ? InputEvent.Action.Press : InputEvent.Action.Hold)
            )) {
         var5.cancel();
      }
   }
}
