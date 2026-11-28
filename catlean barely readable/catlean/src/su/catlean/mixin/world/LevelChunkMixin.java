package su.catlean.mixin.world;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.world.BlockStateEvent;

@Mixin({LevelChunk.class})
public class LevelChunkMixin {
   @Shadow
   @Final
   Level level;

   public LevelChunkMixin() {
   }

   @Inject(
      method = {"setBlockState"},
      at = {@At("RETURN")}
   )
   private void setBlockStateHook(BlockPos var1, BlockState var2, int var3, CallbackInfoReturnable<BlockState> var4) {
      if (this.level.isClientSide()) {
         BlockStateEvent.INSTANCE.call(var1, var2, (BlockState)var4.getReturnValue());
      }
   }
}
