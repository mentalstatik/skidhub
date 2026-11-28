package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldChunk.class)
public class WorldChunkGetBlockStateMixin {
   @Inject(method = "getBlockState", at = @At("RETURN"), cancellable = true, require = 0)
   private void onGetBlockState(BlockPos var1, CallbackInfoReturnable<BlockState> var2) {
      var2.setReturnValue(FakeSkeletonSpawner.D().C(var1, (BlockState)var2.getReturnValue()));
   }
}
