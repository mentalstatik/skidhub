package su.catlean.mixin.render;

import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.GofraState;

@Mixin({VisGraph.class})
public class VisGraphMixin {
   public VisGraphMixin() {
   }

   @Inject(
      method = {"setOpaque"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void markClosedHook(BlockPos var1, CallbackInfo var2) {
      if (GofraState.INSTANCE.getXray()) {
         var2.cancel();
      }
   }
}
