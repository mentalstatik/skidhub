package su.catlean.mixin.client;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SlimeBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.world.StepOnSlimeEvent;

@Mixin({SlimeBlock.class})
public class SlimeBlockMixin {
   public SlimeBlockMixin() {
   }

   @Inject(
      method = {"stepOn"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void onSteppedOnHook(Level var1, BlockPos var2, BlockState var3, Entity var4, CallbackInfo var5) {
      if (StepOnSlimeEvent.INSTANCE.call()) {
         var5.cancel();
      }
   }
}
