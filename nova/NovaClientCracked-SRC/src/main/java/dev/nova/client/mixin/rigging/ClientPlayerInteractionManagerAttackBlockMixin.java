package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerAttackBlockMixin {
   @Inject(method = "attackBlock", at = @At("HEAD"), cancellable = true, require = 0)
   private void onAttackBlock(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (FakeSkeletonSpawner.D().F(var1)) {
         var3.setReturnValue(true);
      }
   }

   @Inject(method = "updateBlockBreakingProgress", at = @At("HEAD"), cancellable = true, require = 0)
   private void onUpdateBlockBreakingProgress(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      if (FakeSkeletonSpawner.D().A(var1, var2)) {
         var3.setReturnValue(true);
      }
   }
}
