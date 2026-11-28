package com.drdonut.mixin;

import com.drdonut.modules.FreeLook;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public class EntityFreeLookMixin {

    @Inject(method = "method_5872(DD)V", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$freeLookTurn(double d, double e, CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if ((Object) this == mc.player) {
            FreeLook freeLook = FreeLook.get();
            if (freeLook != null && freeLook.cameraMode()) {
                freeLook.addCameraLook(d, e);
                ci.cancel();
            }
        }
    }
}
