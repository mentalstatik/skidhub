package dev.celeste.module.impl.combat;

import dev.celeste.action.ActionScheduler;
import dev.celeste.action.GameplayFoundation;
import dev.celeste.module.expansion.inventory.InventorySupport;
import dev.celeste.silent.SilentSlotManager;
import net.minecraft.client.MinecraftClient;
import dev.celeste.module.ModuleContext;
import dev.celeste.module.ModuleFeature;
import dev.celeste.rotation.Rotation;
import dev.celeste.module.impl.combat.VanillaCombatReach;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.world.ClientWorld;

/**
 * Keybind-triggered crystal sequence.
 */
public final class KeyCrystalFeature implements ModuleFeature {
    private static final int PRIORITY = 70;
    private boolean actionDown;
    private int lastActionAge = Integer.MIN_VALUE / 2;
    private Plan plan;

    @Override
    public String name() {
        return "Key Crystal";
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
        if (rising && delayElapsed(context)) {
            plan = capture(client, context);
        }
        if (plan == null || client.world != plan.world || client.player.age > plan.expiresAtAge) {
            clear();
            return;
        }
        if (plan.crystal != null) {
            InventorySupport.requestRotation(this, client.player, plan.aim, PRIORITY, 180.0F, 90.0F);
        } else if (plan.hit != null) {
            InventorySupport.requestRotation(this, client.player, plan.aim, PRIORITY, 180.0F, 90.0F);
        }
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
                || !InventorySupport.rotationReady(this, selected.rotation, 8.0F)) {
            clear();
            return;
        }
        
        if (selected.crystal != null) {
            // Try to break crystal
            if (!(client.crosshairTarget instanceof EntityHitResult hit) || hit.getEntity() != selected.crystal
                    || !selected.crystal.isAlive() || selected.crystal.isRemoved()
                    || !VanillaCombatReach.canAttack(client, selected.crystal,
                            client.player.getInventory().getSelectedSlot(), 3.0D, true)
                    || (context.toggle("Anti suicide", true)
                            && !survives(client, selected.crystal.getEntityPos(), 6.0D))) {
                clear();
                return;
            }
            client.interactionManager.attackEntity(client.player, selected.crystal);
            client.player.swingHand(Hand.MAIN_HAND);
            lastActionAge = client.player.age;
            clear();
            return;
        }
        
        if (selected.hit != null) {
            // Try to place crystal
            if (!validPlacement(client, selected.hit)
                    || !InventorySupport.sameHit(client.crosshairTarget, selected.hit)
                    || (context.toggle("Anti suicide", true)
                            && !survives(client, Vec3d.ofBottomCenter(selected.hit.getBlockPos().up()), 6.0D))) {
                clear();
                return;
            }
            if (client.player.getOffHandStack().isOf(Items.END_CRYSTAL)) {
                if (InventorySupport.interactBlock(client, Hand.OFF_HAND, selected.hit)) {
                    lastActionAge = client.player.age;
                }
                clear();
                return;
            }
            int slot = InventorySupport.hotbarSlot(client, Items.END_CRYSTAL);
            if (slot >= 0) {
                SilentSlotManager.getInstance().runWithSlot(this, slot, PRIORITY,
                        context.toggle("Silent swap", true), () -> {
                            if (validPlacement(client, selected.hit)
                                    && InventorySupport.interactBlock(client, Hand.MAIN_HAND, selected.hit)) {
                                lastActionAge = client.player.age;
                            }
                        });
            }
            clear();
        }
    }

    private Plan capture(MinecraftClient client, ModuleContext context) {
        if (client.crosshairTarget instanceof EntityHitResult hit
                && hit.getEntity() instanceof EndCrystalEntity crystal
                && crystal.isAlive() && !crystal.isRemoved()
                && client.player.canAttackEntityIn(crystal.getBoundingBox(), 0.0D)
                && (!context.toggle("Anti suicide", true) || survives(client, crystal.getEntityPos(), 6.0D))) {
            Vec3d aim = crystal.getBoundingBox().getCenter();
            return new Plan(client.world, crystal, null, aim,
                    InventorySupport.lookAt(client.player, aim), client.player.age + 8);
        }
        if (client.crosshairTarget instanceof BlockHitResult hit && validPlacement(client, hit)
                && (!context.toggle("Anti suicide", true)
                        || survives(client, Vec3d.ofBottomCenter(hit.getBlockPos().up()), 6.0D))) {
            return new Plan(client.world, null, hit, hit.getPos(),
                    InventorySupport.lookAt(client.player, hit.getPos()), client.player.age + 8);
        }
        return null;
    }

    private static boolean validPlacement(MinecraftClient client, BlockHitResult hit) {
        if (hit == null || hit.getSide() != Direction.UP || client.player == null || client.world == null
                || !client.player.canInteractWithBlockAt(hit.getBlockPos(), 0.0D)
                || client.player.getEyePos().squaredDistanceTo(hit.getPos())
                        > Math.pow(client.player.getBlockInteractionRange(), 2.0D)) return false;
        BlockPos base = hit.getBlockPos();
        if (!client.world.getBlockState(base).isOf(Blocks.OBSIDIAN)
                && !client.world.getBlockState(base).isOf(Blocks.BEDROCK)) return false;
        BlockPos crystalPos = base.up();
        return client.world.isAir(crystalPos)
                && client.world.getOtherEntities(null, new Box(crystalPos).stretch(0.0D, 1.0D, 0.0D), Entity::isAlive).isEmpty()
                && (client.player.getOffHandStack().isOf(Items.END_CRYSTAL)
                        || InventorySupport.hotbarSlot(client, Items.END_CRYSTAL) >= 0);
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

    private record Plan(ClientWorld world, EndCrystalEntity crystal, BlockHitResult hit,
                        Vec3d aim, Rotation rotation, int expiresAtAge) { }
}
