package su.catlean.mixin.client;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.client.Minecraft;
import net.minecraft.network.BandwidthDebugMonitor;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.network.AddHandlersEvent;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;

@Mixin({Connection.class})
public class ConnectionMixin {
   public ConnectionMixin() {
   }

   @Inject(
      method = {"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void channelRead0(ChannelHandlerContext var1, Packet<?> var2, CallbackInfo var3) {
      if (Minecraft.getInstance().player != null && var2 != null) {
         if (var2 instanceof ClientboundBundlePacket clientboundbundlepacket) {
            clientboundbundlepacket.subPackets().forEach(var1x -> {
               if (new ReceivePacket((Packet<?>)var1x).call()) {
                  var3.cancel();
               }
            });
         } else if (new ReceivePacket(var2).call()) {
            var3.cancel();
         }
      }
   }

   @Inject(
      method = {"send(Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onSendPacketPre(Packet<?> var1, CallbackInfo var2) {
      if (Minecraft.getInstance().player != null) {
         if (new SendPacket(var1).call()) {
            var2.cancel();
         }
      }
   }

   @Inject(
      method = {"send(Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onSendPacketPost(Packet<?> var1, CallbackInfo var2) {
      if (Minecraft.getInstance().player != null) {
         if (new AfterSendPacket(var1).call()) {
            var2.cancel();
         }
      }
   }

   @Inject(
      method = {"configureSerialization"},
      at = {@At("RETURN")}
   )
   private static void addHandlersHook(ChannelPipeline var0, PacketFlow var1, boolean var2, BandwidthDebugMonitor var3, CallbackInfo var4) {
      AddHandlersEvent.INSTANCE.call(new AtomicReference<>(var0), var1, var2);
   }
}
