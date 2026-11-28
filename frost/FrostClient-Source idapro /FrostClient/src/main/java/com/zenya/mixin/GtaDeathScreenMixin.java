package com.zenya.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Keeps the vanilla death/respawn menu hidden until the cinematic completes. */
@Mixin(MinecraftClient.class)
public abstract class GtaDeathScreenMixin {
    @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true)
    private void frost$holdDeathScreen(Screen screen, CallbackInfo ci) {
        if (!com.zenya.module.modules.render.GtaDeath.suppressDeathScreen()) return;

        MinecraftClient client = (MinecraftClient) (Object) this;
        boolean explicitDeathScreen = screen instanceof DeathScreen;
        // In 1.21.11 the normal death path calls setScreen(null). Inside
        // MinecraftClient#setScreen that null is replaced with DeathScreen when
        // the player is dead and showsDeathScreen() is true. Cancel before that
        // conversion so there cannot be a one-frame flash.
        boolean implicitDeathScreen = screen == null
                && client.world != null
                && client.player != null
                && client.player.isDead()
                && client.player.showsDeathScreen();
        if (explicitDeathScreen || implicitDeathScreen) ci.cancel();
    }
}
