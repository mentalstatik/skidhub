package water.client.mixin;

import io.netty.channel.ChannelHandlerContext;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EventBus;
import water.client.internal.PacketEvent;
import water.client.internal.PacketReceiveEvent;
import water.client.internal.PacketSendEvent;
import water.client.internal.PlayerHealth;

@org.spongepowered.asm.mixin.Mixin(ClientConnection.class)
public abstract class ClientConnectionOnPacketSendMixin {
  @Inject(method = "send", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_onPacketSend(Packet<?> packet, CallbackInfo callbackInfo) {
    EventBus instance = EventBus.getINSTANCE();
    if (instance.matchesClassValue(PacketSendEvent.class)
        && instance.isEnabled(new PacketSendEvent(packet)).isEnabled()) {
      callbackInfo.cancel();
    } else {
      if (instance.matchesClassValue(PacketEvent.class)
          && instance.isEnabled(new PacketEvent(packet, PacketEvent.Direction.SEND)).isEnabled()) {
        callbackInfo.cancel();
      }
    }
  }

  @Inject(method = "channelRead0", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_onPacketReceive(
      ChannelHandlerContext channelHandlerContext, Packet<?> packet, CallbackInfo callbackInfo) {
    EventBus instance = EventBus.getINSTANCE();
    if (instance.matchesClassValue(PacketReceiveEvent.class)
        && instance.isEnabled(new PacketReceiveEvent(packet)).isEnabled()) {
      callbackInfo.cancel();
    } else if (instance.matchesClassValue(PacketEvent.class)
        && instance.isEnabled(new PacketEvent(packet, PacketEvent.Direction.RECEIVE)).isEnabled()) {
      callbackInfo.cancel();
    } else {
      PlayerHealth.resetUpdatedAtNanos(packet);
    }
  }
}
