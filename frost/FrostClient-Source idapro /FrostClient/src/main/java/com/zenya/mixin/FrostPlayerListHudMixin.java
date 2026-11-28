package com.zenya.mixin;

import com.zenya.presence.FrostBadgeRenderer;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Decorate after vanilla has applied scoreboard/team names and formatting. */
@Mixin(PlayerListHud.class)
public abstract class FrostPlayerListHudMixin {
    @Inject(method = "getPlayerName", at = @At("RETURN"), cancellable = true)
    private void frost$badge(PlayerListEntry entry, CallbackInfoReturnable<Text> cir) {
        cir.setReturnValue(FrostBadgeRenderer.decorate(cir.getReturnValue(), entry.getProfile().id()));
    }
}
