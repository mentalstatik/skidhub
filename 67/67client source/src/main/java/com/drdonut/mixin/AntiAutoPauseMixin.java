package com.drdonut.mixin;

import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class AntiAutoPauseMixin {

    @Inject(method = "method_3192", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_310;method_20539(Z)V"), cancellable = true)
    private void sixsevenclient$blockAutoGameMenu(CallbackInfo ci) {
        ci.cancel();
    }
}
