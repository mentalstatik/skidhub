package dev.sober.mixin;

import dev.sober.modules.ClearView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.AtmosphericFogModifier;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AtmosphericFogModifier.class)
public abstract class AtmosphericFogModifierMixin {
   @Inject(method = "applyStartEndModifier", at = @At("RETURN"), require = 0)
   private void sober$noRainFog(FogData data, Camera camera, ClientWorld world, float viewDistance, RenderTickCounter counter, CallbackInfo ci) {
      try {
         if (!ClearView.noRain() || world.getRainGradient(1.0F) <= 0.0F) {
            return;
         }

         if (MinecraftClient.getInstance().inGameHud.getBossBarHud().shouldThickenFog()) {
            return;
         }

         float tick = counter.getTickProgress(false);
         data.environmentalStart = (Float)camera.getEnvironmentAttributeInterpolator().get(EnvironmentAttributes.FOG_START_DISTANCE_VISUAL, tick);
         data.environmentalEnd = (Float)camera.getEnvironmentAttributeInterpolator().get(EnvironmentAttributes.FOG_END_DISTANCE_VISUAL, tick);
      } catch (RuntimeException var8) {
      }
   }
}
