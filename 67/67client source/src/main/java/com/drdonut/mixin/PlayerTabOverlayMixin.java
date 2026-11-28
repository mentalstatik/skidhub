package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.authlib.GameProfile;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerListHud.class)
public class PlayerTabOverlayMixin {

    @ModifyReturnValue(method = "method_1918", at = @At("RETURN"))
    private Text sixsevenclient$protectTabName(Text original, PlayerListEntry playerInfo) {
        ModuleManager modules = SixSevenClient.modules();
        if (modules == null) {
            return original;
        }
        GameProfile profile = playerInfo.getProfile();
        String name = profile == null ? null : profile.name();
        if (modules.nameProtect != null && modules.nameProtect.isEnabled() && name != null && !name.isEmpty()) {
            String replacement = modules.nameProtect.replacementForDisplay(name);
            if (replacement != null) {
                return Text.literal(replacement);
            }
        }
        return original;
    }
}
