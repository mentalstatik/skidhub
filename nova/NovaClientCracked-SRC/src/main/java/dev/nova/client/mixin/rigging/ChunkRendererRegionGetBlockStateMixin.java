package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import dev.nova.client.util.TripleValue;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.render.chunk.ChunkRendererRegion;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChunkRendererRegion.class)
public class ChunkRendererRegionGetBlockStateMixin {
   @Shadow
   @Final
   private World world;

   @Inject(method = "getBlockState", at = @At("RETURN"), cancellable = true, require = 0)
   private void onGetBlockState(BlockPos var1, CallbackInfoReturnable<BlockState> var2) {
      BlockState var3 = FakeSkeletonSpawner.D().C(var1, (BlockState)var2.getReturnValue());
      var2.setReturnValue(TripleValue.E().A(var1, var3));
   }

   @Inject(method = "getBlockEntity", at = @At("RETURN"), cancellable = true, require = 0)
   private void onGetBlockEntity(BlockPos var1, CallbackInfoReturnable<BlockEntity> var2) {
      MobSpawnerBlockEntity var3 = FakeSkeletonSpawner.D().A(this.world, var1);
      if (var3 != null) {
         var2.setReturnValue(var3);
      }
   }
}
