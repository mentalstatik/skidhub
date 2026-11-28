package com.drdonut.mixin;

import com.drdonut.modules.Freecam;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityFreecamMixin {

    @Inject(method = "method_5756", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$freecamSeeOwnBody(PlayerEntity viewer, CallbackInfoReturnable<Boolean> cir) {
        Entity self = (Entity) (Object) this;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && self == mc.player && viewer == mc.player) {
            Freecam freecam = Freecam.get();
            if (freecam != null && freecam.isActive() && freecam.isShowPlayerModel()) {
                cir.setReturnValue(false);
            }
        }
    }
}
