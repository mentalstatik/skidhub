package dev.celeste.module.expansion.inventory;

import dev.celeste.action.ActionScheduler;
import dev.celeste.action.GameplayFoundation;
import dev.celeste.module.ModuleContext;
import dev.celeste.module.ModuleFeature;
import dev.celeste.rotation.Rotation;
import dev.celeste.silent.SilentSlotManager;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

/** Volt/Silk KeyAnchor concept: one validated place, charge, or detonate action per press. */
final class KeyAnchorFeature implements ModuleFeature {
    private static final int PRIORITY = 210;
    private boolean actionDown;
    private int lastActionAge = Integer.MIN_VALUE / 2;
    private Plan plan;

    @Override
    public String name() {
        return "Key Anchor";
    }

    @Override
    public void onEnable(ModuleContext context) {
        actionDown = InventorySupport.actionKeyDown(context);
    }

    @Override
    public void onStartTick(ModuleContext context) {
        MinecraftClient client = context.client();
        boolean down = InventorySupport.actionKeyDown(context);
        boolean rising = down && !actionDown;
        actionDown = down;
        if (!InventorySupport.playable(client)) {
            clear();
            return;
        }
        if (rising && delayElapsed(context)) plan = capture(client, context);
        if (plan == null || client.world != plan.world || client.player.age > plan.expiresAtAge) {
            clear();
            return;
        }
        InventorySupport.requestRotation(this, client.player, plan.hit.getPos(), PRIORITY, 180.0F, 90.0F);
    }

    @Override
    public void onActionTick(ModuleContext context) {
        Plan selected = plan;
        if (selected == null || !InventorySupport.rotationReady(this, selected.rotation, 8.0F)) return;
        ActionScheduler.getInstance().submit(this, PRIORITY, client -> execute(client, context, selected));
    }

    private void execute(MinecraftClient client, ModuleContext context, Plan selected) {
        if (plan != selected || !InventorySupport.playable(client) || client.world != selected.world
            || !context.module().enabled() || !delayElapsed(context)
            || !InventorySupport.sameHit(client.crosshairTarget, selected.hit)
            || !InventorySupport.rotationReady(this, selected.rotation, 8.0F)) {
            clear();
            return;
        }
        boolean success = switch (selected.action) {
            case PLACE -> place(context, selected.hit);
            case CHARGE -> charge(context, selected.hit);
            case DETONATE -> detonate(client, context, selected.hit);
        };
        if (success) lastActionAge = client.player.age;
        clear();
    }

    private boolean place(ModuleContext context, BlockHitResult hit) {
        MinecraftClient client = context.client();
        if (!validPlace(client, hit)) return false;
        int slot = InventorySupport.hotbarSlot(client, Items.RESPAWN_ANCHOR);
        if (slot < 0) return false;
        final boolean[] success = {false};
        SilentSlotManager.getInstance().runWithSlot(this, slot, PRIORITY,
            context.toggle("Silent swap", true),
            () -> success[0] = validPlace(client, hit)
                && InventorySupport.interactBlock(client, Hand.MAIN_HAND, hit));
        return success[0];
    }

    private boolean charge(ModuleContext context, BlockHitResult hit) {
        MinecraftClient client = context.client();
        if (!validAnchor(client, hit, 0)) return false;
        if (client.player.getOffHandStack().isOf(Items.GLOWSTONE)) {
            return InventorySupport.interactBlock(client, Hand.OFF_HAND, hit);
        }
        int slot = InventorySupport.hotbarSlot(client, Items.GLOWSTONE);
        if (slot < 0) return false;
        final boolean[] success = {false};
        SilentSlotManager.getInstance().runWithSlot(this, slot, PRIORITY,
            context.toggle("Silent swap", true),
            () -> success[0] = validAnchor(client, hit, 0)
                && InventorySupport.interactBlock(client, Hand.MAIN_HAND, hit));
        return success[0];
    }

    private boolean detonate(MinecraftClient client, ModuleContext context, BlockHitResult hit) {
        if (!validAnchor(client, hit, 1) || client.world.getRegistryKey().equals(World.NETHER)
            || (context.toggle("Anti suicide", true)
                && !survives(client, Vec3d.ofCenter(hit.getBlockPos()), 5.0D))) return false;
        int slot = nonGlowstoneSlot(client);
        if (slot < 0) return false;
        final boolean[] success = {false};
        SilentSlotManager.getInstance().runWithSlot(this, slot, PRIORITY,
            context.toggle("Silent swap", true),
            () -> success[0] = validAnchor(client, hit, 1)
                && InventorySupport.interactBlock(client, Hand.MAIN_HAND, hit));
        return success[0];
    }

    private Plan capture(MinecraftClient client, ModuleContext context) {
        if (!(client.crosshairTarget instanceof BlockHitResult hit)
            || client.player.squaredDistanceTo(hit.getPos()) > 25.0D) return null;
        BlockState state = client.world.getBlockState(hit.getBlockPos());
        Action action;
        if (state.isOf(Blocks.RESPAWN_ANCHOR)) {
            int charges = state.get(RespawnAnchorBlock.CHARGES);
            if (charges == 0) {
                if (client.player.getOffHandStack().isOf(Items.GLOWSTONE)
                    || InventorySupport.hotbarSlot(client, Items.GLOWSTONE) >= 0) action = Action.CHARGE;
                else return null;
            } else {
                if (client.world.getRegistryKey().equals(World.NETHER)
                    || (context.toggle("Anti suicide", true)
                        && !survives(client, Vec3d.ofCenter(hit.getBlockPos()), 5.0D))
                    || nonGlowstoneSlot(client) < 0) return null;
                action = Action.DETONATE;
            }
        } else {
            if (!validPlace(client, hit) || InventorySupport.hotbarSlot(client, Items.RESPAWN_ANCHOR) < 0) return null;
            action = Action.PLACE;
        }
        return new Plan(client.world, hit, action, InventorySupport.lookAt(client.player, hit.getPos()),
            client.player.age + 8);
    }

    private static boolean validAnchor(MinecraftClient client, BlockHitResult hit, int minimumCharges) {
        if (hit == null || client.player == null || client.world == null
            || client.player.squaredDistanceTo(hit.getPos()) > 25.0D
            || !client.world.getBlockState(hit.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)) return false;
        return client.world.getBlockState(hit.getBlockPos()).get(RespawnAnchorBlock.CHARGES) >= minimumCharges;
    }

    private static boolean validPlace(MinecraftClient client, BlockHitResult hit) {
        if (hit == null || client.player == null || client.world == null
            || client.player.squaredDistanceTo(hit.getPos()) > 25.0D) return false;
        BlockPos target = hit.getBlockPos().offset(hit.getSide());
        return client.world.isInBuildLimit(target) && client.world.getWorldBorder().contains(target)
            && client.world.getBlockState(target).isReplaceable()
            && !target.equals(client.player.getBlockPos()) && !target.equals(client.player.getBlockPos().up());
    }

    private static int nonGlowstoneSlot(MinecraftClient client) {
        return InventorySupport.hotbarSlot(client, stack -> !stack.isEmpty()
            && !stack.isOf(Items.GLOWSTONE) && !stack.isOf(Items.RESPAWN_ANCHOR));
    }

    private static boolean survives(MinecraftClient client, Vec3d explosion, double power) {
        double radius = power * 2.0D;
        double distance = Math.sqrt(client.player.squaredDistanceTo(explosion));
        double impact = Math.max(0.0D, 1.0D - distance / radius);
        double damage = (((impact * impact + impact) * 0.5D * 7.0D * radius) + 1.0D) * 1.5D;
        return damage + 2.0D < client.player.getHealth() + client.player.getAbsorptionAmount();
    }

    private boolean delayElapsed(ModuleContext context) {
        return context.client().player != null && context.client().player.age - lastActionAge
            >= Math.max(0, (int) Math.round(context.slider("Delay", 2.0D)));
    }

    @Override
    public void onDisable(ModuleContext context) { reset(); }

    @Override
    public void onWorldChanged(ModuleContext context) { reset(); }

    private void reset() {
        actionDown = false;
        lastActionAge = Integer.MIN_VALUE / 2;
        clear();
    }

    private void clear() {
        plan = null;
        GameplayFoundation.releaseOwner(this);
    }

    private enum Action { PLACE, CHARGE, DETONATE }
    private record Plan(ClientWorld world, BlockHitResult hit, Action action,
                        Rotation rotation, int expiresAtAge) { }
}
