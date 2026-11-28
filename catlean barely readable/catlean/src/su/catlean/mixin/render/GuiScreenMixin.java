package su.catlean.mixin.render;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.client.ScreenEvent;

@Mixin({Gui.class})
public abstract class GuiScreenMixin {
   public GuiScreenMixin() {
   }

   @Inject(
      method = {"setScreen"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void setScreenHook(Screen var1, CallbackInfo var2) {
      if (ScreenEvent.INSTANCE.call(var1)) {
         var2.cancel();
      }
   }
}
