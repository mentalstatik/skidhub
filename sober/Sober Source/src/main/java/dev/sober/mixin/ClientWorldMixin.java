package dev.sober.mixin;

import dev.sober.SoberClient;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public abstract class ClientWorldMixin {
   @Inject(method = "handleBlockUpdate", at = @At("HEAD"))
   private void sober$onBlockUpdate(BlockPos pos, BlockState state, int flags, CallbackInfo ci) {
      BlockState old = ((ClientWorld)(Object)this).getBlockState(pos);
      if (old != state) {
         SoberClient.MODULES.onBlockUpdate(pos.toImmutable(), old, state);
      }
   }
}
