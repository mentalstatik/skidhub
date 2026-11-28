package com.nexonclient.mixin;

import com.nexonclient.modules.render.FreecamModule;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Camera.class})
public abstract class FreecamBodyMixin {
   @Inject(
      method = {"isThirdPerson()Z"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void legion$freecamBody(CallbackInfoReturnable<Boolean> cir) {
      if (FreecamModule.isActive() && FreecamModule.showPlayerModel) {
         cir.setReturnValue(true);
      }
   }
}
