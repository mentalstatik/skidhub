package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import dev.nova.client.util.TripleValue;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientWorld.class)
public class ClientWorldSetBlockStateMixin {
   private static final ThreadLocal<Boolean> A = ThreadLocal.withInitial(() -> Boolean.FALSE);
   @Shadow
   @Final
   private Set<BlockEntity> blockEntities;

   @Inject(method = "setBlockState", at = @At("HEAD"), cancellable = true, require = 0)
   private void onSetBlockState(BlockPos var1, BlockState var2, int var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      if (!Boolean.TRUE.equals(A.get())) {
         BlockState var6 = TripleValue.E().B(var2);
         if (var6 != null) {
            A.set(Boolean.TRUE);

            try {
               ClientWorld var7 = (ClientWorld)(Object)this;
               boolean var8 = var7.setBlockState(var1, var6, var3, var4);
               var7.scheduleBlockRerenderIfNeeded(var1, var2, var6);
               var7.scheduleBlockRenders(var1.getX(), var1.getY(), var1.getZ());
               var5.setReturnValue(var8);
            } finally {
               A.set(Boolean.FALSE);
            }
         }
      }
   }

   @Inject(method = "setBlockState", at = @At("RETURN"), require = 0)
   private void onSetBlockState2(BlockPos var1, BlockState var2, int var3, int var4, CallbackInfoReturnable<Boolean> var5) {
      if (Boolean.TRUE.equals(var5.getReturnValue())) {
         FakeSkeletonSpawner.D().B(var1, var2);
         TripleValue var6 = TripleValue.E();
         if (var6.A(var2)) {
            ClientWorld var7 = (ClientWorld)(Object)this;
            BlockState var8 = var6.A(var1, var2);
            var7.scheduleBlockRerenderIfNeeded(var1, var2, var8);
            var7.scheduleBlockRenders(var1.getX(), var1.getY(), var1.getZ());
         }
      }
   }

   @Inject(method = "getBlockEntities", at = @At("HEAD"), require = 0)
   private void onGetBlockEntities(CallbackInfoReturnable<Set<BlockEntity>> var1) {
      FakeSkeletonSpawner var2 = FakeSkeletonSpawner.D();
      this.blockEntities.removeIf(var1x -> var2.A(var1x) && !var2.L(var1x.getPos()));
      this.blockEntities.addAll(var2.A((World)(Object)this));
   }
}
