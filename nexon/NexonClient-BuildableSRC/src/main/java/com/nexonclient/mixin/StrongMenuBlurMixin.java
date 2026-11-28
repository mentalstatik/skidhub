package com.nexonclient.mixin;

import com.nexonclient.gui.NexonScreen;
import com.nexonclient.gui.UiSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GameOptions.class})
public class StrongMenuBlurMixin {
   private static final int NEXON_BLUR = 20;

   @Inject(
      method = {"getMenuBackgroundBlurrinessValue"},
      at = {@At("RETURN")},
      cancellable = true,
      require = 0
   )
   private void nexon$strongerBlur(CallbackInfoReturnable<Integer> cir) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.currentScreen instanceof NexonScreen && UiSettings.menuBlur) {
         cir.setReturnValue(Math.max(cir.getReturnValueI(), 20));
      }
   }
}
