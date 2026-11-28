package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.SectionSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.block.Blocks;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.AxeItem;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.Hand;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.Random;

/**
 * Crosshair triggerbot with hit validation.
 *
 * Uses the vanilla crosshair hit and interaction range at the attack tick.
 */
public final class Triggerbot extends Module {
    private static final String INPUT_OWNER = "trigger-bot";
    private static final int MIN_INPUT_GAP_TICKS = 4;
    private static final int INPUT_CONFIRM_TIMEOUT_TICKS = 6;
    private static final long MIN_CLICK_INTERVAL_NANOS = 230_000_000L;

    private final SectionSetting timingSection = new SectionSetting("Timing");
    private final ModeSetting chargeMode = new ModeSetting("Charge", "Full",
            "Full", "Near Full", "Instant");
    private final ModeSetting critMode = new ModeSetting("Crits", "Smart",
            "Off", "Smart", "Strict");
    private final Setting<Boolean> holdSprintForCrit = new Setting<>("Unsprint For Crit", true);

    private final SectionSetting accuracySection = new SectionSetting("Accuracy");
    private final Setting<Boolean> antiGhostHit = new Setting<>("Anti Ghost Hit", true);
    private final Setting<Boolean> vanillaReach = new Setting<>("Use Vanilla Reach", true);
    private final Setting<Double> maxReach = new Setting<>("Max Reach", 3.0, 2.0, 4.5);
    private final Setting<Boolean> waitForInvulnerability = new Setting<>("Respect I-Frames", true);

    private final SectionSetting targetsSection = new SectionSetting("Targets");
    private final Setting<Boolean> targetPlayers = new Setting<>("Players", true);
    private final Setting<Boolean> targetMobs = new Setting<>("Mobs", true);
    private final Setting<Boolean> targetAnimals = new Setting<>("Animals", true);
    private final Setting<Boolean> targetArmorStands = new Setting<>("Armor Stands", true);

    private final SectionSetting behaviourSection = new SectionSetting("Behaviour");
    private final Setting<Boolean> selectFirstHit = new Setting<>("Select First Hit", false);
    private final Setting<Boolean> requireMouseDown = new Setting<>("Require Mouse Down", false);
    private final Setting<Boolean> ignoreActivationClick = new Setting<>("Ignore Activation Click", false);
    private final Setting<Boolean> airCrits = new Setting<>("Air Crits", false);
    private final Setting<Boolean> shieldCheck = new Setting<>("Shield Check", false);
    private final Setting<Boolean> limitToWeapons = new Setting<>("Limit To Weapons", false);

    private final SectionSetting humanizerSection = new SectionSetting("Humanizer");
    private final Setting<Float> targetMissChance = new Setting<>("Target Miss Chance", 0.0f, 0.0f, 100.0f);
    private final Setting<Float> earlyHitChance = new Setting<>("Early Hit Chance", 0.0f, 0.0f, 100.0f);
    private final Setting<Integer> extraDelayMin = new Setting<>("Extra Delay Min", 0, -20, 20);
    private final Setting<Integer> extraDelayMax = new Setting<>("Extra Delay Max", 0, -20, 20);
    private final Setting<Integer> mouseOverDelayMin = new Setting<>("Mouse Over Delay Min", 0, 0, 200);
    private final Setting<Integer> mouseOverDelayMax = new Setting<>("Mouse Over Delay Max", 0, 0, 200);

    private final Random random = new Random();
    private Entity hovered;
    private long hoveredSince;
    private int hoverDelay;
    private int extraTicks;
    private int chargedTicks;
    private int lastAttackAge = -1;
    private int pendingAttackAge = -1;
    private Entity pendingAttackTarget;
    private long lastAttackNanos;
    private int lastHurtTime;
    private boolean firstHitSatisfied;
    private boolean activationWasDown;

    /** Per-tick motion of the tracked target, used to extrapolate its hitbox. */
    private Entity trackedTarget;
    private Vec3d trackedLastPos;
    private Vec3d trackedDelta = Vec3d.ZERO;

    public Triggerbot() {
        super("Trigger Bot", Category.COMBAT);
        setDescription("Validates reach, blocks and cooldown at the moment of attack to avoid wasted swings");
        addSetting(timingSection); addSetting(chargeMode); addSetting(critMode); addSetting(holdSprintForCrit);
        addSetting(accuracySection); addSetting(antiGhostHit); addSetting(vanillaReach);
        addSetting(maxReach); addSetting(waitForInvulnerability);
        addSetting(targetsSection); addSetting(targetPlayers); addSetting(targetMobs);
        addSetting(targetAnimals); addSetting(targetArmorStands);
        addSetting(behaviourSection); addSetting(selectFirstHit); addSetting(requireMouseDown);
        addSetting(ignoreActivationClick); addSetting(airCrits); addSetting(shieldCheck); addSetting(limitToWeapons);
        addSetting(humanizerSection); addSetting(targetMissChance); addSetting(earlyHitChance);
        addSetting(extraDelayMin); addSetting(extraDelayMax);
        addSetting(mouseOverDelayMin); addSetting(mouseOverDelayMax);
        holdSprintForCrit.visibleWhen(() -> !critMode.is("Off"));
        maxReach.visibleWhen(() -> !vanillaReach.getValue());
    }

    @Override public void onEnable() { reset(); }
    @Override public void onDisable() { PvpInputManager.release(INPUT_OWNER); reset(); }
    @Override public void onWorldChange() { PvpInputManager.release(INPUT_OWNER); reset(); }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.currentScreen != null
                || !mc.player.isAlive() || mc.player.isSpectator() || mc.player.isUsingItem()
                || mc.interactionManager.isBreakingBlock() || mc.isPaused()) { PvpInputManager.release(INPUT_OWNER); resetHover(); trackMotion(null); return; }
        boolean activationDown = PvpInputManager.isMouseDown(PvpInputManager.MouseButton.ATTACK);
        boolean justActivated = activationDown && !activationWasDown;
        activationWasDown = activationDown;
        if (requireMouseDown.getValue() && !activationDown) { resetHover(); return; }
        if (ignoreActivationClick.getValue() && justActivated) return;
        if (limitToWeapons.getValue() && !mc.player.getMainHandStack().isIn(ItemTags.SWORDS)
                && !(mc.player.getMainHandStack().getItem() instanceof AxeItem)) return;
        updateFirstHitState();
        if (selectFirstHit.getValue() && !firstHitSatisfied) return;

        Entity target = raycastTarget();
        trackMotion(target);
        if (!isValidTarget(target)) {
            resetHover();
            return;
        }
        if (target != hovered) {
            hovered = target;
            hoveredSince = System.currentTimeMillis();
            hoverDelay = randomBetween(mouseOverDelayMin.getValue(), mouseOverDelayMax.getValue());
            extraTicks = randomBetween(extraDelayMin.getValue(), extraDelayMax.getValue());
            chargedTicks = 0;
        }
        if (System.currentTimeMillis() - hoveredSince < hoverDelay) return;
        if (!attackInputSettled(target)) return;
        if (!clickIntervalPassed(System.nanoTime(), lastAttackNanos)) return;
        // Vanilla ignores equal/weaker hits while its 20-tick timer is above 10.
        if (waitForInvulnerability.getValue() && target instanceof LivingEntity living && living.timeUntilRegen > 10) return;
        if (antiGhostHit.getValue() && !willConnect(target)) return;
        if (!chargeReady()) {
            // Bleeding off sprint one tick early makes the very next full-charge
            // swing eligible for a critical hit instead of cancelling it.
            if (holdSprintForCrit.getValue() && !critMode.is("Off")
                    && (isCritWindow() || approachingCritWindow()) && chargeAlmostReady()) unsprint();
            return;
        }
        if (!critReady()) {
            if (holdSprintForCrit.getValue() && (isCritWindow() || approachingCritWindow())) unsprint();
            return;
        }
        if (random.nextFloat() * 100.0f < targetMissChance.getValue()) return;
        // Resolve once more immediately before sending vanilla's attack. A queued
        // mouse click can otherwise hit an entirely different crosshair next tick.
        if (raycastTarget() != target || mc.player.age == lastAttackAge) return;
        if (!(mc.crosshairTarget instanceof EntityHitResult hit) || hit.getEntity() != target) return;
        PvpInputManager.tapMouse(INPUT_OWNER, PvpInputManager.MouseButton.ATTACK);
        lastAttackAge = mc.player.age;
        lastAttackNanos = System.nanoTime();
        pendingAttackAge = mc.player.age;
        pendingAttackTarget = target;
        chargedTicks = 0;
    }

    /**
     * Keeps one normal mouse event in flight at a time. On a laggy server the
     * target hurt state may arrive several ticks after the local click; without
     * this latch each intervening tick can enqueue another apparent attack.
     */
    private boolean attackInputSettled(Entity currentTarget) {
        if (pendingAttackAge < 0) return true;
        int elapsed = Math.max(0, mc.player.age - pendingAttackAge);
        boolean localCooldownConsumed = mc.player.getAttackCooldownProgress(0f) < .85f;
        boolean targetConfirmed = pendingAttackTarget != currentTarget;
        if (pendingAttackTarget instanceof LivingEntity living) {
            targetConfirmed |= living.hurtTime > 0 || living.timeUntilRegen > 10;
        }
        if (!shouldReleasePendingAttack(elapsed, localCooldownConsumed, targetConfirmed)) return false;
        pendingAttackAge = -1;
        pendingAttackTarget = null;
        return true;
    }

    public static boolean shouldReleasePendingAttack(int elapsedTicks, boolean localCooldownConsumed,
                                                     boolean targetConfirmed) {
        if (elapsedTicks < MIN_INPUT_GAP_TICKS) return false;
        return localCooldownConsumed || targetConfirmed || elapsedTicks >= INPUT_CONFIRM_TIMEOUT_TICKS;
    }

    public static boolean clickIntervalPassed(long nowNanos, long previousNanos) {
        return previousNanos == 0L || nowNanos - previousNanos >= MIN_CLICK_INTERVAL_NANOS;
    }

    /** Evaluates the current attack charge and then the optional extra delay. */
    private boolean chargeReady() {
        float next = mc.player.getAttackCooldownProgress(0.5f);
        float required = switch (chargeMode.getValue()) {
            case "Instant" -> 0.0f;
            case "Near Full" -> 0.85f;
            default -> 0.92f;
        };
        // Legacy humanizer: a negative extra delay lets the bot fire early.
        required = MathHelper.clamp(required + Math.min(0, extraTicks) * 0.05f, 0.0f, 1.0f);
        if (next >= required) return chargedTicks++ >= Math.max(0, extraTicks);
        chargedTicks = 0;
        return next >= 0.75f && random.nextFloat() * 100.0f < earlyHitChance.getValue();
    }

    private boolean chargeAlmostReady() {
        return mc.player.getAttackCooldownProgress(3.0f) >= 1.0f;
    }

    /**
     * Mirrors vanilla's critical-hit conditions. "Smart" also accepts a swing
     * that cannot crit anyway (standing on the ground), so the bot never stalls;
     * "Strict" holds the click until a real crit is possible.
     */
    private boolean critReady() {
        if (critMode.is("Off")) return !airCrits.getValue() || (isCritWindow() && !mc.player.isSprinting()) || mc.player.isOnGround();
        if (movementRestrictsCrit()) return true;
        if (isCritWindow() && !mc.player.isSprinting()) return true;
        return critMode.is("Smart") && mc.player.isOnGround();
    }

    private void unsprint() {
        if (mc.options == null) return;
        PvpInputManager.suppressKey(INPUT_OWNER, mc.options.sprintKey, 2);
        mc.player.setSprinting(false);
    }

    /**
     * Validates the current vanilla hit without vetoing contact using a future position.
     */
    private boolean willConnect(Entity target) {
        return raycastTarget() == target;
    }

    private void trackMotion(Entity target) {
        if (target == null) {
            trackedTarget = null;
            trackedLastPos = null;
            trackedDelta = Vec3d.ZERO;
            return;
        }
        Vec3d now = target.getEntityPos();
        if (target != trackedTarget || trackedLastPos == null) {
            trackedTarget = target;
            trackedDelta = Vec3d.ZERO;
        } else {
            // Light smoothing so a single jittery position packet does not veto a hit.
            trackedDelta = trackedDelta.multiply(0.4).add(now.subtract(trackedLastPos).multiply(0.6));
        }
        trackedLastPos = now;
    }

    private boolean isValidTarget(Entity entity) {
        if (entity == null || entity == mc.player || !entity.isAlive() || !entity.isAttackable()) return false;
        if (entity instanceof PlayerEntity player) {
            if (!targetPlayers.getValue() || player.isDead() || player.isSpectator()) return false;
            if (!shieldCheck.getValue() || !player.isBlocking() || mc.player.getMainHandStack().getItem() instanceof AxeItem) return true;
            Vec3d towardUs = mc.player.getEntityPos().subtract(player.getEntityPos());
            return player.getRotationVec(1.0f).multiply(1, 0, 1).dotProduct(towardUs.multiply(1, 0, 1)) <= 0;
        }
        if (entity instanceof ArmorStandEntity) return targetArmorStands.getValue();
        if (entity instanceof AnimalEntity) return targetAnimals.getValue();
        if (entity instanceof MobEntity) return targetMobs.getValue();
        return false;
    }

    private double reach() {
        return vanillaReach.getValue() ? mc.player.getEntityInteractionRange()
                : Math.min(maxReach.getValue(), mc.player.getEntityInteractionRange());
    }

    private Entity raycastTarget() {
        // Use the same interpolated crosshair result that vanilla consumes on a mouse click.
        // A second tick-position ray or predicted hitbox can incorrectly reject edge hits.
        if (!(mc.crosshairTarget instanceof EntityHitResult hit)) return null;
        Entity camera = mc.getCameraEntity();
        if (camera == null) return null;
        Vec3d eye = camera.getCameraPosVec(mc.getRenderTickCounter().getTickProgress(false));
        double allowed = reach();
        return eye.squaredDistanceTo(hit.getPos()) <= allowed * allowed + 1.0E-6
                ? hit.getEntity() : null;
    }

    private boolean isCritWindow() {
        return !mc.player.isOnGround() && mc.player.getVelocity().y < 0.0 && mc.player.fallDistance > 0.0
                && !movementRestrictsCrit();
    }

    private boolean approachingCritWindow() {
        return !mc.player.isOnGround() && mc.player.fallDistance < .0001f && !movementRestrictsCrit();
    }

    /** Conditions where vanilla cannot produce a normal falling critical. */
    private boolean movementRestrictsCrit() {
        return mc.player.isClimbing() || mc.player.isTouchingWater() || mc.player.isInLava()
                || mc.player.hasVehicle() || mc.player.isGliding() || mc.player.getAbilities().flying
                || mc.player.hasStatusEffect(StatusEffects.BLINDNESS)
                || mc.player.hasStatusEffect(StatusEffects.LEVITATION)
                || mc.world.getBlockState(mc.player.getBlockPos()).isOf(Blocks.COBWEB)
                || mc.world.getBlockState(mc.player.getBlockPos().up()).isOf(Blocks.COBWEB);
    }

    private void updateFirstHitState() {
        int hurtTime = mc.player.hurtTime;
        if (hurtTime > lastHurtTime) firstHitSatisfied = true;
        lastHurtTime = hurtTime;
    }

    private int randomBetween(int first, int second) {
        int min = Math.min(first, second), max = Math.max(first, second);
        return min == max ? min : min + random.nextInt(max - min + 1);
    }

    private void resetHover() { hovered = null; hoveredSince = 0; hoverDelay = 0; chargedTicks = 0; }

    private void reset() {
        resetHover();
        extraTicks = 0;
        lastAttackAge = -1;
        pendingAttackAge = -1;
        pendingAttackTarget = null;
        lastAttackNanos = 0L;
        lastHurtTime = 0;
        firstHitSatisfied = false;
        activationWasDown = false;
        trackedTarget = null;
        trackedLastPos = null;
        trackedDelta = Vec3d.ZERO;
    }
}
