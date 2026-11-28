package su.catlean.mixin.client;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.network.SendMessageEvent;
import su.catlean.event.events.player.FlagEvent;
import su.catlean.event.events.world.WorldUpdateEvent;

@Mixin({ClientPacketListener.class})
public class ClientPacketListenerMixin {
   public ClientPacketListenerMixin() {
   }

   @Inject(
      method = {"handleMovePlayer"},
      cancellable = true,
      at = {@At("RETURN")}
   )
   private void onPlayerPositionLookHook(ClientboundPlayerPositionPacket var1, CallbackInfo var2) {
      if (new FlagEvent().call(var1)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"sendChat"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void sendChatMessageHook(String var1, CallbackInfo var2) {
      if (SendMessageEvent.INSTANCE.call(var1)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"handleBlockUpdate"},
      at = {@At("TAIL")}
   )
   private void onBlockUpdateHook(CallbackInfo var1) {
      new WorldUpdateEvent().call();
   }

   @Inject(
      method = {"handleChunkBlocksUpdate"},
      at = {@At("TAIL")}
   )
   private void onChunkDeltaUpdateHook(CallbackInfo var1) {
      new WorldUpdateEvent().call();
   }
}
