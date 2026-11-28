package dev.sober.mixin;

import dev.sober.gui.BrandWindow;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class WindowTitleMixin {
   @Inject(method = "getWindowTitle", at = @At("RETURN"), cancellable = true, require = 0)
   private void sober$title(CallbackInfoReturnable<String> cir) {
      cir.setReturnValue(BrandWindow.title((String)cir.getReturnValue()));
   }
}
