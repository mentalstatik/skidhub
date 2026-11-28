package com.nexonclient.mixin;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.misc.FakePayModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPlayNetworkHandler.class})
public class ClientPlayNetworkHandlerMixin {
   @Inject(
      method = {"sendChatCommand(Ljava/lang/String;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$fakeclientChatCommand(String command, CallbackInfo ci) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && NexonClient.moduleManager != null) {
         FakePayModule pay = FakePayModule.active();
         if (pay != null && pay.handleWithNotify(command)) {
            ci.cancel();
         }
      }
   }

   @Inject(
      method = {"sendChatMessage(Ljava/lang/String;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$fakePayChatMessage(String content, CallbackInfo ci) {
      FakePayModule pay = FakePayModule.active();
      if (pay != null && pay.handleWithNotify(content)) {
         ci.cancel();
      }
   }
}
