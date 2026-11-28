package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import com.drdonut.modules.CpsTracker;
import com.drdonut.modules.HudEditorController;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseHandlerMixin {

    @Shadow
    private double field_1789;

    @Shadow
    private double field_1787;

    @Inject(method = "method_1606", at = @At("HEAD"))
    private void sixsevenclient$aimAssist(double d, CallbackInfo ci) {
        ModuleManager modules = SixSevenClient.modules();
        if (modules != null && modules.aimAssist != null && modules.aimAssist.isEnabled()) {
            double[] add = modules.aimAssist.computePixels(d, this.field_1789, this.field_1787);
            if (add != null) {
                this.field_1789 = this.field_1789 + add[0];
                this.field_1787 = this.field_1787 + add[1];
            }
        }
    }

    @Inject(method = "method_1601(JLnet/minecraft/class_11910;I)V", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$onButton(long window, MouseInput buttonInfo, int action, CallbackInfo ci) {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (window == minecraft.getWindow().getHandle()) {
            if (action == 1 && SixSevenClient.modules() != null && SixSevenClient.modules().creamyKeys != null) {
                SixSevenClient.modules().creamyKeys.onMousePress(buttonInfo.button());
            }
            if (action == 1 && minecraft.currentScreen == null) {
                CpsTracker.onClick(buttonInfo.button());
            }
            if (minecraft.currentScreen instanceof ChatScreen && buttonInfo.button() == 0 && SixSevenClient.hud() != null) {
                if (action == 1) {
                    if (HudEditorController.tryStartDrag(SixSevenClient.hud())) {
                        ci.cancel();
                    }
                } else if (action == 0 && HudEditorController.isDragging()) {
                    HudEditorController.stopDrag();
                    SixSevenClient.config().save();
                    ci.cancel();
                }
            }
        }
    }

    @ModifyExpressionValue(method = "method_1606", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_7172;method_41753()Ljava/lang/Object;"), slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/class_315;method_42495()Lnet/minecraft/class_7172;")))
    private Object sixsevenclient$zoomSensitivity(Object original) {
        ModuleManager modules = SixSevenClient.modules();
        if (modules != null && modules.zoom != null && original instanceof Double s) {
            double factor = modules.zoom.currentFactor();
            if (factor <= 1.0001) {
                return original;
            }
            double e = s * 0.6 + 0.2;
            double scaled = e / Math.cbrt(factor);
            double substitute = (scaled - 0.2) / 0.6;
            return Math.max(0.0, substitute);
        } else {
            return original;
        }
    }

    @Inject(method = "method_1598(JDD)V", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$onScroll(long window, double xOffset, double yOffset, CallbackInfo ci) {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (window == minecraft.getWindow().getHandle()) {
            if (SixSevenClient.modules() != null && SixSevenClient.modules().creamyKeys != null) {
                SixSevenClient.modules().creamyKeys.onMouseScroll(yOffset);
            }
            if (minecraft.currentScreen instanceof ChatScreen) {
                if (SixSevenClient.hud() != null && HudEditorController.tryResize(SixSevenClient.hud(), yOffset)) {
                    ci.cancel();
                }
            } else if (minecraft.currentScreen == null) {
                ModuleManager modules = SixSevenClient.modules();
                if (modules != null && modules.freecam != null && modules.freecam.onMouseScroll(yOffset)) {
                    ci.cancel();
                }
            }
        }
    }
}
