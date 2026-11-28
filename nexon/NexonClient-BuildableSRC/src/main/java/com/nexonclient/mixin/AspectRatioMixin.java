package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.AspectRatioModule;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GameRenderer.class})
public class AspectRatioMixin {
   @Inject(
      method = {"getBasicProjectionMatrix(F)Lorg/joml/Matrix4f;"},
      at = {@At("RETURN")},
      require = 0
   )
   private void nexon$stretchWorld(float fov, CallbackInfoReturnable<Matrix4f> cir) {
      float[] s = AspectRatioModule.stretch();
      if ((s[0] != 1.0F || s[1] != 1.0F) && cir.getReturnValue() != null) {
         cir.getReturnValue().scaleLocal(s[0], s[1], 1.0F);
      }
   }

   @Inject(
      method = {"renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/ProjectionMatrix3;set(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      )},
      require = 0
   )
   private void nexon$handStart(RenderTickCounter tick, CallbackInfo ci) {
      AspectRatioModule.handPass = true;
   }

   @Inject(
      method = {"renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/ProjectionMatrix3;set(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;",
         shift = Shift.AFTER
      )},
      require = 0
   )
   private void nexon$handEnd(RenderTickCounter tick, CallbackInfo ci) {
      AspectRatioModule.handPass = false;
   }
}
