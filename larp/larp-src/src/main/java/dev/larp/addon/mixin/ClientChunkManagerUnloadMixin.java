package dev.larp.addon.mixin;

import dev.larp.addon.modules.PlayerBypassV3;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.util.math.ChunkPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientChunkManager.class})
public abstract class ClientChunkManagerUnloadMixin {
   public ClientChunkManagerUnloadMixin() {
   }

   @Inject(
      method = {"unload"},
      at = {@At("HEAD")}
   )
   private void larp$onUnload(ChunkPos var1, CallbackInfo var2) {
      PlayerBypassV3.onChunkUnloaded(var1);
   }
}
