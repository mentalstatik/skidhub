package Yuki.lumiclient.mixin;

import Yuki.lumiclient.LumiClient;
import Yuki.lumiclient.hud.HudDragController;
import Yuki.lumiclient.util.CpsTracker;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Mouse.class})
public class MouseHandlerMixin {
   @Inject(
      method = {"onMouseButton(JLnet/minecraft/client/input/MouseInput;I)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lumiclient$onButton(long window, MouseInput buttonInfo, int action, CallbackInfo ci) {
      MinecraftClient minecraft = MinecraftClient.getInstance();
      if (window == minecraft.getWindow().getHandle()) {
         if (action == 1 && minecraft.currentScreen == null) {
            CpsTracker.onClick(buttonInfo.button());
         }

         if (minecraft.currentScreen instanceof ChatScreen && buttonInfo.button() == 0 && LumiClient.hud() != null) {
            if (action == 1) {
               if (HudDragController.tryStartDrag(LumiClient.hud())) {
                  ci.cancel();
               }
            } else if (action == 0 && HudDragController.isDragging()) {
               HudDragController.stopDrag();
               LumiClient.config().save();
               ci.cancel();
            }
         }
      }

   }

   @Inject(
      method = {"onMouseScroll(JDD)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lumiclient$onScroll(long window, double xOffset, double yOffset, CallbackInfo ci) {
      MinecraftClient minecraft = MinecraftClient.getInstance();
      if (window == minecraft.getWindow().getHandle()) {
         if (minecraft.currentScreen == null && LumiClient.modules() != null && LumiClient.modules().freecam != null && LumiClient.modules().freecam.isActive()) {
            LumiClient.modules().freecam.adjustSpeed(yOffset);
            ci.cancel();
         } else if (minecraft.currentScreen instanceof ChatScreen && LumiClient.hud() != null && HudDragController.tryResize(LumiClient.hud(), yOffset)) {
            ci.cancel();
         }

      }
   }
}
