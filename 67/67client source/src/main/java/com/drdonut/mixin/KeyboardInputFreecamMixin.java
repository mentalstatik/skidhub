package com.drdonut.mixin;

import com.drdonut.modules.Freecam;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyboardInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class KeyboardInputFreecamMixin {

    @Inject(method = "method_3129", at = @At("TAIL"))
    private void sixsevenclient$freecamReapplyCachedBodyInput(CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.player.input == (Object) this) {
            Freecam f = Freecam.get();
            if (f != null && f.isActive()) {
                Freecam.reapplyBodyInput(mc);
            }
        }
    }
}
