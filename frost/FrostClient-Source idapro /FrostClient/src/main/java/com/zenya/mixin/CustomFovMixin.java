package com.zenya.mixin;

import com.zenya.module.modules.render.CustomFov;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class CustomFovMixin {
    @Shadow public abstract boolean isRenderingPanorama();

    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void frost$customFov(Camera camera, float tickProgress, boolean changingFov,
                                CallbackInfoReturnable<Float> cir) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null && !isRenderingPanorama()) {
            cir.setReturnValue(changingFov
                    ? CustomFov.worldFov(cir.getReturnValue(), client.options.getFov().getValue())
                    : CustomFov.handFov(cir.getReturnValue()));
        }
    }
}
