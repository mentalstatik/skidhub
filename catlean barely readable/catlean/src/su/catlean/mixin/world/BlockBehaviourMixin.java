package su.catlean.mixin.world;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.GofraState;
import su.catlean.event.events.player.CalcBlockBreakingDeltaEvent;

@Mixin({BlockBehaviour.class})
public class BlockBehaviourMixin {
   public BlockBehaviourMixin() {
   }

   @Inject(
      method = {"getDestroyProgress"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void calcBlockBreakingDeltaHook(BlockState var1, Player var2, BlockGetter var3, BlockPos var4, CallbackInfoReturnable<Float> var5) {
      if (CalcBlockBreakingDeltaEvent.INSTANCE.call(var4, var1)) {
         var5.setReturnValue(CalcBlockBreakingDeltaEvent.INSTANCE.getDelta());
      }
   }

   @Inject(
      method = {"getShadeBrightness"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getShadeBrightnessHook(BlockState var1, BlockGetter var2, BlockPos var3, CallbackInfoReturnable<Float> var4) {
      if (GofraState.INSTANCE.getXray()) {
         var4.setReturnValue(1.0F);
      }
   }
}
