package com.nexonclient.mixin;

import com.nexonclient.modules.misc.FakePayModule;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientConnection.class})
public class FakePayConnectionMixin {
   @Inject(
      method = {"send(Lnet/minecraft/network/packet/Packet;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$fakePaySend(Packet<?> packet, CallbackInfo ci) {
      FakePayModule module = FakePayModule.active();
      if (module != null) {
         String message;
         if (packet instanceof CommandExecutionC2SPacket p) {
            message = p.command();
         } else if (packet instanceof ChatCommandSignedC2SPacket p) {
            message = p.command();
         } else {
            if (!(packet instanceof ChatMessageC2SPacket p)) {
               return;
            }

            message = p.chatMessage();
         }

         if (module.matches(message)) {
            ci.cancel();
         }
      }
   }
}
