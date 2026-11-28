package dev.sober.mixin.feature;

import dev.sober.modules.Reach;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class ReachMixin {
   @Inject(method = "getEntityInteractionRange", at = @At("RETURN"), cancellable = true)
   private void sober$entityReach(CallbackInfoReturnable<Double> cir) {
      double extra = Reach.entityExtra((PlayerEntity)(Object)this);
      if (extra > 0.0) {
         cir.setReturnValue(cir.getReturnValueD() + extra);
      }
   }

   @Inject(method = "getBlockInteractionRange", at = @At("RETURN"), cancellable = true)
   private void sober$blockReach(CallbackInfoReturnable<Double> cir) {
      double extra = Reach.blockExtra((PlayerEntity)(Object)this);
      if (extra > 0.0) {
         cir.setReturnValue(cir.getReturnValueD() + extra);
      }
   }
}
