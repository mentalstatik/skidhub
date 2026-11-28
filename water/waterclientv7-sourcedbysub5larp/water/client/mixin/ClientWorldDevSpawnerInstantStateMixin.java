package water.client.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.FakeSpawnerModule;
import water.client.module.features.NoRenderModule;

@org.spongepowered.asm.mixin.Mixin(ClientWorld.class)
public class ClientWorldDevSpawnerInstantStateMixin {
  @ModifyVariable(
      method =
          "setBlockState(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;II)Z",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0)
  private BlockState water$devSpawnerInstantState(BlockState blockState, BlockPos blockPos) {
    return FakeSpawnerModule.isEnabled(blockPos, blockState);
  }

  @Inject(method = "getLightningTicksLeft", at = @At("HEAD"), cancellable = true)
  private void water$hideLightningFlash(CallbackInfoReturnable<Integer> callbackInfoReturnable) {
    if (NoRenderModule.isEnabledForThunderSetting()) {
      callbackInfoReturnable.setReturnValue(0);
    }
  }
}
