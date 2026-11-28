package dev.celeste.module.impl.combat;

import dev.celeste.action.ActionScheduler;
import dev.celeste.module.ModuleContext;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Crosshair-only charging/detonation of existing anchors outside the Nether. */
public final class AnchorFeature extends CombatFeature {
    private static final int PRIORITY = 85;
    private BlockHitResult target;
    private int lastActionAge = Integer.MIN_VALUE / 2;

    @Override
    public String name() {
        return "Anchor";
    }

    @Override
    public void onStartTick(ModuleContext context) {
        target = null;
        if (context.client().player == null || context.client().player.age - lastActionAge < 2) {
            releaseIntent();
            return;
        }
        if (context.client().crosshairTarget instanceof BlockHitResult hit && validAnchor(context, hit)) {
            BlockState state = context.client().world.getBlockState(hit.getBlockPos());
            int charges = state.get(RespawnAnchorBlock.CHARGES);
            boolean hasActionItem = charges > 0
                ? CombatLoadout.findNonGlowstoneSlot(context.client()) >= 0
                : context.client().player.getOffHandStack().isOf(Items.GLOWSTONE)
                    || CombatLoadout.findItem(context.client(), Items.GLOWSTONE) >= 0;
            if (hasActionItem) {
                target = hit;
            }
        }
        if (target == null) {
            releaseIntent();
            return;
        }
        requestRotation(target.getPos(), PRIORITY);
    }

    @Override
    public void onActionTick(ModuleContext context) {
        BlockHitResult selected = target;
        if (selected == null || context.client().player == null
            || context.client().player.age - lastActionAge < 2) {
            return;
        }
        ActionScheduler.getInstance().submit(this, PRIORITY, client -> {
            ModuleContext current = new ModuleContext(client, context.module());
            if (client.player == null || client.interactionManager == null
                || !(client.crosshairTarget instanceof BlockHitResult crosshair)
                || !crosshair.getBlockPos().equals(selected.getBlockPos())
                || !validAnchor(current, selected)
                || !Targeting.validBlockInteraction(client, selected,
                    client.player.getBlockInteractionRange())
                || !rotationReady(selected.getPos(), 7.5D)) {
                return;
            }
            BlockState state = client.world.getBlockState(selected.getBlockPos());
            int charges = state.get(RespawnAnchorBlock.CHARGES);
            if (charges == 0) {
                charge(current, selected);
            } else {
                detonate(current, selected);
            }
        });
    }

    @Override
    protected void clearTarget() {
        target = null;
    }

    @Override
    protected void resetFeatureState() {
        lastActionAge = Integer.MIN_VALUE / 2;
    }

    private boolean validAnchor(ModuleContext context, BlockHitResult hit) {
        if (context.client().player == null || context.client().world == null || hit == null
            || context.client().currentScreen != null
            || context.client().interactionManager == null
            || context.client().player.hasVehicle() || context.client().player.isUsingItem()
            || context.client().interactionManager.isBreakingBlock()
            || context.client().world.getRegistryKey().equals(World.NETHER)
            || !context.client().world.getBlockState(hit.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)
            || !context.client().player.canInteractWithBlockAt(hit.getBlockPos(), 0.0D)
            || context.client().player.getEyePos().squaredDistanceTo(hit.getPos())
                > Math.pow(context.client().player.getBlockInteractionRange(), 2.0D)) {
            return false;
        }
        Vec3d explosion = Vec3d.ofCenter(hit.getBlockPos());
        double enemyRange = context.slider("Enemy range", 5.0D);
        PlayerEntity enemy = ExplosionSafety.bestEnemy(context.client(), friends, explosion, enemyRange);
        if (enemy == null) {
            return false;
        }
        return !context.toggle("Safe health", true)
            || ExplosionSafety.wouldSurvive(context.client().player, explosion, 5.0D);
    }

    private void charge(ModuleContext context, BlockHitResult hit) {
        var client = context.client();
        if (client.player.getOffHandStack().isOf(Items.GLOWSTONE)) {
            client.interactionManager.interactBlock(client.player, Hand.OFF_HAND, hit);
            client.player.swingHand(Hand.OFF_HAND);
            lastActionAge = client.player.age;
            return;
        }
        int slot = CombatLoadout.findItem(client, Items.GLOWSTONE);
        if (slot < 0) {
            return;
        }
        CombatLoadout.runWithSlot(this, client, slot, PRIORITY,
            context.toggle("Silent swap", true), () -> {
            client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, hit);
            client.player.swingHand(Hand.MAIN_HAND);
            lastActionAge = client.player.age;
        });
    }

    private void detonate(ModuleContext context, BlockHitResult hit) {
        var client = context.client();
        int slot = CombatLoadout.findNonGlowstoneSlot(client);
        if (slot < 0) {
            return;
        }
        CombatLoadout.runWithSlot(this, client, slot, PRIORITY,
            context.toggle("Silent swap", true), () -> {
            client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, hit);
            client.player.swingHand(Hand.MAIN_HAND);
            lastActionAge = client.player.age;
        });
    }
}
