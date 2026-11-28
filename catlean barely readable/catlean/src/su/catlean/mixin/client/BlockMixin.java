package su.catlean.mixin.client;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.GofraState;
import su.catlean.event.events.render.XRayBlockEvent;
import su.catlean.event.events.world.SlipperinessEvent;
import su.catlean.event.events.world.VelocityMultiplierEvent;

@Mixin({Block.class})
public class BlockMixin {
   public BlockMixin() {
   }

   @Inject(
      method = {"getSpeedFactor"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getVelocityMultiplierHook(CallbackInfoReturnable<Float> var1) {
      if (VelocityMultiplierEvent.INSTANCE.call((Block)this)) {
         var1.setReturnValue(Blocks.DIRT.getSpeedFactor());
      }
   }

   @Inject(
      method = {"getFriction"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void getSlipperinessHook(CallbackInfoReturnable<Float> var1) {
      if (SlipperinessEvent.INSTANCE.call((Block)this)) {
         var1.setReturnValue(Blocks.DIRT.getFriction());
      }
   }

   @ModifyReturnValue(
      method = {"shouldRenderFace"},
      at = {@At("RETURN")}
   )
   private static boolean shouldDrawSideHook(boolean var0, BlockState var1, BlockState var2, Direction var3) {
      if (GofraState.INSTANCE.getXray()) {
         XRayBlockEvent xrayblockevent = new XRayBlockEvent();
         xrayblockevent.call(var1.getBlock());
         return xrayblockevent.getCancelled();
      } else {
         return var0;
      }
   }
}
