package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(AbstractBlockState.class)
public abstract class AbstractBlock_AbstractBlockStateGetSoundGroupMixin {
   @Inject(method = "getSoundGroup", at = @At("HEAD"), cancellable = true)
   private void onGetSoundGroup(CallbackInfoReturnable<BlockSoundGroup> var1) {
      BlockSoundGroup var2 = NovaSettings.C((BlockState)(Object)this);
      if (var2 != null) {
         var1.setReturnValue(var2);
      }
   }

   @Inject(
      method = "getOutlineShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/shape/VoxelShape;",
      at = @At("HEAD"),
      cancellable = true
   )
   private void onGetOutlineShape(BlockView var1, BlockPos var2, CallbackInfoReturnable<VoxelShape> var3) {
      BlockState var4 = NovaSettings.A((BlockState)(Object)this);
      if (var4 != null) {
         var3.setReturnValue(var4.getOutlineShape(var1, var2));
      }
   }

   @Inject(
      method = "getOutlineShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/ShapeContext;)Lnet/minecraft/util/shape/VoxelShape;",
      at = @At("HEAD"),
      cancellable = true
   )
   private void onGetOutlineShape(BlockView var1, BlockPos var2, ShapeContext var3, CallbackInfoReturnable<VoxelShape> var4) {
      BlockState var5 = NovaSettings.A((BlockState)(Object)this);
      if (var5 != null) {
         var4.setReturnValue(var5.getOutlineShape(var1, var2, var3));
      }
   }

   @Inject(
      method = "getCollisionShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/shape/VoxelShape;",
      at = @At("HEAD"),
      cancellable = true
   )
   private void onGetCollisionShape(BlockView var1, BlockPos var2, CallbackInfoReturnable<VoxelShape> var3) {
      BlockState var4 = NovaSettings.A((BlockState)(Object)this);
      if (var4 != null) {
         var3.setReturnValue(var4.getCollisionShape(var1, var2));
      }
   }

   @Inject(
      method = "getCollisionShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/ShapeContext;)Lnet/minecraft/util/shape/VoxelShape;",
      at = @At("HEAD"),
      cancellable = true
   )
   private void onGetCollisionShape(BlockView var1, BlockPos var2, ShapeContext var3, CallbackInfoReturnable<VoxelShape> var4) {
      BlockState var5 = NovaSettings.A((BlockState)(Object)this);
      if (var5 != null) {
         var4.setReturnValue(var5.getCollisionShape(var1, var2, var3));
      }
   }

   @Inject(method = "getInsideCollisionShape", at = @At("HEAD"), cancellable = true)
   private void onGetInsideCollisionShape(BlockView var1, BlockPos var2, Entity var3, CallbackInfoReturnable<VoxelShape> var4) {
      BlockState var5 = NovaSettings.A((BlockState)(Object)this);
      if (var5 != null) {
         var4.setReturnValue(var5.getInsideCollisionShape(var1, var2, var3));
      }
   }

   @Inject(method = "getRaycastShape", at = @At("HEAD"), cancellable = true)
   private void onGetRaycastShape(BlockView var1, BlockPos var2, CallbackInfoReturnable<VoxelShape> var3) {
      BlockState var4 = NovaSettings.A((BlockState)(Object)this);
      if (var4 != null) {
         var3.setReturnValue(var4.getRaycastShape(var1, var2));
      }
   }

   @Inject(method = "getCameraCollisionShape", at = @At("HEAD"), cancellable = true)
   private void onGetCameraCollisionShape(BlockView var1, BlockPos var2, ShapeContext var3, CallbackInfoReturnable<VoxelShape> var4) {
      BlockState var5 = NovaSettings.A((BlockState)(Object)this);
      if (var5 != null) {
         var4.setReturnValue(var5.getCameraCollisionShape(var1, var2, var3));
      }
   }
}
