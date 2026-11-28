package dev.nova.client.mixin.visual;

import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.overlay.SwingOverlayBridge;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = CasinoRiggerClient.class, priority = 2000)
public abstract class CasinoRiggerClientOpenValidatedMenuMixin {
   @Inject(method = "openValidatedMenu", at = @At("HEAD"), cancellable = true)
   private void onOpenValidatedMenu(MinecraftClient var1, CallbackInfo var2) {
      SwingOverlayBridge.A(var1);
      var2.cancel();
   }

   @Inject(method = "openOptimizationScreenDirect", at = @At("HEAD"), cancellable = true)
   private void onOpenOptimizationScreenDirect(MinecraftClient var1, CallbackInfo var2) {
      SwingOverlayBridge.A(var1);
      var2.cancel();
   }
}
