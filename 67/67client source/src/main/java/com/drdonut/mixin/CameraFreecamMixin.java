package com.drdonut.mixin;

import com.drdonut.modules.Freecam;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraFreecamMixin {

    @Shadow
    protected abstract void method_19322(Vec3d pos);

    @Shadow
    protected abstract void method_19325(float x, float y);

    @Inject(method = "method_19321", at = @At("TAIL"))
    private void sixsevenclient$freecam(World level, Entity entity, boolean detached, boolean thirdPersonReverse, float partialTick, CallbackInfo ci) {
        Freecam freecam = Freecam.get();
        if (freecam != null && freecam.isActive()) {
            this.method_19325(freecam.getInterpolatedYaw(partialTick), freecam.getInterpolatedPitch(partialTick));
            this.method_19322(freecam.getInterpolatedPos(partialTick));
        }
    }
}
