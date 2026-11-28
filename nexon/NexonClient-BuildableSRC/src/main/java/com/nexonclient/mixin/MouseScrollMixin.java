package com.nexonclient.mixin;

import com.nexonclient.modules.render.FreecamModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Mouse.class})
public class MouseScrollMixin {
   @Inject(
      method = {"onMouseScroll(JDD)V"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$freecamScroll(long window, double horizontal, double vertical, CallbackInfo ci) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.currentScreen == null && FreecamModule.isActive() && vertical != 0.0) {
         FreecamModule.scrollSpeed(vertical);
         ci.cancel();
      }
   }
}
