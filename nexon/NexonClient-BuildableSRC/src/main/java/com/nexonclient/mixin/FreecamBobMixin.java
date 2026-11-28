package com.nexonclient.mixin;

import com.nexonclient.modules.render.FreecamModule;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GameRenderer.class})
public abstract class FreecamBobMixin {
   @Inject(
      method = {"bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void legion$noBob(MatrixStack matrices, float tickProgress, CallbackInfo ci) {
      if (FreecamModule.isActive()) {
         ci.cancel();
      }
   }
}
