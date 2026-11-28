package dev.sober.mixin;

import dev.sober.modules.ClearView;
import net.minecraft.client.render.WeatherRendering;
import net.minecraft.client.render.state.WeatherRenderState;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WeatherRendering.class)
public abstract class WeatherRenderingMixin {
   @Inject(method = "buildPrecipitationPieces", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$noRain(World world, int ticks, float tickProgress, Vec3d cameraPos, WeatherRenderState state, CallbackInfo ci) {
      try {
         if (!ClearView.noRain()) {
            return;
         }
      } catch (RuntimeException e) {
         return;
      }

      state.clear();
      ci.cancel();
   }

   @Inject(method = "addParticlesAndSound", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$noRainSound(CallbackInfo ci) {
      try {
         if (ClearView.noRain()) {
            ci.cancel();
         }
      } catch (RuntimeException var3) {
      }
   }
}
