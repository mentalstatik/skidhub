package com.nexonclient.mixin;

import com.nexonclient.modules.render.FreecamModule;
import com.nexonclient.modules.render.FreelookModule;
import com.nexonclient.schematic.BuildCamera;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Entity.class})
public abstract class LookDirectionMixin {
   @Inject(
      method = {"changeLookDirection(DD)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void legion$redirectLook(double cursorDeltaX, double cursorDeltaY, CallbackInfo ci) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player != null && (Object)this == client.player) {
         if (FreecamModule.isActive()) {
            FreecamModule.changeLookDirection(cursorDeltaX, cursorDeltaY);
            ci.cancel();
         } else if (FreelookModule.isActive() && FreelookModule.isCameraMode()) {
            FreelookModule.changeLookDirection(cursorDeltaX, cursorDeltaY);
            ci.cancel();
         } else if (BuildCamera.isActive()) {
            BuildCamera.look(cursorDeltaX, cursorDeltaY);
            ci.cancel();
         }
      }
   }
}
