package dev.sober.mixin;

import dev.sober.sky.SkyRenderer;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
   @Inject(method = "getFogColor", at = @At("RETURN"))
   private void sober$matchSkyFog(CallbackInfoReturnable<Vector4f> cir) {
      float[] fog;
      try {
         fog = SkyRenderer.fogColor();
      } catch (RuntimeException e) {
         return;
      }

      if (fog != null) {
         Camera camera = MinecraftClient.getInstance().gameRenderer.getCamera();
         CameraSubmersionType fluid = camera.getSubmersionType();
         if (fluid != CameraSubmersionType.WATER && fluid != CameraSubmersionType.LAVA && fluid != CameraSubmersionType.POWDER_SNOW) {
            if (!(
               camera.getFocusedEntity() instanceof LivingEntity living
                  && (living.hasStatusEffect(StatusEffects.BLINDNESS) || living.hasStatusEffect(StatusEffects.DARKNESS))
            )) {
               Vector4f color = (Vector4f)cir.getReturnValue();
               color.set(fog[0], fog[1], fog[2], color.w);
            }
         }
      }
   }
}
