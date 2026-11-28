package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.SoberClient;
import dev.sober.modules.Freecam;
import dev.sober.modules.Freelook;
import dev.sober.modules.Zoom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseMixin {
   @WrapOperation(method = "updateMouse", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"), require = 0)
   private void sober$look(ClientPlayerEntity player, double dx, double dy, Operation<Void> original) {
      Zoom zoom = SoberClient.MODULES.get(Zoom.class);
      if (zoom != null) {
         double slow = zoom.sensitivityScale();
         dx *= slow;
         dy *= slow;
      }

      Freecam freecam = SoberClient.MODULES.get(Freecam.class);
      if (freecam != null && freecam.isActive()) {
         freecam.turn(dx, dy);
      } else {
         Freelook freelook = SoberClient.MODULES.get(Freelook.class);
         if (freelook != null && freelook.isActive()) {
            freelook.turn(dx, dy);
         } else {
            original.call(new Object[]{player, dx, dy});
         }
      }
   }

   @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$scroll(long window, double horizontal, double vertical, CallbackInfo ci) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.currentScreen == null && mc.player != null && vertical != 0.0) {
         Zoom zoom = SoberClient.MODULES.get(Zoom.class);
         if (zoom != null && zoom.scroll(vertical)) {
            ci.cancel();
         } else {
            Freecam freecam = SoberClient.MODULES.get(Freecam.class);
            if (freecam != null && freecam.isActive()) {
               if (freecam.scroll(vertical)) {
                  ci.cancel();
               }
            } else {
               Freelook freelook = SoberClient.MODULES.get(Freelook.class);
               if (freelook != null && freelook.isActive()) {
                  freelook.scroll(vertical);
                  ci.cancel();
               }
            }
         }
      }
   }
}
