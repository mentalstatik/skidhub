package com.zenya.mixin;

import com.zenya.module.modules.render.Freecam;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin {

    private static double toScaledX(MinecraftClient mc, double rawX) {
        if (mc == null || mc.getWindow() == null) return rawX;
        double w = mc.getWindow().getWidth();
        if (w <= 0.0) return rawX;
        return rawX * (mc.getWindow().getScaledWidth() / w);
    }

    private static double toScaledY(MinecraftClient mc, double rawY) {
        if (mc == null || mc.getWindow() == null) return rawY;
        double h = mc.getWindow().getHeight();
        if (h <= 0.0) return rawY;
        return rawY * (mc.getWindow().getScaledHeight() / h);
    }


    @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true)
    private void zenya$spotifyHudClick(long window, net.minecraft.client.input.MouseInput input, int action, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (input.button() == org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_RIGHT
                && action == org.lwjgl.glfw.GLFW.GLFW_PRESS
                && com.zenya.module.modules.misc.AutoBuilder.selectAreaCorner()) { ci.cancel(); return; }
        if (input.button() == org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_RIGHT
                && action == org.lwjgl.glfw.GLFW.GLFW_PRESS
                && com.zenya.module.modules.misc.AutoMiner.selectCorner()) { ci.cancel(); return; }
        if (input.button() == org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_RIGHT
                && mc != null && mc.currentScreen == null
                && (com.zenya.module.modules.combat.AutoCrystal.capturesUseInput()
                || com.zenya.module.modules.combat.AnchorMacro.capturesUseInput())) {
            // The combat module replays this through the normal key-binding queue
            // after its configured delay, so the physical event must not double-fire.
            ci.cancel();
            return;
        }
        if (action != org.lwjgl.glfw.GLFW.GLFW_PRESS || input.button() != org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT)
            return;
        if (mc == null || mc.mouse == null
                || !(mc.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen
                || mc.currentScreen instanceof net.minecraft.client.gui.screen.ingame.InventoryScreen)) return;
        double mx = toScaledX(mc, mc.mouse.getX());
        double my = toScaledY(mc, mc.mouse.getY());
        if (com.zenya.module.modules.render.AlbumCover.handleClick(mx, my)
                || com.zenya.module.modules.misc.SpotifyHUD.handleClick(mx, my)) {
            ci.cancel();
        }
    }

    @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
    private void zenya$useScrollForFreecamSpeed(long window, double horizontal, double vertical, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        double scrollAmount = vertical != 0.0 ? vertical : horizontal;
        if (scrollAmount != 0.0 && mc != null && mc.mouse != null
                && com.zenya.module.modules.client.Hud.handleEditorScroll(
                toScaledX(mc, mc.mouse.getX()), toScaledY(mc, mc.mouse.getY()), scrollAmount)) {
            ci.cancel();
            return;
        }
        if (Freecam.instance == null || !Freecam.instance.isEnabled()) return;
        if (mc.currentScreen != null) return;

        if (scrollAmount == 0.0) return;

        Freecam.instance.adjustSpeed(scrollAmount);
        ci.cancel();
    }


}
