package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateEventManager;
import water.client.internal.AlternatePacketEvent;
import water.client.internal.NetworkScreenEvent;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(ClientConnection.class)
public class ClientConnectionHandlePacketPreMixin {
  @Inject(method = "handlePacket", at = @At("HEAD"), cancellable = true)
  private static <T extends PacketListener> void handlePacketPre(
      Packet<T> packet, PacketListener packetListener, CallbackInfo callbackInfo) {
    AlternatePacketEvent alternatePacketEvent =
        new AlternatePacketEvent(packet, AlternatePacketEvent.Direction.RECEIVE);
    AlternateEventManager.computeGetClass(alternatePacketEvent);
    if (alternatePacketEvent.isCancelled()) {
      callbackInfo.cancel();
    }
  }

  @Inject(
      method = "send(Lnet/minecraft/network/packet/Packet;)V",
      at = @At("HEAD"),
      cancellable = true)
  private void sendPre(Packet<?> packet, CallbackInfo callbackInfo) {
    AlternatePacketEvent alternatePacketEvent =
        new AlternatePacketEvent(packet, AlternatePacketEvent.Direction.SEND);
    AlternateEventManager.computeGetClass(alternatePacketEvent);
    if (alternatePacketEvent.isCancelled()) {
      callbackInfo.cancel();
    }
    if (packet instanceof CloseHandledScreenC2SPacket closeHandledScreenC2SPacket) {
      MinecraftClient instance = MinecraftClient.getInstance();
      NetworkScreenEvent networkScreenEvent =
          new NetworkScreenEvent(instance.currentScreen, closeHandledScreenC2SPacket.getSyncId());
      AlternateEventManager.computeGetClass(networkScreenEvent);
      if (networkScreenEvent.isCancelled()) {
        callbackInfo.cancel();
      }
    }
  }
}
