package com.zenya.mixin;

import com.zenya.module.modules.misc.Freelook;
import com.zenya.module.modules.render.Freecam;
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
public abstract class CameraMixin {
    private float frost$thirdPersonBlend;
    private long frost$cameraFrame;

    @Shadow
    protected abstract void setPos(double x, double y, double z);

    @Shadow
    protected abstract void setRotation(float yaw, float pitch);

    @Shadow
    protected abstract float clipToSpace(float distance);

    @Shadow
    protected abstract void moveBy(float x, float y, float z);

    @Inject(method = "update", at = @At("TAIL"))
    private void onUpdate(World area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
        if (Freecam.instance != null && Freecam.instance.isEnabled()) {
            Freecam.instance.updateCameraMovement();
            double x = Freecam.instance.getInterpolatedX(tickDelta);
            double y = Freecam.instance.getInterpolatedY(tickDelta);
            double z = Freecam.instance.getInterpolatedZ(tickDelta);
            float yaw = Freecam.instance.getInterpolatedYaw(tickDelta);
            float pitch = Freecam.instance.getInterpolatedPitch(tickDelta);

            this.setPos(x, y, z);
            this.setRotation(yaw, pitch);
            return;
        }

        if (Freelook.instance != null && Freelook.instance.isCameraActive()) {
            Vec3d basePos = focusedEntity.getCameraPosVec(tickDelta);
            this.setPos(basePos.x, basePos.y, basePos.z);
            this.setRotation(Freelook.instance.getCameraYaw(), Freelook.instance.getCameraPitch());
            float desired = Freelook.instance.getDistance();
            if (com.zenya.module.modules.render.Beautifully.smoothFreelook()) {
                long now = System.nanoTime();
                float dt = frost$cameraFrame == 0L ? 1f / 120f : Math.min(.05f, (now - frost$cameraFrame) / 1_000_000_000f);
                frost$cameraFrame = now;
                frost$thirdPersonBlend += (1f - frost$thirdPersonBlend)
                        * (1f - (float)Math.exp(-com.zenya.module.modules.render.Beautifully.speed() * dt));
                desired *= frost$thirdPersonBlend;
            } else frost$thirdPersonBlend = 1f;
            float distance = Freelook.instance.shouldWallClip() ? desired : this.clipToSpace(desired);
            this.moveBy(-distance, 0.0f, 0.0f);
            return;
        }

        if (com.zenya.module.modules.render.GtaDeath.cinematicActive()) {
            float progress = com.zenya.module.modules.render.GtaDeath.cameraProgress();
            float eased = com.zenya.module.modules.render.GtaDeath.cameraEase();
            Vec3d center = focusedEntity.getLerpedPos(tickDelta).add(0, .72, 0);
            double orbitAccent = Math.sin(eased * Math.PI) * 8.0;
            double angle = Math.toRadians(focusedEntity.getYaw(tickDelta) + 172f + eased * 58f + orbitAccent);
            double distance = .32 + eased * 3.78;
            double lift = .10 + eased * 1.28 + Math.sin(eased * Math.PI) * .12;
            Vec3d camera = center.add(Math.sin(angle) * distance, lift, -Math.cos(angle) * distance);
            Vec3d direction = center.add(0, .18, 0).subtract(camera).normalize();
            float yaw = (float)Math.toDegrees(Math.atan2(-direction.x, direction.z));
            float pitch = (float)-Math.toDegrees(Math.asin(direction.y));
            this.setPos(camera.x, camera.y, camera.z);
            this.setRotation(yaw, pitch);
            return;
        }

        if (com.zenya.module.modules.render.Beautifully.smoothCamera()) {
            long now = System.nanoTime();
            float dt = frost$cameraFrame == 0L ? 1f / 120f : Math.min(.05f, (now - frost$cameraFrame) / 1_000_000_000f);
            frost$cameraFrame = now;
            float target = thirdPerson ? 1f : 0f;
            frost$thirdPersonBlend += (target - frost$thirdPersonBlend)
                    * (1f - (float) Math.exp(-com.zenya.module.modules.render.Beautifully.speed() * dt));
            if (Math.abs(target - frost$thirdPersonBlend) < .002f) frost$thirdPersonBlend = target;
            Vec3d base = focusedEntity.getCameraPosVec(tickDelta);
            this.setPos(base.x, base.y, base.z);
            float yaw = focusedEntity.getYaw(tickDelta);
            float pitch = focusedEntity.getPitch(tickDelta);
            if (inverseView) { yaw += 180f; pitch = -pitch; }
            this.setRotation(yaw, pitch);
            if (frost$thirdPersonBlend > .001f) this.moveBy(-this.clipToSpace(4f * frost$thirdPersonBlend), 0f, 0f);
        } else {
            frost$cameraFrame = 0L;
            frost$thirdPersonBlend = thirdPerson ? 1f : 0f;
        }
    }

    @Inject(method = "update", at = @At("HEAD"))
    private void frost$frameTurns(World world, Entity entity, boolean thirdPerson, boolean inverse, float delta, CallbackInfo ci) {
        if (Freecam.instance != null && Freecam.instance.isEnabled() || Freelook.instance != null && Freelook.instance.isCameraActive()) return;
        com.zenya.module.modules.misc.AutoMiner.updateFrameTurn();
        com.zenya.module.modules.misc.TunnelBaseFinder.updateFrameTurn();
        com.zenya.module.modules.combat.Aura.updateFrameTurn();
    }

    @Inject(method = "isThirdPerson", at = @At("HEAD"), cancellable = true)
    private void onIsThirdPerson(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Boolean> cir) {
        if (com.zenya.module.modules.render.GtaDeath.cinematicActive()) {
            cir.setReturnValue(true);
            return;
        }
        if (Freecam.instance != null && Freecam.instance.isEnabled()) {
            cir.setReturnValue(true);
            return;
        }
        if (Freelook.instance != null && Freelook.instance.isCameraActive()) {
            cir.setReturnValue(true);
        }
    }
}
