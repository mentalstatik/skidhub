package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class GambleRigger extends Module {

    private static final int GRID;

    private static final int INV_START;

    private static final int INV_END;

    private static final int MOVE;

    private static final int QMOVE;

    public final NumberSetting clickDelay = this.addSetting(new NumberSetting("Click Delay", "Ticks between each moved stack. 0 = instant (whole grid in one tick); raise it only if a server flags rapid container clicks.", 0.0, 0.0, 10.0, 1.0).withLabel(delayTicks -> (int) delayTicks <= 0 ? "Instant" : (int) delayTicks + " tick"));

    public final BoolSetting keepStays = this.addSetting(new BoolSetting("Keep Slot Stays", "Leave the picked slot untouched in the container (someone else refills it). Off: pull it out too and restore leaves it empty.", true));

    public final BoolSetting chatFeedback = this.addSetting(new BoolSetting("Chat Feedback", "Print what the rigger is doing to chat.", true));

    private final MinecraftClient mc = MinecraftClient.getInstance();

    private GamblePhase phase = GamblePhase.IDLE;

    private int keepSlot = -1;

    private int containerId = -1;

    private final ItemStack[] snapshot = new ItemStack[9];

    private final int[] parked = new int[9];

    private final Deque<int[]> queue = new ArrayDeque<>();

    private int delay = 0;

    public GambleRigger() {
        super("GambleRigger", "Rig a dispenser/dropper gamble — a fake slot-panel keypad that pulls every slot but the one you keep, then restores the exact layout.", Category.MISC);
    }

    public GamblePhase phase() {
        return this.phase;
    }

    public int keepSlot() {
        return this.keepSlot;
    }

    public int queued() {
        return this.queue.size();
    }

    public boolean busy() {
        return this.phase == GamblePhase.EXTRACTING || this.phase == GamblePhase.RESTORING;
    }

    public boolean canExtract() {
        return this.phase == GamblePhase.IDLE && this.dispenserOpen();
    }

    public boolean canRestore() {
        return this.phase == GamblePhase.EXTRACTED && this.dispenserOpen();
    }

    public void requestKeep(int keepIndex) {
        if (this.canExtract() && keepIndex >= 0 && keepIndex < 9) {
            ClientPlayerEntity entity = this.mc.player;
            if (entity != null && entity.currentScreenHandler instanceof Generic3x3ContainerScreenHandler generic3x3ContainerScreenHandler) {
                this.containerId = generic3x3ContainerScreenHandler.syncId;
                this.keepSlot = keepIndex;
                this.queue.clear();
                this.delay = 0;
                boolean[] occupied = new boolean[45];
                int overflowCount = 0;
                for (int slot = 0; slot < 9; slot++) {
                    this.snapshot[slot] = generic3x3ContainerScreenHandler.getSlot(slot).getStack().copy();
                    this.parked[slot] = -1;
                }
                for (int slot = 0; slot < 9; slot++) {
                    if ((!this.keepStays.get() || slot != this.keepSlot) && !this.snapshot[slot].isEmpty()) {
                        int emptyInvSlot = this.firstEmptyInv(generic3x3ContainerScreenHandler, occupied);
                        if (emptyInvSlot >= 0) {
                            occupied[emptyInvSlot] = true;
                            this.parked[slot] = emptyInvSlot;
                            this.queue.add(new int[] { 0, slot, emptyInvSlot });
                        } else {
                            overflowCount++;
                            this.queue.add(new int[] { 1, slot, 0 });
                        }
                    }
                }
                if (this.queue.isEmpty()) {
                    this.phase = GamblePhase.EXTRACTED;
                    this.feedback("§dGambleRigger §7» grid empty — nothing to take, click §fRestore §7when done");
                } else {
                    this.phase = GamblePhase.EXTRACTING;
                    if (overflowCount > 0) {
                        this.feedback("§eGambleRigger §7» your inventory is nearly full — " + overflowCount + " stack(s) fall back to shift-click and may not restore exactly");
                    }
                }
            }
        }
    }

    public void requestRestore() {
        if (this.canRestore()) {
            ClientPlayerEntity player = this.mc.player;
            if (player != null && player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler handler && handler.syncId == this.containerId) {
                this.queue.clear();
                this.delay = 0;
                boolean[] occupied = new boolean[45];
                int missingCount = 0;
                for (int slot = 0; slot < 9; slot++) {
                    if (slot != this.keepSlot) {
                        ItemStack stack = this.snapshot[slot];
                        if (stack != null && !stack.isEmpty()) {
                            int sourceSlot = this.findSource(handler, stack, slot, occupied);
                            if (sourceSlot < 0) {
                                missingCount++;
                            } else {
                                occupied[sourceSlot] = true;
                                this.queue.add(new int[] { 0, sourceSlot, slot });
                            }
                        }
                    }
                }
                this.phase = GamblePhase.RESTORING;
                if (missingCount > 0) {
                    this.feedback("§eGambleRigger §7» restoring, but §c" + missingCount + " §7stack(s) were not found in your inventory");
                }
            } else {
                this.abort(true);
            }
        }
    }

    public void reset() {
        boolean hadState = this.phase != GamblePhase.IDLE || this.keepSlot >= 0;
        this.resetState();
        if (hadState) {
            this.feedback("§7GambleRigger » reset");
        }
    }

    @Override
    public void onTick() {
        this.tickRigQueue();
    }

    private void tickRigQueue() {
        if (this.queue.isEmpty()) {
            this.finishIfDrained();
        } else {
            ClientPlayerEntity player = this.mc.player;
            if (player != null && this.mc.interactionManager != null && player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler && player.currentScreenHandler.syncId == this.containerId) {
                boolean instant = this.clickDelay.getInt() <= 0;
                while (!this.queue.isEmpty()) {
                    if (this.delay > 0) {
                        this.delay--;
                        return;
                    }
                    this.executeStep(player, this.queue.poll());
                    this.delay = this.clickDelay.getInt();
                    if (!instant) {
                        return;
                    }
                }
                this.finishIfDrained();
            } else {
                this.abort(true);
            }
        }
    }

    private void finishIfDrained() {
        if (this.queue.isEmpty()) {
            if (this.phase == GamblePhase.EXTRACTING) {
                this.phase = GamblePhase.EXTRACTED;
                this.feedback("§aGambleRigger §7» pulled the grid (kept §f#" + (this.keepSlot + 1) + "§7) — click §fRestore §7when ready");
            } else if (this.phase == GamblePhase.RESTORING) {
                this.feedback("§aGambleRigger §7» layout restored — slot §f#" + (this.keepSlot + 1) + " §7left open");
                this.resetState();
            }
        }
    }

    private void executeStep(PlayerEntity player, int[] step) {
        ScreenHandler screenHandler = player.currentScreenHandler;
        if (step[0] == 1) {
            this.click(player, step[1], 0, SlotActionType.QUICK_MOVE);
        } else {
            this.click(player, step[1], 0, SlotActionType.PICKUP);
            if (!screenHandler.getCursorStack().isEmpty()) {
                this.click(player, step[2], 0, SlotActionType.PICKUP);
            }
            if (!screenHandler.getCursorStack().isEmpty()) {
                this.click(player, step[1], 0, SlotActionType.PICKUP);
            }
        }
    }

    @Override
    protected void onDisable() {
        this.abort(false);
    }

    private boolean dispenserOpen() {
        ClientPlayerEntity player = this.mc.player;
        return player != null && player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler;
    }

    private void click(PlayerEntity player, int slot, int button, SlotActionType actionType) {
        this.mc.interactionManager.clickSlot(this.containerId, slot, button, actionType, player);
    }

    private int firstEmptyInv(ScreenHandler handler, boolean[] occupied) {
        for (int slot = 9; slot < 45; slot++) {
            if (!occupied[slot] && handler.getSlot(slot).getStack().isEmpty()) {
                return slot;
            }
        }
        return -1;
    }

    private int findSource(ScreenHandler handler, ItemStack target, int slotIndex, boolean[] occupied) {
        int parkedSlot = this.parked[slotIndex];
        if (parkedSlot >= 9 && parkedSlot < 45 && !occupied[parkedSlot] && ItemStack.areEqual(handler.getSlot(parkedSlot).getStack(), target)) {
            return parkedSlot;
        }
        for (int slot = 9; slot < 45; slot++) {
            if (!occupied[slot] && ItemStack.areEqual(handler.getSlot(slot).getStack(), target)) {
                return slot;
            }
        }
        for (int slot = 9; slot < 45; slot++) {
            if (!occupied[slot]) {
                ItemStack candidate = handler.getSlot(slot).getStack();
                if (!candidate.isEmpty() && ItemStack.areItemsAndComponentsEqual(candidate, target)) {
                    return slot;
                }
            }
        }
        return -1;
    }

    private void abort(boolean notify) {
        boolean wasActive = this.phase != GamblePhase.IDLE;
        this.resetState();
        if (notify && wasActive) {
            this.feedback("§cGambleRigger §7» aborted (the container closed or changed)");
        }
    }

    private void resetState() {
        this.phase = GamblePhase.IDLE;
        this.keepSlot = -1;
        this.containerId = -1;
        this.queue.clear();
        this.delay = 0;
        for (int slot = 0; slot < 9; slot++) {
            this.snapshot[slot] = null;
            this.parked[slot] = -1;
        }
    }

    private void feedback(String message) {
        if (this.chatFeedback.get()) {
            ClientPlayerEntity player = this.mc.player;
            if (player != null) {
                player.sendMessage(Text.literal(message), false);
            }
        }
    }

    static {
        QMOVE = 1;
        MOVE = 0;
        INV_END = 45;
        INV_START = 9;
        GRID = 9;
    }
}
