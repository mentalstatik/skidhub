package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.AspectRatioModule;
import net.minecraft.client.render.ProjectionMatrix3;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ProjectionMatrix3.class})
public class AspectRatioHandMixin {
   @Shadow
   private int width;
   @Unique
   private int nexon$version = -1;

   @Inject(
      method = {"set(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"},
      at = {@At("HEAD")},
      require = 0
   )
   private void nexon$refresh(int w, int h, float fov, CallbackInfoReturnable<?> cir) {
      if (AspectRatioModule.handPass) {
         int v = AspectRatioModule.version();
         if (v != this.nexon$version) {
            this.nexon$version = v;
            this.width = -1;
         }
      }
   }

   @Inject(
      method = {"getMatrix(IIF)Lorg/joml/Matrix4f;"},
      at = {@At("RETURN")},
      require = 0
   )
   private void nexon$stretchHand(int w, int h, float fov, CallbackInfoReturnable<Matrix4f> cir) {
      if (AspectRatioModule.handPass && cir.getReturnValue() != null) {
         float[] s = AspectRatioModule.handStretch();
         if (s[0] != 1.0F || s[1] != 1.0F) {
            cir.getReturnValue().scaleLocal(s[0], s[1], 1.0F);
         }
      }
   }
}
