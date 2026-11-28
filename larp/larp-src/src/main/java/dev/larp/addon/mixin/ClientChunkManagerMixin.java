package dev.larp.addon.mixin;

import dev.larp.addon.hook.MixinHooks;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ClientChunkManager.class})
public class ClientChunkManagerMixin {
   public ClientChunkManagerMixin() {
   }

   @Inject(
      method = {"loadChunkFromPacket"},
      at = {@At("RETURN")}
   )
   private void c(CallbackInfoReturnable<WorldChunk> var1) {
      MixinHooks.c(var1);
   }
}
