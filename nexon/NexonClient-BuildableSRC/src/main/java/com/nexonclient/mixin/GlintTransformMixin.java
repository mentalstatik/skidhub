package com.nexonclient.mixin;

import com.nexonclient.modules.visuals.CustomGlintModule;
import net.minecraft.client.render.TextureTransform;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({TextureTransform.class})
public class GlintTransformMixin {
   @Inject(
      method = {"getGlintTransformation(F)Lorg/joml/Matrix4f;"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private static void nexon$customGlint(float scale, CallbackInfoReturnable<Matrix4f> cir) {
      Matrix4f custom = CustomGlintModule.transform(scale);
      if (custom != null) {
         cir.setReturnValue(custom);
      }
   }
}
