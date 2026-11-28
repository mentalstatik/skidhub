package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import com.zenya.utils.rotation.Rotation;
import com.zenya.utils.rotation.RotationUtils;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

/** Selects visible hitbox points on ticks and eases camera movement every frame. */
public final class AimAssistV2 extends Module {
    private final Setting<Boolean> requireMouseDown = new Setting<>("Require Mouse Down", true);
    private final Setting<Boolean> aimVertically = new Setting<>("Aim Vertically", true);
    private final Setting<Boolean> strafeIncrease = new Setting<>("Strafe Increase", false);
    private final Setting<Boolean> checkBlockBreak = new Setting<>("Check Block Break", true);
    private final Setting<Boolean> limitToWeapons = new Setting<>("Limit To Weapons", false);
    private final Setting<Float> horizontalSpeed = new Setting<>("Horizontal Speed", 5.0f, 1.0f, 10.0f);
    private final Setting<Float> verticalSpeed = new Setting<>("Vertical Speed", 5.0f, 1.0f, 10.0f);
    private final Setting<Float> maxAngle = new Setting<>("Max Angle", 90.0f, 1.0f, 360.0f);
    private final Setting<Float> distance = new Setting<>("Distance", 4.0f, 1.0f, 8.0f);
    private final Setting<Float> prediction = new Setting<>("Prediction", .5f, 0.0f, 3.0f);
    private final Setting<Float> jitter = new Setting<>("Jitter", 0.0f, 0.0f, 1.0f);
    private final ModeSetting aimLook = new ModeSetting("Aim Look", "Best Hit", "Best Hit", "Chest", "Head");
    private final Setting<Float> turnSmoothness = new Setting<>("Turn Smoothness", .6f, .10f, .85f);
    private final Setting<Boolean> stickyTarget = new Setting<>("Stable Target", true);
    private final ModeSetting targetMode = new ModeSetting("Target Mode", "Angle", "Angle", "Distance", "Health");
    private PlayerEntity target;
    private Vec3d targetPoint;
    private int blockBreakCooldown;
    private long lastFrame;
    private float yawVelocity, pitchVelocity;

    public boolean hasTarget() { return target != null && target.isAlive() && active(); }

    public AimAssistV2() {
        super("Aim Assist V2", Category.COMBAT);
        setDescription("Smoothly follows visible hitbox points. Best Hit favors reliable contact; vanilla melee has no headshot bonus");
        addSetting(requireMouseDown); addSetting(aimVertically); addSetting(strafeIncrease);
        addSetting(checkBlockBreak); addSetting(limitToWeapons); addSetting(horizontalSpeed);
        addSetting(verticalSpeed); addSetting(maxAngle); addSetting(distance); addSetting(prediction);
        addSetting(jitter); addSetting(aimLook); addSetting(turnSmoothness); addSetting(stickyTarget); addSetting(targetMode);
        verticalSpeed.visibleWhen(aimVertically::getValue);
    }

    @Override public void onEnable() { reset(); }
    @Override public void onDisable() { reset(); }
    @Override public void onWorldChange() { reset(); }

    private void reset() {
        target = null; targetPoint = null; blockBreakCooldown = 0;
        lastFrame = 0; yawVelocity = 0; pitchVelocity = 0;
    }

    private boolean active() {
        return mc.player != null && mc.world != null && mc.currentScreen == null && !mc.isPaused()
                && mc.player.isAlive() && !mc.player.isSpectator() && !mc.player.isUsingItem()
                && (!requireMouseDown.getValue() || PvpInputManager.isMouseActive(PvpInputManager.MouseButton.ATTACK))
                && (!limitToWeapons.getValue() || mc.player.getMainHandStack().isIn(ItemTags.SWORDS)
                || mc.player.getMainHandStack().getItem() instanceof AxeItem);
    }

    @Override public void onTick() {
        if (!active()) { reset(); return; }
        if (checkBlockBreak.getValue() && mc.options.attackKey.isPressed()
                && mc.crosshairTarget instanceof net.minecraft.util.hit.BlockHitResult) blockBreakCooldown = 5;
        if (blockBreakCooldown > 0) { blockBreakCooldown--; target = null; targetPoint = null; return; }
        PlayerEntity best = null;
        Vec3d bestPoint = null;
        double bestScore = Double.MAX_VALUE;
        for (PlayerEntity candidate : mc.world.getPlayers()) {
            if (candidate == mc.player || !candidate.isAlive() || candidate.isSpectator()
                    || mc.player.squaredDistanceTo(candidate) > distance.getValue() * distance.getValue()) continue;
            Vec3d point = choosePoint(candidate);
            if (point == null) continue;
            double angle = RotationUtils.getAngleToRotation(RotationUtils.getDirection(mc.player, point));
            if (angle > maxAngle.getValue() * .5) continue;
            double score = targetMode.is("Health") ? candidate.getHealth() + candidate.getAbsorptionAmount()
                    : targetMode.is("Distance") ? mc.player.squaredDistanceTo(candidate) : angle;
            if (stickyTarget.getValue() && candidate == target) score *= .72;
            if (score < bestScore) { best = candidate; bestPoint = point; bestScore = score; }
        }
        if (target != best) { yawVelocity = 0; pitchVelocity = 0; }
        target = best;
        targetPoint = bestPoint == null ? null : bestPoint.subtract(best.getEntityPos());
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        long now = System.nanoTime();
        double dt = lastFrame == 0 ? 1.0 / 120 : MathHelper.clamp((now - lastFrame) / 1e9, .0001, .05);
        lastFrame = now;
        if (!active() || target == null || targetPoint == null || !target.isAlive() || target.isRemoved()) {
            yawVelocity = 0; pitchVelocity = 0; return;
        }
        Vec3d interpolated = target.getLerpedPos(tickDelta);
        Box box = target.getBoundingBox().offset(interpolated.subtract(target.getEntityPos()));
        Vec3d motion = target.getVelocity().multiply(prediction.getValue());
        // Always remain inside the actual hitbox. Leading outside it causes misses.
        Vec3d point = clampToBox(interpolated.add(targetPoint).add(motion), box);
        double noise = jitter.getValue() * .025, time = now / 1e9;
        point = clampToBox(point.add(Math.sin(time * 2.1) * noise, Math.sin(time * 1.7) * noise, 0), box);
        if (!visible(point)) { yawVelocity = 0; pitchVelocity = 0; return; }
        Rotation desired = RotationUtils.getDirection(mc.player, point);
        if (RotationUtils.getAngleToRotation(desired) > maxAngle.getValue() * .5) return;
        float yawDelta = MathHelper.wrapDegrees((float) desired.yaw() - mc.player.getYaw());
        float pitchDelta = (float) desired.pitch() - mc.player.getPitch();
        float boost = strafeIncrease.getValue() && mc.player.sidewaysSpeed != 0 ? 1.25f : 1f;
        float response = 15f - turnSmoothness.getValue() * 10f;
        float blend = (float) (1 - Math.exp(-dt * response));
        float yawLimit = horizontalSpeed.getValue() * 24f * boost;
        float pitchLimit = verticalSpeed.getValue() * 18f;
        float yawGoal = MathHelper.clamp(yawDelta * response, -yawLimit, yawLimit);
        float pitchGoal = MathHelper.clamp(pitchDelta * response, -pitchLimit, pitchLimit);
        yawVelocity += (yawGoal - yawVelocity) * blend;
        pitchVelocity += (pitchGoal - pitchVelocity) * blend;
        if (yawVelocity * yawDelta < 0) yawVelocity = 0;
        if (pitchVelocity * pitchDelta < 0) pitchVelocity = 0;
        float yawStep = Math.copySign(Math.min(Math.abs(yawDelta), (float) Math.abs(yawVelocity * dt)), yawDelta);
        float pitchStep = Math.copySign(Math.min(Math.abs(pitchDelta), (float) Math.abs(pitchVelocity * dt)), pitchDelta);
        mc.player.setYaw(mc.player.getYaw() + yawStep);
        if (aimVertically.getValue()) mc.player.setPitch(MathHelper.clamp(mc.player.getPitch() + pitchStep, -90, 90));
    }

    private Vec3d choosePoint(PlayerEntity entity) {
        Box box = entity.getBoundingBox();
        double centerX = (box.minX + box.maxX) * .5, centerZ = (box.minZ + box.maxZ) * .5;
        Vec3d preferred = new Vec3d(centerX, box.minY + entity.getHeight() * (aimLook.is("Head") ? .88 : .6), centerZ);
        if (!aimLook.is("Best Hit")) return visible(preferred) ? preferred : null;
        // Chest first for a stable center. Other interior samples handle low cover.
        if (visible(preferred)) return preferred;
        for (double fraction : new double[]{.82, .38, .18}) {
            Vec3d point = new Vec3d(centerX, box.minY + entity.getHeight() * fraction, centerZ);
            if (visible(point)) return point;
        }
        return null;
    }

    private Vec3d clampToBox(Vec3d point, Box box) {
        double pad = Math.min(.08, (box.maxX - box.minX) * .2);
        return new Vec3d(MathHelper.clamp(point.x, box.minX + pad, box.maxX - pad),
                MathHelper.clamp(point.y, box.minY + pad, box.maxY - pad),
                MathHelper.clamp(point.z, box.minZ + pad, box.maxZ - pad));
    }

    private boolean visible(Vec3d point) {
        return mc.world.raycast(new RaycastContext(mc.player.getEyePos(), point,
                RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, mc.player)).getType() == HitResult.Type.MISS;
    }
}
