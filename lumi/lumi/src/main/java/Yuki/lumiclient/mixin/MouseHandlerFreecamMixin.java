package Yuki.lumiclient.mixin;

import Yuki.lumiclient.module.impl.FreecamModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Mouse.class})
public abstract class MouseHandlerFreecamMixin {
   @Shadow
   private double cursorDeltaX;
   @Shadow
   private double cursorDeltaY;

   @Inject(
      method = {"updateMouse"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lumiclient$freecamMouse(double d, CallbackInfo ci) {
      FreecamModule freecam = FreecamModule.get();
      if (freecam != null && freecam.isActive()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.currentScreen == null) {
            double sensitivity = (Double)mc.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
            double factor = sensitivity * sensitivity * sensitivity * (double)8.0F;
            double dx = this.cursorDeltaX * factor * (double)freecam.getLookSensitivity();
            double dy = this.cursorDeltaY * factor * (double)freecam.getLookSensitivity();
            float newYaw = freecam.getCurrentYaw() + (float)dx * 0.15F;
            float newPitch = freecam.getCurrentPitch() + (float)dy * 0.15F;
            freecam.setRotation(newYaw, newPitch);
            this.cursorDeltaX = (double)0.0F;
            this.cursorDeltaY = (double)0.0F;
            ci.cancel();
         }
      }

   }
}
