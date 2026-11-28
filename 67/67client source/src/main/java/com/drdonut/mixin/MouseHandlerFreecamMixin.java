package com.drdonut.mixin;

import com.drdonut.modules.Freecam;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public abstract class MouseHandlerFreecamMixin {

    @Shadow
    private double field_1789;

    @Shadow
    private double field_1787;

    @Inject(method = "method_1606", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$freecamMouse(double d, CallbackInfo ci) {
        Freecam freecam = Freecam.get();
        if (freecam != null && freecam.isActive()) {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.currentScreen == null) {
                double sensitivity = (Double) mc.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
                double factor = sensitivity * sensitivity * sensitivity * 8.0;
                double dx = this.field_1789 * factor * freecam.getLookSensitivity();
                double dy = this.field_1787 * factor * freecam.getLookSensitivity();
                float newYaw = freecam.getCurrentYaw() + (float) dx * 0.15F;
                float newPitch = freecam.getCurrentPitch() + (float) dy * 0.15F;
                freecam.setRotation(newYaw, newPitch);
                ci.cancel();
            }
        }
    }
}
