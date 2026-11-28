package com.drdonut.mixin;

import com.drdonut.modules.FreeLook;
import com.drdonut.modules.Freecam;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class CameraFreeLookMixin {

    @ModifyArgs(method = "method_19321", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_4184;method_19325(FF)V"))
    private void sixsevenclient$freeLookRotation(Args args) {
        FreeLook freeLook = FreeLook.get();
        if (freeLook != null && freeLook.isActive()) {
            Freecam freecam = Freecam.get();
            if (freecam == null || !freecam.isActive()) {
                args.set(0, freeLook.getCameraYaw());
                args.set(1, freeLook.getCameraPitch());
            }
        }
    }

    @Inject(method = "method_19318", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$freeLookThroughWalls(float distance, CallbackInfoReturnable<Float> cir) {
        FreeLook freeLook = FreeLook.get();
        if (freeLook != null && freeLook.seeThroughWalls()) {
            Freecam freecam = Freecam.get();
            if (freecam == null || !freecam.isActive()) {
                cir.setReturnValue(distance);
            }
        }
    }
}
