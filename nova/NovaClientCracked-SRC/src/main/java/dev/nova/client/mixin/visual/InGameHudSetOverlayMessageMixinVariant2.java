package dev.nova.client.mixin.visual;

import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudSetOverlayMessageMixinVariant2 {
   @Inject(method = "setOverlayMessage", at = @At("HEAD"), cancellable = true)
   private void onSetOverlayMessage(Text var1, boolean var2, CallbackInfo var3) {
   }
}
