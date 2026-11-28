/*
 * Decompiled with CFR 0.152.
 */
package com.zenya.module.modules.donut;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.ModuleManager;
import com.zenya.module.modules.common.ClientModuleTools;
import com.zenya.module.modules.donut.ElytraFindEvidence;
import com.zenya.module.modules.donut.ElytraSearchHistory;
import com.zenya.module.modules.smps.HighlySuspiciousChunks;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.schematic.AuctionSession;
import com.zenya.utils.schematic.addon.BuilderMovement;
import com.zenya.utils.schematic.addon.PlacementLook;
import com.zenya.utils.schematic.addon.SmoothRotation;
import java.awt.Color;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.chunk.WorldChunk;

public final class ElytraBaseFinder
extends Module {
    private static final String OWNER = "elytra-base-finder";
    private static final Color GROUND_PATH_COLOR = new Color(104, 255, 172, 224);
    private static final Color SHAFT_PATH_COLOR = new Color(255, 196, 74, 236);
    private static final Set<String> STORAGE = Set.of("minecraft:chest", "minecraft:trapped_chest", "minecraft:barrel", "minecraft:shulker_box", "minecraft:hopper", "minecraft:furnace", "minecraft:blast_furnace", "minecraft:smoker", "minecraft:dispenser", "minecraft:dropper", "minecraft:brewing_stand", "minecraft:ender_chest");
    private static final int TERRAIN_CLEARANCE = 28;
    private static final double MAX_TURN = 112.0;
    private static final double MAX_RESPONSE = 7.5;
    private static final int ROCKET_FLOOR = 32;
    private static final int ROCKET_BUY = 64;
    private static final int REPAIR_AT = 25;
    private static final int FLEE_RANGE = 96;
    private static final int DISCONNECT_RANGE = 32;
    private final Setting<Integer> digTo = new Setting<Integer>("Dig To Y", -9, -60, 0);
    private final Setting<Integer> areaRadius = new Setting<Integer>("Area Radius Chunks", 10, 2, 24);
    private final Setting<Integer> storageLimit = new Setting<Integer>("Storage Limit", 10, 1, 200);
    private final Setting<Double> fireworkBudget = new Setting<Double>("Supply Budget Per Run", 2000000.0, 0.0, 5.0E7);
    private final Setting<Boolean> showFlightPath = new Setting<Boolean>("Show Flight Path", true);
    private final Setting<Color> flightPathColor = new Setting<Color>("Flight Path Color", new Color(74, 220, 255, 220));
    private final Setting<Boolean> chatStatus = new Setting<Boolean>("Chat Status", false);
    private final SmoothRotation rotation = new SmoothRotation();
    private final BuilderMovement groundMovement = new BuilderMovement();
    private final AuctionSession auction = new AuctionSession(this::tell);
    private final ElytraSearchHistory history = new ElytraSearchHistory();
    private final Map<Long, Set<BlockPos>> storage = new HashMap<Long, Set<BlockPos>>();
    private final Set<Long> rejectedLandingColumns = new HashSet<Long>();
    private final List<Vec3d> flightPath = new ArrayList<Vec3d>(4);
    private List<Vec3d> groundPath = List.of();
    private int inventoryWait;
    private Item repairItem;
    private static ElytraBaseFinder active;
    private Phase phase = Phase.CRUISE;
    private Phase resume = Phase.CRUISE;
    private ChunkPos target;
    private Vec3d landing;
    private Vec3d relogPosition;
    private Vec3d fleeTarget;
    private Vec3d searchOrigin;
    private Vec3d movementTarget;
    private Vec3d lookTarget;
    private String worldKey = "";
    private ServerInfo server;
    private long ticks;
    private long reconnectAt;
    private long reconnectDeadline;
    private int phaseTicks;
    private int boostCooldown;
    private int scanCursor;
    private int attempts;
    private int routeLeg;
    private int routeSteps;
    private int routeProgress;
    private int landingRetries;
    private int alignReplans;
    private int surfaceY;
    private int repairSlot = -1;
    private int repairDamage;
    private int repairProgress;
    private int scanCoverage;
    private long lastSurveyTick;
    private boolean armedRelog;
    private boolean observedDisconnect;
    private boolean detectorOwned;
    private BigDecimal spent = BigDecimal.ZERO;
    private Item shopItem;
    private int shopBefore;
    private String status = "Idle";

    public ElytraBaseFinder() {
        super("Elytra Base Finder", Category.DONUT);
        this.setDescription("Investigates only Highly Sus Chunks; relogs at depth, surveys, saves visits and stops on finds or danger. Requires equipped elytra, tools and supplies.");
        for (Setting<?> s : List.of(this.digTo, this.areaRadius, this.storageLimit, this.fireworkBudget, this.showFlightPath, this.flightPathColor, this.chatStatus)) {
            this.addSetting(s);
        }
        this.auction.configureSafeRestock(stack -> !stack.isOf(Items.FIREWORK_ROCKET) || ElytraBaseFinder.safeRocket(stack));
        active = this;
    }

    public static void onServerMessage(Text text, boolean overlay) {
        if (!overlay && active != null && active.isEnabled()) {
            ElytraBaseFinder.active.auction.serverMessage(text.getString());
        }
    }

    public String getSearchStatus() {
        return this.status;
    }

    @Override
    public void onEnable() {
        this.release();
        this.phase = Phase.CRUISE;
        this.phaseTicks = 0;
        this.ticks = 0L;
        this.scanCursor = 0;
        this.boostCooldown = 0;
        this.observedDisconnect = false;
        this.armedRelog = false;
        this.target = null;
        this.repairSlot = -1;
        this.spent = BigDecimal.ZERO;
        this.storage.clear();
        this.inventoryWait = 0;
        this.rotation.reset();
        this.routeProgress = 0;
        this.routeLeg = 0;
        this.routeSteps = 1;
        this.landingRetries = 0;
        this.rejectedLandingColumns.clear();
        this.flightPath.clear();
        this.groundPath = List.of();
        this.groundMovement.stop();
        if (ElytraBaseFinder.mc.player == null || ElytraBaseFinder.mc.world == null || !ElytraBaseFinder.onDonut()) {
            this.stop("Join donutsmp.net before enabling the finder.", false);
            return;
        }
        this.worldKey = this.currentWorld();
        this.server = mc.getCurrentServerEntry();
        this.movementTarget = this.searchOrigin = ElytraBaseFinder.mc.player.getEntityPos();
        this.lookTarget = ElytraBaseFinder.mc.player.getEyePos().add(ElytraBaseFinder.mc.player.getRotationVec(1.0f).multiply(32.0));
        try {
            this.history.load(this.historyPath());
        }
        catch (Exception ex) {
            this.stop("Cannot read search history: " + ex.getMessage(), false);
            return;
        }
        HighlySuspiciousChunks detector = HighlySuspiciousChunks.getInstance();
        if (detector == null) {
            this.stop("Highly Sus Chunks is unavailable.", false);
            return;
        }
        this.detectorOwned = !detector.isEnabled();
        if (this.detectorOwned) {
            detector.setEnabled(true);
        }
        if (!this.equipmentSafe()) {
            return;
        }
        this.tell("Searching chunks flagged by your current Highly Sus Chunks settings. Finds and safety stops do not auto-reconnect.");
    }

    @Override
    public void onDisable() {
        this.release();
        this.groundMovement.stop();
        this.armedRelog = false;
        this.flightPath.clear();
        this.groundPath = List.of();
        this.rejectedLandingColumns.clear();
        this.restoreRepairItem();
        this.auction.cancel();
        this.rotation.reset();
        HighlySuspiciousChunks detector = HighlySuspiciousChunks.getInstance();
        if (this.detectorOwned && detector != null && detector.isEnabled()) {
            detector.setEnabled(false);
        }
        this.detectorOwned = false;
    }

    @Override
    public void onWorldChange() {
        this.release();
        this.groundMovement.stop();
        this.groundPath = List.of();
        this.storage.clear();
        this.scanCursor = 0;
        if (this.armedRelog) {
            if (ElytraBaseFinder.mc.world == null) {
                this.observedDisconnect = true;
            }
            return;
        }
        if (this.isEnabled()) {
            this.stop("World changed outside a planned relog; stopped.", false);
        }
    }

    @Override
    public void onTick() {
        ++this.ticks;
        if (this.inventoryWait > 0) {
            --this.inventoryWait;
        }
        if (this.armedRelog && (ElytraBaseFinder.mc.world == null || ElytraBaseFinder.mc.player == null)) {
            this.reconnect();
            return;
        }
        if (ElytraBaseFinder.mc.player == null || ElytraBaseFinder.mc.world == null) {
            this.stop("Disconnected; manual restart required.", false);
            return;
        }
        if (!ElytraBaseFinder.onDonut() || !this.worldKey.equals(this.currentWorld())) {
            this.stop("Server or dimension changed.", false);
            return;
        }
        if (ElytraBaseFinder.mc.player.isDead() || ElytraBaseFinder.mc.player.getHealth() <= 8.0f || ElytraBaseFinder.mc.player.isOnFire() || ElytraBaseFinder.mc.player.isTouchingWater() || ElytraBaseFinder.mc.player.isInLava()) {
            this.stop("Low health or hazardous environment.", true);
            return;
        }
        this.checkPlayers();
        if (!this.isEnabled()) {
            return;
        }
        if (this.armedRelog && this.observedDisconnect) {
            if (!ElytraSearchHistory.sameInvestigation(this.worldKey, this.currentWorld(), ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), this.relogPosition), ElytraBaseFinder.mc.player.getY() - this.relogPosition.y)) {
                this.stop("Relog returned at a different location; stopped.", true);
                return;
            }
            this.armedRelog = false;
            this.enter(Phase.WAIT_WORLD);
        }
        if (!this.equipmentSafe()) {
            return;
        }
        for (String name : List.of("Auto Schematic Builder", "Auto Elytra Fly", "Tunnel Base Finder", "Auto Miner", "Relog Method")) {
            Module other = ModuleManager.INSTANCE.getModuleByName(name);
            if (other == null || !other.isEnabled()) continue;
            this.stop(name + " is also controlling the player.", false);
            return;
        }
        if (this.phase == Phase.SHOP) {
            this.release();
            if (++this.phaseTicks > 2400) {
                this.stop("Supply purchase timed out.", true);
                return;
            }
            this.serviceShop();
            return;
        }
        if (ElytraBaseFinder.mc.currentScreen != null || !mc.isWindowFocused()) {
            this.release();
            return;
        }
        this.scan();
        if (!this.isEnabled()) {
            return;
        }
        ++this.phaseTicks;
        if (this.boostCooldown > 0) {
            --this.boostCooldown;
        }
        if (ElytraBaseFinder.mc.player.getHungerManager().getFoodLevel() <= 6) {
            this.stop("Food is low; stopped before starvation.", true);
            return;
        }
        if (this.phase != Phase.MEND && this.phase != Phase.RELOG && this.phase != Phase.WAIT_WORLD && this.phase != Phase.FLEE) {
            if (ElytraBaseFinder.mc.player.isOnGround()) {
                if (this.repairNeeded()) {
                    if (this.beginMend()) {
                        this.turn();
                        return;
                    }
                    if (!this.isEnabled() || this.phase == Phase.SHOP) {
                        return;
                    }
                }
                if (this.rocketCount() < 32) {
                    this.beginShop(Items.FIREWORK_ROCKET, 64);
                    return;
                }
            } else if (!(this.phase != Phase.CRUISE && this.phase != Phase.SURVEY || !(ElytraBaseFinder.remaining(ElytraBaseFinder.mc.player.getEquippedStack(EquipmentSlot.CHEST)) < 25.0) && this.rocketCount() >= 32)) {
                Vec3d spot = this.safeSurface(ElytraBaseFinder.mc.player.getBlockX(), ElytraBaseFinder.mc.player.getBlockZ());
                if (spot == null) {
                    this.stop("Supplies low and no safe landing below.", true);
                    return;
                }
                this.target = null;
                this.landing = spot;
                this.surfaceY = (int)spot.y;
                this.enter(Phase.DESCEND);
            }
        }
        switch (this.phase.ordinal()) {
            case 0: {
                this.cruise();
                break;
            }
            case 1: {
                this.descend();
                break;
            }
            case 2: {
                this.reposition();
                break;
            }
            case 3: {
                this.align();
                break;
            }
            case 4: {
                this.dig();
                break;
            }
            case 5: {
                this.relog();
                break;
            }
            case 6: {
                if (this.phaseTicks < 100) break;
                this.enter(Phase.ASCEND);
                break;
            }
            case 7: {
                this.ascend();
                break;
            }
            case 8: {
                this.survey();
                break;
            }
            case 9: {
                this.flee();
                break;
            }
            case 10: {
                this.mend();
                break;
            }
        }
        if (this.isEnabled()) {
            this.turn();
        }
    }

    private void enter(Phase next) {
        this.release();
        if (next == Phase.ALIGN) {
            this.groundMovement.stop();
            this.groundMovement.clearExclusions();
            this.groundPath = List.of();
            this.flightPath.clear();
            this.alignReplans = 0;
        } else {
            this.groundMovement.stop();
            this.groundPath = List.of();
        }
        this.phase = next;
        this.phaseTicks = 0;
        this.status = next.name();
    }

    @Override
    public void onRender(MatrixStack matrices, float delta) {
        if (!this.showFlightPath.getValue().booleanValue() || ElytraBaseFinder.mc.player == null || this.flightPath.size() < 2 && this.groundPath.size() < 2 && this.landing == null) {
            return;
        }
        Camera camera = RenderUtils.getCamera();
        if (camera == null) {
            return;
        }
        Vec3d cam = RenderUtils.getCameraPos(camera);
        Color color = this.flightPathColor.getValue();
        RenderUtils.WorldBatch batch = RenderUtils.beginVisualBatch(matrices);
        Vec3d previous = null;
        for (Vec3d point : this.flightPath) {
            if (previous != null) {
                batch.renderLine(color, previous.subtract(cam), point.subtract(cam), 2.2f);
            }
            previous = point;
        }
        previous = null;
        for (Vec3d point : this.groundPath) {
            if (previous != null) {
                batch.renderLine(GROUND_PATH_COLOR, previous.subtract(cam), point.subtract(cam), 2.7f);
            }
            previous = point;
        }
        if (this.landing != null) {
            Vec3d pad = this.landing.add(0.0, 0.06, 0.0).subtract(cam);
            Color marker = new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(120, color.getAlpha()));
            batch.renderLine(marker, pad.add(-2.0, 0.0, 0.0), pad.add(2.0, 0.0, 0.0), 2.8f);
            batch.renderLine(marker, pad.add(0.0, 0.0, -2.0), pad.add(0.0, 0.0, 2.0), 2.8f);
            batch.renderLine(marker, pad, pad.add(0.0, 4.0, 0.0), 2.0f);
            if (this.phase == Phase.DIG) {
                Vec3d shaftBottom = new Vec3d(this.landing.x - cam.x, (double)this.digTo.getValue().intValue() + 0.08 - cam.y, this.landing.z - cam.z);
                batch.renderLine(SHAFT_PATH_COLOR, pad, shaftBottom, 2.5f);
            }
        }
        batch.flush();
    }

    private void turn() {
        if (this.lookTarget == null) {
            return;
        }
        PlacementLook look = PlacementLook.at(ElytraBaseFinder.mc.player.getEyePos(), this.lookTarget);
        if (look == null) {
            return;
        }
        double error = Math.hypot(SmoothRotation.wrap(look.yaw() - ElytraBaseFinder.mc.player.getYaw()), look.pitch() - ElytraBaseFinder.mc.player.getPitch());
        double adaptiveSpeed = Math.min(112.0, Math.max(30.0, 24.0 + error * 2.35));
        double adaptiveResponse = Math.min(7.5, Math.max(2.5, 2.2 + error * 0.12));
        double[] next = this.rotation.step(ElytraBaseFinder.mc.player.getYaw(), ElytraBaseFinder.mc.player.getPitch(), look.yaw(), look.pitch(), 0.05, adaptiveSpeed, adaptiveResponse);
        ElytraBaseFinder.mc.player.setYaw((float)SmoothRotation.wrap(next[0]));
        ElytraBaseFinder.mc.player.setPitch((float)next[1]);
    }

    private void cruise() {
        AirRoute route;
        HighlySuspiciousChunks detector = HighlySuspiciousChunks.getInstance();
        if (detector == null || !detector.isEnabled()) {
            this.stop("Highly Sus Chunks was disabled.", true);
            return;
        }
        ChunkPos here = ElytraBaseFinder.mc.player.getChunkPos();
        if (this.target == null && this.phaseTicks % 20 == 1) {
            this.target = detector.getNearestFlaggedChunk(here, this.areaRadius.getValue(), p -> !this.history.contains(this.worldKey, p.x, p.z) && ElytraBaseFinder.mc.world.getChunkManager().getWorldChunk(p.x, p.z, false) != null);
            if (this.target != null) {
                this.landingRetries = 0;
                this.rejectedLandingColumns.clear();
                this.groundMovement.clearExclusions();
                this.landing = this.safeSurfaceInTarget(this.target);
                if (this.landing == null) {
                    this.remember("unsafe-surface");
                    this.target = null;
                    if (!this.isEnabled()) {
                        return;
                    }
                }
            }
        }
        if (this.target != null && ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), this.landing) < 28.0) {
            this.surfaceY = (int)this.landing.y;
            this.tell("Investigating flagged chunk " + this.target.x + ", " + this.target.z + ".");
            this.enter(Phase.DESCEND);
            return;
        }
        Vec3d destination = this.landing;
        if (this.target == null) {
            Vec3d waypoint;
            int side = this.routeLeg & 3;
            double step = 128.0;
            destination = waypoint = this.searchOrigin.add(side == 0 ? step : (side == 2 ? -step : 0.0), 0.0, side == 1 ? step : (side == 3 ? -step : 0.0));
            if (ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), waypoint) < 20.0) {
                this.searchOrigin = waypoint;
                if (++this.routeProgress >= this.routeSteps) {
                    this.routeProgress = 0;
                    ++this.routeLeg;
                    if (this.routeLeg % 2 == 0) {
                        ++this.routeSteps;
                    }
                }
            }
        }
        if ((route = this.airRoute(destination)) == null) {
            this.stop("Flight route reaches unloaded terrain.", true);
            return;
        }
        double flightPitch = ElytraBaseFinder.mc.player.getY() < route.clearY() ? -34.0 : 3.0;
        this.course(route.waypoint(), flightPitch);
        if (this.obstacleAhead()) {
            this.course(route.waypoint(), -38.0);
        }
        if (route.detouring()) {
            this.status = "Avoiding water or terrain on the flight route.";
        }
        this.fly();
    }

    private void descend() {
        if (this.landing == null) {
            this.recoverLanding("The planned landing point disappeared.");
            return;
        }
        double distance = ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), this.landing);
        AirRoute approach = this.airRoute(this.landing);
        if (approach == null) {
            this.recoverLanding("The landing route entered unloaded terrain.");
            return;
        }
        if (distance > 12.0 && (ElytraBaseFinder.mc.player.getY() < approach.clearY() || approach.detouring())) {
            this.course(approach.waypoint(), ElytraBaseFinder.mc.player.getY() < approach.clearY() ? -34.0 : 0.0);
            if (this.obstacleAhead()) {
                this.course(approach.waypoint(), -38.0);
            }
            this.fly();
            return;
        }
        double above = ElytraBaseFinder.mc.player.getY() - this.landing.y;
        double descentPitch = distance < 7.0 ? -10.0 : (distance < 16.0 ? Math.max(4.0, Math.min(14.0, Math.toDegrees(Math.atan2(Math.max(0.0, above - 2.0), distance)))) : Math.max(8.0, Math.min(28.0, Math.toDegrees(Math.atan2(Math.max(0.0, above - 5.0), distance)))));
        this.course(this.landing, descentPitch);
        if (ElytraBaseFinder.mc.player.isOnGround()) {
            if (!this.safeLandingSite(ElytraBaseFinder.mc.player.getBlockPos())) {
                this.recoverLanding("The first surface was not safe; choosing another landing.");
                return;
            }
            this.enter(this.target == null ? Phase.CRUISE : Phase.ALIGN);
            return;
        }
        if (this.phaseTicks > 600 || ElytraBaseFinder.mc.player.horizontalCollision) {
            this.recoverLanding("The landing approach was blocked; choosing another landing.");
        }
    }

    private void reposition() {
        if (this.landing == null) {
            this.recoverLanding("The replacement landing point disappeared.");
            return;
        }
        double liftY = Math.max(ElytraBaseFinder.mc.player.getY() + 24.0, this.landing.y + 48.0);
        Vec3d staging = new Vec3d(this.landing.x, liftY, this.landing.z);
        AirRoute route = this.airRoute(staging);
        if (route == null) {
            this.recoverLanding("The replacement route entered unloaded terrain.");
            return;
        }
        this.course(route.waypoint(), ElytraBaseFinder.mc.player.getY() < route.clearY() ? -35.0 : -24.0);
        if (this.obstacleAhead()) {
            this.course(route.waypoint(), -40.0);
        }
        this.fly();
        if (ElytraBaseFinder.mc.player.isGliding() && ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), this.landing) < 18.0 && ElytraBaseFinder.mc.player.getY() >= this.landing.y + 16.0) {
            this.enter(Phase.DESCEND);
            return;
        }
        if (this.phaseTicks > 240 && ElytraBaseFinder.mc.player.isOnGround()) {
            this.stop("Could not relaunch after rerouting the landing; stopped without disconnecting.", false);
        }
    }

    private void align() {
        if (!this.authorizedDig()) {
            this.abandon("Flagged target no longer valid");
            return;
        }
        if (this.landing == null || !ElytraBaseFinder.mc.player.isOnGround() || !this.safeFeet(ElytraBaseFinder.mc.player.getBlockPos())) {
            this.recoverLanding("The touch-down cannot reach a safe dig approach; choosing another pad.");
            return;
        }
        BlockPos shaft = BlockPos.ofFloored(this.landing);
        if (!this.safeLandingSite(shaft)) {
            this.recoverLanding("The selected dig shaft changed; choosing another pad.");
            return;
        }
        if (!this.groundMovement.active()) {
            this.groundMovement.safeDrop = 0;
            BuilderMovement.PositionPlan plan = this.groundMovement.findRoute(shaft, 16, new HashSet<BlockPos>());
            if (plan == null) {
                this.recoverLanding("No builder-safe walking route reaches this dig shaft; choosing another pad.");
                return;
            }
            this.groundMovement.start(plan);
            this.cacheGroundPath();
            this.status = "Following builder-safe route to the dig shaft.";
        }
        BuilderMovement.Result result = this.groundMovement.tick();
        this.cacheGroundPath();
        Vec3d routeAim = this.groundMovement.aim();
        if (routeAim != null) {
            this.lookAt(routeAim);
        }
        if (result == BuilderMovement.Result.ARRIVED) {
            if (ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), this.landing) < 0.4 && this.safeFeet(ElytraBaseFinder.mc.player.getBlockPos())) {
                this.surfaceY = ElytraBaseFinder.mc.player.getBlockY();
                this.enter(Phase.DIG);
                return;
            }
            this.recoverLanding("The route ended away from the confirmed dig shaft; choosing another pad.");
            return;
        }
        if (result == BuilderMovement.Result.BLOCKED) {
            if (++this.alignReplans <= 3) {
                this.status = "Ground route changed; replanning the builder-safe approach.";
                return;
            }
            this.recoverLanding("The builder-safe ground route stayed blocked; choosing another pad.");
            return;
        }
        if (this.phaseTicks > 600) {
            this.recoverLanding("The builder-safe approach timed out; choosing another pad.");
        }
    }

    private boolean authorizedDig() {
        HighlySuspiciousChunks detector = HighlySuspiciousChunks.getInstance();
        return this.target != null && ElytraBaseFinder.mc.player.getChunkPos().equals(this.target) && detector != null && detector.isEnabled();
    }

    private void dig() {
        if (!this.authorizedDig()) {
            this.abandon("No longer inside a currently flagged target");
            return;
        }
        if (ElytraBaseFinder.mc.player.getY() <= (double)this.digTo.getValue().intValue() && ElytraBaseFinder.mc.player.isOnGround()) {
            this.enter(Phase.RELOG);
            return;
        }
        if (this.phaseTicks > 2400) {
            this.stop("Digging timed out.", true);
            return;
        }
        if (ElytraBaseFinder.mc.player.isOnGround() && !this.safeFeet(ElytraBaseFinder.mc.player.getBlockPos())) {
            PvpInputManager.release("elytra-base-finder#attack");
            if (ElytraBaseFinder.mc.player.getY() >= (double)(this.surfaceY - 1)) {
                this.recoverLanding("Touch-down drifted onto an edge; choosing a clean pad.");
            } else {
                this.abandon("Unsafe footing inside the shaft; ascending before the next target.");
            }
            return;
        }
        BlockPos below = ElytraBaseFinder.mc.player.getBlockPos().down();
        if (!this.safeDig(below)) {
            PvpInputManager.release("elytra-base-finder#attack");
            if (ElytraBaseFinder.mc.player.getY() >= (double)(this.surfaceY - 1)) {
                this.recoverLanding("The first block below this shaft is unsafe; choosing another pad.");
            } else {
                this.abandon("The vertical dig route changed; ascending before the next target.");
            }
            return;
        }
        BlockState state = ElytraBaseFinder.mc.world.getBlockState(below);
        int tool = this.bestTool(state);
        if (tool < 0) {
            this.stop("No usable mining tool in the hotbar.", true);
            return;
        }
        if (!this.select(tool)) {
            return;
        }
        this.lookAt(Vec3d.ofCenter(below));
        if (this.lookingAt(below) && ElytraBaseFinder.mc.player.isOnGround()) {
            PvpInputManager.holdMouse("elytra-base-finder#attack", PvpInputManager.MouseButton.ATTACK);
        } else {
            PvpInputManager.release("elytra-base-finder#attack");
        }
    }

    private void relog() {
        this.release();
        if (this.phaseTicks != 1) {
            if (this.phaseTicks > 200) {
                this.stop("Planned disconnect did not complete.", true);
            }
            return;
        }
        this.relogPosition = ElytraBaseFinder.mc.player.getEntityPos();
        this.server = mc.getCurrentServerEntry();
        this.armedRelog = true;
        this.observedDisconnect = false;
        this.attempts = 0;
        this.reconnectAt = System.currentTimeMillis() + 5000L;
        this.reconnectDeadline = System.currentTimeMillis() + 90000L;
        this.tell("Relogging at Y " + ElytraBaseFinder.mc.player.getBlockY() + ".");
        ClientModuleTools.disconnect("Elytra Base Finder: planned inspection relog");
    }

    private void reconnect() {
        this.release();
        long now = System.currentTimeMillis();
        if (this.server == null || now > this.reconnectDeadline) {
            this.stop("Relog expired; manual reconnect required.", false);
            return;
        }
        if (!this.observedDisconnect || now < this.reconnectAt) {
            return;
        }
        if (!(ElytraBaseFinder.mc.currentScreen instanceof DisconnectedScreen)) {
            if (ElytraBaseFinder.mc.currentScreen instanceof TitleScreen) {
                this.stop("Reconnect cancelled at title screen.", false);
            }
            return;
        }
        if (this.attempts >= 3) {
            this.stop("Reconnect failed after three attempts.", false);
            return;
        }
        ++this.attempts;
        this.reconnectAt = now + 20000L;
        ConnectScreen.connect(ElytraBaseFinder.mc.currentScreen, mc, ServerAddress.parse(this.server.address), this.server, false, null);
    }

    private void ascend() {
        if (this.landing == null || ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), this.landing) > 5.0) {
            this.stop("Moved outside the recorded shaft.", true);
            return;
        }
        this.course(this.landing.add(0.0, 64.0, 0.0), -89.0);
        this.fly();
        if (ElytraBaseFinder.mc.player.getY() >= (double)(this.surfaceY + 16) && ElytraBaseFinder.mc.player.isGliding()) {
            this.scanCoverage = 0;
            this.lastSurveyTick = this.ticks;
            this.enter(Phase.SURVEY);
            return;
        }
        if (this.phaseTicks > 900 || this.phaseTicks > 100 && ElytraBaseFinder.mc.player.horizontalCollision) {
            this.stop("Cannot safely exit the shaft.", true);
        }
    }

    private void survey() {
        if (this.landing == null || this.target == null) {
            this.enter(Phase.CRUISE);
            return;
        }
        double radius = Math.min(64.0, (double)this.areaRadius.getValue().intValue() * 16.0);
        int index = Math.min(this.scanCoverage, 3);
        Vec3d waypoint = this.landing.add(index == 0 ? radius : (index == 2 ? -radius : 0.0), 0.0, index == 1 ? radius : (index == 3 ? -radius : 0.0));
        AirRoute route = this.airRoute(waypoint);
        if (route == null) {
            this.stop("Survey route reaches unloaded terrain.", true);
            return;
        }
        double surveyPitch = ElytraBaseFinder.mc.player.getY() < route.clearY() ? -30.0 : 3.0;
        this.course(route.waypoint(), surveyPitch);
        if (this.obstacleAhead()) {
            this.course(route.waypoint(), -38.0);
        }
        this.fly();
        if (ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), waypoint) < 16.0 && this.ticks - this.lastSurveyTick > 40L) {
            ++this.scanCoverage;
            this.lastSurveyTick = this.ticks;
        }
        if (this.scanCoverage >= 4) {
            try {
                ElytraFindEvidence.capture(ElytraBaseFinder.mc.world, BlockPos.ofFloored(this.landing), ElytraBaseFinder.mc.runDirectory.toPath().resolve("frost-reports"), this.worldKey, "surveyed-no-base", "Negative survey; hidden bases remain possible");
            }
            catch (Exception ex) {
                this.tell("Could not capture survey evidence: " + ex.getMessage());
            }
            this.remember("surveyed-no-base");
            if (!this.isEnabled()) {
                return;
            }
            this.tell("Flagged area surveyed without a base; continuing.");
            this.target = null;
            this.landing = null;
            this.searchOrigin = ElytraBaseFinder.mc.player.getEntityPos();
            this.enter(Phase.CRUISE);
        } else if (this.phaseTicks > 1800) {
            this.stop("Survey stalled; area has not been marked complete.", true);
        }
    }

    private void fly() {
        if (this.rocketCount() == 0) {
            this.stop("No safe rockets available.", true);
            return;
        }
        if (ElytraBaseFinder.mc.player.isGliding()) {
            int slot;
            boolean controlledDescent;
            PvpInputManager.release("elytra-base-finder#jump");
            if (this.movementTarget != null && this.lookError() < 55.0) {
                this.hold(ElytraBaseFinder.mc.options.forwardKey, "forward");
            } else {
                PvpInputManager.release("elytra-base-finder#forward");
            }
            controlledDescent = this.phase == Phase.DESCEND && this.landing != null && ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), this.landing) < 48.0;
            if (!controlledDescent && this.lookError() < 15.0 && this.boostCooldown == 0 && (ElytraBaseFinder.mc.player.getVelocity().length() < 1.1 || this.isClimbingCourse() && ElytraBaseFinder.mc.player.getVelocity().y < 0.3) && (slot = this.hotbarItem(Items.FIREWORK_ROCKET)) >= 0 && this.select(slot)) {
                PvpInputManager.tapMouse("elytra-base-finder#use", PvpInputManager.MouseButton.USE);
                this.boostCooldown = 35;
            }
        } else {
            if (this.phaseTicks % 8 == 0) {
                PvpInputManager.tapKey("elytra-base-finder#jump", ElytraBaseFinder.mc.options.jumpKey, 1);
            }
            if (this.phaseTicks > 160 && ElytraBaseFinder.mc.player.isOnGround() && this.phase != Phase.REPOSITION) {
                this.stop("Elytra takeoff failed.", true);
            }
        }
    }

    private void checkPlayers() {
        Entity nearest = null;
        double closest = Double.MAX_VALUE;
        for (PlayerEntity playerEntity : ElytraBaseFinder.mc.world.getPlayers()) {
            double d;
            if (playerEntity == ElytraBaseFinder.mc.player || playerEntity.isRemoved() || playerEntity.isSpectator() || !((d = ElytraBaseFinder.mc.player.squaredDistanceTo(playerEntity)) < closest)) continue;
            closest = d;
            nearest = playerEntity;
        }
        if (nearest == null) {
            return;
        }
        boolean overworld = ElytraBaseFinder.mc.world.getRegistryKey().getValue().getPath().equals("overworld");
        if (overworld && nearest.getY() < 0.0) {
            this.stop("Player found below Y 0: " + ((PlayerEntity)nearest).getName().getString(), true);
            return;
        }
        if (ElytraSearchHistory.closeThreat(closest, 32)) {
            this.stop("Player too close: " + ((PlayerEntity)nearest).getName().getString(), true);
            return;
        }
        if (ElytraSearchHistory.closeThreat(closest, 96)) {
            if (this.phase == Phase.DIG || this.phase == Phase.ASCEND || this.phase == Phase.RELOG || this.phase == Phase.WAIT_WORLD) {
                this.stop("Player nearby while underground; disconnecting.", true);
                return;
            }
            if (this.phase == Phase.FLEE) {
                return;
            }
            Vec3d vec3d = ElytraBaseFinder.mc.player.getEntityPos().subtract(nearest.getEntityPos());
            if (vec3d.horizontalLengthSquared() < 0.01) {
                this.stop("Player directly above or below.", true);
                return;
            }
            this.auction.cancel();
            if (ElytraBaseFinder.mc.currentScreen != null) {
                mc.setScreen(null);
            }
            this.restoreRepairItem();
            this.fleeTarget = ElytraBaseFinder.mc.player.getEntityPos().add(new Vec3d(vec3d.x, 0.0, vec3d.z).normalize().multiply(160.0));
            this.target = null;
            this.landing = null;
            this.enter(Phase.FLEE);
            this.tell("Flying away from nearby player.");
        }
    }

    private void flee() {
        if (this.fleeTarget == null) {
            this.stop("Missing escape route.", true);
            return;
        }
        AirRoute route = this.airRoute(this.fleeTarget);
        if (route == null) {
            this.stop("Escape route reaches unloaded terrain.", true);
            return;
        }
        this.course(route.waypoint(), ElytraBaseFinder.mc.player.getY() < route.clearY() ? -35.0 : -12.0);
        if (this.obstacleAhead()) {
            this.course(route.waypoint(), -40.0);
        }
        this.fly();
        if (this.phaseTicks > 100 && ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), this.fleeTarget) < 20.0) {
            this.searchOrigin = ElytraBaseFinder.mc.player.getEntityPos();
            this.enter(Phase.CRUISE);
        }
        if (this.phaseTicks > 600) {
            this.stop("Could not clear nearby players.", true);
        }
    }

    private void scan() {
        int radius = Math.min(this.areaRadius.getValue(), ElytraBaseFinder.mc.options.getViewDistance().getValue());
        int width = radius * 2 + 1;
        int total = width * width;
        ChunkPos centre = ElytraBaseFinder.mc.player.getChunkPos();
        this.storage.keySet().removeIf(k -> Math.abs(new ChunkPos((long)k.longValue()).x - centre.x) > radius || Math.abs(new ChunkPos((long)k.longValue()).z - centre.z) > radius);
        for (int budget = 0; budget < 4; ++budget) {
            int i = this.scanCursor++ % total;
            int x = centre.x + i % width - radius;
            int z = centre.z + i / width - radius;
            WorldChunk chunk = ElytraBaseFinder.mc.world.getChunkManager().getWorldChunk(x, z, false);
            long key = ChunkPos.toLong(x, z);
            if (chunk == null) {
                this.storage.remove(key);
                continue;
            }
            HashSet<BlockPos> blocks = new HashSet<BlockPos>();
            for (BlockEntity entity : chunk.getBlockEntities().values()) {
                String id = Registries.BLOCK_ENTITY_TYPE.getId(entity.getType()).toString();
                if (id.equals("minecraft:mob_spawner")) {
                    this.found("spawner", entity.getPos());
                    return;
                }
                if (!STORAGE.contains(id)) continue;
                blocks.add(entity.getPos().toImmutable());
            }
            this.storage.put(key, blocks);
            for (BlockPos anchor : blocks) {
                long count = this.storage.values().stream().flatMap(Collection::stream).filter(p -> p.getSquaredDistance(anchor) <= 1024.0 && this.liveStorage((BlockPos)p)).count();
                if (count < (long)this.storageLimit.getValue().intValue()) continue;
                this.found(count + " nearby storage blocks", anchor);
                return;
            }
        }
    }

    private boolean liveStorage(BlockPos pos) {
        if (!ElytraBaseFinder.mc.world.isChunkLoaded(pos)) {
            return false;
        }
        BlockEntity entity = ElytraBaseFinder.mc.world.getBlockEntity(pos);
        return entity != null && STORAGE.contains(Registries.BLOCK_ENTITY_TYPE.getId(entity.getType()).toString());
    }

    private void found(String what, BlockPos at) {
        String assessment = this.raidAssessment(at);
        if (this.target != null) {
            this.remember("found:" + what);
        }
        try {
            Path dir = ElytraBaseFinder.mc.runDirectory.toPath().resolve("frost-reports");
            Files.createDirectories(dir, new FileAttribute[0]);
            String line = String.valueOf(Instant.now()) + "\t" + this.worldKey + "\t" + what + "\t" + at.toShortString() + "\t" + assessment + "\n";
            Files.writeString(dir.resolve("elytra-base-finder.txt"), (CharSequence)line, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            ElytraFindEvidence.capture(ElytraBaseFinder.mc.world, at, dir, this.worldKey, what, assessment);
        }
        catch (Exception ex) {
            this.tell("Report error: " + ex.getMessage());
        }
        this.stop("Found " + what + " at " + at.toShortString() + ". " + assessment, true);
    }

    private String raidAssessment(BlockPos at) {
        int remnants = 0;
        int exposed = 0;
        for (BlockPos p : BlockPos.iterate(at.add(-8, -4, -8), at.add(8, 4, 8))) {
            BlockState state;
            if (!ElytraBaseFinder.mc.world.isChunkLoaded(p) || !(state = ElytraBaseFinder.mc.world.getBlockState(p)).isOf(Blocks.OBSIDIAN) && !state.isOf(Blocks.CRYING_OBSIDIAN) && !state.isOf(Blocks.RESPAWN_ANCHOR)) continue;
            ++remnants;
            if (!ElytraBaseFinder.mc.world.getBlockState(p.up()).isAir() || !ElytraBaseFinder.mc.world.getBlockState(p.north()).isAir() || !ElytraBaseFinder.mc.world.getBlockState(p.south()).isAir()) continue;
            ++exposed;
        }
        return remnants >= 8 && exposed >= 6 ? "Possibly damaged/raided (weak terrain heuristic); explosion source unknown." : "Raid status unknown; intact storage does not establish occupancy.";
    }

    private void remember(String outcome) {
        if (this.target == null) {
            return;
        }
        this.history.put(this.worldKey, this.target.x, this.target.z, outcome);
        try {
            this.history.save(this.historyPath());
        }
        catch (Exception ex) {
            this.stop("Cannot save visit history: " + ex.getMessage(), true);
        }
    }

    private Path historyPath() {
        return ElytraBaseFinder.mc.runDirectory.toPath().resolve("frost-reports/elytra-search-history.tsv");
    }

    private void abandon(String why) {
        this.tell(why);
        if (ElytraBaseFinder.mc.player.getY() < (double)this.surfaceY) {
            this.enter(Phase.ASCEND);
        } else {
            this.target = null;
            this.landing = null;
            this.enter(Phase.CRUISE);
        }
    }

    private boolean equipmentSafe() {
        ItemStack elytra = ElytraBaseFinder.mc.player.getEquippedStack(EquipmentSlot.CHEST);
        if (!elytra.isOf(Items.ELYTRA) || ElytraBaseFinder.remaining(elytra) <= 5.0) {
            this.stop("Equip a usable elytra (more than 5% durability).", true);
            return false;
        }
        return true;
    }

    private static double remaining(ItemStack stack) {
        return stack.isDamageable() ? 100.0 * (double)(stack.getMaxDamage() - stack.getDamage()) / (double)stack.getMaxDamage() : 100.0;
    }

    private boolean repairNeeded() {
        for (int i = 0; i < ElytraBaseFinder.mc.player.getInventory().size(); ++i) {
            ItemStack s = ElytraBaseFinder.mc.player.getInventory().getStack(i);
            if (!s.isDamageable() || !(ElytraBaseFinder.remaining(s) < 25.0)) continue;
            return true;
        }
        return false;
    }

    private boolean beginMend() {
        if (ElytraBaseFinder.mc.player.currentScreenHandler != ElytraBaseFinder.mc.player.playerScreenHandler) {
            return false;
        }
        int inventorySlot = -1;
        for (int i = 0; i < ElytraBaseFinder.mc.player.getInventory().size(); ++i) {
            ItemStack s = ElytraBaseFinder.mc.player.getInventory().getStack(i);
            if (!s.isDamageable() || !(ElytraBaseFinder.remaining(s) < 25.0)) continue;
            if (!s.getEnchantments().getEnchantments().stream().anyMatch(e -> e.matchesKey(Enchantments.MENDING))) {
                this.stop("Low-durability item lacks Mending: " + s.getName().getString(), true);
                return false;
            }
            inventorySlot = i;
            break;
        }
        if (inventorySlot < 0) {
            return false;
        }
        if (this.itemCount(Items.EXPERIENCE_BOTTLE) == 0) {
            this.beginShop(Items.EXPERIENCE_BOTTLE, 64);
            return false;
        }
        this.resume = this.phase;
        this.repairSlot = inventorySlot < 36 ? inventorySlot : -1;
        this.repairItem = ElytraBaseFinder.mc.player.getInventory().getStack(inventorySlot).getItem();
        if (this.repairSlot >= 0) {
            this.swapOffhand(this.repairSlot);
            this.inventoryWait = 5;
        }
        this.repairDamage = this.totalDamage();
        this.repairProgress = 0;
        this.enter(Phase.MEND);
        return true;
    }

    private void mend() {
        boolean repaired;
        this.lookAt(ElytraBaseFinder.mc.player.getEyePos().add(0.0, -4.0, 0.0));
        if (!ElytraBaseFinder.mc.player.isOnGround()) {
            this.stop("Lost footing during repair.", true);
            return;
        }
        if (this.inventoryWait > 0) {
            return;
        }
        if (this.repairSlot >= 0 && !ElytraBaseFinder.mc.player.getOffHandStack().isOf(this.repairItem)) {
            this.repairSlot = -1;
            this.stop("Repair item moved unexpectedly; check inventory.", true);
            return;
        }
        int damage = this.totalDamage();
        if (damage < this.repairDamage) {
            this.repairDamage = damage;
            this.repairProgress = this.phaseTicks;
        }
        repaired = this.repairSlot >= 0
                ? ElytraBaseFinder.remaining(ElytraBaseFinder.mc.player.getOffHandStack()) >= 90.0
                : this.repairTargetRepaired();
        if (!this.isEnabled()) {
            return;
        }
        if (repaired) {
            this.restoreRepairItem();
            this.enter(this.resume);
            return;
        }
        if (this.phaseTicks - this.repairProgress > 200 || this.phaseTicks > 2400) {
            this.stop("Mending made no progress or timed out.", true);
            return;
        }
        if (this.itemCount(Items.EXPERIENCE_BOTTLE) == 0) {
            this.restoreRepairItem();
            this.enter(this.resume);
            return;
        }
        int xp = this.hotbarItem(Items.EXPERIENCE_BOTTLE);
        if (xp >= 0 && this.select(xp) && this.lookError() < 5.0 && this.phaseTicks % 5 == 0) {
            PvpInputManager.tapMouse("elytra-base-finder#xp", PvpInputManager.MouseButton.USE);
        }
    }

    private int totalDamage() {
        int damage = 0;
        for (int i = 0; i < ElytraBaseFinder.mc.player.getInventory().size(); ++i) {
            damage += ElytraBaseFinder.mc.player.getInventory().getStack(i).getDamage();
        }
        return damage;
    }

    private boolean repairTargetRepaired() {
        for (EquipmentSlot slot : List.of(EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.OFFHAND)) {
            ItemStack item = ElytraBaseFinder.mc.player.getEquippedStack(slot);
            if (!item.isOf(this.repairItem)) continue;
            return ElytraBaseFinder.remaining(item) >= 90.0;
        }
        this.stop("Equipped repair item was moved.", true);
        return false;
    }

    private void swapOffhand(int inventorySlot) {
        ElytraBaseFinder.mc.interactionManager.clickSlot(ElytraBaseFinder.mc.player.playerScreenHandler.syncId, inventorySlot < 9 ? 36 + inventorySlot : inventorySlot, 40, SlotActionType.SWAP, ElytraBaseFinder.mc.player);
    }

    private void restoreRepairItem() {
        if (this.repairSlot >= 0 && ElytraBaseFinder.mc.player != null && ElytraBaseFinder.mc.interactionManager != null && ElytraBaseFinder.mc.player.currentScreenHandler == ElytraBaseFinder.mc.player.playerScreenHandler && ElytraBaseFinder.mc.player.getOffHandStack().isOf(this.repairItem)) {
            this.swapOffhand(this.repairSlot);
        }
        this.repairSlot = -1;
    }

    private void beginShop(Item item, int amount) {
        if (this.fireworkBudget.getValue() <= this.spent.doubleValue()) {
            this.stop("Supply budget exhausted.", true);
            return;
        }
        if (!ElytraBaseFinder.mc.player.isOnGround() || ElytraBaseFinder.mc.player.currentScreenHandler != ElytraBaseFinder.mc.player.playerScreenHandler) {
            this.stop("Cannot shop safely here.", true);
            return;
        }
        this.shopItem = item;
        this.shopBefore = this.itemCount(item);
        this.resume = this.phase;
        LinkedHashMap<Item, Integer> batch = new LinkedHashMap<Item, Integer>();
        batch.put(item, amount);
        this.auction.begin(batch, true, BigDecimal.valueOf(this.fireworkBudget.getValue()).subtract(this.spent), 60, 20);
        this.enter(Phase.SHOP);
        this.tell("Restocking " + item.getName().getString() + " within the remaining run budget.");
    }

    private void serviceShop() {
        this.auction.tick();
        if (this.auction.awaitingPriceApproval()) {
            this.stop("Auction requires price approval; stopped for manual review.", true);
            return;
        }
        if (this.auction.state() != AuctionSession.State.DONE && this.auction.state() != AuctionSession.State.FAILED) {
            return;
        }
        boolean success = this.auction.state() == AuctionSession.State.DONE && this.itemCount(this.shopItem) > this.shopBefore;
        String failure = this.auction.failure();
        this.spent = this.spent.add(this.auction.spent());
        this.auction.cancel();
        if (!success) {
            this.stop("Supplies did not arrive: " + failure, true);
            return;
        }
        ElytraBaseFinder.mc.player.closeHandledScreen();
        this.enter(this.resume);
    }

    private int rocketCount() {
        int n = 0;
        for (int i = 0; i < 36; ++i) {
            ItemStack s = ElytraBaseFinder.mc.player.getInventory().getStack(i);
            if (!ElytraBaseFinder.safeRocket(s)) continue;
            n += s.getCount();
        }
        return n;
    }

    private static boolean safeRocket(ItemStack s) {
        if (!s.isOf(Items.FIREWORK_ROCKET)) {
            return false;
        }
        FireworksComponent fireworks = s.get(DataComponentTypes.FIREWORKS);
        return fireworks == null || fireworks.explosions().isEmpty();
    }

    private int itemCount(Item item) {
        if (item == Items.FIREWORK_ROCKET) {
            return this.rocketCount();
        }
        int n = 0;
        for (int i = 0; i < 36; ++i) {
            if (!ElytraBaseFinder.mc.player.getInventory().getStack(i).isOf(item)) continue;
            n += ElytraBaseFinder.mc.player.getInventory().getStack(i).getCount();
        }
        return n;
    }

    private int hotbarItem(Item item) {
        if (this.inventoryWait > 0) {
            return -1;
        }
        for (int i = 0; i < 36; ++i) {
            ItemStack s = ElytraBaseFinder.mc.player.getInventory().getStack(i);
            if (!s.isOf(item) || item == Items.FIREWORK_ROCKET && !ElytraBaseFinder.safeRocket(s)) continue;
            if (i < 9) {
                return i;
            }
            if (ElytraBaseFinder.mc.player.currentScreenHandler != ElytraBaseFinder.mc.player.playerScreenHandler) {
                return -1;
            }
            int destination = this.repairSlot == 8 ? 7 : 8;
            ElytraBaseFinder.mc.interactionManager.clickSlot(ElytraBaseFinder.mc.player.playerScreenHandler.syncId, i, destination, SlotActionType.SWAP, ElytraBaseFinder.mc.player);
            this.inventoryWait = 5;
            return -1;
        }
        return -1;
    }

    private int bestTool(BlockState state) {
        int slot = -1;
        float best = 1.0f;
        for (int i = 0; i < 9; ++i) {
            float speed;
            ItemStack s = ElytraBaseFinder.mc.player.getInventory().getStack(i);
            if (ElytraBaseFinder.remaining(s) <= 10.0 || !((speed = s.getMiningSpeedMultiplier(state)) > best)) continue;
            best = speed;
            slot = i;
        }
        return slot;
    }

    private boolean select(int slot) {
        if (ElytraBaseFinder.mc.player.getInventory().getSelectedSlot() == slot) {
            return true;
        }
        PvpInputManager.tapHotbarSlot("elytra-base-finder#slot", slot);
        return false;
    }

    private int surface(int x, int z) {
        WorldChunk c = ElytraBaseFinder.mc.world.getChunkManager().getWorldChunk(x >> 4, z >> 4, false);
        return c == null ? Integer.MIN_VALUE : c.sampleHeightmap(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x & 0xF, z & 0xF) + 1;
    }

    private Vec3d safeSurface(int x, int z) {
        int y = this.surface(x, z);
        if (y == Integer.MIN_VALUE) {
            return null;
        }
        BlockPos pos = new BlockPos(x, y, z);
        return this.safeLandingSite(pos) ? Vec3d.ofBottomCenter(pos) : null;
    }

    private Vec3d safeSurfaceInTarget(ChunkPos chunk) {
        int centreX = chunk.getStartX() + 8;
        int centreZ = chunk.getStartZ() + 8;
        Vec3d best = null;
        double bestScore = Double.NEGATIVE_INFINITY;
        for (int x = chunk.getStartX(); x <= chunk.getEndX(); ++x) {
            for (int z = chunk.getStartZ(); z <= chunk.getEndZ(); ++z) {
                BlockPos feet;
                int clearance;
                double score;
                Vec3d candidate = this.safeSurface(x, z);
                if (candidate == null || this.rejectedLandingColumns.contains(BlockPos.ofFloored(candidate).asLong()) || !((score = (double)((clearance = this.landingClearance(feet = BlockPos.ofFloored(candidate))) * 48) - Math.hypot(x - centreX, z - centreZ) * 3.0 - ElytraBaseFinder.horizontal(ElytraBaseFinder.mc.player.getEntityPos(), candidate) * 0.025) > bestScore)) continue;
                bestScore = score;
                best = candidate;
            }
        }
        return best;
    }

    private int landingClearance(BlockPos centre) {
        int clear = 0;
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                if (!this.safeFeet(centre.add(dx, 0, dz))) continue;
                ++clear;
            }
        }
        return clear;
    }

    private boolean safeLandingSite(BlockPos pos) {
        if (!this.safeFeet(pos) || !this.safeDig(pos.down())) {
            return false;
        }
        for (int up = 2; up <= 4; ++up) {
            BlockPos check = pos.up(up);
            if (ElytraBaseFinder.mc.world.getFluidState(check).isEmpty() && ElytraBaseFinder.mc.world.getBlockState(check).getCollisionShape(ElytraBaseFinder.mc.world, check).isEmpty()) continue;
            return false;
        }
        return this.landingClearance(pos) >= 5;
    }

    private boolean safeFeet(BlockPos pos) {
        BlockPos floor = pos.down();
        if (!(ElytraBaseFinder.mc.world.isChunkLoaded(floor) && ElytraBaseFinder.mc.world.getFluidState(floor).isEmpty() && !ElytraBaseFinder.mc.world.getBlockState(floor).getCollisionShape(ElytraBaseFinder.mc.world, floor).isEmpty() && ElytraBaseFinder.mc.world.getBlockState(pos).getCollisionShape(ElytraBaseFinder.mc.world, pos).isEmpty() && ElytraBaseFinder.mc.world.getBlockState(pos.up()).getCollisionShape(ElytraBaseFinder.mc.world, pos.up()).isEmpty() && ElytraBaseFinder.mc.world.getFluidState(pos).isEmpty())) {
            return false;
        }
        BlockState state = ElytraBaseFinder.mc.world.getBlockState(floor);
        return !state.isOf(Blocks.MAGMA_BLOCK) && !state.isOf(Blocks.CAMPFIRE) && !state.isOf(Blocks.CACTUS);
    }

    private boolean safeDig(BlockPos below) {
        BlockState s = ElytraBaseFinder.mc.world.getBlockState(below);
        if (s.getHardness(ElytraBaseFinder.mc.world, below) < 0.0f || s.hasBlockEntity() || s.isOf(Blocks.GRAVEL) || s.isOf(Blocks.SAND)) {
            return false;
        }
        for (BlockPos p : BlockPos.iterate(below.add(-1, -2, -1), below.add(1, 0, 1))) {
            if (ElytraBaseFinder.mc.world.getFluidState(p).isEmpty()) continue;
            return false;
        }
        for (int depth = 1; depth <= 4; ++depth) {
            if (ElytraBaseFinder.mc.world.getBlockState(below.down(depth)).isAir()) continue;
            return true;
        }
        return false;
    }

    private void recoverLanding(String reason) {
        Vec3d replacement;
        this.release();
        if (this.landing != null) {
            this.rejectedLandingColumns.add(BlockPos.ofFloored(this.landing).asLong());
        }
        if (this.target != null && this.landingRetries++ < 8 && (replacement = this.safeSurfaceInTarget(this.target)) != null) {
            this.landing = replacement;
            this.surfaceY = (int)replacement.y;
            this.tell(reason + " Rerouting to a clear pad in the same flagged chunk.");
            if (ElytraBaseFinder.mc.player.isOnGround()) {
                this.enter(Phase.REPOSITION);
            } else {
                this.enter(Phase.DESCEND);
            }
            return;
        }
        if (this.target != null) {
            this.remember("no-safe-landing");
        }
        this.target = null;
        this.landing = null;
        this.rejectedLandingColumns.clear();
        if (ElytraBaseFinder.mc.player.isGliding()) {
            this.searchOrigin = ElytraBaseFinder.mc.player.getEntityPos();
            this.tell(reason + " No safe pad remained in this chunk; continuing the search.");
            this.enter(Phase.CRUISE);
        } else {
            this.stop(reason + " No safe alternate landing was available; stopped without disconnecting.", false);
        }
    }

    private AirRoute airRoute(Vec3d destination) {
        if (destination == null) {
            return null;
        }
        Vec3d start = ElytraBaseFinder.mc.player.getEntityPos();
        Vec3d flat = destination.subtract(start).multiply(1.0, 0.0, 1.0);
        double distance = Math.sqrt(flat.horizontalLengthSquared());
        if (distance < 0.25) {
            return new AirRoute(destination, start.y, false);
        }
        Vec3d forward = flat.normalize();
        double span = Math.min(64.0, distance);
        Vec3d directPoint = new Vec3d(start.x + forward.x * span, destination.y, start.z + forward.z * span);
        AirCorridor direct = this.airCorridor(start, directPoint);
        if (!direct.loaded()) {
            return null;
        }
        Vec3d waypoint = directPoint;
        AirCorridor selected = direct;
        boolean detouring = false;
        if (direct.water()) {
            Vec3d side = new Vec3d(-forward.z, 0.0, forward.x);
            double[] offsets = new double[]{Math.min(24.0, Math.max(12.0, span * 0.42)), Math.min(48.0, Math.max(24.0, span * 0.8))};
            boolean dry = false;
            for (double offset : offsets) {
                for (double direction : new double[]{-1.0, 1.0}) {
                    double selectedScore;
                    double candidateScore;
                    Vec3d candidatePoint = directPoint.add(side.multiply(offset * direction));
                    AirCorridor candidate = this.airCorridor(start, candidatePoint);
                    if (!candidate.loaded() || candidate.water() || !((candidateScore = candidate.highest()) + 1.0 < (selectedScore = (double)(selected.water() ? 100000 : 0) + selected.highest()))) continue;
                    waypoint = candidatePoint;
                    selected = candidate;
                    detouring = true;
                    dry = true;
                }
                if (dry) break;
            }
            if (!dry) {
                for (double direction : new double[]{-1.0, 1.0}) {
                    double selectedScore;
                    double candidateScore;
                    Vec3d candidatePoint = directPoint.add(side.multiply(offsets[1] * direction));
                    AirCorridor candidate = this.airCorridor(start, candidatePoint);
                    if (!candidate.loaded() || !((candidateScore = (double)(candidate.water() ? 100000 : 0) + candidate.highest()) + 1.0 < (selectedScore = (double)(selected.water() ? 100000 : 0) + selected.highest()))) continue;
                    waypoint = candidatePoint;
                    selected = candidate;
                    detouring = true;
                }
            }
        }
        double clearY = selected.highest() + 28.0;
        return new AirRoute(waypoint, clearY, detouring);
    }

    private AirCorridor airCorridor(Vec3d from, Vec3d to) {
        double span = ElytraBaseFinder.horizontal(from, to);
        int steps = Math.max(1, Math.min(17, (int)Math.ceil(span / 4.0)));
        double highest = Double.NEGATIVE_INFINITY;
        boolean water = false;
        block0: for (int step = 1; step <= steps; ++step) {
            int z;
            Vec3d point = from.lerp(to, (double)step / (double)steps);
            int x = (int)Math.floor(point.x);
            int y = this.surface(x, z = (int)Math.floor(point.z));
            if (y == Integer.MIN_VALUE) {
                return new AirCorridor(false, 0.0, false);
            }
            highest = Math.max(highest, (double)y);
            for (int depth = 1; depth <= 3; ++depth) {
                if (ElytraBaseFinder.mc.world.getFluidState(new BlockPos(x, y - depth, z)).isEmpty()) continue;
                water = true;
                continue block0;
            }
        }
        return new AirCorridor(true, highest, water);
    }

    private void cacheGroundPath() {
        List<BlockPos> nodes = this.groundMovement.routeSnapshot();
        Vec3d goal = this.groundMovement.routeGoal();
        if (nodes.isEmpty() && goal == null) {
            this.groundPath = List.of();
            return;
        }
        ArrayList<Vec3d> points = new ArrayList<Vec3d>(nodes.size() + 2);
        points.add(ElytraBaseFinder.mc.player.getEntityPos().add(0.0, 0.06, 0.0));
        for (BlockPos node : nodes) {
            points.add(this.groundMovement.routePoint(node).add(0.0, 0.06, 0.0));
        }
        if (goal != null && (points.isEmpty() || ((Vec3d)points.getLast()).squaredDistanceTo(goal) > 0.0025)) {
            points.add(goal.add(0.0, 0.06, 0.0));
        }
        this.groundPath = List.copyOf(points);
    }

    private boolean obstacleAhead() {
        Vec3d v = this.courseDirection();
        for (int n = 4; n <= 24; n += 4) {
            BlockPos p = BlockPos.ofFloored(ElytraBaseFinder.mc.player.getEyePos().add(v.multiply(n)));
            if (ElytraBaseFinder.mc.world.getBlockState(p).getCollisionShape(ElytraBaseFinder.mc.world, p).isEmpty()) continue;
            return true;
        }
        return false;
    }

    private void course(Vec3d destination, double targetPitch) {
        this.movementTarget = destination;
        Vec3d flat = destination.subtract(ElytraBaseFinder.mc.player.getEntityPos());
        flat = new Vec3d(flat.x, 0.0, flat.z);
        if (flat.horizontalLengthSquared() < 1.0E-6) {
            Vec3d view = ElytraBaseFinder.mc.player.getRotationVec(1.0f);
            flat = new Vec3d(view.x, 0.0, view.z);
        }
        if (flat.horizontalLengthSquared() < 1.0E-6) {
            flat = new Vec3d(0.0, 0.0, 1.0);
        }
        flat = flat.normalize();
        double radians = Math.toRadians(Math.clamp(targetPitch, -89.5, 89.5));
        double distance = 32.0;
        this.lookTarget = ElytraBaseFinder.mc.player.getEyePos().add(flat.x * Math.cos(radians) * distance, -Math.sin(radians) * distance, flat.z * Math.cos(radians) * distance);
        this.planFlightPath(destination, targetPitch);
    }

    private void planFlightPath(Vec3d destination, double targetPitch) {
        this.flightPath.clear();
        Vec3d start = ElytraBaseFinder.mc.player.getEntityPos().add(0.0, 0.15, 0.0);
        this.flightPath.add(start);
        if (this.phase == Phase.DESCEND && this.landing != null) {
            double distance = ElytraBaseFinder.horizontal(start, this.landing);
            if (distance > 18.0) {
                double fraction = Math.min(0.72, Math.max(0.35, 18.0 / distance));
                Vec3d horizontalGuide = start.lerp(this.landing, fraction);
                this.flightPath.add(new Vec3d(horizontalGuide.x, Math.max(this.landing.y + 8.0, horizontalGuide.y - 6.0), horizontalGuide.z));
            }
            this.flightPath.add(this.landing.add(0.0, 0.15, 0.0));
            return;
        }
        double guideY = targetPitch < 0.0 ? start.y + Math.max(10.0, Math.min(34.0, -targetPitch * 0.75)) : start.y;
        Vec3d guide = new Vec3d(destination.x, Math.max(destination.y, guideY), destination.z);
        if (ElytraBaseFinder.horizontal(start, guide) > 8.0 || Math.abs(start.y - guide.y) > 4.0) {
            this.flightPath.add(guide);
        }
        if (guide.squaredDistanceTo(destination) > 1.0) {
            this.flightPath.add(destination.add(0.0, 0.15, 0.0));
        }
    }

    private void lookAt(Vec3d point) {
        this.movementTarget = point;
        this.lookTarget = point;
    }

    private Vec3d courseDirection() {
        Vec3d reference;
        Vec3d vec3d = reference = this.movementTarget == null ? null : this.movementTarget.subtract(ElytraBaseFinder.mc.player.getEntityPos());
        if (reference == null || reference.horizontalLengthSquared() < 1.0E-6) {
            Vec3d view = ElytraBaseFinder.mc.player.getRotationVec(1.0f);
            reference = new Vec3d(view.x, 0.0, view.z);
        } else {
            reference = new Vec3d(reference.x, 0.0, reference.z);
        }
        return reference.horizontalLengthSquared() < 1.0E-6 ? new Vec3d(0.0, 0.0, 1.0) : reference.normalize();
    }

    private double lookError() {
        if (this.lookTarget == null) {
            return Double.POSITIVE_INFINITY;
        }
        PlacementLook expected = PlacementLook.at(ElytraBaseFinder.mc.player.getEyePos(), this.lookTarget);
        if (expected == null) {
            return Double.POSITIVE_INFINITY;
        }
        return Math.hypot(SmoothRotation.wrap(expected.yaw() - ElytraBaseFinder.mc.player.getYaw()), expected.pitch() - ElytraBaseFinder.mc.player.getPitch());
    }

    private boolean isClimbingCourse() {
        return this.lookTarget != null && this.lookTarget.y > ElytraBaseFinder.mc.player.getEyeY() + 1.0;
    }

    private boolean lookingAt(BlockPos expected) {
        BlockHitResult crosshair;
        HitResult hitResult;
        BlockHitResult visible;
        if (this.lookTarget == null) {
            return false;
        }
        BlockHitResult ray = ElytraBaseFinder.mc.world.raycast(new RaycastContext(ElytraBaseFinder.mc.player.getEyePos(), this.lookTarget, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, ElytraBaseFinder.mc.player));
        return ray instanceof BlockHitResult && (visible = ray).getBlockPos().equals(expected) && (hitResult = ElytraBaseFinder.mc.crosshairTarget) instanceof BlockHitResult && (crosshair = (BlockHitResult)hitResult).getBlockPos().equals(expected);
    }

    private static double horizontal(Vec3d a, Vec3d b) {
        return Math.hypot(a.x - b.x, a.z - b.z);
    }

    private static boolean onDonut() {
        return mc.getCurrentServerEntry() != null && ElytraSearchHistory.allowedHost(ElytraBaseFinder.mc.getCurrentServerEntry().address);
    }

    private String currentWorld() {
        return ElytraBaseFinder.mc.getCurrentServerEntry().address.toLowerCase(Locale.ROOT) + "|" + String.valueOf(ElytraBaseFinder.mc.world.getRegistryKey().getValue());
    }

    private void hold(KeyBinding key, String name) {
        PvpInputManager.holdKey("elytra-base-finder#" + name, key);
    }

    private void release() {
        PvpInputManager.release(OWNER);
        this.groundMovement.release();
    }

    private void stop(String reason, boolean disconnect) {
        this.status = reason;
        this.tell(reason);
        this.setEnabled(false);
        if (disconnect) {
            ClientModuleTools.disconnect("Elytra Base Finder: " + reason);
        }
    }

    private void tell(String message) {
        this.status = message;
        if (this.chatStatus.getValue().booleanValue() && ElytraBaseFinder.mc.player != null) {
            ElytraBaseFinder.mc.player.sendMessage(Text.literal("[Elytra Base Finder] " + message), false);
        }
    }

    private static enum Phase {
        CRUISE,
        DESCEND,
        REPOSITION,
        ALIGN,
        DIG,
        RELOG,
        WAIT_WORLD,
        ASCEND,
        SURVEY,
        FLEE,
        MEND,
        SHOP;

    }

    private record AirRoute(Vec3d waypoint, double clearY, boolean detouring) {
    }

    private record AirCorridor(boolean loaded, double highest, boolean water) {
    }
}
