package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.setting.ModeSetting;
import com.zenya.utils.InventoryUtils;
import com.zenya.utils.PvpInputManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;

/** Places a cobweb at the feet of the player under the crosshair. */
public final class AutoCobweb extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Always", "Always", "Keybinded");
    private final Setting<Float> range = new Setting<>("Range", 4.5f, 1.0f, 6.0f);
    private final Setting<Integer> cooldownTicks = new Setting<>("Cooldown", 4, 0, 20);
    private final Setting<Boolean> switchBack = new Setting<>("Switch Back", false);
    private int previousSlot = -1;
    private int cooldown;
    private BlockHitResult pendingPlacement;
    private BlockPos pendingBlockPos;
    private String pendingTargetName;
    private int pendingAge;
    private int requestedSlot = -1;
    private int switchAge;
    private int placementAttempts;

    public AutoCobweb() {
        super("Auto Cobweb", Category.COMBAT);
        setDescription("Places a cobweb at the feet of the player under your crosshair");
        addSetting(mode);
        addSetting(range); addSetting(cooldownTicks); addSetting(switchBack);
    }

    @Override public void onEnable() { previousSlot = -1; cooldown = 0; pendingPlacement = null; pendingBlockPos = null; pendingTargetName = null; pendingAge = 0; requestedSlot = -1; switchAge = 0; placementAttempts = 0; }
    @Override public void onDisable() { pendingPlacement = null; pendingBlockPos = null; pendingTargetName = null; requestedSlot = -1; switchAge = 0; PvpInputManager.release("auto-cobweb"); restoreSlot(); }

    /** In Keybinded mode the module bind arms one placement, then disables itself. */
    @Override public void onBindPressed() {
        if (mode.is("Keybinded")) {
            if (isEnabled()) setEnabled(false);
            else setEnabled(true);
        } else {
            super.onBindPressed();
        }
    }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null || mc.currentScreen != null || mc.interactionManager == null) return;
        if (cooldown > 0) { cooldown--; return; }
        if (pendingPlacement != null || pendingBlockPos != null) {
            // An accepted interaction is not proof that the server placed the
            // block. Wait for the normal world update before reporting success.
            if (pendingBlockPos != null && mc.world.getBlockState(pendingBlockPos).isOf(Blocks.COBWEB)) {
                finishPlacement();
                return;
            }
            if (++pendingAge >= 2 && placementAttempts < 2 && pendingBlockPos != null
                    && mc.world.getBlockState(pendingBlockPos).isReplaceable()) {
                BlockHitResult retry = findPlacementFace(pendingBlockPos);
                if (retry != null) {
                    pendingPlacement = retry;
                    pendingAge = 0;
                    consumeVirtualUse();
                    return;
                }
            }
            if (pendingAge > 6) {
                pendingPlacement = null;
                pendingBlockPos = null;
                pendingTargetName = null;
                pendingAge = 0;
            }
            return;
        }
        if (!(mc.crosshairTarget instanceof EntityHitResult hit) || !(hit.getEntity() instanceof PlayerEntity target) || target == mc.player || target.isDead()) return;
        if (mc.player.distanceTo(target) > range.getValue()) return;
        if (!InventoryUtils.hasItemInHotbar(item -> item == Items.COBWEB)) return;
        if (!mc.player.getMainHandStack().isOf(Items.COBWEB)) {
            int cobwebSlot = findCobwebSlot();
            if (cobwebSlot < 0) return;
            if (previousSlot < 0) previousSlot = mc.player.getInventory().getSelectedSlot();
            // Use the same virtual hotbar-key path as the other combat
            // modules, rather than mutating the selected slot directly.
            if (requestedSlot != cobwebSlot || ++switchAge >= 2) {
                requestedSlot = cobwebSlot;
                switchAge = 0;
                // Queue the real number-key event; the helper also mirrors the
                // selected slot exactly as vanilla would after consuming it.
                PvpInputManager.tapHotbarSlot("auto-cobweb", cobwebSlot);
            }
            return;
        }
        requestedSlot = -1;
        switchAge = 0;
        var pos = target.getBlockPos();
        if (!mc.world.getBlockState(pos).isReplaceable()) return;
        BlockHitResult placement = findPlacementFace(pos);
        if (placement == null) return;
        pendingPlacement = placement;
        pendingBlockPos = pos;
        pendingTargetName = target.getName().getString();
        pendingAge = 0;
        placementAttempts = 0;
        // Placement is performed once through the normal interaction manager
        // from the tick path. No synthetic mouse click or packet is created.
        consumeVirtualUse();
    }

    /** Called from the normal input hook for one queued use-key event. */
    public boolean consumeVirtualUse() {
        if (pendingPlacement == null || pendingBlockPos == null || mc.player == null || mc.interactionManager == null) return false;
        BlockHitResult placement = pendingPlacement;
        pendingPlacement = null;
        pendingBlockPos = placement.getBlockPos().offset(placement.getSide());
        placementAttempts++;
        boolean accepted = mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, placement).isAccepted();
        if (!accepted) {
            pendingAge = 2;
            return false;
        }
        mc.player.swingHand(Hand.MAIN_HAND);
        pendingAge = 0;
        return true;
    }

    private void finishPlacement() {
        pendingPlacement = null;
        pendingBlockPos = null;
        pendingAge = 0;
        cooldown = cooldownTicks.getValue();
        if (mode.is("Keybinded")) {
            com.zenya.module.modules.client.Hud.pushDetectionNotification(
                    "Cobweb Placed", pendingTargetName == null ? "Target" : pendingTargetName, Items.COBWEB);
            setEnabled(false);
        }
        pendingTargetName = null;
        if (switchBack.getValue()) restoreSlot();
    }

    /**
     * Finds a real neighboring support block and returns a hit on the face
     * facing the replaceable destination. The hit vector is always on the
     * selected face, so its relative cursor coordinates stay within [0, 1].
     */
    private BlockHitResult findPlacementFace(BlockPos destination) {
        if (mc.world == null || !mc.world.getBlockState(destination).isReplaceable()) return null;
        Direction[] order = {Direction.DOWN, Direction.UP, Direction.NORTH,
                Direction.SOUTH, Direction.WEST, Direction.EAST};
        for (Direction face : order) {
            BlockPos support = destination.offset(face.getOpposite());
            var supportState = mc.world.getBlockState(support);
            if (supportState.isAir() || supportState.isReplaceable()) continue;
            if (supportState.getCollisionShape(mc.world, support).isEmpty()) continue;
            Vec3d hitVec = Vec3d.ofCenter(support).add(
                    face.getOffsetX() * 0.5,
                    face.getOffsetY() * 0.5,
                    face.getOffsetZ() * 0.5);
            return new BlockHitResult(hitVec, face, support, false);
        }
        return null;
    }

    private int findCobwebSlot() {
        for (int slot = 0; slot < 9; slot++) {
            if (mc.player.getInventory().getStack(slot).isOf(Items.COBWEB)) return slot;
        }
        return -1;
    }

    private void restoreSlot() {
        if (previousSlot >= 0 && mc.player != null) {
            PvpInputManager.tapHotbarSlotEvent("auto-cobweb-restore", previousSlot);
            previousSlot = -1;
        }
    }
}
