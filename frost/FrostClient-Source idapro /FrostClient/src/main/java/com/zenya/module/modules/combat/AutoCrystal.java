package com.zenya.module.modules.combat;

import com.zenya.module.ActivatableModule;
import com.zenya.module.Category;
import com.zenya.mixin.MinecraftClientAccessor;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.Blocks;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;

public final class AutoCrystal extends ActivatableModule {
    private static final double RANGE = 5.0;
    private static final long PLACE_RETRY_NANOS = 25_000_000L;
    /** Vanilla drains the press queue in a loop, so extra presses become extra actions. */
    private static final int MAX_CLICKS_PER_TICK = 4;
    private static final long PLACE_TIMEOUT_NANOS = 450_000_000L;
    public static AutoCrystal instance;

    private final Setting<Float> placeDelay = new Setting<>("Place Delay", 0.0f, 0.0f, 20.0f);
    private final Setting<Float> breakDelay = new Setting<>("Break Delay", 0.0f, 0.0f, 20.0f);
    private final com.zenya.setting.ModeSetting speed = new com.zenya.setting.ModeSetting(
            "Speed", "Fast", "Normal", "Fast", "Instant");
    private final Setting<Integer> retryMillis = new Setting<>("Retry Delay", 12, 4, 40);
    private final Setting<Boolean> placeObs = new Setting<>("Place Obs", false);
    private final Setting<Color> placeColor = new Setting<>("Place Color", new Color(165, 70, 255, 155));
    private final Setting<Color> breakColor = new Setting<>("Break Color", new Color(255, 65, 145, 175));
    private final Setting<Boolean> animation = new Setting<>("Animation", true);
    private final Setting<Integer> animationAlpha = new Setting<>("Animation Alpha", 155, 0, 255);

    private long actionTick;
    private long nextPlaceTick;
    private long nextBreakTick;
    private final ArrayList<CrystalVisual> visuals = new ArrayList<>();
    private final Map<BlockPos, Long> pendingPlacements = new HashMap<>();
    private boolean useWasDown;
    private int obsidianReturnSlot = -1;
    private int obsidianHotbarSlot = -1;
    private BlockPos obsidianExpectedPos;
    private long obsidianActionTick = -1L;
    private int obsidianAttempts;
    private boolean obsidianUseSent;

    public AutoCrystal() {
        super("Auto Crystal", Category.COMBAT);
        instance = this;
        addSetting(speed);
        addSetting(retryMillis);
        addSetting(placeDelay);
        addSetting(breakDelay);
        addSetting(placeObs);
        addSetting(placeColor);
        addSetting(breakColor);
        addSetting(animation);
        addSetting(animationAlpha);
    }

    @Override
    public void onEnable() {
        resetCounters();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        finishObsidianPlacement();
        PvpInputManager.release("auto-crystal");
        resetCounters();
        visuals.clear();
        pendingPlacements.clear();
        super.onDisable();
    }

    @Override
    public void onWorldChange() {
        resetCounters();
        visuals.clear();
        pendingPlacements.clear();
    }

    public static boolean capturesUseInput() {
        if (instance == null || !instance.isEnabled() || instance.mc.currentScreen != null
                || instance.mc.player == null || instance.mc.world == null || !instance.isCrystalSelected()) return false;
        if (instance.placeObs.getValue()
                && instance.mc.crosshairTarget instanceof BlockHitResult hit
                && hit.getType() == HitResult.Type.BLOCK
                && instance.findHotbarSlot(Items.OBSIDIAN) != -1) return true;
        if (instance.mc.crosshairTarget instanceof net.minecraft.util.hit.EntityHitResult entityHit) {
            return entityHit.getEntity() instanceof EndCrystalEntity;
        }
        return instance.mc.crosshairTarget instanceof BlockHitResult blockHit
                && instance.isValidCrystalPlacement(blockHit.getBlockPos());
    }

    /** Runs at START_CLIENT_TICK before vanilla consumes its key bindings. */
    public static void prepareFastInputTick() {
        if (instance == null || !instance.isEnabled() || instance.mc.player == null
                || instance.mc.world == null || instance.mc.currentScreen != null) return;
        if (instance.obsidianReturnSlot == -1 && !instance.isCrystalSelected()) {
            PvpInputManager.release("auto-crystal");
            PvpInputManager.release("auto-crystal-place-obs");
            instance.useWasDown = instance.isRightClickHeld();
            return;
        }
        instance.processInputTick();
        boolean useDown = instance.isRightClickHeld();
        boolean freshPress = useDown && !instance.useWasDown;
        instance.useWasDown = useDown;
        if (freshPress && instance.tryPlaceObsidianFromCrystal()) return;
        if (!useDown || instance.obsidianReturnSlot != -1 || !instance.isCrystalSelected()) return;
        if (instance.placeDelay.getValue() <= 0.0F || instance.breakDelay.getValue() <= 0.0F) {
            instance.processZeroDelayInput();
        }
    }

    private void processZeroDelayInput() {
        MinecraftClientAccessor accessor = (MinecraftClientAccessor) mc;
        int clicks = clicksPerTick();
        // Both cooldowns are cleared up front. Vanilla would otherwise re-arm
        // the item-use timer between the queued presses and silently drop them.
        accessor.zenya$setAttackCooldown(0);
        accessor.zenya$setItemUseCooldown(0);

        if (mc.crosshairTarget instanceof net.minecraft.util.hit.EntityHitResult entityHit
                && entityHit.getEntity() instanceof EndCrystalEntity crystal
                && mc.player.distanceTo(crystal) <= RANGE && breakDelay.getValue() <= 0.0F) {
            BlockPos base = crystal.getBlockPos().down();
            if (pendingPlacements.remove(base) != null) addVisual(base, VisualType.PLACE);
            PvpInputManager.tapMouseClicks("auto-crystal", PvpInputManager.MouseButton.ATTACK, clicks);
            addVisual(base, VisualType.BREAK);
            return;
        }

        if (mc.crosshairTarget instanceof BlockHitResult blockHit
                && blockHit.getType() == HitResult.Type.BLOCK
                && mc.player.squaredDistanceTo(blockHit.getBlockPos().toCenterPos()) <= RANGE * RANGE
                && isValidCrystalPlacement(blockHit.getBlockPos())
                && placementAttemptReady(blockHit.getBlockPos())
                && placeDelay.getValue() <= 0.0F) {
            PvpInputManager.suppressKey("auto-crystal", mc.options.useKey, 2);
            PvpInputManager.tapMouseClicks("auto-crystal", PvpInputManager.MouseButton.USE, clicks);
            markPlacementPending(blockHit.getBlockPos());
        }
    }

    private void processInputTick() {
        if (mc.currentScreen != null) return;
        if (mc.player == null || mc.world == null) return;

        actionTick++;
        processObsidianPlacement();
        confirmPendingPlacements();

        if (obsidianReturnSlot != -1) return;

        // Zero-delay input is queued at START_CLIENT_TICK and consumed by
        // vanilla during this same gameplay tick.
        if (placeDelay.getValue() <= 0.0F && breakDelay.getValue() <= 0.0F) return;

        if (!isRightClickHeld()) {
            resetCounters();
            return;
        }

        // Never steal or suppress normal use actions. The player explicitly opts
        // into Auto Crystal by already holding an end crystal in the main hand.
        if (!isCrystalSelected()) {
            resetCounters();
            return;
        }

        // Vanilla mouse input can only attack the crosshair entity, so avoid a
        // full scan of every loaded entity each tick.
        if (breakDelay.getValue() > 0.0F && actionTick >= nextBreakTick
                && mc.crosshairTarget instanceof net.minecraft.util.hit.EntityHitResult entityHit
                && entityHit.getEntity() instanceof EndCrystalEntity crystal
                && mc.player.distanceTo(crystal) <= RANGE) {
            if (breakDelay.getValue() <= 0.0F) {
                ((MinecraftClientAccessor) mc).zenya$setAttackCooldown(0);
            }
            queueFastClicks(PvpInputManager.MouseButton.ATTACK, breakDelay);
            nextBreakTick = actionTick + delayTicks(breakDelay);
            addVisual(crystal.getBlockPos().down(), VisualType.BREAK);
        }

        // Place crystal on looked-at block
        if (!(mc.crosshairTarget instanceof BlockHitResult blockHitResult)) return;
        if (blockHitResult.getType() != HitResult.Type.BLOCK) return;

        BlockPos pos = blockHitResult.getBlockPos();
        if (mc.player.squaredDistanceTo(pos.toCenterPos()) > RANGE * RANGE) return;

        if (!isValidCrystalPlacement(pos)) return;

        if (placeDelay.getValue() > 0.0F && actionTick >= nextPlaceTick && placementAttemptReady(pos)) {
            // Take ownership only after confirming this is a real crystal placement.
            PvpInputManager.suppressKey("auto-crystal", mc.options.useKey, 2);
            if (placeDelay.getValue() <= 0.0F) {
                ((MinecraftClientAccessor) mc).zenya$setItemUseCooldown(0);
            }
            queueFastClicks(PvpInputManager.MouseButton.USE, placeDelay);
            nextPlaceTick = actionTick + delayTicks(placeDelay);
            markPlacementPending(pos);
        }
    }

    private void queueFastClicks(PvpInputManager.MouseButton button, Setting<Float> delay) {
        if (button == PvpInputManager.MouseButton.ATTACK) {
            ((MinecraftClientAccessor) mc).zenya$setAttackCooldown(0);
        } else {
            ((MinecraftClientAccessor) mc).zenya$setItemUseCooldown(0);
        }
        // An explicit per-action delay means the user asked for spacing, so only
        // the zero-delay ("as fast as possible") case gets stacked presses.
        int clicks = delay.getValue() <= 0.0F ? clicksPerTick() : 1;
        PvpInputManager.tapMouseClicks("auto-crystal", button, clicks);
    }

    /**
     * Presses queued per gameplay tick. Vanilla consumes the attack and use
     * queues with {@code while (key.wasPressed())}, so more than one press in a
     * tick really does perform more than one action instead of being collapsed.
     */
    private int clicksPerTick() {
        return switch (speed.getValue()) {
            case "Instant" -> MAX_CLICKS_PER_TICK;
            case "Normal" -> 1;
            default -> 2;
        };
    }

    /** How long an unconfirmed placement blocks a retry on the same position. */
    private long placeRetryNanos() {
        long base = Math.max(1, retryMillis.getValue()) * 1_000_000L;
        return switch (speed.getValue()) {
            case "Instant" -> Math.max(2_000_000L, base / 2);
            case "Normal" -> PLACE_RETRY_NANOS;
            default -> base;
        };
    }

    private long delayTicks(Setting<Float> setting) {
        // Zero is the fastest possible client-tick rate. Higher values are exact
        // tick intervals and fractional values round up instead of being ignored.
        return Math.max(1L, (long) Math.ceil(Math.max(0.0F, setting.getValue())));
    }

    private boolean isRightClickHeld() {
        return mc.getWindow() != null
                && GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
    }

    private boolean tryPlaceObsidianFromCrystal() {
        if (!isCrystalSelected() || !placeObs.getValue() || mc.interactionManager == null
                || !(mc.crosshairTarget instanceof BlockHitResult hit)
                || hit.getType() != HitResult.Type.BLOCK
                || mc.player.squaredDistanceTo(hit.getBlockPos().toCenterPos()) > RANGE * RANGE) return false;
        if (isValidCrystalPlacement(hit.getBlockPos())) return false;
        int obsidianSlot = findHotbarSlot(Items.OBSIDIAN);
        if (obsidianSlot == -1) return false;

        obsidianReturnSlot = mc.player.getInventory().getSelectedSlot();
        obsidianHotbarSlot = obsidianSlot;
        obsidianExpectedPos = getObsidianPlacementPos(hit);
        obsidianActionTick = actionTick;
        obsidianAttempts = 0;
        obsidianUseSent = false;
        PvpInputManager.suppressKey("auto-crystal", mc.options.useKey, 2);
        PvpInputManager.tapHotbarSlotEvent("auto-crystal", obsidianSlot);
        return true;
    }

    private void processObsidianPlacement() {
        if (obsidianReturnSlot == -1 || mc.player == null || mc.world == null) return;
        int selected = mc.player.getInventory().getSelectedSlot();
        if (selected != obsidianHotbarSlot && selected != obsidianReturnSlot) {
            PvpInputManager.release("auto-crystal"); PvpInputManager.release("auto-crystal-place-obs");
            resetCounters(); return;
        }
        if (obsidianExpectedPos != null && mc.world.getBlockState(obsidianExpectedPos).isOf(Blocks.OBSIDIAN)) {
            finishObsidianPlacement();
            return;
        }
        if (actionTick < obsidianActionTick) return;

        if (obsidianUseSent) {
            if (obsidianAttempts >= 4) {
                finishObsidianPlacement();
                return;
            }
            obsidianUseSent = false;
            obsidianActionTick = actionTick + 1L;
            return;
        }

        if (mc.player.getInventory().getSelectedSlot() != obsidianHotbarSlot
                || !mc.player.getMainHandStack().isOf(Items.OBSIDIAN)) {
            PvpInputManager.tapHotbarSlotEvent("auto-crystal", obsidianHotbarSlot);
            obsidianActionTick = actionTick + 1L;
            return;
        }
        if (!(mc.crosshairTarget instanceof BlockHitResult currentHit)
                || !getObsidianPlacementPos(currentHit).equals(obsidianExpectedPos)) {
            // Never place at a different block if the player moved their aim
            // while the hotbar switch was synchronizing.
            finishObsidianPlacement();
            return;
        }

        PvpInputManager.suppressKey("auto-crystal-place-obs", mc.options.useKey, 1);
        ((MinecraftClientAccessor) mc).zenya$setItemUseCooldown(0);
        PvpInputManager.tapMouse("auto-crystal", PvpInputManager.MouseButton.USE);
        obsidianAttempts++;
        obsidianUseSent = true;
        obsidianActionTick = actionTick + 1L;
    }

    private BlockPos getObsidianPlacementPos(BlockHitResult hit) {
        BlockPos clicked = hit.getBlockPos();
        return mc.world.getBlockState(clicked).isReplaceable() ? clicked : clicked.offset(hit.getSide());
    }

    private void finishObsidianPlacement() {
        if (obsidianReturnSlot == -1 || mc.player == null) return;
        int returnSlot = obsidianReturnSlot;
        obsidianReturnSlot = -1;
        obsidianHotbarSlot = -1;
        obsidianExpectedPos = null;
        obsidianActionTick = -1L;
        obsidianAttempts = 0;
        obsidianUseSent = false;
        PvpInputManager.tapHotbarSlotEvent("auto-crystal", returnSlot);
    }

    private int findHotbarSlot(net.minecraft.item.Item item) {
        if (mc.player == null) return -1;
        for (int slot = 0; slot < 9; slot++) {
            if (mc.player.getInventory().getStack(slot).isOf(item)) return slot;
        }
        return -1;
    }

    private void resetCounters() {
        nextPlaceTick = actionTick;
        nextBreakTick = actionTick;
        useWasDown = false;
        obsidianReturnSlot = -1;
        obsidianHotbarSlot = -1;
        obsidianExpectedPos = null;
        obsidianActionTick = -1L;
        obsidianAttempts = 0;
        obsidianUseSent = false;
    }

    private boolean isCrystalSelected() {
        if (mc.player == null) return false;
        int selected = mc.player.getInventory().getSelectedSlot();
        return selected >= 0 && selected < 9
                && mc.player.getInventory().getStack(selected).isOf(Items.END_CRYSTAL)
                && mc.player.getMainHandStack().isOf(Items.END_CRYSTAL);
    }

    private void addVisual(BlockPos pos, VisualType type) {
        if (!animation.getValue() || pos == null) return;
        long now = System.nanoTime();
        for (int i = visuals.size() - 1; i >= 0; i--) {
            CrystalVisual visual = visuals.get(i);
            if (visual.type == type && visual.pos.equals(pos)
                    && now - visual.startedNanos < 120_000_000L) return;
        }
        visuals.add(new CrystalVisual(pos.toImmutable(), type, now));
        while (visuals.size() > 12) visuals.remove(0);
    }

    private void markPlacementPending(BlockPos pos) {
        if (pos != null) pendingPlacements.put(pos.toImmutable(), System.nanoTime());
    }

    private boolean placementAttemptReady(BlockPos pos) {
        Long attemptedAt = pendingPlacements.get(pos);
        if (attemptedAt == null) return true;
        long age = System.nanoTime() - attemptedAt;
        // Keep one placement in flight. Only retry after enough time for a
        // normal server round trip, and only while the world still permits it.
        return age >= placeRetryNanos() && isValidCrystalPlacement(pos);
    }

    private void confirmPendingPlacements() {
        if (pendingPlacements.isEmpty() || mc.world == null) return;
        long now = System.nanoTime();
        Iterator<Map.Entry<BlockPos, Long>> iterator = pendingPlacements.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<BlockPos, Long> entry = iterator.next();
            BlockPos base = entry.getKey();
            Box box = new Box(base.getX(), base.getY() + 1.0, base.getZ(),
                    base.getX() + 1.0, base.getY() + 3.0, base.getZ() + 1.0);
            boolean confirmed = mc.world.getOtherEntities(null, box).stream()
                    .anyMatch(entity -> entity instanceof EndCrystalEntity && entity.isAlive());
            if (confirmed) {
                addVisual(base, VisualType.PLACE);
                iterator.remove();
                // The crystal exists now. Clearing the attack cooldown here means
                // the break can go out on this tick instead of the next one.
                if (breakDelay.getValue() <= 0.0F) ((MinecraftClientAccessor) mc).zenya$setAttackCooldown(0);
            } else if (now - entry.getValue() > PLACE_TIMEOUT_NANOS) iterator.remove();
        }
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (!animation.getValue() || mc.world == null || visuals.isEmpty()) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        Vec3d cameraPos = RenderUtils.getCameraPos(camera);
        long now = System.nanoTime();
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        Iterator<CrystalVisual> iterator = visuals.iterator();
        while (iterator.hasNext()) {
            CrystalVisual visual = iterator.next();
            float progress = (now - visual.startedNanos) / 700_000_000.0F;
            if (progress >= 1.0F) {
                iterator.remove();
                continue;
            }
            renderVisual(batch, visual, cameraPos, Math.max(0.0F, progress));
        }
        batch.flush();
    }

    private void renderVisual(RenderUtils.WorldBatch batch, CrystalVisual visual, Vec3d cameraPos, float progress) {
        // Smoothstep easing on both ends reads far cleaner than a linear ramp,
        // and each visual now moves in one clear direction instead of pulsing
        // back and forth for its whole lifetime.
        float fadeIn = smoothstep(Math.min(1.0F, progress / 0.16F));
        float fadeOut = smoothstep(Math.min(1.0F, (1.0F - progress) / 0.30F));
        float envelope = fadeIn * fadeOut;
        Color base = visual.type == VisualType.PLACE ? placeColor.getValue() : breakColor.getValue();
        float configuredAlpha = animationAlpha.getValue() / 255.0F;
        int alpha = Math.max(0, Math.min(255, Math.round(base.getAlpha() * configuredAlpha * envelope)));
        if (alpha == 0) return;
        boolean placing = visual.type == VisualType.PLACE;
        // Placements expand outward from a point and settle; breaks start full
        // size and collapse inward, so the two feel distinct at a glance.
        float travel = placing ? smoothstep(Math.min(1.0F, progress / 0.35F)) : 1.0F - smoothstep(progress);
        Vec3d center = new Vec3d(visual.pos.getX() + .5 - cameraPos.x,
                visual.pos.getY() + 1.015 - cameraPos.y, visual.pos.getZ() + .5 - cameraPos.z);
        double radius = placing ? .12 + .62 * travel : .75 - .60 * smoothstep(progress);
        // Thin bright core ring plus two wider faint halos: the glow reads as
        // one soft bloom instead of a single hard-edged band.
        Color core = mixColor(base, Color.WHITE, .45F, alpha);
        batch.renderHorizontalRing(center.x, center.y, center.z, radius, .022, core, 40);
        batch.renderHorizontalRing(center.x, center.y, center.z, radius, .055,
                mixColor(base, Color.WHITE, .30F, Math.round(alpha * .38f)), 40);
        batch.renderHorizontalRing(center.x, center.y, center.z, radius, .095,
                mixColor(base, Color.WHITE, .20F, Math.round(alpha * .14f)), 40);
        // A soft light pillar rising through the crystal and fading as it climbs.
        float pillarRise = smoothstep(Math.min(1.0F, progress / 0.6F));
        float pillarHeight = .55f + pillarRise * .85f;
        int pillarAlpha = Math.round(alpha * (1.0F - pillarRise) * .30f);
        if (pillarAlpha > 3) {
            Color pillarTop = mixColor(base, Color.WHITE, .55F, pillarAlpha);
            Color pillarBase = mixColor(base, Color.WHITE, .10F, Math.round(pillarAlpha * .55f));
            batch.renderQuad(
                    new Vec3d(center.x - .16, center.y, center.z),
                    new Vec3d(center.x + .16, center.y, center.z),
                    new Vec3d(center.x + .16, center.y + pillarHeight, center.z),
                    new Vec3d(center.x - .16, center.y + pillarHeight, center.z),
                    pillarBase, pillarBase, pillarTop, pillarTop);
            batch.renderQuad(
                    new Vec3d(center.x, center.y, center.z - .16),
                    new Vec3d(center.x, center.y, center.z + .16),
                    new Vec3d(center.x, center.y + pillarHeight, center.z + .16),
                    new Vec3d(center.x, center.y + pillarHeight, center.z - .16),
                    pillarBase, pillarBase, pillarTop, pillarTop);
        }
    }

    private static float smoothstep(float t) {
        float clamped = Math.max(0.0F, Math.min(1.0F, t));
        return clamped * clamped * (3.0F - 2.0F * clamped);
    }

    private Color mixColor(Color from, Color to, float amount, int alpha) {
        float t = Math.max(0.0F, Math.min(1.0F, amount));
        int red = Math.round(from.getRed() + (to.getRed() - from.getRed()) * t);
        int green = Math.round(from.getGreen() + (to.getGreen() - from.getGreen()) * t);
        int blue = Math.round(from.getBlue() + (to.getBlue() - from.getBlue()) * t);
        return new Color(red, green, blue, Math.max(0, Math.min(255, alpha)));
    }

    private enum VisualType { PLACE, BREAK }

    private record CrystalVisual(BlockPos pos, VisualType type, long startedNanos) { }

    private boolean isValidCrystalPlacement(BlockPos blockPos) {
        if (!mc.world.getBlockState(blockPos).isOf(Blocks.OBSIDIAN)
                && !mc.world.getBlockState(blockPos).isOf(Blocks.BEDROCK)) {
            return false;
        }

        BlockPos up = blockPos.up();
        if (!mc.world.isAir(up)) return false;

        int getX = up.getX();
        int getY = up.getY();
        int compareTo = up.getZ();

        Box box = new Box(getX, getY, compareTo, getX + 1.0, getY + 2.0, compareTo + 1.0);
        return mc.world.getOtherEntities(null, box).isEmpty();
    }

}
