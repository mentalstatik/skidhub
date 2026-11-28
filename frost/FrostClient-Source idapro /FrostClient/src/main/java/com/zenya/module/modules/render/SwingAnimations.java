package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.ModuleManager;
import com.zenya.module.modules.combat.AimAssistV2;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;

/** First-person swing transforms applied by HeldItemRendererMixin. */
public final class SwingAnimations extends Module {
    private static SwingAnimations instance;
    private static volatile long placementStartedNanos;
    public final Setting<Boolean> oldVanillaRender = new Setting<>("Old Vanilla Render", false);
    public final Setting<Boolean> swingEnabled = new Setting<>("Swing Enabled", true);
    public final ModeSetting animateHands = new ModeSetting("Animate Hands", "Both Hands", "Both Hands", "Offhand Only");
    public final ModeSetting swingType = new ModeSetting("Smoothing Mode", "Smooth", new String[]{"Swing Type"},
            "Smooth", "Clean", "Inside Hand", "Prestige", "Chop", "Silk", "Glide", "Halo", "Slice",
            "Soft Slice", "Cross Slice", "Rising Slice", "Sweep", "Left Slice",
            "Facing Slice", "Velvet Slice", "Arc Slice", "Recoil Slice", "Float Slice");
    public final Setting<Float> swingStrength = new Setting<>("Swing Strength", 1.0f, 0.1f, 3.0f);
    public final Setting<Boolean> smoothEnabled = new Setting<>("Smooth Animation", false);
    public final Setting<Float> slowAnimationSpeed = new Setting<>("Animation Speed", 12.0f, 1.0f, 50.0f);
    public final Setting<Boolean> auraTargetOnly = new Setting<>("Aura Target Only", false);
    public final Setting<Boolean> swapHands = new Setting<>("Swap Hands", false);
    public final Setting<Boolean> eatAnim = new Setting<>("Eat Animation", false);
    public final Setting<Boolean> disableTurnSway = new Setting<>("Disable Turn Sway", false);

    public SwingAnimations() {
        super("Swing Animations", Category.VISUAL);
        setDescription("Changes first-person hand swing and eating transformations");
        swingType.visibleWhen(swingEnabled::getValue);
        swingStrength.visibleWhen(swingEnabled::getValue);
        smoothEnabled.visibleWhen(() -> !isCleanFamily());
        slowAnimationSpeed.visibleWhen(() -> smoothEnabled.getValue() && !isCleanFamily());
        animateHands.visibleWhen(swingEnabled::getValue);
        addSetting(oldVanillaRender); addSetting(swingEnabled); addSetting(animateHands); addSetting(swingType); addSetting(swingStrength);
        addSetting(smoothEnabled); addSetting(slowAnimationSpeed);
        addSetting(auraTargetOnly); addSetting(swapHands); addSetting(eatAnim);
        addSetting(disableTurnSway);
        instance = this;
    }

    public static SwingAnimations activeSwing() {
        return instance != null && instance.isEnabled() && instance.shouldAnimate()
                && instance.swingEnabled.getValue() ? instance : null;
    }

    public boolean shouldReplaceVanillaSwing(Arm arm) {
        if (!isEnabled() || !swingEnabled.getValue()) return false;
        return animateHands.is("Both Hands") || mc.player != null && arm != mc.player.getMainArm();
    }

    public static SwingAnimations activeEat() {
        return instance != null && instance.isEnabled() && instance.eatAnim.getValue()
                && instance.shouldAnimate() ? instance : null;
    }

    private boolean shouldAnimate() {
        if (!auraTargetOnly.getValue()) return true;
        Module module = ModuleManager.INSTANCE.getModuleByName("Aim Assist V2");
        return module instanceof AimAssistV2 aim && aim.hasTarget();
    }

    /**
     * Modes that drive straight off the raw swing progress. They start moving on
     * the first frame of the click instead of easing in, which is what makes the
     * "clean" look read as instant and precise.
     */
    private boolean isCleanFamily() {
        return swingType.is("Clean") || swingType.is("Inside Hand") || swingType.is("Silk") || swingType.is("Glide")
                || swingType.is("Halo") || swingType.is("Slice") || swingType.is("Soft Slice")
                || swingType.is("Cross Slice") || swingType.is("Rising Slice") || swingType.is("Sweep")
                || swingType.is("Left Slice") || FacingSwingPose.supports(swingType.getValue());
    }

    /** Snap out over the first {@code attack} of the swing, then settle back smoothly. */
    private static float punchArc(float p, float attack) {
        if (p < attack) {
            float t = p / attack;
            return 1f - (1f - t) * (1f - t);
        }
        float t = (1f - p) / (1f - attack);
        return t * t * (3f - 2f * t);
    }

    public void applySwing(MatrixStack matrices, Arm arm, float rawProgress) {
        int side = (arm == Arm.RIGHT ? 1 : -1) * (swapHands.getValue() ? -1 : 1);
        float progress = isCleanFamily() ? MathHelper.clamp(rawProgress, 0f, 1f) : adjustedProgress(rawProgress);
        if (!swingEnabled.getValue()) return;
        float strength = swingStrength.getValue();
        if (FacingSwingPose.supports(swingType.getValue())) {
            boolean offhand = mc != null && mc.player != null && arm != mc.player.getMainArm();
            var held = mc == null || mc.player == null ? null
                    : offhand ? mc.player.getOffHandStack() : mc.player.getMainHandStack();
            boolean flatItem = held != null && !held.isEmpty() && !(held.getItem() instanceof net.minecraft.item.BlockItem);
            boolean mining = !offhand && mc != null && mc.interactionManager != null
                    && (mc.interactionManager.isBreakingBlock() || mc.options.attackKey.isPressed()
                    && mc.crosshairTarget != null && mc.crosshairTarget.getType() == net.minecraft.util.hit.HitResult.Type.BLOCK);
            FacingSwingPose.apply(matrices, swingType.getValue(), side, offhand, flatItem,
                    held != null && held.isOf(net.minecraft.item.Items.TOTEM_OF_UNDYING), mining, progress, strength);
            return;
        }
        float wave = MathHelper.sin(MathHelper.sqrt(progress) * (float)Math.PI);
        float sin = MathHelper.sin(progress * (float)Math.PI);
        switch (swingType.getValue()) {
            case "Clean" -> {
                float p = MathHelper.clamp(progress, 0f, 1f);
                // Immediate outward motion with a smooth return; no eased-in attack delay.
                float t = p < 0.20f ? p / 0.20f : (1f - p) / 0.80f;
                float arc = p < 0.20f ? 1f - (1f - t) * (1f - t) : t * t * (3f - 2f * t);
                matrices.translate(side * -0.10f * arc * strength, -0.06f * arc * strength, -0.22f * arc * strength);
                rotate(matrices, -38f * arc * strength, side * -12f * arc * strength, side * -9f * arc * strength);
            }
            case "Inside Hand" -> {
                float p = MathHelper.clamp(progress, 0f, 1f);
                float arc = punchArc(p, .18f);
                float insideWave = MathHelper.sin(p * (float) Math.PI);
                float micro = MathHelper.sin(p * (float) Math.PI * 2f);
                float pivotX = side * .20f, pivotY = -.25f, pivotZ = -.15f;
                float moveX = side * -.18f * arc * strength;
                float moveY = (-.08f * arc + .025f * insideWave) * strength;
                float moveZ = -.28f * arc * strength;
                float rotX = -42f * arc * strength;
                float rotY = side * -24f * arc * strength;
                float rotZ = side * (-18f * arc + 3f * micro) * strength;
                matrices.translate(pivotX, pivotY, pivotZ);
                matrices.translate(moveX, moveY, moveZ);
                matrices.multiply(new Quaternionf().rotationXYZ(
                        (float) Math.toRadians(rotX), (float) Math.toRadians(rotY), (float) Math.toRadians(rotZ)));
                matrices.translate(-pivotX, -pivotY, -pivotZ);
            }
            // Feather-light lateral sweep. The lowest amplitude of the set, with a
            // long tail so the hand never appears to stop abruptly.
            case "Silk" -> {
                float p = MathHelper.clamp(progress, 0f, 1f);
                float arc = punchArc(p, 0.26f);
                float tail = MathHelper.sin(p * (float) Math.PI);
                matrices.translate(side * -0.075f * arc * strength, -0.028f * arc * strength,
                        -0.155f * arc * strength);
                rotate(matrices, -26f * arc * strength, side * -16f * arc * strength,
                        side * -5f * tail * strength);
            }
            // Pushes forward and lifts slightly instead of sweeping sideways, so
            // the crosshair stays clear during the whole swing.
            case "Glide" -> {
                float p = MathHelper.clamp(progress, 0f, 1f);
                float arc = punchArc(p, 0.18f);
                float lift = MathHelper.sin(p * (float) Math.PI);
                matrices.translate(side * -0.045f * arc * strength, 0.055f * lift * strength,
                        -0.30f * arc * strength);
                rotate(matrices, -30f * arc * strength, side * -6f * arc * strength,
                        side * -3f * arc * strength);
            }
            // Traces a small circle: out, up, back. Reads as a continuous loop
            // rather than an out-and-back line.
            case "Halo" -> {
                float p = MathHelper.clamp(progress, 0f, 1f);
                float envelope = punchArc(p, 0.22f);
                float angle = p * (float) Math.PI * 2f;
                float ox = MathHelper.sin(angle);
                float oy = 1f - MathHelper.cos(angle);
                matrices.translate(side * -0.105f * ox * strength, 0.055f * oy * strength,
                        -0.20f * envelope * strength);
                rotate(matrices, -24f * envelope * strength, side * -14f * ox * strength,
                        side * -10f * envelope * strength);
            }
            // Diagonal cut: high roll, snappy attack, quiet return.
            case "Slice" -> {
                float p = MathHelper.clamp(progress, 0f, 1f);
                float arc = punchArc(p, 0.15f);
                matrices.translate(side * -0.13f * arc * strength, -0.115f * arc * strength,
                        -0.135f * arc * strength);
                rotate(matrices, -44f * arc * strength, side * -9f * arc * strength,
                        side * -26f * arc * strength);
            }
            case "Soft Slice" -> {
                float arc = punchArc(progress, 0.24f);
                matrices.translate(side * -0.095f * arc * strength, -0.065f * arc * strength,
                        -0.12f * arc * strength);
                rotate(matrices, -32f * arc * strength, side * -8f * arc * strength,
                        side * -19f * arc * strength);
            }
            case "Cross Slice" -> {
                float arc = punchArc(progress, 0.18f);
                matrices.translate(side * -0.19f * arc * strength, -0.045f * arc * strength,
                        -0.10f * arc * strength);
                rotate(matrices, -25f * arc * strength, side * -27f * arc * strength,
                        side * -38f * arc * strength);
            }
            case "Rising Slice" -> {
                float arc = punchArc(progress, 0.21f);
                matrices.translate(side * -0.11f * arc * strength, 0.09f * arc * strength,
                        -0.18f * arc * strength);
                rotate(matrices, -36f * arc * strength, side * 12f * arc * strength,
                        side * 25f * arc * strength);
            }
            case "Sweep" -> {
                float arc = punchArc(progress, 0.28f);
                float trail = sin * sin;
                matrices.translate(side * -0.16f * arc * strength, -0.055f * trail * strength,
                        -0.16f * arc * strength);
                rotate(matrices, -28f * arc * strength, side * -22f * arc * strength,
                        side * -30f * trail * strength);
            }
            // Slice family cut that carries across to the left with a smooth trailing sweep.
            // The offhand answers with its own soft counter-lift so both hands read as one motion.
            case "Left Slice" -> {
                if (mc != null && mc.player != null && arm != mc.player.getMainArm()) {
                    float arc = punchArc(progress, 0.22f);
                    matrices.translate(side * 0.085f * arc * strength, 0.055f * arc * strength,
                            -0.075f * arc * strength);
                    rotate(matrices, -18f * arc * strength, side * 9f * arc * strength,
                            side * 13f * arc * strength);
                } else {
                    float arc = punchArc(progress, 0.16f);
                    float trail = sin * sin;
                    matrices.translate(side * -0.215f * arc * strength, -0.05f * trail * strength,
                            -0.13f * arc * strength);
                    rotate(matrices, -30f * arc * strength, side * -15f * arc * strength,
                            side * -13f * trail * strength);
                }
            }
            // Restrained arc with a tiny settle-back overshoot at the end of the swing.
            case "Prestige" -> {
                float settle = wave * wave * (3f - 2f * wave);
                matrices.translate(side * -0.16f * settle, 0.09f * sin, -0.22f * settle * strength);
                rotate(matrices, -32f * settle * strength, side * -13f * sin, side * -8f * settle);
            }
            // A short, punchy downward chop with almost no horizontal drift.
            case "Chop" -> { matrices.translate(0, -0.30f * sin * strength, -0.08f * wave); rotate(matrices, -58f * sin * strength, 0, side * -6f * wave); }
            default -> { matrices.translate(side * -0.2f * wave, 0.12f * sin, -0.15f * wave); rotate(matrices, -20f * sin * strength, side * -35f * wave * strength, side * -18f * wave * strength); }
        }
    }

    public static SwingAnimations activePlacement() {
        return instance != null && instance.isEnabled() && instance.shouldAnimate()
                && instance.swingEnabled.getValue()
                && instance.isCleanFamily() ? instance : null;
    }

    public static void triggerPlacement() {
        placementStartedNanos = System.nanoTime();
    }

    public static float placementAmount() {
        float elapsed = (System.nanoTime() - placementStartedNanos) / 1_000_000_000.0f;
        if (elapsed < 0.0f || elapsed >= 0.16f) return 0.0f;
        float p = elapsed / 0.16f;
        if (p < 0.30f) {
            float t = p / 0.30f;
            return 1.0f - (float)Math.pow(1.0f - t, 3.0);
        }
        float t = (p - 0.30f) / 0.70f;
        return 1.0f - t * t * (3.0f - 2.0f * t);
    }

    public void applyPlacement(MatrixStack matrices, Arm arm, float amount) {
        int side = (arm == Arm.RIGHT ? 1 : -1) * (swapHands.getValue() ? -1 : 1);
        float movement = MathHelper.clamp(amount, 0.0f, 1.0f) * swingStrength.getValue();
        matrices.translate(side * -0.035f * movement, -0.055f * movement, -0.035f * movement);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(side * -7.0f * movement));
        matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(side * -5.0f * movement));
        matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-14.0f * movement));
    }

    public void applyEat(MatrixStack matrices, Arm arm, float useProgress) {
        int side = (arm == Arm.RIGHT ? 1 : -1) * (swapHands.getValue() ? -1 : 1);
        float bob = MathHelper.sin(useProgress * useProgress * (float)Math.PI * 8f);
        matrices.translate(side * 0.08f * bob, 0.06f * Math.abs(bob), 0);
        rotate(matrices, -12f * bob, side * 8f * bob, side * 5f * bob);
    }

    public static boolean suppressEquipAnimation() {
        return instance != null && instance.isEnabled() && instance.oldVanillaRender.getValue();
    }

    /** Removes vanilla camera-lag rotations equally for both hands, independently of swing mode. */
    public static boolean suppressTurnSway() {
        return instance != null && instance.isEnabled() && instance.disableTurnSway.getValue();
    }

    private float adjustedProgress(float progress) {
        if (!smoothEnabled.getValue()) return progress;
        float exponent = MathHelper.clamp(12f / slowAnimationSpeed.getValue(), 0.24f, 3f);
        float eased = (float)Math.pow(MathHelper.clamp(progress, 0, 1), exponent);
        return eased * eased * (3f - 2f * eased);
    }
    private static void rotate(MatrixStack matrices, float x, float y, float z) {
        if (x != 0) matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(x));
        if (y != 0) matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(y));
        if (z != 0) matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(z));
    }
}
