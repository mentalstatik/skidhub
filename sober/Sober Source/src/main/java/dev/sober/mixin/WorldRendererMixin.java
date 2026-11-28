package dev.sober.mixin;

import dev.sober.sky.SkyRenderer;
import dev.sober.sky.SkySettings;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
   @Inject(method = "renderClouds", at = @At("HEAD"), cancellable = true)
   private void sober$hideClouds(CallbackInfo ci) {
      if (SkySettings.hideVanillaClouds && SkyRenderer.isCustomSkySelected()) {
         ci.cancel();
      }
   }
}
