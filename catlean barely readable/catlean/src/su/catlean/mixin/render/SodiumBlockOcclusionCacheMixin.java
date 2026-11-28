package su.catlean.mixin.render;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.GofraState;
import su.catlean.event.events.render.XRayBlockEvent;

@Pseudo
@Mixin(
   targets = {"net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockOcclusionCache"},
   remap = false
)
public class SodiumBlockOcclusionCacheMixin {
   public SodiumBlockOcclusionCacheMixin() {
   }

   @Inject(
      method = {"shouldDrawSide"},
      at = {@At("RETURN")},
      cancellable = true
   )
   void shouldDrawSideHook(BlockState var1, BlockGetter var2, BlockPos var3, Direction var4, CallbackInfoReturnable<Boolean> var5) {
      if (GofraState.INSTANCE.getXray()) {
         XRayBlockEvent xrayblockevent = new XRayBlockEvent();
         xrayblockevent.call(var1.getBlock());
         var5.setReturnValue(xrayblockevent.getCancelled());
      }
   }
}
