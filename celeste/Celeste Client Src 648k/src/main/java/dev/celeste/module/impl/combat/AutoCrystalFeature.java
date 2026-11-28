package dev.celeste.module.impl.combat;

import dev.celeste.action.ActionScheduler;
import dev.celeste.module.ModuleContext;
import dev.celeste.rotation.RotationManager;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

import java.util.UUID;

/**
 * Crosshair-scoped crystal placement and breaking with conservative local
 * damage checks. Plans retain only stable IDs/positions and every world action
 * is arbitrated by the shared START-tick scheduler.
 */
public final class AutoCrystalFeature extends CombatFeature {
    private static final int PRIORITY = 80;
    private static final int OBSIDIAN_CONFIRM_TICKS = 2;

    private CrystalPlan plan;
    private Object worldIdentity;
    private BlockPos pendingObsidian;
    private Object pendingWorldIdentity;
    private int pendingObsidianAge = Integer.MIN_VALUE / 2;
    private UUID pendingEnemyId;
    private int nextActionAge = Integer.MIN_VALUE / 2;
    private UUID trackedTargetId;
    private boolean stoppedOnKill;

    @Override
    public String name() {
        return "Auto Crystal";
    }

    @Override
    public void onStartTick(ModuleContext context) {
        clearTarget();
        MinecraftClient client = context.client();
        if (!basicStateValid(client)) {
            releaseIntent();
            return;
        }
        resetIfWorldChanged(client);
        refreshKillState(context);
        if (stoppedOnKill && context.toggle("Stop on kill", true)) {
            clearPendingObsidian();
            releaseIntent();
            return;
        }

        if (pendingObsidian != null) {
            if (planConfirmedObsidian(context)) {
                return;
            }
            if (pendingObsidian != null) {
                releaseIntent();
                return;
            }
        }

        if (!delayElapsed(client)) {
            releaseIntent();
            return;
        }

        if (client.crosshairTarget instanceof EntityHitResult entityHit
            && entityHit.getEntity() instanceof EndCrystalEntity crystal) {
            planCrystalBreak(context, crystal);
        } else if (client.crosshairTarget instanceof BlockHitResult blockHit
            && blockHit.getType() == HitResult.Type.BLOCK) {
            if (!planCrystalPlacement(context, blockHit, true)
                && context.toggle("Auto obsidian", false)) {
                planObsidianPlacement(context, blockHit);
            }
        }

        if (plan == null) {
            releaseIntent();
            return;
        }
        requestRotation(plan.aimPoint(), PRIORITY);
    }

    @Override
    public void onActionTick(ModuleContext context) {
        CrystalPlan selected = plan;
        if (selected == null || !basicStateValid(context.client())) {
            return;
        }
        ActionScheduler.getInstance().submit(this, PRIORITY, client -> executePlan(
            new ModuleContext(client, context.module()), selected));
    }

    @Override
    protected void clearTarget() {
        plan = null;
    }

    @Override
    protected void resetFeatureState() {
        plan = null;
        worldIdentity = null;
        clearPendingObsidian();
        nextActionAge = Integer.MIN_VALUE / 2;
        trackedTargetId = null;
        stoppedOnKill = false;
    }

    private void planCrystalBreak(ModuleContext context, EndCrystalEntity crystal) {
        double range = context.slider("Break range", 4.5D);
        if (!Targeting.attackReady(context.client(), 0.9D)
            || !validCrystalStructure(context.client(), crystal, range, true)) {
            return;
        }
        Vec3d explosion = crystal.getEntityPos();
        UUID enemyId = assessExplosion(context, explosion, null, true);
        if (enemyId == null) {
            return;
        }
        plan = new CrystalPlan(
            PlanType.BREAK_CRYSTAL,
            worldIdentity,
            crystal.getId(),
            null,
            null,
            null,
            Targeting.aimPoint(crystal),
            true,
            enemyId
        );
    }

    private boolean planCrystalPlacement(ModuleContext context, BlockHitResult hit,
                                         boolean requireCrosshair) {
        BlockPos base = hit.getBlockPos().toImmutable();
        Vec3d hitPos = hit.getPos();
        if (!validCrystalBase(context.client(), base, hit.getSide(), hitPos,
            context.slider("Place range", 4.5D))) {
            return false;
        }
        if (!hasCrystal(context.client())) {
            return false;
        }
        UUID enemyId = assessExplosion(context, Vec3d.ofBottomCenter(base.up()), null, true);
        if (enemyId == null) {
            return false;
        }
        plan = new CrystalPlan(
            PlanType.PLACE_CRYSTAL,
            worldIdentity,
            -1,
            base,
            hit.getSide(),
            hitPos,
            hitPos,
            requireCrosshair,
            enemyId
        );
        return true;
    }

    private void planObsidianPlacement(ModuleContext context, BlockHitResult sourceHit) {
        MinecraftClient client = context.client();
        BlockPos source = sourceHit.getBlockPos().toImmutable();
        Direction side = sourceHit.getSide();
        BlockPos placement = source.offset(side).toImmutable();
        double range = context.slider("Place range", 4.5D);
        BlockState sourceState = client.world.getBlockState(source);
        if ((side == Direction.UP
                && (sourceState.isOf(Blocks.OBSIDIAN) || sourceState.isOf(Blocks.BEDROCK)))
            || !hasCrystal(client)
            || CombatLoadout.findItem(client, Items.OBSIDIAN) < 0
            || !validObsidianPlacement(client, source, side, sourceHit.getPos(), placement, range)) {
            return;
        }
        UUID enemyId = assessExplosion(context, Vec3d.ofBottomCenter(placement.up()), null, true);
        if (enemyId == null) {
            return;
        }
        plan = new CrystalPlan(
            PlanType.PLACE_OBSIDIAN,
            worldIdentity,
            -1,
            source,
            side,
            sourceHit.getPos(),
            sourceHit.getPos(),
            true,
            enemyId
        );
    }

    private boolean planConfirmedObsidian(ModuleContext context) {
        MinecraftClient client = context.client();
        if (!context.toggle("Auto obsidian", false)
            || pendingWorldIdentity != client.world
            || client.player.age < pendingObsidianAge
            || stoppedOnKill && context.toggle("Stop on kill", true)) {
            clearPendingObsidian();
            return false;
        }

        int elapsed = client.player.age - pendingObsidianAge;
        BlockPos base = pendingObsidian;
        if (!client.world.getBlockState(base).isOf(Blocks.OBSIDIAN)) {
            if (elapsed > OBSIDIAN_CONFIRM_TICKS) {
                clearPendingObsidian();
                return false;
            }
            return false;
        }

        Vec3d topCenter = Vec3d.ofBottomCenter(base.up());
        if (!delayElapsed(client)) {
            return false;
        }
        if (!validCrystalBase(client, base, Direction.UP, topCenter,
                context.slider("Place range", 4.5D))
            || !hasCrystal(client)) {
            clearPendingObsidian();
            return false;
        }
        UUID enemyId = assessExplosion(context, topCenter,
            context.toggle("Stop on kill", true) ? pendingEnemyId : null, true);
        if (enemyId == null) {
            clearPendingObsidian();
            return false;
        }
        clearPendingObsidian();
        plan = new CrystalPlan(
            PlanType.PLACE_CRYSTAL,
            worldIdentity,
            -1,
            base.toImmutable(),
            Direction.UP,
            topCenter,
            topCenter,
            false,
            enemyId
        );
        requestRotation(topCenter, PRIORITY);
        return true;
    }

    private void executePlan(ModuleContext context, CrystalPlan selected) {
        MinecraftClient client = context.client();
        if (!basicStateValid(client)
            || client.world != selected.worldIdentity()
            || !delayElapsed(client)
            || !rotationReady(selected.aimPoint(), 7.5D)) {
            return;
        }

        switch (selected.type()) {
            case BREAK_CRYSTAL -> executeBreak(context, selected);
            case PLACE_CRYSTAL -> executeCrystalPlacement(context, selected);
            case PLACE_OBSIDIAN -> executeObsidianPlacement(context, selected);
        }
    }

    private void executeBreak(ModuleContext context, CrystalPlan selected) {
        MinecraftClient client = context.client();
        Entity entity = client.world.getEntityById(selected.entityId());
        if (!(entity instanceof EndCrystalEntity crystal)
            || !Targeting.attackReady(client, 0.9D)
            || !validCrystalStructure(client, crystal,
                context.slider("Break range", 4.5D), selected.requireCrosshair())
            || assessExplosion(context, crystal.getEntityPos(), selected.enemyId(), false) == null) {
            return;
        }

        client.interactionManager.attackEntity(client.player, crystal);
        client.player.swingHand(Hand.MAIN_HAND);
        nextActionAge = client.player.age + delayTicks(context, "Break delay", 2);
    }

    private void executeCrystalPlacement(ModuleContext context, CrystalPlan selected) {
        MinecraftClient client = context.client();
        if (selected.requireCrosshair() && !sameCrosshairBlock(client, selected)
            || !validBlockInteraction(client, selected.blockPos(), selected.side(),
                selected.hitPos(), context.slider("Place range", 4.5D), true)
            || !validCrystalBase(client, selected.blockPos(), selected.side(), selected.hitPos(),
                context.slider("Place range", 4.5D))
            || assessExplosion(context, Vec3d.ofBottomCenter(selected.blockPos().up()),
                selected.enemyId(), false) == null) {
            return;
        }

        BlockHitResult hit = blockHit(selected);
        if (client.player.getOffHandStack().isOf(Items.END_CRYSTAL)) {
            interactCrystal(context, hit, Hand.OFF_HAND);
            return;
        }
        int slot = CombatLoadout.findItem(client, Items.END_CRYSTAL);
        if (slot < 0) {
            return;
        }
        CombatLoadout.runWithSlot(this, client, slot, PRIORITY,
            context.toggle("Silent swap", true), () -> interactCrystal(context, hit, Hand.MAIN_HAND));
    }

    private void interactCrystal(ModuleContext context, BlockHitResult hit, Hand hand) {
        MinecraftClient client = context.client();
        if (client.player == null || client.interactionManager == null) {
            return;
        }
        ActionResult result = client.interactionManager.interactBlock(client.player, hand, hit);
        if (result instanceof ActionResult.Success success) {
            if (success.swingSource() == ActionResult.SwingSource.CLIENT) {
                client.player.swingHand(hand);
            }
            nextActionAge = client.player.age + delayTicks(context, "Place delay", 2);
        }
    }

    private void executeObsidianPlacement(ModuleContext context, CrystalPlan selected) {
        MinecraftClient client = context.client();
        BlockPos placement = selected.blockPos().offset(selected.side()).toImmutable();
        if (!context.toggle("Auto obsidian", false)
            || !sameCrosshairBlock(client, selected)
            || !validBlockInteraction(client, selected.blockPos(), selected.side(),
                selected.hitPos(), context.slider("Place range", 4.5D), true)
            || !validObsidianPlacement(client, selected.blockPos(), selected.side(),
                selected.hitPos(), placement, context.slider("Place range", 4.5D))
            || assessExplosion(context, Vec3d.ofBottomCenter(placement.up()),
                selected.enemyId(), false) == null) {
            return;
        }
        int slot = CombatLoadout.findItem(client, Items.OBSIDIAN);
        if (slot < 0) {
            return;
        }

        BlockHitResult hit = blockHit(selected);
        CombatLoadout.runWithSlot(this, client, slot, PRIORITY,
            context.toggle("Silent swap", true), () -> {
                if (!validObsidianPlacement(client, selected.blockPos(), selected.side(),
                    selected.hitPos(), placement, context.slider("Place range", 4.5D))) {
                    return;
                }
                ActionResult result = client.interactionManager.interactBlock(
                    client.player, Hand.MAIN_HAND, hit);
                if (result instanceof ActionResult.Success success) {
                    if (success.swingSource() == ActionResult.SwingSource.CLIENT) {
                        client.player.swingHand(Hand.MAIN_HAND);
                    }
                    pendingObsidian = placement;
                    pendingWorldIdentity = client.world;
                    pendingObsidianAge = client.player.age;
                    pendingEnemyId = selected.enemyId();
                    nextActionAge = client.player.age + delayTicks(context, "Place delay", 2);
                }
            });
    }

    private UUID assessExplosion(ModuleContext context, Vec3d explosion, UUID expectedEnemy,
                                 boolean updateTrackedTarget) {
        MinecraftClient client = context.client();
        if (client.player == null || client.world == null) {
            return null;
        }
        PlayerEntity enemy = ExplosionSafety.bestEnemy(client, friends, explosion, 12.0D);
        if (enemy == null
            || expectedEnemy != null && !expectedEnemy.equals(enemy.getUuid())
            || ExplosionSafety.damage(enemy, explosion, 6.0D, true)
                < context.slider("Min damage", 6.0D)
            || context.toggle("Anti suicide", true)
                && !ExplosionSafety.wouldSurvive(client.player, explosion, 6.0D)
            || context.toggle("Damage tick", true) && enemy.hurtTime > 1) {
            return null;
        }

        UUID enemyId = enemy.getUuid();
        if (updateTrackedTarget) {
            trackedTargetId = enemyId;
            stoppedOnKill = false;
        }
        return enemyId;
    }

    private void refreshKillState(ModuleContext context) {
        if (!context.toggle("Stop on kill", true)) {
            stoppedOnKill = false;
            trackedTargetId = null;
            return;
        }
        if (trackedTargetId != null && trackedTargetDead(context.client(), trackedTargetId)) {
            stoppedOnKill = true;
        }
    }

    private static boolean trackedTargetDead(MinecraftClient client, UUID targetId) {
        if (client.world == null || targetId == null) {
            return true;
        }
        for (PlayerEntity player : client.world.getPlayers()) {
            if (targetId.equals(player.getUuid())) {
                return !player.isAlive() || player.isRemoved();
            }
        }
        return true;
    }

    private boolean validCrystalStructure(MinecraftClient client, EndCrystalEntity crystal,
                                          double range, boolean requireCrosshair) {
        int actionSlot = client.player == null ? -1 : client.player.getInventory().getSelectedSlot();
        if (!basicStateValid(client)
            || crystal == null
            || crystal.getEntityWorld() != client.world
            || !crystal.isAlive()
            || crystal.isRemoved()
            || !VanillaCombatReach.canAttack(client, crystal, actionSlot, range, true)) {
            return false;
        }
        return !requireCrosshair
            || client.crosshairTarget instanceof EntityHitResult entityHit
                && entityHit.getEntity().getId() == crystal.getId();
    }

    private static boolean validCrystalBase(MinecraftClient client, BlockPos base, Direction side,
                                            Vec3d hitPos, double range) {
        if (!basicStateValid(client)
            || base == null
            || side != Direction.UP
            || hitPos == null
            || !withinBlockReach(client, base, hitPos, range)
            || !client.world.isInBuildLimit(base)
            || !client.world.isInBuildLimit(base.up())
            || !client.world.getWorldBorder().contains(base)
            || !client.world.getWorldBorder().contains(base.up())) {
            return false;
        }
        BlockState state = client.world.getBlockState(base);
        if (!state.isOf(Blocks.OBSIDIAN) && !state.isOf(Blocks.BEDROCK)) {
            return false;
        }
        BlockPos crystalPos = base.up();
        return client.world.isAir(crystalPos)
            && client.world.getOtherEntities(null,
                new Box(crystalPos).stretch(0.0D, 1.0D, 0.0D), Entity::isAlive).isEmpty();
    }

    private static boolean validObsidianPlacement(MinecraftClient client, BlockPos source,
                                                  Direction side, Vec3d hitPos,
                                                  BlockPos placement, double range) {
        if (!basicStateValid(client)
            || source == null
            || side == null
            || hitPos == null
            || placement == null
            || !source.offset(side).equals(placement)
            || !withinBlockReach(client, source, hitPos, range)
            || !client.world.isInBuildLimit(source)
            || !client.world.isInBuildLimit(placement)
            || !client.world.isInBuildLimit(placement.up())
            || !client.world.getWorldBorder().contains(source)
            || !client.world.getWorldBorder().contains(placement)
            || !client.world.getWorldBorder().contains(placement.up())) {
            return false;
        }

        BlockState support = client.world.getBlockState(source);
        if (support.isReplaceable()
            || !support.isSideSolidFullSquare(client.world, source, side)) {
            return false;
        }
        BlockState existing = client.world.getBlockState(placement);
        if (!existing.isReplaceable()
            || !client.world.canPlace(Blocks.OBSIDIAN.getDefaultState(), placement,
                ShapeContext.ofPlacement(client.player))
            || !client.world.getOtherEntities(null,
                new Box(placement).contract(1.0E-4D), Entity::isAlive).isEmpty()) {
            return false;
        }

        BlockPos crystalPos = placement.up();
        return client.world.isAir(crystalPos)
            && client.world.getOtherEntities(null,
                new Box(crystalPos).stretch(0.0D, 1.0D, 0.0D), Entity::isAlive).isEmpty();
    }

    private static boolean sameCrosshairBlock(MinecraftClient client, CrystalPlan expected) {
        return client.crosshairTarget instanceof BlockHitResult hit
            && hit.getType() == HitResult.Type.BLOCK
            && hit.getBlockPos().equals(expected.blockPos())
            && hit.getSide() == expected.side();
    }

    private static BlockHitResult blockHit(CrystalPlan selected) {
        return new BlockHitResult(
            selected.hitPos(), selected.side(), selected.blockPos(), false);
    }

    private static boolean hasCrystal(MinecraftClient client) {
        return client.player != null
            && (client.player.getOffHandStack().isOf(Items.END_CRYSTAL)
                || CombatLoadout.findItem(client, Items.END_CRYSTAL) >= 0);
    }

    private static boolean basicStateValid(MinecraftClient client) {
        return client.player != null
            && client.world != null
            && client.interactionManager != null
            && client.currentScreen == null
            && client.player.isAlive()
            && !client.player.isSpectator()
            && !client.player.hasVehicle()
            && !client.player.isUsingItem()
            && !client.interactionManager.isBreakingBlock();
    }

    /** Requires both vanilla reach and a ray from the exact submitted server look. */
    private static boolean validBlockInteraction(MinecraftClient client, BlockPos block,
                                                 Direction side, Vec3d expectedHit,
                                                 double configuredRange,
                                                 boolean requireExpectedPoint) {
        if (client.player == null || client.world == null || block == null || side == null
            || expectedHit == null || configuredRange <= 0.0D
            || !client.player.canInteractWithBlockAt(block, 0.0D)) {
            return false;
        }
        double cap = Math.min(configuredRange, client.player.getBlockInteractionRange());
        Vec3d eyes = client.player.getEyePos();
        if (eyes.squaredDistanceTo(expectedHit) > cap * cap + 1.0E-7D) {
            return false;
        }

        Vec3d end = eyes.add(RotationManager.getInstance().serverRotation().direction().multiply(cap));
        HitResult traced = client.world.raycast(new net.minecraft.world.RaycastContext(
            eyes, end, net.minecraft.world.RaycastContext.ShapeType.COLLIDER,
            net.minecraft.world.RaycastContext.FluidHandling.NONE, client.player
        ));
        if (!(traced instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK
            || !hit.getBlockPos().equals(block) || hit.getSide() != side) {
            return false;
        }
        return !requireExpectedPoint || hit.getPos().squaredDistanceTo(expectedHit) <= 0.04D;
    }

    private static boolean withinBlockReach(MinecraftClient client, BlockPos block,
                                            Vec3d hit, double configuredRange) {
        if (client.player == null || block == null || hit == null || configuredRange <= 0.0D
            || !client.player.canInteractWithBlockAt(block, 0.0D)) {
            return false;
        }
        double cap = Math.min(configuredRange, client.player.getBlockInteractionRange());
        return client.player.getEyePos().squaredDistanceTo(hit) <= cap * cap + 1.0E-7D;
    }

    private boolean delayElapsed(MinecraftClient client) {
        if (client.player == null) {
            return false;
        }
        if (client.player.age < nextActionAge && nextActionAge - client.player.age > 1000) {
            nextActionAge = Integer.MIN_VALUE / 2;
        }
        return client.player.age >= nextActionAge;
    }

    private static int delayTicks(ModuleContext context, String label, int fallback) {
        return Math.max(0, (int) Math.round(context.slider(label, fallback)));
    }

    private void resetIfWorldChanged(MinecraftClient client) {
        if (worldIdentity == client.world) {
            return;
        }
        worldIdentity = client.world;
        clearPendingObsidian();
        nextActionAge = Integer.MIN_VALUE / 2;
        trackedTargetId = null;
        stoppedOnKill = false;
    }

    private void clearPendingObsidian() {
        pendingObsidian = null;
        pendingWorldIdentity = null;
        pendingObsidianAge = Integer.MIN_VALUE / 2;
        pendingEnemyId = null;
    }

    private enum PlanType {
        BREAK_CRYSTAL,
        PLACE_CRYSTAL,
        PLACE_OBSIDIAN
    }

    private record CrystalPlan(
        PlanType type,
        Object worldIdentity,
        int entityId,
        BlockPos blockPos,
        Direction side,
        Vec3d hitPos,
        Vec3d aimPoint,
        boolean requireCrosshair,
        UUID enemyId
    ) {
    }
}
