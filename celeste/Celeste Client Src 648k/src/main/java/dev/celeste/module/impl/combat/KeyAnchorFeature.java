package dev.celeste.module.impl.combat;

import dev.celeste.action.ActionScheduler;
import dev.celeste.action.GameplayFoundation;
import dev.celeste.module.expansion.inventory.InventorySupport;
import net.minecraft.client.MinecraftClient;
import dev.celeste.module.ModuleContext;
import dev.celeste.module.ModuleFeature;
import dev.celeste.rotation.Rotation;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.world.ClientWorld;

/**
 * Keybind-triggered anchor sequence.
 */
public final class KeyAnchorFeature implements ModuleFeature {
    private static final int PRIORITY = 75;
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
        if (rising && delayElapsed(context)) {
            plan = capture(client, context);
        }
        if (plan == null || client.world != plan.world || client.player.age > plan.expiresAtAge) {
            clear();
            return;
        }
        InventorySupport.requestRotation(this, client.player, plan.targetPos, PRIORITY, 180.0F, 90.0F);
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
        
        // Try to place respawn anchor
        int slot = InventorySupport.hotbarSlot(client, Items.RESPAWN_ANCHOR);
        if (slot < 0) {
            clear();
            return;
        }
        
        boolean success = InventorySupport.interactBlock(client, Hand.MAIN_HAND, selected.hit);
        if (success) {
            lastActionAge = client.player.age;
        }
        clear();
    }

    private Plan capture(MinecraftClient client, ModuleContext context) {
        if (!(client.crosshairTarget instanceof BlockHitResult hit)
                || client.player.squaredDistanceTo(hit.getPos()) > 25.0D) {
            return null;
        }
        
        // Place anchor 2 blocks in the direction we're looking
        Vec3d targetPos = hit.getPos().add(
                hit.getSide().getVector().getX() * 2.0,
                hit.getSide().getVector().getY() * 2.0,
                hit.getSide().getVector().getZ() * 2.0);
                
        return new Plan(client.world, hit, targetPos,
                InventorySupport.lookAt(client.player, targetPos),
                client.player.age + 8);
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

    private record Plan(ClientWorld world, BlockHitResult hit, Vec3d targetPos,
                        Rotation rotation, int expiresAtAge) { }
}
