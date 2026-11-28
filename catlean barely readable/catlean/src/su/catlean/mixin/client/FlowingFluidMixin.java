package su.catlean.mixin.client;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.world.WaterPushEvent;

@Mixin({FlowingFluid.class})
public abstract class FlowingFluidMixin {
   public FlowingFluidMixin() {
   }

   @Inject(
      method = {"getFlow"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getVelocityHook(BlockGetter var1, BlockPos var2, FluidState var3, CallbackInfoReturnable<Vec3> var4) {
      if (WaterPushEvent.INSTANCE.call(var2, (Fluid)this, var3, Vec3.ZERO)) {
         var4.setReturnValue(WaterPushEvent.INSTANCE.getVec());
      }
   }
}
