package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public class WorldGetBlockStateMixin {
   @Inject(method = "getBlockState", at = @At("RETURN"), cancellable = true, require = 0)
   private void onGetBlockState(BlockPos var1, CallbackInfoReturnable<BlockState> var2) {
      var2.setReturnValue(FakeSkeletonSpawner.D().C(var1, (BlockState)var2.getReturnValue()));
   }

   @Inject(method = "getBlockEntity", at = @At("RETURN"), cancellable = true, require = 0)
   private void onGetBlockEntity(BlockPos var1, CallbackInfoReturnable<BlockEntity> var2) {
      MobSpawnerBlockEntity var3 = FakeSkeletonSpawner.D().A((World)(Object)this, var1);
      if (var3 != null) {
         var2.setReturnValue(var3);
      }
   }
}
