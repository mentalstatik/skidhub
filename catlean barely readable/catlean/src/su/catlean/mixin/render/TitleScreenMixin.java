package su.catlean.mixin.render;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.client.PostTitleScreenInitEvent;

@Mixin({TitleScreen.class})
public class TitleScreenMixin extends Screen {
   protected TitleScreenMixin(Component var1) {
      super(var1);
   }

   @Inject(
      method = {"init"},
      at = {@At("RETURN")}
   )
   public void postInitHook(CallbackInfo var1) {
      PostTitleScreenInitEvent.INSTANCE.call();
   }
}
