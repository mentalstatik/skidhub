package dev.sober.mixin;

import dev.sober.modules.Fullbright;
import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(LightmapTextureManager.class)
public abstract class LightmapMixin {
   @ModifyArg(
      method = "update",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;", ordinal = 3),
      require = 0
   )
   private float sober$nightVision(float value) {
      return Fullbright.nightVision(value);
   }

   @ModifyArg(
      method = "update",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;", ordinal = 6),
      require = 0
   )
   private float sober$gamma(float value) {
      return Fullbright.gamma(value);
   }
}
