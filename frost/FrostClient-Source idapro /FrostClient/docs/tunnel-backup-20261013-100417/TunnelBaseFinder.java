package com.zenya.module.modules.misc;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.common.ClientModuleTools;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.InventoryUtils;
import com.zenya.utils.PvpInputManager;
import java.awt.Color;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Set;
import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.Registries;
import net.minecraft.world.RaycastContext;

/** Conservative two-high tunnel navigator. It never deliberately enters fluids or large openings. */
public final class TunnelBaseFinder extends Module {
    private static final String MINING_INPUT_OWNER = "tunnel-base-finder";
    private static volatile boolean forceForwardInput;
    private final Setting<Integer> minY = new Setting<>("Min Y", -60, -64, 319);
    private final Setting<Integer> maxY = new Setting<>("Max Y", 0, -64, 319);
    private final Setting<Integer> storageThreshold = new Setting<>("Storage Threshold", 8, 1, 500);
    private final Setting<Integer> hazardRange = new Setting<>("Hazard Scan", 7, 3, 14);
    private final Setting<Boolean> autoPickaxe = new Setting<>("Auto Pickaxe", true);
    private final Setting<Boolean> autoMend = new Setting<>("Auto Mend Pickaxe", true);
    private final Setting<Float> turnSpeed = new Setting<>("Turn Speed", 4.0f, 0.5f, 12.0f);
    private final Setting<Boolean> humanizedMining = new Setting<>("Humanized Mining", true);
    private final Setting<Boolean> leftToRightMining = new Setting<>("Left To Right Mining", true);
    private final Setting<Boolean> blockRotate = new Setting<>("Block Rotate", false);
    private final Setting<Boolean> pearlGlitch = new Setting<>("Pearl Glitch", false);
    private final Setting<Boolean> pearlGlitchV2 = new Setting<>("Pearl Glitch V2", false);
    private final Setting<Boolean> wallDrift = new Setting<>("Occasional Wall Drift", true);
    private final Setting<Boolean> routeLine = new Setting<>("Route Line", true);
    private final Setting<Boolean> dangerZones = new Setting<>("Danger Zone Grid", true);
    private final Setting<Boolean> disconnectOnTotem = new Setting<>("Disconnect On Totem Pop", true);
    private final Setting<Boolean> disconnectOnPlayer = new Setting<>("Disconnect On Player In Chunk", true);
    private final Random random = new Random();
    private final Set<ChunkPos> scannedChunks = new HashSet<>();
    private int direction;
    private int pauseTicks;
    private int decisionCooldown;
    private int habitCooldown;
    private int actionDelay;
    private int savedPickaxeSlot = -1;
    private int savedXpSlot = -1;
    private int pearlSlot = -1;
    private float turnVelocity;
    private float lookNoise;
    private boolean mending;
    private boolean pearlAction;
    private int pearlV1ScheduleTicks;
    private boolean pearlV1ThrowRight;
    private boolean pearlV2Action;
    private int pearlV2MiningTicks;
    private int pearlV2AimTicks;
    private boolean gravelTouched;
    private int stuckTicks;
    private int calculatingTicks;
    private double lastX;
    private double lastZ;
    private int initialDirection;
    private int initialLockTicks;
    private int sessionTicks;
    private boolean navigatingStorage;
    private int storageTargetX;
    private int storageTargetZ;
    private int storageScanCooldown;
    private BlockPos behaviorTarget;
    private boolean waitForCurrentBlock;
    private int wallPushTicks;
    private boolean pushLeft;
    private int routeGraceTicks;
    private int repeatedPlans;
    private int gravelAvoidanceAttempts;
    private int noMiningTicks;
    private int sameBlockMiningTicks;
    private BlockPos watchedMiningBlock;
    private boolean sweepCurrentBlock;
    private float miningSweepOffset;
    private boolean blockRotateActive;
    private int blockRotateStage;
    private int blockRotateStageTicks;
    private int blockRotateCooldown;
    private boolean sideMiningActive;
    private int sideMiningTicks;
    private int sideMiningDecisionTicks;
    private int sideMiningDirection;
    private boolean returningFromPearl;
    private double pearlReturnX;
    private double pearlReturnZ;
    private int pearlReturnTicks;
    private boolean caveDetourActive;
    private int caveDetourDirection;
    private int caveForwardDirection;
    private int caveDetourTicks;
    private boolean found;
    private float neutralMiningPitch;
    private List<DangerCell> dangerCells = List.of();
    private record DangerCell(int x, int z, int severity) {}

    private static final int[][] DIRS = {{0, 1}, {-1, 0}, {0, -1}, {1, 0}};

    public TunnelBaseFinder() {
        super("Tunnel Base Finder", Category.SMPS);
        setDescription("Safely mines one forward block at a time at deep Y levels, avoids lava and caves, and stops when the configured storage threshold is found.");
        addSetting(minY); addSetting(maxY); addSetting(storageThreshold); addSetting(hazardRange); addSetting(autoPickaxe); addSetting(autoMend);
        addSetting(turnSpeed); addSetting(humanizedMining); addSetting(leftToRightMining);
        // Legacy timed detours interrupted held mining and changed camera pitch.
        addSetting(wallDrift); addSetting(routeLine); addSetting(dangerZones); addSetting(disconnectOnTotem); addSetting(disconnectOnPlayer);
    }

    @Override public void onEnable() {
        forceForwardInput = false;
        direction = directionForYaw(mc.player == null ? 0.0f : mc.player.getYaw());
        neutralMiningPitch = 0.0f;
        initialDirection = direction; initialLockTicks = 100;
        sessionTicks = 0; navigatingStorage = false; storageScanCooldown = 0;
        behaviorTarget = null; waitForCurrentBlock = false; wallPushTicks = 0;
        routeGraceTicks = repeatedPlans = gravelAvoidanceAttempts = 0;
        noMiningTicks = sameBlockMiningTicks = 0; watchedMiningBlock = null;
        sweepCurrentBlock = false; miningSweepOffset = 0.0f;
        blockRotateActive = false; blockRotateStage = blockRotateStageTicks = 0;
        blockRotateCooldown = 300 + random.nextInt(900);
        sideMiningActive = false; sideMiningTicks = 0;
        sideMiningDecisionTicks = 80 + random.nextInt(161);
        sideMiningDirection = direction;
        returningFromPearl = false; pearlReturnTicks = 0;
        caveDetourActive = false; caveDetourDirection = caveForwardDirection = direction; caveDetourTicks = 0;
        pauseTicks = decisionCooldown = habitCooldown = actionDelay = 0;
        savedPickaxeSlot = savedXpSlot = pearlSlot = -1;
        mending = pearlAction = pearlV2Action = false;
        pearlV1ScheduleTicks = nextPearlV1Interval();
        pearlV1ThrowRight = random.nextBoolean();
        pearlV2MiningTicks = pearlV2AimTicks = 0;
        turnVelocity = lookNoise = 0.0f;
        gravelTouched = false; stuckTicks = calculatingTicks = 0;
        if (mc.player != null) { lastX = mc.player.getX(); lastZ = mc.player.getZ(); }
        found = false; scannedChunks.clear();
        dangerCells = List.of();
    }

    @Override public void onDisable() { restoreHeldItems(); releaseKeys(); scannedChunks.clear(); }
    @Override public void onWorldChange() { restoreHeldItems(); releaseKeys(); scannedChunks.clear(); found = false; }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.currentScreen != null || found) { releaseKeys(); return; }
        if (disconnectOnPlayer.getValue() && hasPlayerInCurrentChunk()) {
            releaseKeys();
            ClientModuleTools.disconnect("Player nearby");
            return;
        }
        scanStorage();
        if (found) { releaseKeys(); return; }
        ++sessionTicks;
        if (sessionTicks == 1 || sessionTicks % 20 == 0) updateDangerZones();
        int y = mc.player.getBlockY();
        if (y < Math.min(minY.getValue(), maxY.getValue()) || y > Math.max(minY.getValue(), maxY.getValue())) {
            releaseKeys();
            return;
        }
        if (mending) { tickMending(); return; }
        if (pearlV2Action) { tickPearlV2(); return; }
        if (pearlAction) { tickPearl(); return; }
        if (autoMend.getValue() && shouldMend() && beginMending()) { return; }
        if (pauseTicks > 0) { --pauseTicks; releaseKeys(); return; }
        if (calculatingTicks > 0) {
            calculatingTicks = 0;
            {
                int oldDirection = direction;
                direction = smartestEscapeDirection();
                if (direction == oldDirection) ++repeatedPlans; else repeatedPlans = 0;
                if (repeatedPlans >= 3) {
                    direction = bestDifferentDirection(oldDirection);
                    repeatedPlans = 0;
                }
                routeGraceTicks = 50 + random.nextInt(51);
                decisionCooldown = 20 + random.nextInt(45);
                stuckTicks = 0;
            }
        }
        if (autoPickaxe.getValue() && !ensurePickaxe()) {
            releaseKeys(); ClientModuleTools.chat("Tunnel Base Finder", "No pickaxe was found in your hotbar.");
            setEnabled(false); return;
        }
        if (pearlGlitchV2.getValue() && ++pearlV2MiningTicks >= 2400) {
            pearlV2MiningTicks = 0;
            if (beginPearlV2()) return;
        } else if (!pearlGlitchV2.getValue()) {
            pearlV2MiningTicks = 0;
        }
        updateStuckDetector();
        if (stuckTicks >= 38) { calculatingTicks = 1; stuckTicks = 0; }

        if (routeGraceTicks > 0) --routeGraceTicks;
        if (caveDetourActive) {
            if (!isCaveAhead(caveForwardDirection) && score(caveForwardDirection) >= 0) {
                direction = caveForwardDirection;
                caveDetourActive = false;
                decisionCooldown = 35 + random.nextInt(40);
            } else if (++caveDetourTicks > 800) {
                caveDetourActive = false;
                calculatingTicks = 1;
            } else if (isCaveAhead(caveDetourDirection) || score(caveDetourDirection) < 0) {
                caveDetourDirection = chooseCaveDetour(caveForwardDirection);
            }
            direction = caveDetourDirection;
        } else if (routeGraceTicks == 0 && isCaveAhead(direction)) {
            caveForwardDirection = direction;
            caveDetourDirection = chooseCaveDetour(direction);
            caveDetourTicks = 0;
            caveDetourActive = true;
            direction = caveDetourDirection;
            decisionCooldown = 40 + random.nextInt(45);
        }
        if (caveDetourActive) {
            // The detour owns navigation until the original corridor is safe.
            direction = caveDetourDirection;
        } else if (initialLockTicks > 0 && score(initialDirection) >= 0 && !isCaveAhead(initialDirection)) {
            --initialLockTicks;
            direction = initialDirection;
        } else if (returningFromPearl) {
            double dx = pearlReturnX - mc.player.getX();
            double dz = pearlReturnZ - mc.player.getZ();
            if (dx * dx + dz * dz <= 1.6 || --pearlReturnTicks <= 0) {
                returningFromPearl = false;
                decisionCooldown = 0;
            } else {
                direction = directionToward(pearlReturnX, pearlReturnZ);
                decisionCooldown = 20;
            }
        } else if (--decisionCooldown <= 0 || score(direction) < 0) {
            int oldDirection = direction;
            int storageDirection = navigatingStorage ? directionTowardStorage() : -1;
            direction = storageDirection >= 0 && !isCaveAhead(storageDirection) && score(storageDirection) >= 0 ? storageDirection : chooseHumanDirection();
            // Commit to the selected corridor for several seconds. Hazards still
            // interrupt immediately, but ordinary ticks cannot create bot-like zigzags.
            decisionCooldown = 80 + random.nextInt(141);
            if (direction != oldDirection) {
                turnVelocity = 0.18f + random.nextFloat() * 0.55f;
            }
        }
        // The starting-direction preference and detour state must never
        // override a newly revealed fluid or unloaded mining footprint.
        if (score(direction) <= -10000) {
            int safer = smartestEscapeDirection();
            if (score(safer) <= -10000) { releaseKeys(); return; }
            direction = safer;
            caveDetourActive = false;
            decisionCooldown = 30;
        }
        if (--habitCooldown <= 0) {
            habitCooldown = 180 + random.nextInt(1300);
        }
        if (pearlGlitch.getValue() && --pearlV1ScheduleTicks <= 0) {
            pearlV1ScheduleTicks = nextPearlV1Interval();
            pearlV1ThrowRight = random.nextBoolean();
            if (beginPearl()) return;
        }
        if (!blockRotate.getValue()) blockRotateActive = false;
        if (!blockRotateActive && blockRotate.getValue() && --blockRotateCooldown <= 0 && random.nextInt(5) == 0) {
            blockRotateActive = true; blockRotateStage = 0; blockRotateStageTicks = 0;
            behaviorTarget = null;
        }
        if (caveDetourActive) {
            blockRotateActive = false;
            sideMiningActive = false;
            sideMiningTicks = 0;
        } else if (blockRotateActive) {
            sideMiningActive = false;
            sideMiningTicks = 0;
        } else if (sideMiningActive) {
            if (--sideMiningTicks <= 0) {
                sideMiningActive = false;
                sideMiningDecisionTicks = 80 + random.nextInt(161);
                behaviorTarget = null;
            }
        } else if (--sideMiningDecisionTicks <= 0) {
            // At each randomized decision, there is a 40% chance to inspect/mine
            // one side. Left and right are selected with equal probability.
            sideMiningDecisionTicks = 80 + random.nextInt(161);
            if (random.nextInt(100) < 40) {
                sideMiningActive = true;
                sideMiningTicks = 18 + random.nextInt(33);
                sideMiningDirection = (direction + (random.nextBoolean() ? 3 : 1)) & 3;
                behaviorTarget = null;
            }
        }
        // Side inspections interrupt forward mining and can aim at an unsafe
        // wall. Keep the older turn dynamics while committing to one corridor.
        blockRotateActive = false;
        sideMiningActive = false;
        int miningDirection = blockRotateActive
                ? ((blockRotateStage & 1) == 0 ? (direction + 3) & 3 : (direction + 1) & 3)
                : sideMiningActive ? sideMiningDirection : direction;
        BlockPos lowerTarget = blockInDirection(miningDirection, 1, false);
        BlockPos upperTarget = blockInDirection(miningDirection, 1, true);
        boolean lowerClear = mc.world.getBlockState(lowerTarget).isAir();
        boolean upperClear = mc.world.getBlockState(upperTarget).isAir();
        // The server's 3x3 pickaxe clears surrounding blocks from one center
        // hit. Keep the crosshair level and never alternate foot/head targets.
        BlockPos target = upperTarget;
        boolean clear = lowerClear && upperClear;
        miningSweepOffset = 0.0f;
        float targetYaw = miningDirection * 90.0f + miningSweepOffset;
        float current = mc.player.getYaw();
        float delta = wrapDegrees(targetYaw - current);
        float distanceCurve = Math.min(1.0f, Math.abs(delta) / 28.0f);
        float desiredVelocity = Math.min(2.35f, turnSpeed.getValue() * (0.22f + 0.48f * distanceCurve)
                * (0.88f + random.nextFloat() * 0.20f));
        turnVelocity += (desiredVelocity - turnVelocity) * (0.06f + random.nextFloat() * 0.09f);
        turnVelocity *= 0.94f + random.nextFloat() * 0.035f;
        lookNoise = lookNoise * (0.68f + random.nextFloat() * 0.10f)
                + (random.nextFloat() - 0.5f) * (0.025f + distanceCurve * 0.12f);
        float step = Math.min(Math.abs(delta), Math.max(0.035f, turnVelocity + lookNoise));
        float overshootWiggle = Math.abs(delta) < 0.8f ? (random.nextFloat() - 0.5f) * 0.08f : 0.0f;
        mc.player.setYaw(current + Math.copySign(step, delta) + overshootWiggle);
        float targetPitch = neutralMiningPitch;
        mc.player.setPitch(mc.player.getPitch() + (targetPitch - mc.player.getPitch()) * (0.07f + random.nextFloat() * 0.18f));

        // Route scoring already penalizes gravel. Do not stop mining for a
        // second, randomized gravel decision after choosing the corridor.
        if (!isGravel(target)) gravelAvoidanceAttempts = 0;
        if (blockRotateActive && (clear || ++blockRotateStageTicks >= 120)) {
            ++blockRotateStage;
            blockRotateStageTicks = 0;
            behaviorTarget = null;
            if (blockRotateStage >= 4) {
                blockRotateActive = false;
                blockRotateCooldown = 500 + random.nextInt(1800);
            }
            releaseKeys();
            return;
        }
        if (behaviorTarget == null || !behaviorTarget.equals(target)) {
            behaviorTarget = target.toImmutable();
            waitForCurrentBlock = false;
            sweepCurrentBlock = false;
            miningSweepOffset = 0.0f;
            if (humanizedMining.getValue() && random.nextInt(100) < 13) {
                wallPushTicks = 4 + random.nextInt(16);
                pushLeft = random.nextBoolean();
            }
        }
        // Never sneak. Sprint stays enabled, and most blocks are mined while
        // pushing forward; Humanized Mining occasionally waits for one block.
        mc.options.sneakKey.setPressed(false);
        forceForwardInput = true;
        mc.options.sprintKey.setPressed(true);
        mc.player.setSprinting(true);
        mc.options.forwardKey.setPressed(true);
        BlockHitResult vanillaHit = currentLookBlock();
        boolean hasVanillaBlockTarget = vanillaHit != null
                && vanillaHit.getBlockPos().equals(target)
                && !mc.world.getBlockState(target).isAir();
        boolean aligned = Math.abs(wrapDegrees(targetYaw - mc.player.getYaw())) < 7.0f
                && Math.abs(mc.player.getPitch()) < 7.0f;
        boolean holdAttack = aligned && !mc.world.getBlockState(target).isAir()
                && (vanillaHit == null || vanillaHit.getBlockPos().equals(target));
        if (!clear || hasVanillaBlockTarget) {
            if (holdAttack) {
                PvpInputManager.holdMouse(MINING_INPUT_OWNER, PvpInputManager.MouseButton.ATTACK);
            } else {
                PvpInputManager.release(MINING_INPUT_OWNER);
            }
            mc.options.attackKey.setPressed(holdAttack);
            if (!hasVanillaBlockTarget) {
                float yawError = Math.abs(wrapDegrees(targetYaw - mc.player.getYaw()));
                float pitchError = Math.abs(pitchToBlock(target) - mc.player.getPitch());
                if (yawError < 8.0f && pitchError < 8.0f) ++noMiningTicks;
                else noMiningTicks = 0;
                sameBlockMiningTicks = 0; watchedMiningBlock = null;
            } else {
                noMiningTicks = 0;
                BlockPos lookedAt = vanillaHit.getBlockPos();
                if (watchedMiningBlock != null && watchedMiningBlock.equals(lookedAt)) ++sameBlockMiningTicks;
                else { watchedMiningBlock = lookedAt.toImmutable(); sameBlockMiningTicks = 0; }
            }
            if (noMiningTicks >= 20 || sameBlockMiningTicks >= 200) {
                recoverFromMiningFailure();
                return;
            }
        } else {
            PvpInputManager.release(MINING_INPUT_OWNER);
            mc.interactionManager.cancelBlockBreaking();
            mc.options.attackKey.setPressed(false);
            mc.options.forwardKey.setPressed(true);
            noMiningTicks = sameBlockMiningTicks = 0; watchedMiningBlock = null;
            sweepCurrentBlock = false; miningSweepOffset = 0.0f;
        }
        boolean drift = wallDrift.getValue() && humanizedMining.getValue() && (wallPushTicks > 0 || random.nextInt(220) == 0);
        if (wallPushTicks > 0) --wallPushTicks;
        mc.options.leftKey.setPressed(drift && pushLeft);
        mc.options.rightKey.setPressed(drift && !pushLeft);
        mc.options.forwardKey.setPressed(true);
        mc.options.sprintKey.setPressed(true);
        mc.player.setSprinting(true);
    }

    private void updateStuckDetector() {
        // Standing still is expected while vanilla is actively breaking a block.
        // Never interpret normal mining progress as a navigation lockup.
        if (mc.options.attackKey.isPressed()) {
            stuckTicks = 0;
            lastX = mc.player.getX(); lastZ = mc.player.getZ();
            return;
        }
        double x = mc.player.getX(), z = mc.player.getZ();
        double dx = x - lastX, dz = z - lastZ;
        if (dx * dx + dz * dz < 0.0009) ++stuckTicks; else stuckTicks = Math.max(0, stuckTicks - 6);
        lastX = x; lastZ = z;
    }

    private int bestDifferentDirection(int oldDirection) {
        int best = (oldDirection + 1) & 3, bestScore = Integer.MIN_VALUE;
        for (int d = 0; d < 4; d++) {
            if (d == oldDirection) continue;
            int value = score(d);
            if (isGravel(blockInDirection(d, 1, false))) value -= 1500;
            if (value > bestScore) { bestScore = value; best = d; }
        }
        return best;
    }

    private void recoverFromMiningFailure() {
        int oldDirection = direction;
        direction = bestDifferentDirection(oldDirection);
        if (direction == oldDirection) direction = (oldDirection + (random.nextBoolean() ? 1 : 3)) & 3;
        decisionCooldown = 80 + random.nextInt(81);
        routeGraceTicks = 60 + random.nextInt(61);
        turnVelocity = 0.2f + random.nextFloat() * 0.5f;
        behaviorTarget = watchedMiningBlock = null;
        noMiningTicks = sameBlockMiningTicks = stuckTicks = 0;
        releaseKeys();
    }

    private int bestNonGravelDirection(int oldDirection) {
        int best = oldDirection, bestScore = Integer.MIN_VALUE;
        for (int d = 0; d < 4; d++) {
            if (isGravel(blockInDirection(d, 1, false))) continue;
            int value = score(d) + (d == oldDirection ? -100 : 0);
            if (value > bestScore) { bestScore = value; best = d; }
        }
        return bestScore == Integer.MIN_VALUE ? bestDifferentDirection(oldDirection) : best;
    }

    /** Picks a side corridor rather than stopping at a cave, then keeps that
     * direction until the original forward tunnel becomes safe again. */
    private int chooseCaveDetour(int forward) {
        int left = (forward + 3) & 3;
        int right = (forward + 1) & 3;
        int best = left;
        int bestScore = Integer.MIN_VALUE;
        for (int candidate : new int[] {left, right}) {
            if (isCaveAhead(candidate) || score(candidate) < 0) continue;
            int value = score(candidate);
            BlockPos next = blockInDirection(candidate, 1, false);
            if (isGravel(next)) value -= 1200;
            if (value > bestScore) { bestScore = value; best = candidate; }
        }
        return bestScore == Integer.MIN_VALUE ? smartestEscapeDirection() : best;
    }

    private int smartestEscapeDirection() {
        int best = direction, bestScore = Integer.MIN_VALUE;
        for (int d = 0; d < 4; d++) {
            int value = score(d);
            if (value <= -10000) continue;
            BlockPos first = blockInDirection(d, 1, false);
            BlockPos second = blockInDirection(d, 2, false);
            if (mc.world.getBlockState(first).isAir()) value += 90;
            if (mc.world.getBlockState(second).isAir()) value += 35;
            if (d == direction) value += stuckTicks > 20 ? -80 : 12;
            if (isGravel(first) || isGravel(second)) value -= 1200;
            if (navigatingStorage) {
                int[] v = DIRS[d];
                int px = mc.player.getBlockX(), pz = mc.player.getBlockZ();
                int before = Math.abs(storageTargetX - px) + Math.abs(storageTargetZ - pz);
                int after = Math.abs(storageTargetX - (px + v[0])) + Math.abs(storageTargetZ - (pz + v[1]));
                value += after < before ? 260 : -190;
            }
            value += random.nextInt(9);
            if (value > bestScore) { bestScore = value; best = d; }
        }
        return best;
    }

    private boolean isCaveAhead(int d) {
        BlockPos p = mc.player.getBlockPos(); int[] v = DIRS[d]; int open = 0;
        for (int n = 1; n <= Math.min(5, hazardRange.getValue()); n++) {
            for (int side = -2; side <= 2; side++) for (int up = -1; up <= 3; up++) {
                BlockPos q = new BlockPos(p.getX() + v[0] * n + v[1] * side,
                    p.getY() + up, p.getZ() + v[1] * n - v[0] * side);
                var state = mc.world.getBlockState(q);
                if (state.getBlock() == Blocks.LAVA || !state.getFluidState().isEmpty()) {
                    BlockPos below = new BlockPos(q.getX(), q.getY() - 1, q.getZ());
                    boolean exposedToTunnel = up <= 1 || mc.world.getBlockState(below).isAir()
                            || !mc.world.getBlockState(below).getFluidState().isEmpty();
                    if (exposedToTunnel) return true;
                    continue;
                }
                if (state.isAir()) ++open;
            }
        }
        return open >= 24;
    }

    private int directionTowardStorage() {
        int dx = storageTargetX - mc.player.getBlockX();
        int dz = storageTargetZ - mc.player.getBlockZ();
        if (Math.abs(dx) > Math.abs(dz)) return dx >= 0 ? 3 : 1;
        return dz >= 0 ? 0 : 2;
    }

    private int directionToward(double targetX, double targetZ) {
        double dx = targetX - mc.player.getX();
        double dz = targetZ - mc.player.getZ();
        if (Math.abs(dx) > Math.abs(dz)) return dx >= 0.0 ? 3 : 1;
        return dz >= 0.0 ? 0 : 2;
    }

    private BlockPos blockInDirection(int d, int distance, boolean head) {
        BlockPos p = mc.player.getBlockPos(); int[] v = DIRS[d];
        return new BlockPos(p.getX() + v[0] * distance, p.getY() + (head ? 1 : 0), p.getZ() + v[1] * distance);
    }

    private float pitchToBlock(BlockPos target) {
        double dx = target.getX() + 0.5 - mc.player.getX();
        double dy = target.getY() + 0.5 - mc.player.getEyeY();
        double dz = target.getZ() + 0.5 - mc.player.getZ();
        return (float)-Math.toDegrees(Math.atan2(dy, Math.sqrt(dx * dx + dz * dz)));
    }

    private Direction miningFace(int miningDirection) {
        return switch (miningDirection & 3) {
            case 0 -> Direction.NORTH;
            case 1 -> Direction.EAST;
            case 2 -> Direction.SOUTH;
            default -> Direction.WEST;
        };
    }

    public static boolean shouldForceForwardInput() {
        return forceForwardInput;
    }

    // Compatibility hooks retained for client integrations added after this
    // original tunnel controller. Rotation is already handled on client ticks.
    public static void updateFrameTurn() {}

    public static void onAuctionMessage(net.minecraft.text.Text text, boolean overlay) {}

    private BlockHitResult currentLookBlock() {
        Vec3d start = mc.player.getCameraPosVec(1.0f);
        Vec3d end = start.add(mc.player.getRotationVec(1.0f).multiply(5.0));
        HitResult hit = mc.world.raycast(new RaycastContext(
                start, end, RaycastContext.ShapeType.OUTLINE,
                RaycastContext.FluidHandling.NONE, mc.player));
        return hit instanceof BlockHitResult blockHit && hit.getType() == HitResult.Type.BLOCK
                ? blockHit : null;
    }

    private boolean isGravel(BlockPos pos) {
        return String.valueOf(Registries.BLOCK.getId(mc.world.getBlockState(pos).getBlock())).endsWith("gravel");
    }

    /** Favors the current line, but about 45% of safe route changes become a side tunnel. */
    private int chooseHumanDirection() {
        if (score(direction) >= 0 && !isCaveAhead(direction)) return direction;
        int left = (direction + 3) & 3, right = (direction + 1) & 3;
        int first = random.nextBoolean() ? left : right;
        if (score(first) >= 0) return first;
        int second = first == left ? right : left;
        return score(second) >= 0 ? second : safestDirection();
    }

    private boolean shouldMend() {
        ItemStack pick = mc.player.getMainHandStack();
        if (!isPickaxe(pick) || pick.getMaxDamage() <= 0) return false;
        int remainingDurability = pick.getMaxDamage() - pick.getDamage();
        return remainingDurability <= Math.max(1, (int) Math.ceil(pick.getMaxDamage() * 0.01));
    }

    private boolean beginMending() {
        int xp = findInventoryItem("experience_bottle");
        if (xp < 0) return false;
        releaseKeys();
        savedPickaxeSlot = mc.player.getInventory().getSelectedSlot();
        savedXpSlot = xp;
        swapWithOffhand(savedPickaxeSlot);
        if (xp >= 9) swapInventoryWithHotbar(xp, savedPickaxeSlot);
        else InventoryUtils.setSelectedSlot(xp);
        if (xp >= 9) InventoryUtils.setSelectedSlot(savedPickaxeSlot);
        mending = true;
        actionDelay = 2 + random.nextInt(8);
        return true;
    }

    private void tickMending() {
        releaseKeys();
        ItemStack pick = mc.player.getOffHandStack();
        if (!isPickaxe(pick) || pick.getDamage() <= 0 || findInventoryItem("experience_bottle") < 0) {
            restoreHeldItems();
            return;
        }
        if (actionDelay-- > 0) return;
        mc.player.setPitch(82.0f + (random.nextFloat() - 0.5f) * 7.0f);
        mc.interactionManager.interactItem((PlayerEntity)mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        actionDelay = random.nextInt(14) == 0 ? 9 + random.nextInt(24) : 2 + random.nextInt(8);
    }

    private boolean beginPearl() {
        int slot = findInventoryItem("ender_pearl");
        if (slot < 0) return false;
        pearlReturnX = mc.player.getX();
        pearlReturnZ = mc.player.getZ();
        releaseKeys(); pearlSlot = slot;
        int hotbar = mc.player.getInventory().getSelectedSlot();
        savedPickaxeSlot = hotbar;
        if (slot >= 9) swapInventoryWithHotbar(slot, hotbar); else InventoryUtils.setSelectedSlot(slot);
        if (slot >= 9) InventoryUtils.setSelectedSlot(hotbar);
        pearlAction = true; actionDelay = 4 + random.nextInt(15);
        return true;
    }

    private boolean beginPearlV2() {
        int slot = findHotbarItem("ender_pearl");
        if (slot < 0) return false;
        releaseKeys();
        savedPickaxeSlot = mc.player.getInventory().getSelectedSlot();
        pearlSlot = slot;
        InventoryUtils.setSelectedSlot(slot);
        pearlV2Action = true;
        pearlV2AimTicks = 14;
        return true;
    }

    private void tickPearlV2() {
        releaseKeys();
        float targetYaw = direction * 90.0f + 45.0f;
        float yawDelta = wrapDegrees(targetYaw - mc.player.getYaw());
        mc.player.setYaw(mc.player.getYaw() + yawDelta * 0.28f);
        mc.player.setPitch(mc.player.getPitch() + (-38.0f - mc.player.getPitch()) * 0.28f);
        if (--pearlV2AimTicks > 0) return;

        mc.interactionManager.interactItem((PlayerEntity)mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        restoreHeldItems();
        pauseTicks = 6;
        decisionCooldown = Math.max(decisionCooldown, 30);
        behaviorTarget = null;
    }

    private void tickPearl() {
        releaseKeys();
        if (actionDelay-- > 0) {
            float cornerOffset = 39.0f + random.nextFloat() * 5.0f;
            float cornerYaw = direction * 90.0f + (pearlV1ThrowRight ? cornerOffset : -cornerOffset);
            mc.player.setYaw(mc.player.getYaw() + wrapDegrees(cornerYaw - mc.player.getYaw()) * (0.12f + random.nextFloat() * 0.15f));
            mc.player.setPitch(-36.0f + (random.nextFloat() - 0.5f) * 6.0f);
            return;
        }
        mc.interactionManager.interactItem((PlayerEntity)mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        restoreHeldItems();
        returningFromPearl = true;
        pearlReturnTicks = 180 + random.nextInt(121);
        routeGraceTicks = 80;
        decisionCooldown = 0;
        pauseTicks = 5 + random.nextInt(18);
    }

    private void restoreHeldItems() {
        if (mc.player == null || mc.interactionManager == null) {
            mending = pearlAction = pearlV2Action = false;
            return;
        }
        if (mending) {
            if (savedXpSlot >= 9) swapInventoryWithHotbar(savedXpSlot, savedPickaxeSlot);
            InventoryUtils.setSelectedSlot(savedPickaxeSlot);
            swapWithOffhand(savedPickaxeSlot);
        } else if (pearlAction) {
            if (pearlSlot >= 9) swapInventoryWithHotbar(pearlSlot, savedPickaxeSlot);
            InventoryUtils.setSelectedSlot(savedPickaxeSlot);
        } else if (pearlV2Action) {
            InventoryUtils.setSelectedSlot(savedPickaxeSlot);
        }
        mending = pearlAction = pearlV2Action = false;
        savedPickaxeSlot = savedXpSlot = pearlSlot = -1;
    }

    private void swapWithOffhand(int hotbarSlot) {
        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, 36 + hotbarSlot, 40, SlotActionType.SWAP, (PlayerEntity)mc.player);
    }

    private void swapInventoryWithHotbar(int inventorySlot, int hotbarSlot) {
        int handlerSlot = inventorySlot < 9 ? inventorySlot + 36 : inventorySlot;
        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, handlerSlot, hotbarSlot, SlotActionType.SWAP, (PlayerEntity)mc.player);
    }

    private int findInventoryItem(String path) {
        for (int i = 0; i < 36; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && String.valueOf(Registries.ITEM.getId(stack.getItem())).endsWith(path)) return i;
        }
        return -1;
    }

    private int findHotbarItem(String path) {
        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && String.valueOf(Registries.ITEM.getId(stack.getItem())).endsWith(path)) return i;
        }
        return -1;
    }

    private int nextPearlV1Interval() {
        // Random active-mining delay from 25 seconds through 3 minutes.
        return 500 + random.nextInt(3101);
    }

    private boolean isPickaxe(ItemStack stack) {
        return stack != null && !stack.isEmpty() && String.valueOf(Registries.ITEM.getId(stack.getItem())).endsWith("_pickaxe");
    }

    private int safestDirection() {
        int best = direction, bestScore = Integer.MIN_VALUE;
        for (int d = 0; d < 4; d++) {
            if (d == ((direction + 2) & 3)) continue;
            int s = score(d) + (d == direction ? 5 : 0) + random.nextInt(3);
            if (s > bestScore) { bestScore = s; best = d; }
        }
        return best;
    }

    private int score(int d) {
        BlockPos p = mc.player.getBlockPos();
        int[] v = DIRS[d]; int score = 0; int air = 0;
        for (int n = 1; n <= hazardRange.getValue(); n++) {
            for (int side = -1; side <= 1; side++) for (int up = -1; up <= 2; up++) {
                int x = p.getX() + v[0] * n + v[1] * side;
                int z = p.getZ() + v[1] * n - v[0] * side;
                if (!mc.world.getChunkManager().isChunkLoaded(x >> 4, z >> 4)) {
                    if (n <= 2 && side == 0) return -10000;
                    continue;
                }
                BlockPos q = new BlockPos(x, p.getY() + up, z);
                var state = mc.world.getBlockState(q);
                if (state.getBlock() == Blocks.LAVA || !state.getFluidState().isEmpty()) {
                    BlockPos below = new BlockPos(q.getX(), q.getY() - 1, q.getZ());
                    boolean exposedToTunnel = up <= 1 || mc.world.getBlockState(below).isAir()
                            || !mc.world.getBlockState(below).getFluidState().isEmpty();
                    if (exposedToTunnel) return -10000;
                    score += 2;
                    continue;
                }
                if (String.valueOf(Registries.BLOCK.getId(state.getBlock())).endsWith("gravel")) score -= 90;
                if (state.isAir()) air++; else score++;
            }
        }
        if (air > hazardRange.getValue() * 5) score -= air * 3; // large cave/open drop
        BlockPos floor = new BlockPos(p.getX() + v[0], p.getY() - 1, p.getZ() + v[1]);
        if (mc.world.getBlockState(floor).isAir()) score -= 200;
        return score;
    }

    private BlockPos frontBlock(int distance, boolean head) {
        BlockPos p = mc.player.getBlockPos(); int[] v = DIRS[direction];
        return new BlockPos(p.getX() + v[0] * distance, p.getY() + (head ? 1 : 0), p.getZ() + v[1] * distance);
    }

    private void scanStorage() {
        if (navigatingStorage) {
            int dx = storageTargetX - mc.player.getBlockX();
            int dz = storageTargetZ - mc.player.getBlockZ();
            if (dx * dx + dz * dz <= 64) {
                found = true; releaseKeys();
                ClientModuleTools.toast("Tunnel Base Finder", "Storage area reached; mining stopped.");
            }
            return;
        }
        if (storageScanCooldown-- > 0) return;
        storageScanCooldown = 20;
        ChunkPos center = mc.player.getChunkPos(); int view = ClientModuleTools.viewDistanceChunks();
        int count = 0; long sumX = 0L, sumZ = 0L;
        for (int cx = center.x - view; cx <= center.x + view; cx++) for (int cz = center.z - view; cz <= center.z + view; cz++) {
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(cx, cz, false); if (chunk == null) continue;
            for (BlockEntity be : chunk.getBlockEntities().values()) {
                if (!ClientModuleTools.isStorage(be)) continue;
                BlockPos pos = be.getPos();
                ++count; sumX += pos.getX(); sumZ += pos.getZ();
            }
        }
        int required = Math.max(11, storageThreshold.getValue());
        if (count >= required) {
            navigatingStorage = true;
            storageTargetX = (int)(sumX / count); storageTargetZ = (int)(sumZ / count);
            decisionCooldown = 0;
            ClientModuleTools.chat("Tunnel Base Finder", "Deep scan found " + count + " storages near X: " + storageTargetX + " Z: " + storageTargetZ);
            ClientModuleTools.toast("Tunnel Base Finder", "Storage cluster found; calculating a safe route.");
        }
    }

    private boolean hasPlayerInCurrentChunk() {
        ChunkPos mine = mc.player.getChunkPos();
        for (PlayerEntity player : mc.world.getPlayers()) {
            if (player == mc.player) continue;
            ChunkPos other = player.getChunkPos();
            if (other.x == mine.x && other.z == mine.z) return true;
        }
        return false;
    }

    @Override public void onPacketReceive(Packet<?> packet) {
        if (!disconnectOnTotem.getValue() || mc.world == null || mc.player == null || !(packet instanceof EntityStatusS2CPacket status) || status.getStatus() != 35) return;
        Entity entity = status.getEntity((World)mc.world);
        if (entity != mc.player) return;
        int x = mc.player.getBlockX(), y = mc.player.getBlockY(), z = mc.player.getBlockZ();
        releaseKeys(); ClientModuleTools.disconnect("Your totem popped at X: " + x + " Y: " + y + " Z: " + z);
    }

    private void updateDangerZones() {
        if (!dangerZones.getValue() || mc.player == null || mc.world == null) { dangerCells = List.of(); return; }
        ArrayList<DangerCell> cells = new ArrayList<>();
        BlockPos origin = mc.player.getBlockPos();
        int[] forward = DIRS[initialDirection];
        for (int ahead = -2; ahead <= 32; ahead++) for (int side = -8; side <= 8; side++) {
            int x = origin.getX() + forward[0] * ahead + forward[1] * side;
            int z = origin.getZ() + forward[1] * ahead - forward[0] * side;
            if (!mc.world.getChunkManager().isChunkLoaded(x >> 4, z >> 4)) continue;
            BlockPos feet = new BlockPos(x, origin.getY(), z);
            int severity = mc.world.getBlockState(feet.down()).isAir() ? 2 : 0;
            for (int up = 0; up <= 1; up++) {
                BlockPos center = feet.up(up);
                for (Direction face : Direction.values()) {
                    BlockPos q = center.offset(face);
                    if (!mc.world.getChunkManager().isChunkLoaded(q.getX() >> 4, q.getZ() >> 4)) continue;
                    var state = mc.world.getBlockState(q);
                    if (state.getBlock() == Blocks.LAVA || !state.getFluidState().isEmpty()) severity = 3;
                    else if (isGravel(q)) severity = Math.max(severity, 1);
                }
            }
            if (severity > 0) cells.add(new DangerCell(x, z, severity));
        }
        dangerCells = List.copyOf(cells);
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.player == null || found) return;
        Camera camera = RenderUtils.getCamera(); if (camera == null) return;
        Vec3d cam = RenderUtils.getCameraPos(camera);
        var batch = RenderUtils.beginVisualBatch(matrices);
        if (dangerZones.getValue()) {
            double y = mc.player.getBlockY() + 0.02 - cam.y;
            for (DangerCell cell : dangerCells) {
                double x = cell.x - cam.x, z = cell.z - cam.z;
                Color fill = cell.severity >= 3 ? new Color(255, 60, 65, 64)
                        : cell.severity == 2 ? new Color(255, 145, 35, 54) : new Color(255, 220, 65, 42);
                Color line = cell.severity >= 3 ? new Color(255, 85, 85, 190) : new Color(255, 185, 65, 150);
                batch.renderQuad(new Vec3d(x, y, z), new Vec3d(x + 1, y, z),
                        new Vec3d(x + 1, y, z + 1), new Vec3d(x, y, z + 1), fill);
                batch.renderCrispScreenLine(line, new Vec3d(x, y, z), new Vec3d(x + 1, y, z), 0.8f);
                batch.renderCrispScreenLine(line, new Vec3d(x, y, z), new Vec3d(x, y, z + 1), 0.8f);
            }
        }
        if (routeLine.getValue()) {
            Vec3d start = new Vec3d(mc.player.getX() - cam.x, mc.player.getY() + 0.15 - cam.y, mc.player.getZ() - cam.z);
            int[] v = DIRS[direction];
            Vec3d end = new Vec3d(start.x + v[0] * hazardRange.getValue(), start.y, start.z + v[1] * hazardRange.getValue());
            batch.renderCrispScreenLine(new Color(70, 220, 255, 210), start, end, 2.25f);
        }
        batch.flush();
    }

    private void releaseKeys() {
        forceForwardInput = false;
        PvpInputManager.release(MINING_INPUT_OWNER);
        if (mc.options == null) return;
        mc.options.forwardKey.setPressed(false); mc.options.leftKey.setPressed(false); mc.options.rightKey.setPressed(false);
        mc.options.attackKey.setPressed(false);
        mc.options.sneakKey.setPressed(false); mc.options.sprintKey.setPressed(false);
        if (mc.interactionManager != null) mc.interactionManager.cancelBlockBreaking();
    }
    private boolean ensurePickaxe() {
        String held = String.valueOf(Registries.ITEM.getId(mc.player.getMainHandStack().getItem()));
        if (held.endsWith("_pickaxe")) return true;
        return InventoryUtils.switchToHotbar(item -> String.valueOf(Registries.ITEM.getId(item)).endsWith("_pickaxe"));
    }
    private static int directionForYaw(float yaw) { return Math.floorMod(Math.round(yaw / 90.0f), 4); }
    private static float wrapDegrees(float d) { d %= 360.0f; if (d >= 180.0f) d -= 360.0f; if (d < -180.0f) d += 360.0f; return d; }
}


