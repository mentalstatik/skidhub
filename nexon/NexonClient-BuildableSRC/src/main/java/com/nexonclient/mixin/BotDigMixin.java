package com.nexonclient.mixin;

import com.nexonclient.util.BotDig;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({MinecraftClient.class})
public class BotDigMixin {
   @Inject(
      method = {"handleBlockBreaking(Z)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$keepBotDig(boolean breaking, CallbackInfo ci) {
      if (!breaking && BotDig.active()) {
         ci.cancel();
      }
   }
}
