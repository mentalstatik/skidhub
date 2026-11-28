package water.client.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import water.client.module.features.FakeSpawnerModule;

@org.spongepowered.asm.mixin.Mixin(WorldChunk.class)
public class WorldChunkMixin {
  @ModifyVariable(method = "setBlockState", at = @At("HEAD"), argsOnly = true, ordinal = 0)
  private BlockState water$devSpawnerChunkState(BlockState blockState, BlockPos blockPos) {
    return FakeSpawnerModule.isEnabled(blockPos, blockState);
  }
}
