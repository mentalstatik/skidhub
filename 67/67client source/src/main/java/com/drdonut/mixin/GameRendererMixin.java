package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import com.drdonut.modules.Freecam;
import com.drdonut.modules.GuiBlurController;
import com.drdonut.modules.NanoVGOverlayRenderer;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    @Inject(method = "method_3192(Lnet/minecraft/class_9779;Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_11228;method_70879()V", shift = Shift.AFTER))
    private void sixsevenclient$renderOverlay(RenderTickCounter deltaTracker, boolean bl, CallbackInfo ci) {
        NanoVGOverlayRenderer.render();
    }

    @ModifyArg(method = "method_3192(Lnet/minecraft/class_9779;Z)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_11284;method_71116(IIDJLnet/minecraft/class_9779;ILnet/minecraft/class_4184;Z)V"), index = 5)
    private int sixsevenclient$overrideBlurRadius(int blurriness) {
        return GuiBlurController.apply(blurriness);
    }

    @ModifyReturnValue(method = "method_3196(Lnet/minecraft/class_4184;FZ)F", at = @At("RETURN"))
    private float sixsevenclient$zoomFov(float original) {
        ModuleManager modules = SixSevenClient.modules();
        if (modules != null && modules.zoom != null) {
            double factor = modules.zoom.currentFactor();
            return factor > 1.0001 ? (float) (original / factor) : original;
        } else {
            return original;
        }
    }

    @ModifyExpressionValue(method = "method_3196(Lnet/minecraft/class_4184;FZ)F", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3532;method_16439(FFF)F", ordinal = 0))
    private float sixsevenclient$customFov(float sprintMultiplier) {
        ModuleManager modules = SixSevenClient.modules();
        return modules != null && modules.customFov != null ? modules.customFov.fovMultiplier(sprintMultiplier) : sprintMultiplier;
    }

    @ModifyExpressionValue(method = "method_3172", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_5498;method_31034()Z"))
    private boolean sixsevenclient$freecamRenderFirstPersonHands(boolean isFirstPerson) {
        Freecam freecam = Freecam.get();
        return freecam != null && freecam.isActive() && freecam.renderHands() ? true : isFirstPerson;
    }
}
