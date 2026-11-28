package com.nexonclient.mixin;

import com.nexonclient.modules.render.CustomFovModule;
import com.nexonclient.modules.render.ZoomModule;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({GameRenderer.class})
public class FovMixin {
   @Inject(
      method = {"getFov(Lnet/minecraft/client/render/Camera;FZ)F"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void nexon$modifyFov(Camera camera, float tickProgress, boolean changingFov, CallbackInfoReturnable<Float> cir) {
      float fov = cir.getReturnValue();
      CustomFovModule customFov = CustomFovModule.getInstance();
      if (customFov != null && customFov.isEnabled()) {
         fov = customFov.computeFov(fov);
      }

      ZoomModule zoom = ZoomModule.getInstance();
      if (zoom != null) {
         double factor = zoom.currentFactor();
         if (factor > 1.0) {
            fov = (float)(fov / factor);
         }
      }

      cir.setReturnValue(fov);
   }
}
