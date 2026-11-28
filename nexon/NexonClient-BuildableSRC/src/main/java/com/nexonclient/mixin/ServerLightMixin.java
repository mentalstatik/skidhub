package com.nexonclient.mixin;

import com.nexonclient.modules.misc.ServerLightCache;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPlayNetworkHandler.class})
public abstract class ServerLightMixin {
   @Inject(
      method = {"onLightUpdate(Lnet/minecraft/network/packet/s2c/play/LightUpdateS2CPacket;)V"},
      at = {@At("TAIL")}
   )
   private void legion$lightUpdate(LightUpdateS2CPacket packet, CallbackInfo ci) {
      ServerLightCache.ingest(packet.getChunkX(), packet.getChunkZ(), packet.getData(), true);
   }

   @Inject(
      method = {"onChunkData(Lnet/minecraft/network/packet/s2c/play/ChunkDataS2CPacket;)V"},
      at = {@At("TAIL")}
   )
   private void legion$chunkLight(ChunkDataS2CPacket packet, CallbackInfo ci) {
      ServerLightCache.ingest(packet.getChunkX(), packet.getChunkZ(), packet.getLightData(), false);
   }
}
