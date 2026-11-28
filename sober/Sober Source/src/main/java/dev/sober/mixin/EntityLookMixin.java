package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.modules.Freecam;
import dev.sober.modules.Freelook;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityLookMixin {
   @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$cameraLook(double dx, double dy, CallbackInfo ci) {
      if (((Object)this) == MinecraftClient.getInstance().player) {
         Freecam freecam = SoberClient.MODULES.get(Freecam.class);
         if (freecam != null && freecam.isActive()) {
            freecam.turn(dx, dy);
            ci.cancel();
         } else {
            Freelook freelook = SoberClient.MODULES.get(Freelook.class);
            if (freelook != null && freelook.isActive()) {
               freelook.turn(dx, dy);
               ci.cancel();
            }
         }
      }
   }
}
