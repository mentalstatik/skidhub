package dev.celeste.module.impl.combat;

import dev.celeste.action.ActionScheduler;
import dev.celeste.action.GameplayFoundation;
import dev.celeste.friend.FriendManager;
import dev.celeste.module.ModuleContext;
import dev.celeste.module.ModuleFeature;
import dev.celeste.module.impl.combat.VanillaCombatReach;
import dev.celeste.rotation.Rotation;
import dev.celeste.rotation.RotationManager;
import dev.celeste.rotation.RotationTask;
import dev.celeste.module.impl.combat.Targeting;
import dev.celeste.module.impl.combat.CombatLoadout;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;

/**
 * Sword Aura feature with proper rotation handling to avoid flickering and anti-cheat flags.
 */
public final class SwordAuraFeature extends CombatFeature {
    private static final int PRIORITY = 50;
    private LivingEntity target;
    private long lastAttackTime;
    private boolean isRotatingToTarget;

    @Override
    public String name() {
        return "Sword Aura";
    }

    @Override
    public void onStartTick(ModuleContext context) {
        MinecraftClient client = context.client();
        double range = context.slider("Range", 3.1D);
        double fov = context.slider("FOV", 60.0D);
        String mode = context.mode("Mode", "Locked");
        boolean requireCritical = context.toggle("Only criticals", false);

        target = Targeting.selectPlayer(client, FriendManager.getInstance(), range, fov, mode);
        if (target == null
                || !Targeting.attackReady(client, 0.9D)
                || CombatLoadout.attackSlot(client, target, CombatLoadout.Weapon.SWORD) < 0
                || (requireCritical && !Targeting.inCriticalWindow(client.player))) {
            target = null;
            releaseIntent();
            isRotatingToTarget = false;
            return;
        }

        // For locked mode, continuously request rotation to maintain aim
        if ("Locked".equals(mode)) {
            requestRotationToTarget(target, PRIORITY);
            isRotatingToTarget = true;
        } else {
            isRotatingToTarget = false;
        }
    }

    @Override
    public void onActionTick(ModuleContext context) {
        LivingEntity selected = target;
        if (selected == null) {
            return;
        }
        MinecraftClient client = context.client();
        String mode = context.mode("Mode", "Locked");
        boolean requireCritical = context.toggle("Only criticals", false);
        double range = context.slider("Range", 3.1D);

        // For flick mode, request rotation just before attacking
        if ("Flick".equals(mode)) {
            requestRotationToTarget(selected, PRIORITY);
            isRotatingToTarget = true;
        } else {
            isRotatingToTarget = false;
        }

        // Only attack if we're properly aligned or in flick mode (where we just requested rotation)
        if (isProperlyAligned(selected, context) || "Flick".equals(mode)) {
            submitCappedAuraAttack(
                    PRIORITY,
                    selected,
                    range,
                    0.9D,
                    requireCritical,
                    CombatLoadout.Weapon.SWORD,
                    c -> c.player != null
                            && Targeting.inFov(c.player, selected, context.slider("FOV", 60.0D))
            );
            lastAttackTime = System.currentTimeMillis();
        }
    }

    private void requestRotationToTarget(LivingEntity target, int priority) {
        if (target == null) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }

        // Calculate rotation to look at target's eyes for better accuracy
        double targetX = target.getX();
        double targetY = target.getY() + target.getEyeHeight(target.getPose());
        double targetZ = target.getZ();

        double dx = targetX - client.player.getX();
        double dy = targetY - (client.player.getY() + client.player.getEyeHeight(client.player.getPose()));
        double dz = targetZ - client.player.getZ();

        float yaw = (float) MathHelper.atan2(dz, dx) * (180.0F / (float) Math.PI) - 90.0F;
        float pitch = (float) (-MathHelper.atan2(dy, Math.sqrt(dx * dx + dz * dz)) * (180.0F / (float) Math.PI));

        Rotation targetRotation = new Rotation(yaw, pitch);

        // Submit rotation task with appropriate settings for smooth aiming
        RotationManager.getInstance().submit(RotationTask.builder(this, targetRotation)
                .priority(priority)
                .lifetimeTicks(1) // Short lifetime so it doesn't interfere with other actions
                .smoothing(180.0F, 180.0F) // Smooth rotation
                .sensitivityQuantized(true)
                .moveFix(dev.celeste.rotation.MoveFixMode.STRICT)
                .build());
    }

    private boolean isProperlyAligned(LivingEntity target, ModuleContext context) {
        if (target == null) {
            return false;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return false;
        }

        double fov = context.slider("FOV", 60.0D);
        return Targeting.inFov(client.player, target, fov);
    }

    @Override
    protected void clearTarget() {
        target = null;
        isRotatingToTarget = false;
    }
}
