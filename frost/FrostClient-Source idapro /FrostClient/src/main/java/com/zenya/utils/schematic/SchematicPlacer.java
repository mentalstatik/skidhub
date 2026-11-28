package com.zenya.utils.schematic;

import com.zenya.utils.PvpInputManager;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

import java.util.List;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Places one schematic cell at a time through the normal key bindings.
 *
 * <p>Like the rest of Frost's automation this never constructs interaction
 * packets: it selects a hotbar slot, turns the head and holds the use binding,
 * so the server sees ordinary play. A placement is only attempted once the
 * crosshair genuinely resolves to the intended support face, and the result is
 * verified against the world before moving on.
 */
public final class SchematicPlacer {
    /** Outcome of a single tick of work. */
    public enum Result { WORKING, NEED_MATERIALS, OUT_OF_REACH, LAYER_DONE }

    private static final MinecraftClient mc = MinecraftClient.getInstance();

    private final String owner;
    private float aimGain = .34f;
    private float aimMaxStep = 18.0f;
    private float aimTolerance = 2.5f;
    private double pauseChance;
    private int pauseTicks;

    public void setPauseChance(double chance) {
        pauseChance = MathHelper.clamp(chance, 0.0, 0.3);
    }

    private final Random random = new Random();
    private BlockPos target;
    private Block targetBlock;
    private BlockPos verifying;
    private int verifyTicks;
    private int idleTicks;
    private int attempts;
    private final ArrayDeque<BlockPos> route = new ArrayDeque<>();
    private Vec3d lastWalkPosition;
    private int walkStalled;
    private String status = "Idle";

    public SchematicPlacer() {
        this("auto-builder");
    }

    /** Uses a separate virtual-input lease for each builder module. */
    public SchematicPlacer(String owner) {
        this.owner = owner == null || owner.isBlank() ? "auto-builder" : owner;
    }

    /**
     * Lets a module choose a calmer camera profile without changing the
     * default builder behaviour. The target remains exact; only the turn rate
     * and settle threshold change.
     */
    public void setAimProfile(float gain, float maxStep, float tolerance) {
        aimGain = MathHelper.clamp(gain, .05f, 1.0f);
        aimMaxStep = MathHelper.clamp(maxStep, 1.0f, 30.0f);
        aimTolerance = MathHelper.clamp(tolerance, .35f, 4.0f);
    }

    public void reset() {
        PvpInputManager.release(owner);
        target = null;
        targetBlock = null;
        verifying = null;
        verifyTicks = 0;
        idleTicks = 0;
        pauseTicks = 0;
        attempts = 0;
        route.clear();
        lastWalkPosition = null;
        walkStalled = 0;
        status = "Idle";
    }

    public BlockPos target() {
        return target;
    }

    public String status() {
        return status;
    }

    public boolean verifying() {
        return verifying != null;
    }

    /**
     * Advances one placement.
     *
     * @param reach     maximum eye-to-face distance permitted
     * @param variation bounded random offset on the aim point, in blocks
     */
    public Result tick(SchematicPlan plan, BlockPos origin, int layer, double reach,
                       double variation, boolean sneak) {
        if (mc.player == null || mc.world == null) return Result.WORKING;
        PvpInputManager.release(owner);

        if (pauseTicks > 0) { pauseTicks--; return Result.WORKING; }
        if (verifying != null) {
            // Give the server a moment to answer before deciding the block failed.
            if (mc.world.getBlockState(verifying).getBlock() == targetBlock) {
                verifying = null;
                target = null;
                attempts = 0;
                status = "Placed";
                if (random.nextDouble() < pauseChance) pauseTicks = 2 + random.nextInt(6);
                return Result.WORKING;
            }
            if (++verifyTicks > 12) {
                verifying = null;
                verifyTicks = 0;
                if (++attempts > 4) {
                    // Repeatedly refused: leave it and let the caller re-scan.
                    target = null;
                    attempts = 0;
                }
            }
            return Result.WORKING;
        }

        if (!route.isEmpty()) {
            walkRoute();
            return Result.WORKING;
        }

        if (target == null || mc.world.getBlockState(target).getBlock() == targetBlock) {
            if (!selectTarget(plan, origin, layer, reach)) {
                if (plan.outstanding(mc.world, origin, layer) == 0) return Result.LAYER_DONE;
                return planRoute(plan, origin, layer, reach) ? Result.WORKING : Result.OUT_OF_REACH;
            }
        }

        Item needed = targetBlock.asItem();
        int slot = findSlot(needed);
        if (slot < 0) {
            status = "Missing " + needed.getName().getString();
            return Result.NEED_MATERIALS;
        }

        Support support = findSupport(target, reach);
        if (support == null) {
            // Nothing to build against yet; another cell may unblock it.
            target = null;
            return Result.WORKING;
        }

        PvpInputManager.tapHotbarSlot(owner, slot);
        if (sneak) PvpInputManager.holdKey(owner, mc.options.sneakKey);

        Vec3d aim = support.point;
        if (variation > 0.0) {
            // Small bounded jitter within the face, so every placement is not
            // an identical dead-centre click.
            double jitter = variation;
            aim = aim.add((random.nextDouble() - 0.5) * jitter * faceSpanX(support.side),
                    (random.nextDouble() - 0.5) * jitter * faceSpanY(support.side),
                    (random.nextDouble() - 0.5) * jitter * faceSpanZ(support.side));
        }
        if (!aimAt(aim)) {
            status = "Turning";
            return Result.WORKING;
        }

        BlockHitResult hit = raycast(reach);
        if (hit.getType() != HitResult.Type.BLOCK
                || !hit.getBlockPos().equals(support.anchor)
                || hit.getSide() != support.side) {
            // The crosshair has not settled on the intended face; never click
            // blind, that is what places blocks in the wrong spot.
            if (++idleTicks > 40) { target = null; idleTicks = 0; }
            return Result.WORKING;
        }
        idleTicks = 0;
        status = "Placing " + needed.getName().getString();
        // Vanilla arms a four-tick use cooldown after every placement; clearing
        // it keeps the click landing on the tick it was aimed for.
        ((com.zenya.mixin.MinecraftClientAccessor) mc).zenya$setItemUseCooldown(0);
        PvpInputManager.holdMouse(owner, PvpInputManager.MouseButton.USE);
        verifying = target;
        verifyTicks = 0;
        return Result.WORKING;
    }

    /** Nearest unplaced cell in this layer that is within reach. */
    private boolean selectTarget(SchematicPlan plan, BlockPos origin, int layer, double reach) {
        List<SchematicPlan.Cell> cells = plan.layer(layer);
        Vec3d eye = mc.player.getEyePos();
        double bestDistance = Double.MAX_VALUE;
        BlockPos best = null;
        Block bestBlock = null;
        double limit = reach * reach;
        for (SchematicPlan.Cell cell : cells) {
            BlockPos pos = origin.add(cell.offset());
            if (mc.world.getBlockState(pos).getBlock() == cell.block()) continue;
            if (!mc.world.getBlockState(pos).isReplaceable()) continue;
            if (pos.equals(mc.player.getBlockPos()) || pos.equals(mc.player.getBlockPos().up())) continue;
            double distance = eye.squaredDistanceTo(Vec3d.ofCenter(pos));
            if (distance > limit || distance >= bestDistance) continue;
            if (findSupport(pos, eye, reach) == null) continue;
            best = pos;
            bestBlock = cell.block();
            bestDistance = distance;
        }
        target = best;
        targetBlock = bestBlock;
        attempts = 0;
        return best != null;
    }

    /** Finds a short safe walking route to a position that can reach an unfinished cell. */
    private boolean planRoute(SchematicPlan plan, BlockPos origin, int layer, double reach) {
        List<SchematicPlan.Cell> missing = new ArrayList<>();
        for (SchematicPlan.Cell cell : plan.layer(layer)) {
            BlockPos destination = origin.add(cell.offset());
            if (mc.world.getBlockState(destination).getBlock() != cell.block()
                    && mc.world.getBlockState(destination).isReplaceable()) missing.add(cell);
        }
        missing.sort(Comparator.comparingDouble(cell ->
                Vec3d.ofCenter(origin.add(cell.offset())).squaredDistanceTo(mc.player.getEntityPos())));
        if (missing.isEmpty()) return false;

        BlockPos start = mc.player.getBlockPos();
        ArrayDeque<BlockPos> open = new ArrayDeque<>();
        Map<BlockPos, BlockPos> parent = new HashMap<>();
        open.add(start); parent.put(start, start);
        BlockPos goal = null;
        int examined = 0;
        while (!open.isEmpty() && examined++ < 768) {
            BlockPos node = open.removeFirst();
            if (!node.equals(start) && canReachAny(node, missing, origin, reach)) { goal = node; break; }
            for (Direction direction : Direction.Type.HORIZONTAL) {
                for (int dy : new int[]{0, 1, -1}) {
                    BlockPos next = node.offset(direction).add(0, dy, 0);
                    if (parent.containsKey(next) || !walkable(next, origin, plan)) continue;
                    if (dy > 0 && !mc.world.getBlockState(node.up(2)).isReplaceable()) continue;
                    if (dy < 0 && !mc.world.getBlockState(next.up(2)).isReplaceable()) continue;
                    parent.put(next, node); open.addLast(next);
                }
            }
        }
        if (goal == null) return false;
        while (!goal.equals(start)) {
            route.addFirst(goal);
            goal = parent.get(goal);
        }
        lastWalkPosition = mc.player.getEntityPos(); walkStalled = 0;
        status = "Walking to the next placement";
        return !route.isEmpty();
    }

    private boolean canReachAny(BlockPos standing, List<SchematicPlan.Cell> cells, BlockPos origin, double reach) {
        Vec3d eye = Vec3d.ofBottomCenter(standing).add(0, mc.player.getEyeHeight(mc.player.getPose()), 0);
        int limit = Math.min(64, cells.size());
        for (int i = 0; i < limit; i++) {
            BlockPos destination = origin.add(cells.get(i).offset());
            if (destination.equals(standing) || destination.equals(standing.up())) continue;
            if (findSupport(destination, eye, reach) != null) return true;
        }
        return false;
    }

    private boolean walkable(BlockPos pos, BlockPos origin, SchematicPlan plan) {
        if (pos.getX() < origin.getX() - 3 || pos.getX() > origin.getX() + plan.width + 2
                || pos.getZ() < origin.getZ() - 3 || pos.getZ() > origin.getZ() + plan.length + 2
                || pos.getY() < origin.getY() - 2 || pos.getY() > origin.getY() + plan.height + 1) return false;
        return walkableStep(pos);
    }

    private boolean walkableStep(BlockPos pos) {
        BlockPos floor = pos.down();
        Block floorBlock = mc.world.getBlockState(floor).getBlock();
        return mc.world.getBlockState(pos).isReplaceable() && mc.world.getBlockState(pos.up()).isReplaceable()
                && !mc.world.getBlockState(floor).getCollisionShape(mc.world, floor).isEmpty()
                && mc.world.getBlockState(floor).getFluidState().isEmpty()
                && floorBlock != net.minecraft.block.Blocks.MAGMA_BLOCK && floorBlock != net.minecraft.block.Blocks.CACTUS;
    }

    private void walkRoute() {
        BlockPos next = route.peekFirst();
        if (next == null) return;
        if (!walkableStep(next)) {
            // World geometry changed. Re-plan on the next tick.
            route.clear(); status = "Replanning movement"; return;
        }
        Vec3d destination = Vec3d.ofBottomCenter(next);
        Vec3d delta = destination.subtract(mc.player.getEntityPos());
        if (delta.horizontalLengthSquared() < .045 && Math.abs(delta.y) < .25) {
            route.removeFirst(); lastWalkPosition = mc.player.getEntityPos(); walkStalled = 0; return;
        }
        Vec3d look = new Vec3d(destination.x, mc.player.getEyeY(), destination.z);
        boolean aligned = aimAt(look);
        if (aligned) PvpInputManager.holdKey(owner, mc.options.forwardKey);
        if (aligned && delta.y > .45 && mc.player.isOnGround()) PvpInputManager.holdKey(owner, mc.options.jumpKey);
        status = delta.y > .45 ? "Jumping to the next placement" : "Walking to the next placement";
        Vec3d now = mc.player.getEntityPos();
        if (lastWalkPosition == null || now.squaredDistanceTo(lastWalkPosition) > .02) {
            lastWalkPosition = now; walkStalled = 0;
        } else if (++walkStalled > 160) {
            route.clear(); status = "Movement blocked; replanning"; walkStalled = 0;
        }
    }

    private record Support(BlockPos anchor, Direction side, Vec3d point) {}

    /** A solid neighbour whose exposed face can be clicked to fill {@code pos}. */
    private Support findSupport(BlockPos pos, double reach) {
        return findSupport(pos, mc.player.getEyePos(), reach);
    }

    private Support findSupport(BlockPos pos, Vec3d eye, double reach) {
        Support best = null;
        double bestDistance = Double.MAX_VALUE;
        double limit = reach * reach;
        for (Direction side : Direction.values()) {
            BlockPos anchor = pos.offset(side);
            if (mc.world.getBlockState(anchor).isReplaceable()) continue;
            if (mc.world.getBlockState(anchor).getCollisionShape(mc.world, anchor).isEmpty()) continue;
            Direction face = side.getOpposite();
            Vec3d point = Vec3d.ofCenter(anchor)
                    .add(face.getOffsetX() * 0.5, face.getOffsetY() * 0.5, face.getOffsetZ() * 0.5);
            double distance = eye.squaredDistanceTo(point);
            if (distance > limit || distance >= bestDistance) continue;
            best = new Support(anchor, face, point);
            bestDistance = distance;
        }
        return best;
    }


    private static double faceSpanX(Direction side) { return side.getAxis() == Direction.Axis.X ? 0 : 1; }
    private static double faceSpanY(Direction side) { return side.getAxis() == Direction.Axis.Y ? 0 : 1; }
    private static double faceSpanZ(Direction side) { return side.getAxis() == Direction.Axis.Z ? 0 : 1; }

    private int findSlot(Item item) {
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = mc.player.getInventory().getStack(slot);
            if (!stack.isEmpty() && stack.getItem() == item) return slot;
        }
        return -1;
    }

    /** Damped turn toward a point; returns true once it is close enough to click. */
    private boolean aimAt(Vec3d point) {
        Vec3d delta = point.subtract(mc.player.getEyePos());
        float yaw = (float) Math.toDegrees(Math.atan2(-delta.x, delta.z));
        float pitch = (float) -Math.toDegrees(Math.atan2(delta.y, Math.hypot(delta.x, delta.z)));
        float yawDelta = MathHelper.wrapDegrees(yaw - mc.player.getYaw());
        float pitchDelta = pitch - mc.player.getPitch();
        float yawStep = MathHelper.clamp(yawDelta * aimGain, -aimMaxStep, aimMaxStep);
        float pitchStep = MathHelper.clamp(pitchDelta * aimGain, -aimMaxStep, aimMaxStep);
        mc.player.setYaw(mc.player.getYaw() + Math.copySign(Math.min(Math.abs(yawDelta), Math.abs(yawStep)), yawDelta));
        mc.player.setPitch(mc.player.getPitch() + Math.copySign(Math.min(Math.abs(pitchDelta), Math.abs(pitchStep)), pitchDelta));
        return Math.abs(MathHelper.wrapDegrees(yaw - mc.player.getYaw())) < aimTolerance
                && Math.abs(pitch - mc.player.getPitch()) < aimTolerance;
    }

    private BlockHitResult raycast(double reach) {
        Vec3d from = mc.player.getEyePos();
        Vec3d to = from.add(mc.player.getRotationVec(1f).multiply(reach));
        return mc.world.raycast(new RaycastContext(from, to,
                RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, mc.player));
    }
}
