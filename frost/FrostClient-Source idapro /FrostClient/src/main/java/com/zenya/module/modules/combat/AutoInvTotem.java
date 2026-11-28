package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.mixin.ScreenHandlerAccessor;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import com.zenya.utils.TimerUtils;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;

public final class AutoInvTotem extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Legit", "Blatant", "Random", "Legit");
    private final Setting<Float> delay = new Setting<>("Delay", 0.0f, 0.0f, 20.0f);
    private final Setting<Boolean> hotbar = new Setting<>("Hotbar", true);
    private final Setting<Integer> totemSlot = new Setting<>("Totem Slot", 1, 1, 9);
    private final Setting<Boolean> autoSwitch = new Setting<>("Auto Switch", false);
    private final Setting<Boolean> forceTotem = new Setting<>("Force Totem", false);
    private final Setting<Boolean> autoOpen = new Setting<>("Auto Open", false);
    private final Setting<Float> stayOpenFor = new Setting<>("Stay Open For", 0.0f, 0.0f, 20.0f);

    int openClock = -1;
    int closeClock = -1;
    TimerUtils openTimer = new TimerUtils();
    TimerUtils closeTimer = new TimerUtils();
    private long tick;
    private long nextInventoryClick;
    private int confirmedDoneTicks;
    private int pendingTarget = -1;
    private int pendingDestination = -1;
    private int pendingRevision;
    private long pendingSinceTick;

    public AutoInvTotem() {
        super("AutoInvTotem", Category.COMBAT);
        setDescription("Automatically equips a totem in your offhand and main hand if empty");
        addSetting(mode);
        addSetting(delay);
        addSetting(hotbar);
        addSetting(totemSlot);
        addSetting(autoSwitch);
        addSetting(forceTotem);
        addSetting(autoOpen);
        addSetting(stayOpenFor);
    }

    @Override
    public void onEnable() {
        openClock = -1;
        closeClock = -1;
        tick = 0L;
        nextInventoryClick = 0L;
        confirmedDoneTicks = 0;
        pendingTarget = -1;
        pendingDestination = -1;
        pendingRevision = -1;
        pendingSinceTick = -1L;
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        tick++;

        if (shouldOpen() && autoOpen.getValue() && mc.currentScreen == null) {
            mc.setScreen(new net.minecraft.client.gui.screen.ingame.InventoryScreen((PlayerEntity) mc.player));
        }
        boolean inventoryOpen = mc.currentScreen instanceof InventoryScreen;
        if (!inventoryOpen) {
            openClock = -1;
            closeClock = -1;
            confirmedDoneTicks = 0;
            return;
        }
        if (openClock == -1) openClock = delay.getValue().intValue();
        if (closeClock == -1) closeClock = stayOpenFor.getValue().intValue();
        if (openClock > 0) {
            openClock--;
            return;
        }
        PlayerInventory inventory = mc.player.getInventory();
        if (autoSwitch.getValue()) {
            int selected = Math.max(0, Math.min(8, totemSlot.getValue() - 1));
            if (inventory.getSelectedSlot() != selected) {
                PvpInputManager.tapHotbarSlot("auto-inv-totem", selected);
            }
        }
        PlayerScreenHandler handler = ((InventoryScreen) mc.currentScreen).getScreenHandler();
        // The screen creates its own handler instance on some client versions;
        // comparing object identity with currentScreenHandler can therefore
        // incorrectly abort the transfer. The screen handler itself is the
        // authoritative target for inventory clicks.
        if (!handler.getCursorStack().isEmpty()) return;
        if (pendingTarget >= 0) {
            int revision = ((ScreenHandlerAccessor) handler).zenya$getRevision();
            // A local click changes stacks optimistically. Accept the move as
            // soon as both destinations contain totems; otherwise retry after
            // a short server round-trip window instead of getting stuck.
            boolean destinationReady = mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
                    && (!hotbar.getValue() || inventory.getStack(totemSlot.getValue() - 1).isOf(Items.TOTEM_OF_UNDYING));
            if (destinationReady) {
                pendingTarget = -1;
                pendingDestination = -1;
                pendingRevision = -1;
                pendingSinceTick = -1L;
            } else {
                // Never treat the source slot alone as confirmation: a
                // rejected SWAP can leave it unchanged. Retry quickly if the
                // authoritative destination has not arrived yet.
                if (tick - pendingSinceTick < 3L) return;
                pendingTarget = -1;
                pendingDestination = -1;
                pendingRevision = -1;
                pendingSinceTick = -1L;
                nextInventoryClick = tick + 1L;
            }
        }
        if (tick < nextInventoryClick) return;
        if (openClock <= 0) {
            if (inventory.getStack(40).getItem() != Items.TOTEM_OF_UNDYING) {
                int reserved = hotbar.getValue() ? Math.max(0, Math.min(8, totemSlot.getValue() - 1)) : -1;
                int slot = findTotemHandlerSlot(reserved);
                if (slot == -1) slot = findTotemHandlerSlot(-1);
                if (slot != -1) {
                    confirmedDoneTicks = 0;
                    int revisionBefore = ((ScreenHandlerAccessor) handler).zenya$getRevision();
                    mc.interactionManager.clickSlot(handler.syncId, slot, 40, SlotActionType.SWAP, mc.player);
                    armClickCooldown(40, 40, revisionBefore);
                    return;
                }
            }
            if (hotbar.getValue() && (inventory.getStack(totemSlot.getValue() - 1).isEmpty() || forceTotem.getValue() && inventory.getStack(totemSlot.getValue() - 1).getItem() != Items.TOTEM_OF_UNDYING)) {
                int configuredHotbarSlot = Math.max(0, Math.min(8, totemSlot.getValue() - 1));
                int slot = findTotemHandlerSlot(configuredHotbarSlot);
                if (slot != -1) {
                    confirmedDoneTicks = 0;
                    int revisionBefore = ((ScreenHandlerAccessor) handler).zenya$getRevision();
                    mc.interactionManager.clickSlot(handler.syncId, slot, configuredHotbarSlot, SlotActionType.SWAP, mc.player);
                    armClickCooldown(slot, configuredHotbarSlot, revisionBefore);
                    return;
                }
            }
            if (isDone()) confirmedDoneTicks++;
            else confirmedDoneTicks = 0;
            // Keep the inventory open for ten stable client ticks. This gives
            // the server's authoritative slot revision time to arrive before
            // closing, preventing optimistic client swaps from becoming ghosts.
            if (confirmedDoneTicks >= 20 && autoOpen.getValue()) {
                if (closeClock != 0) {
                    closeClock--;
                    return;
                }
                mc.currentScreen.close();
                closeClock = stayOpenFor.getValue().intValue();
            }
        }
    }

    public boolean isDone() {
        if (mc.player == null) return false;
        if (hotbar.getValue()) {
            return mc.player.getInventory().getStack(totemSlot.getValue() - 1).getItem() == Items.TOTEM_OF_UNDYING
                    && mc.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING
                    && mc.currentScreen instanceof InventoryScreen;
        }
        return mc.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING
                && mc.currentScreen instanceof InventoryScreen;
    }

    public boolean shouldOpen() {
        if (mc.player == null) return false;
        if (hotbar.getValue()) {
            return (mc.player.getOffHandStack().getItem() != Items.TOTEM_OF_UNDYING || mc.player.getInventory().getStack(totemSlot.getValue() - 1).getItem() != Items.TOTEM_OF_UNDYING) && !(mc.currentScreen instanceof InventoryScreen) && hasInventoryTotem();
        }
        return mc.player.getOffHandStack().getItem() != Items.TOTEM_OF_UNDYING && !(mc.currentScreen instanceof InventoryScreen) && hasInventoryTotem();
    }

    private void armClickCooldown(int targetInventorySlot, int destinationSlot, int revisionBeforeClick) {
        // One client tick is enough between swaps; the pending revision check
        // still prevents duplicate/ghost clicks while the server confirms it.
        int safeMinimum = 1;
        nextInventoryClick = tick + Math.max(safeMinimum, delay.getValue().intValue());
        pendingTarget = targetInventorySlot;
        pendingDestination = destinationSlot;
        pendingRevision = revisionBeforeClick;
        pendingSinceTick = tick;
    }

    private boolean hasInventoryTotem() {
        if (mc.player == null) return false;
        for (int inventorySlot = 0; inventorySlot < 36; inventorySlot++) {
            if (mc.player.getInventory().getStack(inventorySlot).isOf(Items.TOTEM_OF_UNDYING)) return true;
        }
        return false;
    }

    /** Converts player-inventory indexes to PlayerScreenHandler slot IDs.
     * Main inventory IDs are 9-35; hotbar IDs are 36-44. */
    private int findTotemHandlerSlot(int excludedHotbarSlot) {
        if (mc.player == null) return -1;
        ArrayList<Integer> matches = new ArrayList<>();
        PlayerInventory inventory = mc.player.getInventory();
        for (int inventorySlot = 0; inventorySlot < 36; inventorySlot++) {
            if (inventorySlot == excludedHotbarSlot) continue;
            if (!inventory.getStack(inventorySlot).isOf(Items.TOTEM_OF_UNDYING)) continue;
            matches.add(inventorySlot < 9 ? 36 + inventorySlot : inventorySlot);
        }
        if (matches.isEmpty()) return -1;
        if (mode.is("Random")) return matches.get(ThreadLocalRandom.current().nextInt(matches.size()));
        return matches.get(0);
    }
}
