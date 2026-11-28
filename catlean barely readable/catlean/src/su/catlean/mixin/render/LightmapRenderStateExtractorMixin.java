package su.catlean.mixin.render;

import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.render.DarknessEffectEvent;

@Mixin({LightmapRenderStateExtractor.class})
public class LightmapRenderStateExtractorMixin {
   public LightmapRenderStateExtractorMixin() {
   }

   @Inject(
      method = {"calculateDarknessScale"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void getDarknessHook(LivingEntity var1, float var2, float var3, CallbackInfoReturnable<Float> var4) {
      if (DarknessEffectEvent.INSTANCE.call()) {
         var4.setReturnValue(0.0F);
      }
   }
}
