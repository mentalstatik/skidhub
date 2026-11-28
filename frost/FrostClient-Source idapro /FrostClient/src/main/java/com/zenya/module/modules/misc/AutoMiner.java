package com.zenya.module.modules.misc;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.render.Freecam;
import com.zenya.setting.*;
import com.zenya.utils.PvpInputManager;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.block.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.hit.*;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import java.awt.Color;
import java.util.*;

/** Excavation through vanilla key bindings; never creates block-breaking packets. */
public final class AutoMiner extends Module {
    private static AutoMiner instance;
    private static final String MOVE = "auto-miner-move", ATTACK = "auto-miner-attack", USE = "auto-miner-use";
    private final ModeSetting miningTool = new ModeSetting("Mining Tool", "Auto Detect", "Auto Detect", "Normal Pickaxe", "Amethyst Drill 3x3");
    private boolean drillRun;
    private java.util.List<BlockPos> drillRoute = java.util.List.of();
    private final ModeSetting areaMode = new ModeSetting("Area Mode", "Custom Corners", "Custom Corners", "Basic Bases Areas", "Drill Big Areas");
    private final ModeSetting baseSize = new ModeSetting("Base Size", "16x16", "8x8", "13x13", "16x16", "20x20");
    private final ModeSetting drillAreaSize = new ModeSetting("Drill Area Size", "48x48", "24x24", "48x48", "72x72", "96x96");
    private final AutoMinerBreakClock breakClock = new AutoMinerBreakClock();
    private float yawVelocity, pitchVelocity;
    private final com.zenya.utils.FrameTurn frameTurn = new com.zenya.utils.FrameTurn();
    public static void updateFrameTurn() {
        if(instance!=null)instance.frameTurn.frame(instance.isEnabled() && instance.running && !instance.paused && !instance.repairing);
    }
    private final Setting<Color> color = new Setting<>("Area Color", new Color(190, 55, 255));
    private final Setting<Boolean> filled = new Setting<>("Filled", true), outlines = new Setting<>("Outlines", true);
    private final Setting<Integer> fillOpacity = new Setting<>("Fill Opacity", 24, 0, 160);
    private final Setting<Float> lineWidth = new Setting<>("Outline Thickness", 1.5f, .5f, 5f);
    private final Setting<Float> turnSpeed = new Setting<>("Turn Speed", 8f, 2f, 18f);
    private final ModeSetting headMotion = new ModeSetting("Head Motion", "Still", "Level", "Centered", "Still");
    private final Setting<Boolean> fallProtection = new Setting<>("Fall Protection", true);
    private final Setting<Boolean> fluidSafety = new Setting<>("Fluid Safety", true);
    private final Setting<Boolean> edgeSneak = new Setting<>("Edge Sneak", true);
    private final Setting<Boolean> emergencyAnyBlock = new Setting<>("Emergency Any Block", true);
    private final Setting<Integer> voidDepth = new Setting<>("Drop Depth Limit", 3, 2, 12);
    private final Setting<Boolean> autoMend = new Setting<>("Auto Mend", true);
    private final Setting<Boolean> pauseLowHealth = new Setting<>("Pause On Low Health", false);
    private final Setting<Integer> repairAt = new Setting<>("Repair At Percent", 15, 5, 40);
    private final Setting<Integer> repairTo = new Setting<>("Repair To Percent", 85, 50, 100);
    private final Setting<String> savedCorners = new Setting<>("Selected Corners", "");
    private final java.util.List<BlockPos> corners = new ArrayList<>();
    private AutoMinerArea area;
    private boolean selecting, running, paused, east, south, attacking, repairing, turningToRoute, backingUp;
    private Object selectionWorld;
    private BlockPos start, target, lastBrokenTarget, heightRecoverySupport, bridgeTarget;
    private float cornerHeadingYaw;
    private float neutralMiningPitch = -999f;
    private int layer, top, index, pickSlot, repairSlot, repairTicks, repairDelay, lastDamage;
    private static final int DESCENT_BLOCKS = 4, LAYER_HEIGHT = 3;
    private int descendStage, stalled, activeTicks, completedCells, repairedAtTick, placementAttempts, backingTicks;
    private long mined;
    private String status = "Choose Start Outlining, then right-click four corners";
    private enum Phase { SWEEP, CLEANUP, CORNER, DESCEND, COMPLETE }
    private Phase phase = Phase.SWEEP;
    private Vec3d previousPosition;
    /** Set while the fall rescue owns the tick, so normal mining stays paused. */
    private BlockPos rescueSupport;
    /** 0 approach edge, 1 turn head back onto the ledge, 2 place, 3 walk across. */
    private int bridgeStage, bridgeStageTicks;
    private BlockPos bridgeAnchor;
    private int bridgeSolidTicks, lastPlacementTick = -100;
    private int rescueTicks, rescuePlacements;

    public AutoMiner() {
        super("Auto Miner", Category.MISC);
        instance = this;
        setDescription("Select four corners, stand at your starting depth, then start a layer-by-layer excavation.");
        addSetting(new SectionSetting("Mining Setup"));
        addSetting(miningTool); addSetting(areaMode); baseSize.visibleWhen(() -> areaMode.is("Basic Bases Areas")); addSetting(baseSize);
        addSetting(new ActionSetting("Create Base Area", "Use my corner", this::createBaseArea).visibleWhen(() -> areaMode.is("Basic Bases Areas")));
        addSetting(new SectionSetting("Drill Big Areas").visibleWhen(() -> areaMode.is("Drill Big Areas")));
        drillAreaSize.visibleWhen(() -> areaMode.is("Drill Big Areas")); addSetting(drillAreaSize);
        addSetting(new ActionSetting("Create Drill Area", "Use my corner", this::createDrillArea).visibleWhen(() -> areaMode.is("Drill Big Areas")));
        addSetting(new SectionSetting("Mining Controls"));
        addSetting(new ActionSetting("Start Outlining", "Select 4 corners", this::beginSelection));
        addSetting(new ActionSetting("Set Start Position", "Use my position", this::setStart));
        addSetting(new ActionSetting("Start Mining", "Start", this::startMining));
        addSetting(new ActionSetting("Pause / Resume", "Toggle", this::togglePause));
        addSetting(new ActionSetting("Stop Mining", "Stop", () -> stop("Stopped")));
        addSetting(new SectionSetting("Safety"));
        addSetting(fallProtection);
        addSetting(fluidSafety);
        edgeSneak.visibleWhen(fallProtection::getValue);
        addSetting(edgeSneak);
        emergencyAnyBlock.visibleWhen(fallProtection::getValue);
        addSetting(emergencyAnyBlock);
        voidDepth.visibleWhen(fallProtection::getValue);
        addSetting(voidDepth);
        addSetting(new SectionSetting("Appearance"));
        addSetting(color); addSetting(filled); addSetting(outlines); addSetting(fillOpacity); addSetting(lineWidth);
        addSetting(new SectionSetting("Behaviour"));
        addSetting(headMotion);
        addSetting(turnSpeed); addSetting(autoMend); addSetting(repairAt); addSetting(repairTo); addSetting(pauseLowHealth);
        savedCorners.visibleWhen(() -> false); addSetting(savedCorners);
    }
    private void message(String text) { status = text; if (mc.player != null) mc.player.sendMessage(Text.literal("[Auto Miner] " + text), false); }
    private void release() { PvpInputManager.release(MOVE); PvpInputManager.release(ATTACK); PvpInputManager.release(USE); }
    private void stop(String reason) { running = paused = selecting = false; breakClock.reset(); release(); restoreHands(); message(reason); }
    @Override public void onDisable() { stop("Disabled"); }
    @Override public void onWorldChange() { release(); running = paused = selecting = repairing = false; area = null; corners.clear(); start = null; selectionWorld = null; status = "World changed: select the area again"; }
    private void beginSelection() {
        if (mc.world == null || mc.player == null) return;
        areaMode.setValue("Custom Corners");
        stop("Selection started"); if (!isEnabled()) setEnabled(true);
        corners.clear(); area = null; start = null; selecting = true; selectionWorld = mc.world;
        savedCorners.setValue(""); mc.setScreen(null); message("Right-click each of the four rectangle corners");
    }
    public static boolean selectCorner() {
        AutoMiner m = instance;
        if (m == null || !m.isEnabled() || !m.selecting || mc.world == null || mc.currentScreen != null) return false;
        // Raycast from the camera so selection also works in Freecam.
        var camera = mc.gameRenderer.getCamera();
        Vec3d from = camera.getCameraPos();
        Vec3d direction = Vec3d.fromPolar(camera.getPitch(), camera.getYaw());
        BlockHitResult hit = !(Freecam.instance != null && Freecam.instance.isEnabled())
                && mc.crosshairTarget instanceof BlockHitResult aimed && aimed.getType() == HitResult.Type.BLOCK
                ? aimed : mc.world.raycast(new RaycastContext(from, from.add(direction.multiply(128)), RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, mc.player));
        if (hit.getType() != HitResult.Type.BLOCK) { m.message("Aim at a loaded corner block"); return true; }
        BlockPos p = hit.getBlockPos().toImmutable();
        try {
            m.area = AutoMinerArea.appendCorner(m.corners, p);
            m.savedCorners.setValue(String.join(";", m.corners.stream().map(c -> c.getX() + "," + c.getY() + "," + c.getZ()).toList()));
            if (m.area != null) {
                m.selecting = false;
                m.message("4/4 corners saved. Area ready: " + (m.area.maxX() - m.area.minX() + 1) + " x "
                        + (m.area.maxZ() - m.area.minZ() + 1) + ". Leave Freecam and Start Mining inside the box");
            } else m.message("Corner " + m.corners.size() + "/4 saved: " + p.getX() + ", " + p.getZ());
        } catch (IllegalArgumentException e) {
            m.message(e.getMessage() + ". Kept " + m.corners.size() + "/4 corners; try that click again");
        }
        return true;
    }
    private void loadArea() {
        if (area != null) return;
        // Starting or setting a position must never destroy a selection in progress.
        if (!corners.isEmpty()) {
            if (corners.size() == 4) area = AutoMinerArea.fromCorners(corners);
            return;
        }
        try {
            var restored = AutoMinerArea.parseCorners(savedCorners.getValue());
            AutoMinerArea restoredArea = restored.size() == 4 ? AutoMinerArea.fromCorners(restored) : null;
            corners.addAll(restored);
            area = restoredArea;
            if (!corners.isEmpty()) selectionWorld = mc.world;
        } catch (IllegalArgumentException e) { message("Saved area is invalid: " + e.getMessage()); }
    }
    private void requestRemainingCorners() {
        if (!corners.isEmpty()) {
            if (!isEnabled()) setEnabled(true);
            selecting = true;
            mc.setScreen(null);
            message(corners.size() + "/4 corners saved. Right-click the remaining " + (4 - corners.size()) + " corner(s)");
        } else message("Choose Start Outlining, then right-click four different corners");
    }
    private void createBaseArea() {
        areaMode.setValue("Basic Bases Areas");
        createPresetArea(baseSize.getValue());
    }
    private void createDrillArea() {
        areaMode.setValue("Drill Big Areas");
        miningTool.setValue("Amethyst Drill 3x3");
        createPresetArea(drillAreaSize.getValue());
    }
    private void createPresetArea(String sizeName) {
        if (mc.player == null || mc.world == null) return;
        if (Freecam.instance != null && Freecam.instance.isEnabled()) { message("Leave Freecam to set your base corner"); return; }
        stop("Creating base area");
        start = mc.player.getBlockPos().toImmutable(); top = start.getY(); selectionWorld = mc.world;
        int size = Integer.parseInt(sizeName.split("x")[0]);
        boolean drill = miningTool.is("Amethyst Drill 3x3") || (miningTool.is("Auto Detect") && isDrill(mc.player.getMainHandStack()));
        area = AutoMinerArea.preset(drill ? start.north() : start, size);
        corners.clear();
        corners.add(new BlockPos(area.minX(), top, area.minZ())); corners.add(new BlockPos(area.maxX(), top, area.minZ()));
        corners.add(new BlockPos(area.maxX(), top, area.maxZ())); corners.add(new BlockPos(area.minX(), top, area.maxZ()));
        savedCorners.setValue(String.join(";", corners.stream().map(c -> c.getX() + "," + c.getY() + "," + c.getZ()).toList()));
        if (!isEnabled()) setEnabled(true);
        message(sizeName + " area set from your corner toward +X / +Z; check the preview, then Start Mining");
    }
    private void setStart() {
        if (areaMode.is("Basic Bases Areas")) { createPresetArea(baseSize.getValue()); return; }
        if (areaMode.is("Drill Big Areas")) { createPresetArea(drillAreaSize.getValue()); return; }
        if (running) stop("Updating start position");
        if (mc.player == null || mc.world == null) return;
        loadArea();
        if (area == null) { requestRemainingCorners(); return; }
        if (!area.contains(mc.player.getBlockPos())) { message("Stand inside the selected area first"); return; }
        start = mc.player.getBlockPos(); top = start.getY(); selectionWorld = mc.world; message("Start set at Y=" + start.getY());
    }
    private void startMining() {
        if (mc.player == null || mc.world == null) return;
        if (Freecam.instance != null && Freecam.instance.isEnabled()) { message("Leave Freecam before starting"); return; }
        String preset = areaMode.is("Basic Bases Areas") ? baseSize.getValue()
                : areaMode.is("Drill Big Areas") ? drillAreaSize.getValue() : null;
        if (preset != null) {
            int expected = Integer.parseInt(preset.split("x")[0]);
            if (area == null || start == null || area.maxX() - area.minX() + 1 != expected
                    || area.maxZ() - area.minZ() + 1 != expected) createPresetArea(preset);
        }
        loadArea();
        if (area == null) { requestRemainingCorners(); return; }
        if (start == null) setStart();
        if (start == null || !area.contains(mc.player.getBlockPos()) || mc.player.getBlockPos().getManhattanDistance(start) > 1) { message("Return to your start position first"); return; }
        if (!mc.player.isOnGround() || !isPick(mc.player.getMainHandStack())) { message("Stand on solid ground with a pickaxe selected"); return; }
        restoreHands(); if (!isEnabled()) setEnabled(true);
        selectionWorld = mc.world; pickSlot = mc.player.getInventory().getSelectedSlot();
        drillRun = miningTool.is("Amethyst Drill 3x3") || (miningTool.is("Auto Detect") && isDrill(mc.player.getMainHandStack()));
        layer = top = start.getY(); index = completedCells = activeTicks = stalled = 0; mined = 0;
        east = start.getX() > (area.minX() + area.maxX()) / 2; south = start.getZ() > (area.minZ() + area.maxZ()) / 2;
        breakClock.reset(); yawVelocity = pitchVelocity = 0;
        neutralMiningPitch = -999f;
        if (drillRun) {
            try { drillRoute = area.drillRoute(0, east, south); }
            catch (IllegalArgumentException e) { message(e.getMessage()); return; }
        }
        phase = Phase.SWEEP; running = true; paused = selecting = turningToRoute = backingUp = false;
        lastBrokenTarget = heightRecoverySupport = bridgeTarget = rescueSupport = null;
        placementAttempts = rescueTicks = rescuePlacements = 0;
        bridgeStage = bridgeStageTicks = 0;
        bridgeAnchor = null; bridgeSolidTicks = 0; lastPlacementTick = -100;
        previousPosition = mc.player.getEntityPos(); backingTicks = descendStage = 0;
        mc.setScreen(null);
        message("Mining started; Pause / Resume stops movement and clicks");
    }
    private void pause(String why) { breakClock.suspend(); paused = true; release(); restoreHands(); message(why); }
    private void togglePause() { if (!running) { message("Start Mining first"); return; } if (paused) { paused = false; stalled = 0; mc.setScreen(null); message("Resumed"); } else pause("Paused"); }
    private static boolean isDrill(ItemStack stack) {
        String name = stack.getName().getString().toLowerCase(Locale.ROOT);
        return isPick(stack) && (name.contains("amethyst") || name.contains("drill") || name.contains("shard pickaxe"));
    }
    private static boolean isPick(ItemStack s) { return !s.isEmpty() && Registries.ITEM.getId(s.getItem()).getPath().endsWith("_pickaxe"); }
    private static float durability(ItemStack s) { return !s.isDamageable() ? 100 : 100f * (s.getMaxDamage() - s.getDamage()) / s.getMaxDamage(); }
    private BlockState state(BlockPos pos) { return mc.world.getBlockState(pos); }
    private boolean solid(BlockPos p) { return !state(p).getCollisionShape(mc.world, p).isEmpty() && state(p).getFluidState().isEmpty(); }
    private boolean ready(BlockPos p) {
        if (mc.world.getChunkManager().getWorldChunk(p.getX() >> 4, p.getZ() >> 4, false) == null) { pause("Waiting for loaded terrain; resume when ready"); return false; }
        if (fluidSafety.getValue()) {
            BlockPos fluid = !state(p).getFluidState().isEmpty() ? p : null;
            if (fluid == null) for (Direction d : Direction.values()) {
                BlockPos beside = p.offset(d);
                if (!state(beside).getFluidState().isEmpty()) { fluid = beside; break; }
            }
            if (fluid != null) { sealFluid(fluid); return false; }
        }
        return true;
    }

    /** Places a stable hotbar block against the nearest solid face of a water or lava cell. */
    private void sealFluid(BlockPos fluid) {
        int slot = findRescueBlockSlot(fluid);
        if (slot < 0) { pause("Fluid detected; put a solid block in the hotbar"); return; }
        PvpInputManager.holdKey(MOVE, mc.options.sneakKey);
        for (Direction side : Direction.values()) {
            BlockPos anchor = fluid.offset(side.getOpposite());
            if (!solid(anchor)) continue;
            Vec3d point = Vec3d.ofCenter(anchor).add(side.getOffsetX() * .48, side.getOffsetY() * .48, side.getOffsetZ() * .48);
            if (mc.player.getEyePos().squaredDistanceTo(point) > 20.25) continue;
            PvpInputManager.tapHotbarSlot(USE, slot);
            status = "Sealing " + (state(fluid).isOf(Blocks.LAVA) ? "lava" : "water") + " before mining";
            if (!aim(point)) return;
            BlockHitResult hit = sight();
            if (hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(anchor) && hit.getSide() == side) sendPlacement();
            return;
        }
        pause("Fluid detected without a reachable support face");
    }
    @Override public void onTick() {
        if (!running || paused) { breakClock.suspend(); if (repairing && mc.currentScreen == null) restoreHands(); return; }
        if (mc.player == null || mc.world == null || mc.interactionManager == null || selectionWorld != mc.world) { onWorldChange(); return; }
        if (!mc.player.isAlive()) { pause("Player died; respawn before resuming"); return; }
        if (mc.player.isSpectator()) { pause("Spectator mode is active"); return; }
        if (pauseLowHealth.getValue() && mc.player.getHealth() < 6) { pause("Health below three hearts"); return; }
        if (Freecam.instance != null && Freecam.instance.isEnabled()) { pause("Freecam is active; turn it off before resuming"); return; }
        if (mc.currentScreen != null) { pause("Screen opened; resume when ready"); return; }
        if (breakClock.update(System.nanoTime(), phase != Phase.DESCEND && !repairing && bridgeTarget == null && !aboutToStepOffLedge() && mc.player.isOnGround())) {
            release(); yawVelocity = pitchVelocity = 0;
            status = "Taking a break: " + breakClock.secondsRemaining() + "s";
            return;
        }
        activeTicks++; attacking = false;
        PvpInputManager.release(MOVE); PvpInputManager.release(USE);
        trackMovementProgress();
        if (++stalled > 400) {
            pause("No progress for 20 seconds during " + phase.name().toLowerCase(Locale.ROOT) + "; check the marked block");
            return;
        }
        try {
            if (escapeFallingBlocks()) return;
            if (phase != Phase.DESCEND && mc.player.getY() > layer + .45) {
                recoverRaisedPosition();
                return;
            }
            if (bridgeTarget != null && phase != Phase.DESCEND) { bridgeFloor(bridgeTarget); return; }
            if (preventEdgeStep(mc.player.getVelocity())) return;
            if (fallRescue()) return;
            if (phase != Phase.DESCEND && mc.player.getY() < layer - .45) {
                recoverLayerHeight();
                return;
            }
            heightRecoverySupport = null;
            if (!area.contains(mc.player.getBlockPos())) {
                recoverInside();
                return;
            }
            if (status.startsWith("Returning inside")) status = "Mining";
            if (lastBrokenTarget != null && state(lastBrokenTarget).isAir()) { mined++; lastBrokenTarget = null; stalled = 0; }
            if (repairing) { mend(); return; }
            ItemStack pick = mc.player.getInventory().getStack(pickSlot);
            if (!isPick(pick)) { pause("The selected pickaxe moved or is missing"); return; }
            if (durability(pick) <= repairAt.getValue()) { beginMending(); return; }
            if (phase == Phase.SWEEP) {
                if (index >= routeCells()) {
                    phase = Phase.CLEANUP; index = 0;
                    turningToRoute = backingUp = false; bridgeTarget = null;
                    yawVelocity = pitchVelocity = 0;
                    status = "Checking the finished layer for missed blocks";
                    return;
                }
                BlockPos cell = routeCell(index, layer); target = cell;
                boolean wasBacking = backingUp;
                if (navigate(cell)) {
                    if (wasBacking) {
                        backingUp = false; turningToRoute = true;
                        yawVelocity = pitchVelocity = 0;
                    } else if (drillRun && routeBacksUpAfter(index)) {
                        backingUp = true; cornerHeadingYaw = mc.player.getYaw();
                        yawVelocity = pitchVelocity = 0; backingTicks = 0;
                    }
                    else turningToRoute = drillRun && routeTurnsAfter(index);
                    index++; completedCells++; stalled = 0;
                }
            } else if (phase == Phase.CLEANUP) {
                cleanupLayer();
            } else if (phase == Phase.CORNER) {
                BlockPos corner = layerStart(); target = corner;
                int safeSlot = cleanupPickSlot();
                if (safeSlot < 0) { pause("Keep a pickaxe in the hotbar for the safe descent"); return; }
                if (navigateCleanup(corner, safeSlot)) {
                    phase = Phase.DESCEND; descendStage = 0; stalled = 0;
                    turningToRoute = backingUp = false; bridgeTarget = null;
                    yawVelocity = pitchVelocity = 0;
                }
            } else if (phase == Phase.DESCEND) descend();
        } finally { if (!attacking) PvpInputManager.release(ATTACK); }
    }

    private void trackMovementProgress() {
        Vec3d now = mc.player.getEntityPos();
        if (previousPosition == null || now.squaredDistanceTo(previousPosition) > .005) {
            stalled = 0;
            previousPosition = now;
        }
    }
    /**
     * Where to look to break {@code p}.
     *
     * <p>In "Level" mode the aim point is pushed to eye height whenever the
     * block spans it, so the head stays roughly horizontal through a whole layer
     * instead of nodding down and up between the floor and ceiling rows. The
     * point is still inside the block, so the raycast in {@link #mine} keeps
     * resolving to the same target.
     */
    private Vec3d aimPointFor(BlockPos p) {
        if (headMotion.is("Centered")) return Vec3d.ofCenter(p);
        double eye = mc.player.getEyeY();
        double y = MathHelper.clamp(eye, p.getY() + .18, p.getY() + .82);
        return new Vec3d(p.getX() + .5, y, p.getZ() + .5);
    }

    /**
     * TunnelBaseFinder-style head: a fixed neutral pitch held across the whole
     * sweep, so the view stays straight instead of nodding between rows. Only
     * the yaw eases toward each block's column.
     */
    private void holdLevelHead(BlockPos p) {
        if (!headMotion.is("Still") && !headMotion.is("Level")) return;
        if (neutralMiningPitch < -80f) neutralMiningPitch = MathHelper.clamp(mc.player.getPitch(), -10f, 18f);
        Vec3d d = aimPointFor(p).subtract(mc.player.getEyePos());
        float yaw = (float) Math.toDegrees(Math.atan2(-d.x, d.z));
        frameTurn.target(yaw, neutralMiningPitch, Math.min(4f, turnSpeed.getValue()));
    }

    private boolean aim(Vec3d point) {
        Vec3d d = point.subtract(mc.player.getEyePos());
        float yaw = (float)Math.toDegrees(Math.atan2(-d.x, d.z));
        float pitch = (float)-Math.toDegrees(Math.atan2(d.y, Math.hypot(d.x, d.z)));
        float dy = MathHelper.wrapDegrees(yaw - mc.player.getYaw());
        float maxTurn = turnSpeed.getValue();
        float dp = pitch - mc.player.getPitch();
        frameTurn.target(yaw, pitch, Math.min(4f, maxTurn));
        return Math.abs(MathHelper.wrapDegrees(yaw - mc.player.getYaw())) < 3 && Math.abs(pitch - mc.player.getPitch()) < 3;
    }
    private BlockHitResult sight() {
        Vec3d from = mc.player.getEyePos();
        return mc.world.raycast(new RaycastContext(from, from.add(mc.player.getRotationVec(1).multiply(4.5)), RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, mc.player));
    }
    private boolean mine(BlockPos p) { return mine(p, false, -1); }
    private boolean aimForMining(BlockPos p) {
        BlockHitResult current = sight();
        if (headMotion.is("Still") && current.getType() == HitResult.Type.BLOCK
                && current.getBlockPos().equals(p)) {
            // Stop the previous frame target as soon as the real ray reaches this block.
            frameTurn.reset();
            return true;
        }
        if (headMotion.is("Still") || headMotion.is("Level")) {
            // Straight, steady sweep like Tunnel Base Finder: hold one neutral
            // pitch for the entire layer and only track yaw column to column.
            holdLevelHead(p);
            return Math.abs(MathHelper.wrapDegrees(
                    (float) Math.toDegrees(Math.atan2(
                            -(aimPointFor(p).x - mc.player.getEyePos().x),
                            aimPointFor(p).z - mc.player.getEyePos().z)) - mc.player.getYaw())) < 3;
        }
        return aim(aimPointFor(p));
    }
    private boolean mine(BlockPos p, boolean straight) { return mine(p, straight, -1); }
    private boolean mine(BlockPos p, boolean straight, int requestedSlot) {
        // A lower block can hide the requested ceiling block. Clear that actual
        // obstruction first instead of aiming at an unreachable block forever.
        if (!straight && (!drillRun || requestedSlot >= 0)) {
            BlockHitResult visible = mc.world.raycast(new RaycastContext(mc.player.getEyePos(), aimPointFor(p),
                    RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, mc.player));
            BlockPos first = visible.getBlockPos();
            if (visible.getType() == HitResult.Type.BLOCK && !first.equals(p) && area.contains(first)
                    && first.getY() >= layer && first.getY() <= top + LAYER_HEIGHT - 1
                    && first.getX() == p.getX() && first.getZ() == p.getZ()) p = first;
        }
        if (straight) {
            for (BlockPos affected : drillAffected(p)) {
                if (area.contains(affected) && !ready(affected)) return false;
            }
        }
        if (!ready(p)) return false;
        if (state(p).isAir()) return true;
        if (state(p).isOf(Blocks.BEDROCK)) { phase = Phase.COMPLETE; stop("Finished: bedrock reached at Y=" + p.getY()); return false; }
        if (!area.contains(p) || p.getY() > top + LAYER_HEIGHT - 1 || state(p).getHardness(mc.world, p) < 0) { pause("Unbreakable block on the route"); return false; }
        if (mc.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(p)) > 25) { pause("Mining target is out of reach"); return false; }
        // The drill is a pickaxe: it clears 1x1 and 2x1 blocks too, so a drill
        // run mines everything with one tool instead of bouncing between two.
        int slot = drillRun || requestedSlot < 0 ? pickSlot : requestedSlot;
        PvpInputManager.tapHotbarSlot(MOVE, slot);
        boolean aligned = aimForMining(p);
        if (straight || phase == Phase.SWEEP && mc.player.getY() <= layer + .45 && bridgeTarget == null && !backingUp && !turningToRoute
                && p.getY() >= layer && mc.player.getEntityPos().squaredDistanceTo(
                    new Vec3d(p.getX() + .5, mc.player.getY(), p.getZ() + .5)) > .3) {
            driveToward(new Vec3d(p.getX() + .5, mc.player.getEyeY(), p.getZ() + .5));
            if (bridgeTarget != null) return false;
        }
        if (!aligned) return false;
        BlockHitResult hit = sight();
        // Both the actual view ray and vanilla's current crosshair must agree.
        // Wait for the next rendered frame instead of overriding a stale target.
        if (hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(p)
                && mc.crosshairTarget instanceof BlockHitResult vanilla
                && vanilla.getType() == HitResult.Type.BLOCK && vanilla.getBlockPos().equals(p)) {
            if (!p.equals(lastBrokenTarget)) PvpInputManager.release(ATTACK);
            PvpInputManager.holdMouse(ATTACK, PvpInputManager.MouseButton.ATTACK);
            lastBrokenTarget = p; attacking = true;
        }
        return false;
    }
    private boolean navigate(BlockPos goal) {
        BlockPos here = mc.player.getBlockPos();
        double dx = goal.getX() + .5 - mc.player.getX(), dz = goal.getZ() + .5 - mc.player.getZ();
        double arrival = drillRun && phase == Phase.SWEEP && (routeTurnsAfter(index) || backingUp) ? .04 : .20;
        if (dx * dx + dz * dz < arrival && Math.abs(mc.player.getY() - layer) < .3) {
            if (!drillRun && !state(goal.up(LAYER_HEIGHT - 1)).isAir()) { mine(goal.up(LAYER_HEIGHT - 1)); return false; }
            return true;
        }
        if (backingUp) {
            if (preventEdgeStep(goal.toCenterPos().subtract(mc.player.getEntityPos()))) return false;
            status = "Backing up one block for the corner";
            float correction = MathHelper.wrapDegrees(cornerHeadingYaw - mc.player.getYaw());
            mc.player.setYaw(mc.player.getYaw() + MathHelper.clamp(correction, -1.2f, 1.2f));
            PvpInputManager.holdKey(MOVE, mc.options.backKey);
            if (++backingTicks > 45) {
                backingUp = false; turningToRoute = true; backingTicks = 0;
                yawVelocity = pitchVelocity = 0;
            }
            return false;
        }
        int sx = here.getX() == goal.getX() ? here.getX() : here.getX() + Integer.signum(goal.getX() - here.getX());
        int sz = here.getX() == goal.getX() && here.getZ() != goal.getZ() ? here.getZ() + Integer.signum(goal.getZ() - here.getZ()) : here.getZ();
        BlockPos next = new BlockPos(sx, layer, sz);
        if (turningToRoute) {
            Vec3d turnPoint = new Vec3d(next.getX() + .5, mc.player.getEyeY(), next.getZ() + .5);
            yawVelocity = MathHelper.clamp(yawVelocity, -1f, 1f);
            pitchVelocity = MathHelper.clamp(pitchVelocity, -1f, 1f);
            aim(turnPoint);
            status = "Centering and turning at the corner";
            if (Math.abs(yawDifference(turnPoint)) >= 3) return false;
            turningToRoute = false;
        }
        if (!ready(next)) return false;
        if (drillRun) {
            if (!clearDrillColumn(next)) return false;
        } else {
            for (int height = LAYER_HEIGHT - 1; height > 0; height--) {
                if (!state(next.up(height)).isAir()) { mine(next.up(height)); return false; }
            }
            if (!state(next).isAir()) { mine(next); return false; }
        }
        // Bridging owns the tick until the gap is filled AND the player is
        // standing on the new block. Handing control back the instant the block
        // appeared was what let it walk off the fresh edge and fall.
        if (!solid(next.down()) || (bridgeTarget != null && !bridgeCrossed(next))) {
            bridgeFloor(next);
            return false;
        }
        bridgeTarget = null;
        bridgeStage = bridgeStageTicks = 0;
        Vec3d aimPoint = new Vec3d(next.getX() + .5, mc.player.getEyeY(), next.getZ() + .5);
        aimWalking(aimPoint);
        driveToward(aimPoint);
        return false;
    }

    private boolean clearDrillColumn(BlockPos feet) {
        BlockPos center = feet.up();
        if (!state(center).isAir()) {
            status = "Drilling the full 3x3 wall";
            mine(center, true);
            return false;
        }
        // Clear overhead leftovers as well: they can hide the ledge face and
        // obstruct the player before the final layer cleanup ever runs.
        BlockPos obstruction = !state(feet.up(2)).isAir() ? feet.up(2) : feet;
        if (state(obstruction).isAir()) return true;
        status = "Clearing one blocked step";
        mine(obstruction);
        return false;
    }

    private boolean routeTurnsAfter(int routeIndex) {
        if (routeIndex <= 0 || routeIndex + 1 >= drillRoute.size()) return false;
        BlockPos previous = drillRoute.get(routeIndex - 1), current = drillRoute.get(routeIndex), next = drillRoute.get(routeIndex + 1);
        int inX = Integer.signum(current.getX() - previous.getX()), inZ = Integer.signum(current.getZ() - previous.getZ());
        int outX = Integer.signum(next.getX() - current.getX()), outZ = Integer.signum(next.getZ() - current.getZ());
        return inX != outX || inZ != outZ;
    }

    private boolean routeBacksUpAfter(int routeIndex) {
        if (routeIndex <= 0 || routeIndex + 1 >= drillRoute.size()) return false;
        return drillRoute.get(routeIndex + 1).equals(drillRoute.get(routeIndex - 1));
    }

    private void cleanupLayer() {
        int total = area.cells() * LAYER_HEIGHT;
        while (index < total) {
            int height = index / area.cells();
            BlockPos block = area.cell(index % area.cells(), layer + height, east, south);
            target = block;
            if (state(block).isAir()) { index++; continue; }
            int normalPick = cleanupPickSlot();
            if (normalPick < 0) { pause("Keep a pickaxe in the hotbar to clean missed drill blocks"); return; }
            if (durability(mc.player.getInventory().getStack(normalPick)) <= repairAt.getValue()) {
                pause("Repair the cleanup pickaxe"); return;
            }
            BlockPos feet = new BlockPos(block.getX(), layer, block.getZ());
            if (!navigateCleanup(feet, normalPick)) return;
            status = "Cleaning missed blocks " + (index + 1) + "/" + total;
            if (mine(block, false, normalPick)) index++;
            return;
        }
        PvpInputManager.tapHotbarSlot(MOVE, pickSlot);
        index = routeCells(); phase = Phase.CORNER;
        turningToRoute = backingUp = false; bridgeTarget = null;
        yawVelocity = pitchVelocity = 0;
        status = "Layer clear; returning to the corner";
    }

    private boolean navigateCleanup(BlockPos goal, int normalPick) {
        BlockPos here = mc.player.getBlockPos();
        double dx = goal.getX() + .5 - mc.player.getX(), dz = goal.getZ() + .5 - mc.player.getZ();
        if (dx * dx + dz * dz < .20 && Math.abs(mc.player.getY() - layer) < .3) return true;
        int sx = here.getX() == goal.getX() ? here.getX() : here.getX() + Integer.signum(goal.getX() - here.getX());
        int sz = here.getX() == goal.getX() && here.getZ() != goal.getZ()
                ? here.getZ() + Integer.signum(goal.getZ() - here.getZ()) : here.getZ();
        BlockPos next = new BlockPos(sx, layer, sz);
        if (!ready(next)) return false;
        if (!state(next.up()).isAir()) { mine(next.up(), false, normalPick); return false; }
        if (!state(next).isAir()) { mine(next, false, normalPick); return false; }
        if (!solid(next.down()) || bridgeTarget != null) {
            bridgeFloor(next);
            return false;
        }
        Vec3d point = new Vec3d(next.getX() + .5, mc.player.getEyeY(), next.getZ() + .5);
        aimWalking(point); driveToward(point);
        return false;
    }

    private int findNormalPickSlot() {
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = mc.player.getInventory().getStack(slot);
            if (slot != pickSlot && isPick(stack) && !isDrill(stack)) return slot;
        }
        return -1;
    }

    private int cleanupPickSlot() {
        // Cleanup mines with the pickaxe the run started with — during a drill
        // run that is the drill, so the hotbar never alternates between tools.
        if (isPick(mc.player.getInventory().getStack(pickSlot))) return pickSlot;
        return findNormalPickSlot();
    }

    private float yawDifference(Vec3d point) {
        Vec3d delta = point.subtract(mc.player.getEyePos());
        float wanted = (float)Math.toDegrees(Math.atan2(-delta.x, delta.z));
        return MathHelper.wrapDegrees(wanted - mc.player.getYaw());
    }

    private void driveToward(Vec3d point) {
        if (preventEdgeStep(point.subtract(mc.player.getEntityPos()))) return;
        // Only walk along the intended path once the view is aligned to it.
        if (Math.abs(yawDifference(point)) >= 12) return;
        PvpInputManager.holdKey(MOVE, mc.options.forwardKey);
        Vec3d direction = point.subtract(mc.player.getEntityPos()).multiply(1, 0, 1).normalize();
        if (firstUnsupportedStep(direction, 1.6) == null) PvpInputManager.holdKey(MOVE, mc.options.sprintKey);
    }

    /** Empty steps preserve pitch; only a real mining/placement target tilts the view. */
    private void aimWalking(Vec3d point) {
        Vec3d delta=point.subtract(mc.player.getEyePos());
        frameTurn.target((float)Math.toDegrees(Math.atan2(-delta.x,delta.z)),mc.player.getPitch(),Math.min(4f,turnSpeed.getValue()));
    }

    /** Inspect the entire next stride, not just its endpoint (which may skip a one-block hole). */
    private BlockPos firstUnsupportedStep(Vec3d motion, double lookAhead) {
        return AutoMinerBridgePlanner.firstGap(mc.player.getEntityPos(), motion, lookAhead, this::safeFloor);
    }

    private boolean safeFloor(BlockPos p) {
        BlockState block = state(p);
        // Settled gravel is real support until the world actually removes it.
        // Treating every FallingBlock as a hole caused false bridge takeovers.
        return block.getFluidState().isEmpty()
                && block.isSideSolidFullSquare(mc.world, p, Direction.UP);
    }

    private boolean preventEdgeStep(Vec3d intendedMotion) {
        if (!fallProtection.getValue() || phase == Phase.DESCEND || repairing
                || !mc.player.isOnGround() || bridgeTarget != null) return false;
        BlockPos gap = firstUnsupportedStep(intendedMotion,
                Math.clamp(mc.player.getVelocity().horizontalLength() * 4 + .48, .6, 1.2));
        if (gap == null) return false;
        // The bridge state owns movement, attack and use until the player crosses safely.
        PvpInputManager.release(MOVE); PvpInputManager.release(ATTACK); PvpInputManager.release(USE);
        attacking = false;
        bridgeFloor(gap);
        return true;
    }

    /** True once the player is standing on the block that was just bridged. */
    private boolean bridgeCrossed(BlockPos next) {
        BlockPos here = mc.player.getBlockPos();
        double dx = next.getX() + .5 - mc.player.getX(), dz = next.getZ() + .5 - mc.player.getZ();
        return mc.player.isOnGround() && dx * dx + dz * dz < .08 && here.getX() == next.getX() && here.getZ() == next.getZ()
                && Math.abs(mc.player.getY() - next.getY()) < .3;
    }

    /**
     * Deliberate four-step bridge, the way a player actually does it.
     *
     * <ol>
     *   <li>Sneak forward until the toes are over the edge. Sneaking is what
     *       makes this safe, so it is held for the whole sequence.</li>
     *   <li>Stop, and turn the head back and down onto the near face of the
     *       ledge being stood on. Moving and turning at the same time is what
     *       made the old version miss the face and look erratic.</li>
     *   <li>Place against that face.</li>
     *   <li>Walk across the new block before control is handed back.</li>
     * </ol>
     */
    private void bridgeFloor(BlockPos next) {
        BlockPos immutableNext = next.toImmutable();
        if (!immutableNext.equals(bridgeTarget)) {
            bridgeTarget = immutableNext;
            bridgeStage = 0;
            bridgeStageTicks = 0;
            bridgeAnchor = null; bridgeSolidTicks = 0;
        }
        bridgeStageTicks++;
        // Sneak is never released mid-sequence: the player is standing on a ledge.
        PvpInputManager.holdKey(MOVE, mc.options.sneakKey);
        PvpInputManager.suppressKey(MOVE, mc.options.sprintKey, 2);

        // Edge protection must not starve mining. Clear the walking corridor
        // before approaching/placing, and keep attack held on the same block.
        if (clearBridgeObstruction(next)) {
            bridgeStage = 0; bridgeStageTicks = 0; bridgeSolidTicks = 0;
            return;
        }
        PvpInputManager.release(ATTACK); attacking = false;

        BlockPos targetFloor = next.down();
        if (safeFloor(targetFloor)) {
            // A predicted block can disappear after a rejected placement. Let it settle first.
            if (++bridgeSolidTicks < 4 || activeTicks - lastPlacementTick < 5) {
                status = "Waiting for bridge support"; return;
            }
            if (bridgeStage < 3) { bridgeStage = 3; bridgeStageTicks = 0; }
            walkOntoBridge(next);
            return;
        }
        bridgeSolidTicks = 0;
        if (bridgeStage == 3) { bridgeStage = 0; bridgeStageTicks = 0; }
        if (bridgeStageTicks > 160) {
            status = "Bridge blocked: holding safely at the edge"; stalled = 0; return;
        }
        int slot = findBuildingSlot(targetFloor, false);
        if (slot < 0) {
            status = "Holding at edge: add solid building blocks to the hotbar";
            stalled = 0; bridgeStageTicks = 0; return;
        }
        if (bridgeAnchor == null || !solid(bridgeAnchor)) {
            double best = Double.MAX_VALUE;
            for (Direction side : Direction.Type.HORIZONTAL) {
                BlockPos candidate = targetFloor.offset(side);
                if (!solid(candidate)) continue;
                double d = mc.player.getEntityPos().squaredDistanceTo(candidate.toCenterPos());
                if (d < best) { best = d; bridgeAnchor = candidate; }
            }
        }
        if (bridgeAnchor == null) { status = "No reachable bridge anchor; holding position"; stalled = 0; return; }

        double distance = Math.hypot(next.getX() + .5 - mc.player.getX(), next.getZ() + .5 - mc.player.getZ());
        if (bridgeStage == 0) {
            Vec3d edge = new Vec3d(next.getX() + .5, mc.player.getEyeY(), next.getZ() + .5);
            if (distance > .42) {
                status = "Sneaking out to the edge";
                aim(edge);
                if (Math.abs(yawDifference(edge)) < 12) PvpInputManager.holdKey(MOVE, mc.options.forwardKey);
                return;
            }
            bridgeStage = 1;
            bridgeStageTicks = 0;
        }

        BlockPos anchor = bridgeAnchor;
        int dx = targetFloor.getX() - anchor.getX(), dz = targetFloor.getZ() - anchor.getZ();
        Direction face = dx > 0 ? Direction.EAST : dx < 0 ? Direction.WEST : dz > 0 ? Direction.SOUTH : Direction.NORTH;
        if (!solid(anchor) || anchor.offset(face).getManhattanDistance(targetFloor) != 0) {
            // Standing somewhere that cannot reach the gap; fall back to the
            // generic placer, which will also build its own footing if needed.
            status = "Placing the floor support";
            place(targetFloor, true);
            return;
        }

        // Low on the face and pulled slightly back toward the ledge, so the ray
        // clears the top edge instead of grazing past into open air.
        Vec3d facePoint = Vec3d.ofCenter(anchor)
                .add(face.getOffsetX() * .5, .20, face.getOffsetZ() * .5);
        if (bridgeStage == 1) {
            status = "Turning back onto the ledge";
            // No movement input here: turn first, then place.
            if (aim(facePoint)) {
                bridgeStage = 2;
                bridgeStageTicks = 0;
            }
            return;
        }

        PvpInputManager.tapHotbarSlot(USE, slot);
        status = "Placing the block to walk on";
        aim(facePoint);
        BlockHitResult hit = sight();
        if (hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(anchor) && hit.getSide() == face) {
            sendPlacement();
        } else if (bridgeStageTicks > 30) {
            // Re-aim from scratch rather than grinding against a face we cannot see.
            bridgeStage = 1;
            bridgeStageTicks = 0;
        }
    }

    private boolean clearBridgeObstruction(BlockPos next) {
        BlockPos here = mc.player.getBlockPos();
        BlockPos[] clearance = {here.up(2), here.up(), next.up(2), next.up(), next};
        for (BlockPos block : clearance) {
            if (state(block).isAir() || state(block).getCollisionShape(mc.world, block).isEmpty()) continue;
            if (!area.contains(block) || block.getY() > top + LAYER_HEIGHT - 1) {
                status = "Bridge corridor blocked outside the selected area";
                stalled = 0;
                return true;
            }
            int slot = cleanupPickSlot();
            if (slot < 0) {
                status = "Keep a pickaxe in the hotbar to clear the bridge path";
                stalled = 0;
                return true;
            }
            status = "Clearing the bridge path";
            mine(block, false, slot);
            return true;
        }
        return false;
    }

    /** Final bridge step: cross the block that was just placed, still sneaking. */
    private void walkOntoBridge(BlockPos next) {
        status = "Walking onto the new block";
        Vec3d point = new Vec3d(next.getX() + .5, mc.player.getEyeY(), next.getZ() + .5);
        aim(point);
        if (Math.abs(yawDifference(point)) < 25) PvpInputManager.holdKey(MOVE, mc.options.forwardKey);
        if (bridgeCrossed(next)) {
            bridgeTarget = null;
            bridgeStage = bridgeStageTicks = 0;
        } else if (bridgeStageTicks > 80) {
            // Never spin here forever; the stall watchdog gets a clear reason.
            bridgeTarget = null;
            bridgeStage = bridgeStageTicks = 0;
        }
    }

    private boolean escapeFallingBlocks() {
        BlockPos feet = mc.player.getBlockPos(), head = feet.up();
        BlockPos trapped = isFallingBlock(state(head)) ? head : isFallingBlock(state(feet)) ? feet : null;
        BlockHitResult ahead = sight();
        if (trapped == null && ahead.getType() == HitResult.Type.BLOCK
                && ahead.getBlockPos().getY() >= feet.getY() && area.contains(ahead.getBlockPos())
                && ahead.getPos().squaredDistanceTo(mc.player.getEyePos()) <= 6.25
                && isFallingBlock(state(ahead.getBlockPos()))) trapped = ahead.getBlockPos();
        // Gravel below the feet belongs to the next layer. Only gravel
        // occupying the player's body interrupts the current layer sweep.
        if (trapped == null) return false;
        bridgeTarget = null;
        status = "Breaking out of " + Registries.BLOCK.getId(state(trapped).getBlock()).getPath().replace('_', ' ');
        PvpInputManager.tapHotbarSlot(MOVE, pickSlot);
        PvpInputManager.holdKey(MOVE, mc.options.sneakKey);
        PvpInputManager.suppressKey(MOVE, mc.options.jumpKey, 2);
        if (!aimForMining(trapped)) return true;
        BlockHitResult hit = sight();
        if (hit.getType() == HitResult.Type.BLOCK && isFallingBlock(state(hit.getBlockPos()))
                && mc.crosshairTarget instanceof BlockHitResult vanilla
                && vanilla.getType() == HitResult.Type.BLOCK && vanilla.getBlockPos().equals(hit.getBlockPos())) {
            PvpInputManager.holdMouse(ATTACK, PvpInputManager.MouseButton.ATTACK);
            lastBrokenTarget = hit.getBlockPos(); attacking = true;
        }
        return true;
    }

    /**
     * Emergency handler for an unsupported player.
     *
     * <p>Runs before every other behaviour. If the floor is gone it sneaks,
     * looks down and places whatever block the hotbar can spare underneath, then
     * hands control back once the player is standing again. This replaces the
     * old behaviour of pausing the module and leaving the player in mid-air.
     */
    private boolean fallRescue() {
        if (!fallProtection.getValue()) { rescueSupport = null; return false; }
        boolean airborne = !mc.player.isOnGround() && !mc.player.isTouchingWater()
                && !mc.player.hasVehicle() && !mc.player.getAbilities().flying;
        BlockPos feet = mc.player.getBlockPos();
        boolean unsupported = airborne && mc.player.getVelocity().y < 0.0 && dropBelow(feet) > 1;
        if (!unsupported) {
            if (rescueSupport != null && mc.player.isOnGround()) {
                rescueSupport = null;
                rescueTicks = rescuePlacements = 0;
                stalled = 0;
                status = "Recovered; back on solid ground";
            }
            // Edge guard: sneak whenever the very next step would be a drop, so
            // the player never walks off a ledge in the first place.
            if (edgeSneak.getValue() && mc.player.isOnGround() && phase != Phase.DESCEND
                    && !repairing && aboutToStepOffLedge()) {
                PvpInputManager.holdKey(MOVE, mc.options.sneakKey);
            }
            return false;
        }

        bridgeTarget = null;
        attacking = false;
        PvpInputManager.release(ATTACK);
        PvpInputManager.holdKey(MOVE, mc.options.sneakKey);
        if (rescueSupport == null || !rescueSupport.equals(feet)) {
            rescueSupport = feet.toImmutable();
            rescueTicks = rescuePlacements = 0;
        }
        rescueTicks++;
        stalled = 0;
        BlockPos support = rescueSupport.down();
        if (solid(support)) { status = "Support placed; landing"; return true; }

        int slot = findRescueBlockSlot(support);
        if (slot < 0) {
            // Nothing placeable left. Keep sneaking and let the fall finish
            // rather than spinning; the operator is told exactly what is missing.
            if (rescueTicks > 10) pause("Falling with no placeable block in the hotbar");
            return true;
        }
        PvpInputManager.tapHotbarSlot(USE, slot);
        status = "Fall rescue: placing support (" + (rescuePlacements + 1) + ")";
        if (!lookDown()) return true;
        // Straight down first, then any reachable side face of a neighbour.
        BlockHitResult hit = sight();
        if (hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().offset(hit.getSide()).equals(support)) {
            sendPlacement();
            rescuePlacements++;
            return true;
        }
        for (Direction side : Direction.values()) {
            if (side == Direction.UP) continue;
            BlockPos anchor = support.offset(side);
            if (!solid(anchor)) continue;
            Vec3d point = Vec3d.ofCenter(anchor)
                    .add(side.getOpposite().getOffsetX() * .5, side.getOpposite().getOffsetY() * .5,
                            side.getOpposite().getOffsetZ() * .5);
            if (mc.player.getEyePos().squaredDistanceTo(point) > 20.25) continue;
            if (!aim(point)) return true;
            BlockHitResult sideHit = sight();
            if (sideHit.getType() == HitResult.Type.BLOCK
                    && sideHit.getBlockPos().offset(sideHit.getSide()).equals(support)) {
                sendPlacement();
                rescuePlacements++;
            }
            return true;
        }
        return true;
    }

    /** Blocks of open air directly beneath {@code from}, capped at the limit. */
    private int dropBelow(BlockPos from) {
        int limit = voidDepth.getValue();
        for (int depth = 1; depth <= limit; depth++) {
            BlockPos below = from.down(depth);
            if (below.getY() < mc.world.getBottomY()) return limit;
            if (solid(below)) return depth - 1;
        }
        return limit;
    }

    /** True when the block the player is walking into has no floor under it. */
    private boolean aboutToStepOffLedge() {
        Vec3d velocity = mc.player.getVelocity();
        if (velocity.horizontalLengthSquared() < 1.0E-4) return false;
        Vec3d ahead = mc.player.getEntityPos().add(velocity.x * 6.0, 0, velocity.z * 6.0);
        BlockPos next = BlockPos.ofFloored(ahead);
        if (next.equals(mc.player.getBlockPos())) return false;
        return !solid(next.down()) && dropBelow(next) > 1;
    }

    /**
     * Building block for an emergency. Prefers a stable solid block, but when
     * the player is already falling any placeable block beats hitting the floor,
     * so falling blocks and non-full blocks are accepted as a last resort.
     */
    private int findRescueBlockSlot(BlockPos target) {
        int preferred = findBuildingSlot(target, false);
        if (preferred >= 0) return preferred;
        int falling = findBuildingSlot(target, true);
        if (falling >= 0) return falling;
        if (!emergencyAnyBlock.getValue()) return -1;
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = mc.player.getInventory().getStack(slot);
            if (!(stack.getItem() instanceof BlockItem item)) continue;
            String id = Registries.BLOCK.getId(item.getBlock()).getPath();
            // Containers would open instead of placing, and beds/anchors explode.
            if (id.contains("shulker_box") || id.equals("ender_chest") || id.equals("respawn_anchor")
                    || id.endsWith("_bed") || id.equals("tnt")) continue;
            return slot;
        }
        return -1;
    }

    private static boolean isFallingBlock(BlockState block) {
        return block.getBlock() instanceof FallingBlock;
    }

    private void recoverInside() {
        BlockPos inside = area.clampInside(mc.player.getBlockPos(), layer);
        int x = inside.getX(), z = inside.getZ();
        target = inside;
        Vec3d point = new Vec3d(x + .5, mc.player.getEyeY(), z + .5);
        aim(point);
        driveToward(point);
        status = "Returning inside the mining box";
    }

    private List<BlockPos> drillAffected(BlockPos center) {
        boolean alongX = drillRun && phase == Phase.SWEEP && index < drillRoute.size()
                ? AutoMinerArea.drillAlongX(drillRoute, index)
                : Math.abs(center.getX() + .5 - mc.player.getX()) >= Math.abs(center.getZ() + .5 - mc.player.getZ());
        var affected = new ArrayList<BlockPos>(9);
        for (int side = -1; side <= 1; side++) for (int dy = -1; dy <= 1; dy++)
            affected.add(center.add(alongX ? 0 : side, dy, alongX ? side : 0));
        return affected;
    }
    /**
     * Sends the placement click.
     *
     * Uses the shared mouse-binding event path and respects the normal four-tick
     * use cadence. No placement packets or use-cooldown bypass are created here.
     */
    private void sendPlacement() {
        if (activeTicks - lastPlacementTick < 4) return;
        PvpInputManager.tapMouse(USE, PvpInputManager.MouseButton.USE);
        lastPlacementTick = activeTicks;
        placementAttempts++;
    }

    private boolean place(BlockPos p) { return place(p, true); }
    private boolean place(BlockPos p, boolean sneak) {
        if (solid(p)) return true;
        if (!ready(p)) return false;
        int slot = findBuildingSlot(p, false);
        if (slot < 0) { pause("Put solid building blocks in the hotbar"); return false; }
        BlockPos below = p.down();
        if (solid(below)) {
            Vec3d point = new Vec3d(p.getX() + .5, p.getY(), p.getZ() + .5);
            PvpInputManager.tapHotbarSlot(USE, slot);
            if (!aim(point)) return false;
            if (sneak) PvpInputManager.holdKey(MOVE, mc.options.sneakKey);
            BlockHitResult hit = sight();
            if (hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(below) && hit.getSide() == Direction.UP) {
                sendPlacement();
            }
            return false;
        }
        // Try the closest usable support face first. The old loop took whatever
        // Direction.values() happened to yield, which often picked a face the
        // player could not actually see and then gave up for the whole tick.
        Direction best = null;
        double bestDistance = Double.MAX_VALUE;
        Vec3d bestPoint = null;
        for (Direction side : Direction.values()) {
            BlockPos anchor = p.offset(side.getOpposite());
            if (!solid(anchor)) continue;
            Vec3d point = Vec3d.ofCenter(anchor)
                    .add(side.getOffsetX() * .5, side.getOffsetY() * .5, side.getOffsetZ() * .5);
            double distance = mc.player.getEyePos().squaredDistanceTo(point);
            if (distance > 20.25 || distance >= bestDistance) continue;
            best = side;
            bestDistance = distance;
            bestPoint = point;
        }
        if (best != null) {
            PvpInputManager.tapHotbarSlot(USE, slot);
            if (sneak) PvpInputManager.holdKey(MOVE, mc.options.sneakKey);
            if (!aim(bestPoint)) return false;
            BlockHitResult hit = sight();
            if (hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().offset(hit.getSide()).equals(p)
                    && (!sneak || mc.player.isSneaking())) {
                sendPlacement();
            }
            return false;
        }
        // Nothing beside the gap to build from. Rather than stopping the run,
        // drop a support under our own feet and try again from there.
        if (fallProtection.getValue() && buildOwnFooting(p)) return false;
        pause("No reachable support face; bridge this gap before resuming"); return false;
    }

    /**
     * Places a block underneath the player so an isolated gap gains a neighbour
     * to build from. Returns false only when the hotbar has nothing to place.
     */
    private boolean buildOwnFooting(BlockPos gap) {
        BlockPos under = mc.player.getBlockPos().down();
        if (!solid(under) || under.getManhattanDistance(gap) > 2) return false;
        for (Direction side : Direction.values()) {
            if (side.getAxis().isVertical()) continue;
            BlockPos step = under.offset(side);
            if (solid(step) || step.getManhattanDistance(gap) >= under.getManhattanDistance(gap)) continue;
            int slot = findRescueBlockSlot(step);
            if (slot < 0) return false;
            PvpInputManager.tapHotbarSlot(USE, slot);
            PvpInputManager.holdKey(MOVE, mc.options.sneakKey);
            status = "Extending footing toward the gap";
            Vec3d point = Vec3d.ofCenter(under).add(side.getOffsetX() * .5, 0, side.getOffsetZ() * .5);
            if (!aim(point)) return true;
            BlockHitResult hit = sight();
            if (hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(under)
                    && hit.getSide() == side) {
                sendPlacement();
            }
            return true;
        }
        return false;
    }
    private int routeCells() { return drillRun ? drillRoute.size() : area.cells(); }
    private BlockPos routeCell(int i, int y) { return drillRun ? drillRoute.get(i).withY(y) : area.cell(i,y,east,south); }
    private BlockPos layerStart() { return routeCell(0, layer); }
    private void descend() {
        BlockPos corner = layerStart();
        BlockPos support = corner.down(DESCENT_BLOCKS);
        int nextY = layer - LAYER_HEIGHT;
        if (descendStage < DESCENT_BLOCKS) {
            BlockPos block = corner.down(descendStage + 1);
            target = block;
            int expectedY = layer - descendStage - 1;
            if (block.getY() <= mc.world.getBottomY() || state(block).isOf(Blocks.BEDROCK)) {
                phase = Phase.COMPLETE; stop("Finished: bedrock reached at Y=" + block.getY()); return;
            }
            if (!ready(block) || !ready(block.down())) return;
            // Complete one controlled one-block drop at a time. This keeps the
            // four-block descent deterministic even when part of the shaft was
            // already air and prevents skipping several stages while falling.
            if (state(block).isAir()) {
                if (mc.player.getY() < expectedY - .45) {
                    recoverLayerHeight(expectedY);
                    return;
                }
                if (mc.player.isOnGround() && Math.abs(mc.player.getY() - expectedY) < .15) {
                    descendStage++; heightRecoverySupport = null; stalled = 0;
                } else status = "Dropping safely " + (descendStage + 1) + "/" + DESCENT_BLOCKS;
                return;
            }
            if (!mc.player.isOnGround() || Math.abs(mc.player.getY() - (layer - descendStage)) > .15) return;
            if (!solid(block.down())) { pause("Unsafe drop below the corner; add support first"); return; }
            status = "Mining down " + (descendStage + 1) + "/" + DESCENT_BLOCKS;
            mine(block);
            return;
        }
        target = support;
        if (!ready(support) || !ready(support.down())) return;
        if (descendStage == DESCENT_BLOCKS) {
            if (!mc.player.isOnGround() || Math.abs(mc.player.getY() - (layer - DESCENT_BLOCKS)) > .15) return;
            if (!selectPillarBlock(support) || !lookDown()) return;
            status = "Jumping at the corner";
            PvpInputManager.holdKey(MOVE, mc.options.jumpKey);
            descendStage++;
            return;
        }
        if (descendStage == DESCENT_BLOCKS + 1) {
            lookDown();
            if (solid(support)) { placementAttempts = 0; descendStage++; return; }
            if (mc.player.isOnGround() && mc.player.getY() < nextY - .5) {
                PvpInputManager.holdKey(MOVE, mc.options.jumpKey);
                return;
            }
            if (!selectPillarBlock(support)) return;
            if (mc.player.getY() >= nextY && mc.crosshairTarget instanceof BlockHitResult hit
                    && hit.getSide() == Direction.UP && hit.getBlockPos().equals(support.down())) {
                status = "Placing support underfoot (attempt " + (placementAttempts + 1) + ")";
                sendPlacement();
            }
            return;
        }
        if (descendStage == DESCENT_BLOCKS + 2) {
            if (!solid(support)) { descendStage = DESCENT_BLOCKS; return; }
            if (!mc.player.isOnGround() || Math.abs(mc.player.getY() - nextY) > .15) return;
            PvpInputManager.tapHotbarSlot(MOVE, pickSlot);
            status = "Looking forward for the next three-block layer";
            BlockPos next = routeCell(1, nextY);
            if (aim(new Vec3d(next.getX() + .5, mc.player.getEyeY(), next.getZ() + .5))) nextLayer();
        }
    }
    private boolean lookDown() {
        float pitch = mc.player.getPitch();
        mc.player.setPitch(pitch + MathHelper.clamp((90 - pitch) * .35f, -turnSpeed.getValue(), turnSpeed.getValue()));
        return mc.player.getPitch() > 89;
    }
    private boolean selectPillarBlock(BlockPos p) {
        // Sand, gravel and concrete powder fall away during a jump-place and
        // can trap the player. Only choose a stable solid support block.
        int slot = findBuildingSlot(p, false);
        if (slot >= 0) { PvpInputManager.tapHotbarSlot(USE, slot); return true; }
        pause("Put a building block in your hotbar for the jump placement");
        return false;
    }

    private int findBuildingSlot(BlockPos p, boolean allowFalling) {
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = mc.player.getInventory().getStack(slot);
            if (!(stack.getItem() instanceof BlockItem item)) continue;
            Block block = item.getBlock();
            String id = Registries.BLOCK.getId(block).getPath();
            if (id.contains("shulker_box") || id.equals("ender_chest") || id.equals("respawn_anchor")
                    || id.equals("tnt") || id.equals("magma_block") || id.endsWith("_bed")) continue;
            if ((!allowFalling && block instanceof FallingBlock) || !block.getDefaultState().isSolidBlock(mc.world, p)) continue;
            return slot;
        }
        return -1;
    }

    private void recoverLayerHeight() { recoverLayerHeight(layer); }
    private void recoverRaisedPosition() {
        BlockPos feet = mc.player.getBlockPos();
        BlockPos landing = new BlockPos(feet.getX(), layer - 1, feet.getZ());
        if (!area.contains(feet) || !safeFloor(landing) || mc.player.getY() - layer > 3.0) {
            pause("Above the mining layer without a safe landing; move back to the layer");
            return;
        }
        bridgeTarget = null;
        PvpInputManager.suppressKey(MOVE, mc.options.jumpKey, 2);
        status = "Getting down to mining layer Y=" + layer;
        if (!mc.player.isOnGround()) { frameTurn.reset(); return; }
        BlockPos support = BlockPos.ofFloored(mc.player.getX(), mc.player.getY() - .05, mc.player.getZ());
        if (support.getY() < layer || state(support).isAir()) return;
        int slot = cleanupPickSlot();
        if (slot < 0 || durability(mc.player.getInventory().getStack(slot)) <= repairAt.getValue()) {
            pause("Keep a healthy pickaxe in the hotbar to get down safely");
            return;
        }
        mine(support, false, slot);
    }
    private void recoverLayerHeight(int desiredY) {
        status = "Recovering to layer Y=" + desiredY;
        PvpInputManager.holdKey(MOVE, mc.options.sneakKey);
        if (heightRecoverySupport == null || solid(heightRecoverySupport)) {
            if (!mc.player.isOnGround()) return;
            heightRecoverySupport = mc.player.getBlockPos().toImmutable();
        }
        if (!selectPillarBlock(heightRecoverySupport) || !lookDown()) return;
        PvpInputManager.holdKey(MOVE, mc.options.jumpKey);
        if (mc.player.getY() >= heightRecoverySupport.getY() + .35) {
            place(heightRecoverySupport, false);
            status = "Jump placing support (attempt " + Math.max(1, placementAttempts) + ")";
        }
        if (mc.player.getY() >= desiredY - .15) heightRecoverySupport = null;
    }
    private void nextLayer() {
        layer -= LAYER_HEIGHT; index = 0; descendStage = 0; phase = Phase.SWEEP; stalled = 0;
        previousPosition = mc == null || mc.player == null ? null : mc.player.getEntityPos(); status = "Starting layer Y=" + layer;
        target = lastBrokenTarget = heightRecoverySupport = bridgeTarget = null;
        turningToRoute = backingUp = attacking = false;
        backingTicks = placementAttempts = 0;
        yawVelocity = pitchVelocity = 0;
        PvpInputManager.release(ATTACK); PvpInputManager.release(USE);
        PvpInputManager.tapHotbarSlot(MOVE, pickSlot);
    }
    private void beginMending() {
        if (!mc.player.isOnGround()) return;
        ItemStack pick = mc.player.getInventory().getStack(pickSlot);
        boolean mending = pick.getEnchantments().getEnchantments().stream().anyMatch(e -> e.matchesKey(Enchantments.MENDING));
        if (!autoMend.getValue() || !mending) { pause("Pickaxe is low; equip a repaired or Mending pickaxe"); return; }
        if (mc.player.currentScreenHandler != mc.player.playerScreenHandler) { pause("Close the container before repairing"); return; }
        int xp = -1;
        for (int i = 0; i < 36; i++) if (mc.player.getInventory().getStack(i).isOf(Items.EXPERIENCE_BOTTLE)) { xp = i; break; }
        if (xp < 0) { pause("No experience bottles available"); return; }
        if (xp >= 9) {
            int hotbar = pickSlot == 8 ? 7 : 8;
            mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, xp, hotbar, SlotActionType.SWAP, mc.player);
            xp = hotbar;
        }
        repairSlot = xp;
        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, 36 + pickSlot, 40, SlotActionType.SWAP, mc.player);
        repairing = true; repairTicks = repairDelay = 0; lastDamage = mc.player.getOffHandStack().getDamage(); repairedAtTick = activeTicks;
        PvpInputManager.release(ATTACK); status = "Mending pickaxe";
    }
    private void mend() {
        if (!isPick(mc.player.getOffHandStack())) { repairing = false; pause("Repair item moved; check your hands"); return; }
        repairTicks++;
        if (durability(mc.player.getOffHandStack()) >= repairTo.getValue()) { restoreHands(); status = "Mining"; return; }
        if (repairTicks > 1200) { pause("Repair timed out; check the pickaxe"); return; }
        if (!mc.player.getInventory().getStack(repairSlot).isOf(Items.EXPERIENCE_BOTTLE)) {
            int refill = -1;
            for (int i = 0; i < 36; i++) if (i != pickSlot && mc.player.getInventory().getStack(i).isOf(Items.EXPERIENCE_BOTTLE)) { refill = i; break; }
            if (refill < 0) { pause("Repair paused: experience bottles exhausted"); return; }
            if (refill >= 9) mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, refill, repairSlot, SlotActionType.SWAP, mc.player);
            else repairSlot = refill;
            return;
        }
        if (mc.player.getOffHandStack().getDamage() < lastDamage) { lastDamage = mc.player.getOffHandStack().getDamage(); repairedAtTick = activeTicks; }
        if (activeTicks - repairedAtTick > 200) { pause("XP is not repairing the pickaxe; check Mending equipment"); return; }
        PvpInputManager.tapHotbarSlot(USE, repairSlot);
        if (aim(mc.player.getEntityPos().add(0, -.5, 0)) && --repairDelay <= 0) { PvpInputManager.tapMouse(USE, PvpInputManager.MouseButton.USE); repairDelay = 5; }
    }
    private void restoreHands() {
        if (!repairing) return;
        if (mc.player != null && mc.interactionManager != null && mc.player.currentScreenHandler == mc.player.playerScreenHandler && isPick(mc.player.getOffHandStack())) {
            mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, 36 + pickSlot, 40, SlotActionType.SWAP, mc.player);
            PvpInputManager.tapHotbarSlot(USE, pickSlot);
            repairing = false;
        } else if (mc.player == null || !isPick(mc.player.getOffHandStack())) repairing = false;
    }
    @Override public void onRender(MatrixStack matrices, float delta) {
        if (mc.world == null || mc.player == null || selectionWorld != mc.world) return;
        var camera = RenderUtils.getCamera(); if (camera == null) return;
        Vec3d cam = RenderUtils.getCameraPos(camera); var batch = RenderUtils.beginVisualBatch(matrices); Color c = color.getValue();
        if (area != null) {
            double low = mc.world.getBottomY(), high = start == null ? corners.stream().mapToInt(BlockPos::getY).max().orElse(63) + 1 : top + 2;
            double x1 = area.minX() - cam.x, z1 = area.minZ() - cam.z, x2 = area.maxX() + 1 - cam.x, z2 = area.maxZ() + 1 - cam.z;
            if (filled.getValue()) batch.renderFilledBox(x1, low - cam.y, z1, x2, high - cam.y, z2, new Color(c.getRed(), c.getGreen(), c.getBlue(), fillOpacity.getValue()));
            if (outlines.getValue()) {
                for (double y : new double[]{low - cam.y, high - cam.y}) {
                    batch.renderLine(c, new Vec3d(x1,y,z1), new Vec3d(x2,y,z1), lineWidth.getValue()); batch.renderLine(c, new Vec3d(x2,y,z1), new Vec3d(x2,y,z2), lineWidth.getValue());
                    batch.renderLine(c, new Vec3d(x2,y,z2), new Vec3d(x1,y,z2), lineWidth.getValue()); batch.renderLine(c, new Vec3d(x1,y,z2), new Vec3d(x1,y,z1), lineWidth.getValue());
                }
                for (double x : new double[]{x1,x2}) for (double z : new double[]{z1,z2}) batch.renderLine(c, new Vec3d(x,low-cam.y,z), new Vec3d(x,high-cam.y,z), lineWidth.getValue());
            }

            if (start != null) {
                Color startGuide = new Color(70, 230, 255, 225);
                double sx = start.getX() + .5 - cam.x, sz = start.getZ() + .5 - cam.z;
                batch.renderLine(startGuide, new Vec3d(sx, top + 2 - cam.y, sz),
                        new Vec3d(sx, low - cam.y, sz), Math.max(1.8f, lineWidth.getValue()));
                double markerY = layer - cam.y;
                batch.renderHorizontalRing(sx, markerY + .04, sz, .48, .09, startGuide, 32);
            }

            if (running && drillRun && phase == Phase.SWEEP && target != null) {
                Color guide = new Color(c.getRed(), c.getGreen(), c.getBlue(), 220);
                Vec3d previous = mc.player.getEntityPos().add(0, 1.0, 0).subtract(cam);
                int end = Math.min(routeCells(), index + 16);
                for (int routeIndex = index; routeIndex < end; routeIndex++) {
                    BlockPos waypoint = routeCell(routeIndex, layer);
                    Vec3d point = Vec3d.ofCenter(waypoint.up()).subtract(cam);
                    batch.renderLine(guide, previous, point, Math.max(1.5f, lineWidth.getValue()));
                    previous = point;
                }
                for (BlockPos block : drillAffected(target.up())) {
                    if (!area.contains(block) || state(block).isAir()) continue;
                    double bx = block.getX() - cam.x, by = block.getY() - cam.y, bz = block.getZ() - cam.z;
                    batch.renderOutlineBox(bx + .015, by + .015, bz + .015,
                            bx + .985, by + .985, bz + .985, guide);
                }
            }
            if (running && phase == Phase.CLEANUP) {
                Color missed = new Color(255, 168, 45, 235);
                int total = area.cells() * LAYER_HEIGHT, marked = 0;
                for (int scan = index; scan < total && marked < 96; scan++) {
                    int height = scan / area.cells();
                    BlockPos block = area.cell(scan % area.cells(), layer + height, east, south);
                    if (state(block).isAir()) continue;
                    double bx = block.getX() - cam.x, by = block.getY() - cam.y, bz = block.getZ() - cam.z;
                    batch.renderOutlineBox(bx + .02, by + .02, bz + .02,
                            bx + .98, by + .98, bz + .98, missed);
                    marked++;
                }
            }
        } else for (BlockPos p : corners) batch.renderFilledBox(p.getX()-cam.x, p.getY()-cam.y, p.getZ()-cam.z, p.getX()+1-cam.x, p.getY()+1-cam.y, p.getZ()+1-cam.z, new Color(c.getRed(),c.getGreen(),c.getBlue(),80));
        batch.flush();
    }
    public static void renderHud(DrawContext ctx) {
        AutoMiner m = instance; if (m == null || !m.isEnabled() || mc.player == null || mc.world == null || mc.options.hudHidden || (!m.running && !m.selecting && m.phase != Phase.COMPLETE)) return;
        int width = Math.min(330, ctx.getScaledWindowWidth() - 16);
        int[] hudPos = com.zenya.module.modules.client.Hud.getElementPos(com.zenya.module.modules.client.Hud.HudElement.AUTO_MINER);
        float hudScale = com.zenya.module.modules.client.Hud.getElementScale(com.zenya.module.modules.client.Hud.HudElement.AUTO_MINER);
        int x = hudPos[0], y = hudPos[1];
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(x, y);
        ctx.getMatrices().scale(hudScale, hudScale);
        ctx.getMatrices().translate(-x, -y);
        com.zenya.module.modules.client.Hud.handleExternalElement(
                com.zenya.module.modules.client.Hud.HudElement.AUTO_MINER, x, y, width, 78);
        RenderUtil.drawRoundedRect(ctx,x,y,width,78,8,0xD0151022,false);
        float progress = m.phase == Phase.COMPLETE ? 1f : m.area == null ? 0 : MathHelper.clamp(m.completedCells / (float)Math.max(1, m.routeCells() * ((m.top - mc.world.getBottomY() + LAYER_HEIGHT - 1) / LAYER_HEIGHT)),0,1);
        String label = m.selecting ? "Select corners: " + m.corners.size() + "/4" : m.paused ? "Paused: " + m.status : m.breakClock.isResting() ? m.status : m.repairing ? "Mending pickaxe" : "Auto Miner - Y=" + m.layer + " to bedrock";
        ZenyaFont.draw(ctx,mc.textRenderer,mc.textRenderer.trimToWidth(label,width-20),x+10,y+9,0xFFFFFFFF,false);
        RenderUtil.drawRoundedRect(ctx,x+10,y+28,width-20,4,2,0xFF352642,false);
        RenderUtil.drawRoundedRect(ctx,x+10,y+28,(width-20)*progress,4,2,m.color.getValue().getRGB(),false);
        long seconds = progress > .001f ? Math.round(m.activeTicks / 20.0 * (1-progress)/progress) : -1;
        String eta = seconds < 0 ? "estimating" : seconds / 60 + "m " + seconds % 60 + "s";
        String destination = m.target == null ? "" : " | Next " + m.target.getX() + "," + m.target.getZ();
        ZenyaFont.draw(ctx,mc.textRenderer,mc.textRenderer.trimToWidth(Math.round(progress*100) + "% | " + m.mined + " blocks | ETA " + eta + destination,width-20),x+10,y+43,0xFFD6BDEC,false);
        String action = "Now: " + m.status + " | Layer " + m.layer + " | " + m.phase.name().toLowerCase(Locale.ROOT);
        ZenyaFont.draw(ctx,mc.textRenderer,mc.textRenderer.trimToWidth(action,width-20),x+10,y+58,0xFF8FE8FF,false);
        ctx.drawDeferredElements();
        ctx.getMatrices().popMatrix();
    }
}
