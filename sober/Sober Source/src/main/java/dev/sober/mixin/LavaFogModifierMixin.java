package dev.sober.mixin;

import dev.sober.modules.ClearView;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.client.render.fog.LavaFogModifier;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LavaFogModifier.class)
public abstract class LavaFogModifierMixin {
   @Inject(method = "applyStartEndModifier", at = @At("RETURN"), require = 0)
   private void sober$clearLava(FogData data, Camera camera, ClientWorld world, float viewDistance, RenderTickCounter counter, CallbackInfo ci) {
      try {
         if (!ClearView.clearLava()) {
            return;
         }
      } catch (RuntimeException e) {
         return;
      }

      data.environmentalStart = viewDistance * 0.5F;
      data.environmentalEnd = viewDistance;
      data.skyEnd = viewDistance;
      data.cloudEnd = viewDistance;
   }
}
