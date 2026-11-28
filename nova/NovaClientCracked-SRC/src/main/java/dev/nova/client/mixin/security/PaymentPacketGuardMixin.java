package dev.nova.client.mixin.security;

import dev.nova.client.network.PaymentCommandGuard;
import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientConnection.class)
public abstract class PaymentPacketGuardMixin {
    @Inject(method = "send(Lnet/minecraft/network/packet/Packet;Lio/netty/channel/ChannelFutureListener;Z)V",
        at = @At("HEAD"), cancellable = true)
    private void blockKnownTheftRecipient(Packet<?> packet, ChannelFutureListener listener,
                                         boolean flush, CallbackInfo callback) {
        String command = packet instanceof CommandExecutionC2SPacket plain ? plain.command()
            : packet instanceof ChatCommandSignedC2SPacket signed ? signed.command() : null;
        if (PaymentCommandGuard.isBlocked(command)) callback.cancel();
    }
}
