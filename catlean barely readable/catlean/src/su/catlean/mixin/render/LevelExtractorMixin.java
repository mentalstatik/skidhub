package su.catlean.mixin.render;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.FrustrumEvent;

@Mixin({LevelExtractor.class})
public abstract class LevelExtractorMixin {
   public LevelExtractorMixin() {
   }

   @Inject(
      method = {"extractVisibleEntities"},
      at = {@At("HEAD")}
   )
   private void frustrumHook(Camera var1, Frustum var2, DeltaTracker var3, LevelRenderState var4, CallbackInfo var5) {
      FrustrumEvent.INSTANCE.setFrustrum(var2);
      FrustrumEvent.INSTANCE.call();
   }
}
