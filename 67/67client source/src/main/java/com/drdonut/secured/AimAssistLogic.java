package com.drdonut.secured;

import com.drdonut.module.AimAssistCompute;
import com.drdonut.modules.AimAssist;
import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class AimAssistLogic implements AimAssistCompute {

    private double accumulatedX;

    private double accumulatedY;

    private LivingEntity stickyTarget;

    private final Random random = new Random();

    @Override
    public void reset() {
        this.accumulatedX = 0.0;
        this.accumulatedY = 0.0;
        this.stickyTarget = null;
    }

    @Override
    public double[] computePixels(AimAssist module, double deltaTime, double previousMouseX, double previousMouseY) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || client.currentScreen != null) {
            this.stickyTarget = null;
            return null;
        }
        if (!module.alwaysActive.get() && !client.options.attackKey.isPressed()) {
            this.stickyTarget = null;
            return null;
        }
        Vec3d pos = client.player.getEyePos();
        LivingEntity entity = this.selectTarget(module, client, pos);
        if (entity == null) {
            this.stickyTarget = null;
            return null;
        }
        this.stickyTarget = entity;
        float[] rotations = rotationsTo(pos, this.aimPoint(module, entity, pos));
        double yawDelta = MathHelper.wrapDegrees(rotations[0] - client.player.getYaw());
        double pitchDelta = module.vertical.get() ? rotations[1] - client.player.getPitch() : 0.0;
        if (Math.abs(yawDelta) < 0.35 && Math.abs(pitchDelta) < 0.35) {
            return null;
        }
        double smoothingRate = (11.0 - module.smoothness.get()) * 3.0;
        double easedFactor = 1.0 - Math.exp(-smoothingRate * deltaTime);
        double maxStep = (40.0 + module.speed.get() * 80.0) * deltaTime;
        double yawStep = clampStep(yawDelta * easedFactor * this.jitter(), maxStep);
        double pitchStep = clampStep(pitchDelta * easedFactor * 0.85 * this.jitter(), maxStep);
        double mouseMovement = Math.abs(previousMouseX) + Math.abs(previousMouseY);
        double movementDamping = 1.0 / (1.0 + mouseMovement * 0.02);
        yawStep *= movementDamping;
        pitchStep *= movementDamping;
        double sensitivity = (Double) client.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
        double sensitivityScale = sensitivity * sensitivity * sensitivity * 1.2;
        if (sensitivityScale <= 1.0E-6) {
            return null;
        }
        double yawPixels = yawStep / sensitivityScale;
        double pitchPixels = pitchStep / sensitivityScale;
        if ((Boolean) client.options.getInvertMouseX().getValue()) {
            yawPixels = -yawPixels;
        }
        if ((Boolean) client.options.getInvertMouseY().getValue()) {
            pitchPixels = -pitchPixels;
        }
        this.accumulatedX += yawPixels;
        this.accumulatedY += pitchPixels;
        long wholeYawPixels = (long) this.accumulatedX;
        long wholePitchPixels = (long) this.accumulatedY;
        this.accumulatedX -= wholeYawPixels;
        this.accumulatedY -= wholePitchPixels;
        return wholeYawPixels == 0L && wholePitchPixels == 0L ? null : new double[] { wholeYawPixels, wholePitchPixels };
    }

    private double jitter() {
        return 0.9 + this.random.nextDouble() * 0.2;
    }

    private static double clampStep(double value, double limit) {
        return Math.max(-limit, Math.min(limit, value));
    }

    private LivingEntity selectTarget(AimAssist module, MinecraftClient client, Vec3d eyePos) {
        float range = module.range.getFloat();
        if (module.stickyTarget.get() && this.stickyTarget != null && this.isValid(module, client, this.stickyTarget, range, eyePos)) {
            return this.stickyTarget;
        }
        LivingEntity closestTarget = null;
        double closestDistanceSquared = (double) range * range;
        Box box = client.player.getBoundingBox().expand(range);
        for (LivingEntity candidate : client.world.getNonSpectatingEntities(LivingEntity.class, box)) {
            if (this.isValid(module, client, candidate, range, eyePos)) {
                double distanceSquared = eyePos.squaredDistanceTo(candidate.getEntityPos().add(0.0, candidate.getHeight() * 0.5, 0.0));
                if (distanceSquared <= closestDistanceSquared) {
                    closestDistanceSquared = distanceSquared;
                    closestTarget = candidate;
                }
            }
        }
        return closestTarget;
    }

    private boolean isValid(AimAssist module, MinecraftClient client, LivingEntity target, float range, Vec3d eyePos) {
        if (target == client.player || !target.isAlive() || target.isRemoved()) {
            return false;
        } else if (target instanceof ArmorStandEntity) {
            return false;
        } else if (!module.invisibles.get() && target.isInvisible()) {
            return false;
        } else if (!this.matchesFilter(module, target)) {
            return false;
        } else if (client.player.distanceTo(target) > range) {
            return false;
        } else {
            return module.fov.getFloat() < 180.0F && this.angleTo(module, client, eyePos, target) > module.fov.getFloat() * 0.5F ? false : !module.wallCheck.get() || hasLineOfSight(client, target);
        }
    }

    private boolean matchesFilter(AimAssist module, Entity target) {
        if (target instanceof PlayerEntity) {
            return module.players.get();
        } else if (target instanceof HostileEntity) {
            return module.hostiles.get();
        } else {
            return target instanceof AnimalEntity ? module.passives.get() : false;
        }
    }

    private float angleTo(AimAssist module, MinecraftClient client, Vec3d eyePos, LivingEntity target) {
        float[] rotations = rotationsTo(eyePos, this.aimPoint(module, target, eyePos));
        float yawDelta = Math.abs(MathHelper.wrapDegrees(rotations[0] - client.player.getYaw()));
        float pitchDelta = Math.abs(rotations[1] - client.player.getPitch());
        return (float) Math.sqrt(yawDelta * yawDelta + pitchDelta * pitchDelta);
    }

    private static boolean hasLineOfSight(MinecraftClient client, LivingEntity target) {
        Vec3d eyePos = client.player.getEyePos();
        Vec3d targetPos = target.getEyePos();
        return client.world.raycast(new RaycastContext(eyePos, targetPos, ShapeType.field_17558, FluidHandling.field_1348, client.player)).getType() == Type.field_1333;
    }

    private Vec3d aimPoint(AimAssist module, LivingEntity target, Vec3d eyePos) {
        return switch((String) module.targetPart.get()) {
            case "Head" ->
                target.getEyePos();
            case "Feet" ->
                target.getEntityPos();
            case "Nearest" ->
                {
                    Box bounds = target.getBoundingBox();
                    yield new Vec3d(MathHelper.clamp(eyePos.x, bounds.minX, bounds.maxX), MathHelper.clamp(eyePos.y, bounds.minY, bounds.maxY), MathHelper.clamp(eyePos.z, bounds.minZ, bounds.maxZ));
                }
            default ->
                target.getEntityPos().add(0.0, target.getHeight() * 0.5, 0.0);
        };
    }

    private static float[] rotationsTo(Vec3d from, Vec3d to) {
        double deltaX = to.x - from.x;
        double deltaY = to.y - from.y;
        double deltaZ = to.z - from.z;
        double horizontalDistance = Math.sqrt(deltaX * deltaX + deltaZ * deltaZ);
        float yaw = (float) Math.toDegrees(Math.atan2(deltaZ, deltaX)) - 90.0F;
        float pitch = (float) (-Math.toDegrees(Math.atan2(deltaY, horizontalDistance)));
        return new float[] { yaw, pitch };
    }
}
