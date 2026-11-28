package water.client.mixin;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.ModuleManager;
import water.client.module.features.OGChunkFinderModule;

@org.spongepowered.asm.mixin.Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerBlockUpdateMixin {
  @Shadow private ClientWorld world;

  @Unique
  private static final String WATER_MAIN_THREAD =
      "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/PacketApplyBatcher;)V";

  @Inject(
      method = "onBlockUpdate",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/PacketApplyBatcher;)V",
              shift = Shift.AFTER))
  private void water$blockUpdate(
      BlockUpdateS2CPacket blockUpdateS2CPacket, CallbackInfo callbackInfo) {
    this.water$forward(blockUpdateS2CPacket);
  }

  @Inject(
      method = "onChunkDeltaUpdate",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/PacketApplyBatcher;)V",
              shift = Shift.AFTER))
  private void water$deltaUpdate(
      ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket, CallbackInfo callbackInfo) {
    this.water$forward(chunkDeltaUpdateS2CPacket);
  }

  @Inject(method = "onChunkData", at = @At("RETURN"))
  private void water$chunkLoaded(ChunkDataS2CPacket chunkDataS2CPacket, CallbackInfo callbackInfo) {
    this.water$forward(chunkDataS2CPacket);
  }

  @Inject(method = "onUnloadChunk", at = @At("RETURN"))
  private void water$chunkUnloaded(
      UnloadChunkS2CPacket unloadChunkS2CPacket, CallbackInfo callbackInfo) {
    this.water$forward(unloadChunkS2CPacket);
  }

  @Inject(method = "onLightUpdate", at = @At("RETURN"))
  private void water$lightLoaded(
      LightUpdateS2CPacket lightUpdateS2CPacket, CallbackInfo callbackInfo) {
    this.water$forward(lightUpdateS2CPacket);
  }

  @Unique
  private void water$forward(Packet<?> packet) {
    if (ModuleManager.INSTANCE.computeString("OGChunkFinder")
            instanceof OGChunkFinderModule ogChunkFinderModule
        && ogChunkFinderModule.isEnabled()) {
      ogChunkFinderModule.handleServerPacket(this.world, packet);
    }
  }

  @Inject(
      method = "onPlayerPositionLook",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/network/NetworkThreadUtils;forceMainThread(Lnet/minecraft/network/packet/Packet;Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/PacketApplyBatcher;)V",
              shift = Shift.AFTER))
  private void water$teleport(
      PlayerPositionLookS2CPacket playerPositionLookS2CPacket, CallbackInfo callbackInfo) {
    this.water$forward(playerPositionLookS2CPacket);
  }
}
