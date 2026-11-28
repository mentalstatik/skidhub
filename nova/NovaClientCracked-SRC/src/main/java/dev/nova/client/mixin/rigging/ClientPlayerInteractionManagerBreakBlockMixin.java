package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerBreakBlockMixin {
   @Inject(method = "breakBlock", at = @At("HEAD"), require = 0)
   private void onBreakBlock(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      FakeSkeletonSpawner.D().J(var1);
   }
}
