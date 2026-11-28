package dev.sober.mixin;

import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(OverlayTexture.class)
public abstract class OverlayTextureMixin {
   @Shadow
   @Final
   private NativeImageBackedTexture texture;

   @Inject(method = "<init>", at = @At("TAIL"), require = 0)
   private void sober$violetHurt(CallbackInfo ci) {
      NativeImage image = this.texture.getImage();
      if (image != null) {
         for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 16; x++) {
               image.setColorArgb(x, y, -1766564609);
            }
         }

         this.texture.upload();
      }
   }
}
