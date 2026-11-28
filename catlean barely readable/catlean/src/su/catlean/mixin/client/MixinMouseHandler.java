package su.catlean.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.client.InputEvent;
import su.catlean.interfaces.IMouse;

@Mixin({MouseHandler.class})
public class MixinMouseHandler implements IMouse {
   @Shadow
   private double xpos;
   @Shadow
   private double ypos;

   public MixinMouseHandler() {
   }

   @Inject(
      method = {"onButton"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void onMouseButtonHook(long var1, MouseButtonInfo var3, int var4, CallbackInfo var5) {
      if (var1 == Minecraft.getInstance().getWindow().handle()
         && InputEvent.INSTANCE.call(var3.button(), InputEvent.Device.Mouse, var4 == 0 ? InputEvent.Action.Release : InputEvent.Action.Press)) {
         var5.cancel();
      }
   }

   @Override
   public void setPosition(int var1, int var2) {
      this.xpos = var1;
      this.ypos = var2;
   }
}
