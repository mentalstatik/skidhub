package com.nexonclient.mixin;

import com.nexonclient.modules.misc.AutoAreaMineModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Mouse.class})
public class AreaSelectScrollMixin {
   @Inject(
      method = {"onMouseScroll(JDD)V"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$areaDepth(long window, double horizontal, double vertical, CallbackInfo ci) {
      if (MinecraftClient.getInstance().currentScreen == null) {
         if (AutoAreaMineModule.onScroll(vertical)) {
            ci.cancel();
         }
      }
   }
}
