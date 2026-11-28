package su.catlean.mixin.render;

import java.nio.file.Path;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.FilesDraggedEvent;
import su.catlean.event.events.render.RenderGuiBackgroundEvent;
import su.catlean.event.events.render.ScreenMouseCoordsEvent;

@Mixin({Screen.class})
public class ScreenMixin {
   public ScreenMixin() {
   }

   @Inject(
      method = {"extractTransparentBackground"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderInGameBackground(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (RenderGuiBackgroundEvent.INSTANCE.call()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("HEAD")}
   )
   public void renderHook(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      ScreenMouseCoordsEvent.INSTANCE.call(var2, var3);
   }

   @Inject(
      method = {"onFilesDrop"},
      at = {@At("HEAD")}
   )
   public void filesDragged(List<Path> var1, CallbackInfo var2) {
      FilesDraggedEvent.INSTANCE.call(var1);
   }
}
