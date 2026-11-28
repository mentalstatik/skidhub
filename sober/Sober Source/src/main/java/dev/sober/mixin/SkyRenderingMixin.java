package dev.sober.mixin;

import dev.sober.sky.SkyRenderer;
import net.minecraft.client.render.SkyRendering;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkyRendering.class)
public abstract class SkyRenderingMixin {
   @Inject(method = "renderTopSky", at = @At("HEAD"), cancellable = true)
   private void sober$renderSky(CallbackInfo ci) {
      try {
         if (SkyRenderer.renderSky()) {
            ci.cancel();
         }
      } catch (RuntimeException var3) {
      }
   }

   @Inject(method = "renderGlowingSky", at = @At("HEAD"), cancellable = true)
   private void sober$skipSunrise(CallbackInfo ci) {
      if (SkyRenderer.drewThisFrame()) {
         ci.cancel();
      }
   }

   @Inject(method = "renderCelestialBodies", at = @At("HEAD"), cancellable = true)
   private void sober$skipCelestials(CallbackInfo ci) {
      if (SkyRenderer.drewThisFrame()) {
         ci.cancel();
      }
   }

   @Inject(method = "renderSkyDark", at = @At("HEAD"), cancellable = true)
   private void sober$skipDarkDisc(CallbackInfo ci) {
      if (SkyRenderer.drewThisFrame()) {
         ci.cancel();
      }
   }
}
