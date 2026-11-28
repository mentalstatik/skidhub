package dev.sober.mixin;

import dev.sober.util.ChunkThreadGuard;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.WorldChunk.CreationType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(WorldChunk.class)
public abstract class WorldChunkThreadMixin {
   @Inject(
      method = "getBlockEntity(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/world/chunk/WorldChunk$CreationType;)Lnet/minecraft/block/entity/BlockEntity;",
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private void sober$readOffThread(BlockPos pos, CreationType type, CallbackInfoReturnable<BlockEntity> cir) {
      WorldChunk self = ((WorldChunk)(Object)this);
      if (ChunkThreadGuard.offThread(self.getWorld())) {
         BlockEntity blockEntity = (BlockEntity)self.getBlockEntities().get(pos);
         cir.setReturnValue(blockEntity != null && !blockEntity.isRemoved() ? blockEntity : null);
      }
   }

   @Inject(method = "setBlockEntity(Lnet/minecraft/block/entity/BlockEntity;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$setOffThread(BlockEntity blockEntity, CallbackInfo ci) {
      WorldChunk self = ((WorldChunk)(Object)this);
      if (ChunkThreadGuard.offThread(self.getWorld())) {
         ChunkThreadGuard.defer("setBlockEntity", () -> self.setBlockEntity(blockEntity));
         ci.cancel();
      }
   }

   @Inject(method = "addBlockEntity(Lnet/minecraft/block/entity/BlockEntity;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$addOffThread(BlockEntity blockEntity, CallbackInfo ci) {
      WorldChunk self = ((WorldChunk)(Object)this);
      if (ChunkThreadGuard.offThread(self.getWorld())) {
         ChunkThreadGuard.defer("addBlockEntity", () -> self.addBlockEntity(blockEntity));
         ci.cancel();
      }
   }

   @Inject(method = "removeBlockEntity(Lnet/minecraft/util/math/BlockPos;)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$removeOffThread(BlockPos pos, CallbackInfo ci) {
      WorldChunk self = ((WorldChunk)(Object)this);
      if (ChunkThreadGuard.offThread(self.getWorld())) {
         BlockPos copy = pos.toImmutable();
         ChunkThreadGuard.defer("removeBlockEntity", () -> self.removeBlockEntity(copy));
         ci.cancel();
      }
   }
}
