package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public class AutoInventoryTotem extends Module {

    public final NumberSetting delay = this.addSetting(new NumberSetting("Delay", "", 4.0, 1.0, 40.0, 1.0));

    public final BoolSetting forceTotem = this.addSetting(new BoolSetting("Force Totem", "", false));

    public final BoolSetting hotbarTotem = this.addSetting(new BoolSetting("Hotbar Totem", "", false));

    public final NumberSetting hotbarSlot = this.addSetting(new NumberSetting("Hotbar Slot", "", 1.0, 1.0, 9.0, 1.0));

    public final NumberSetting hotbarDelay = this.addSetting(new NumberSetting("Hotbar Delay", "", 4.0, 1.0, 40.0, 1.0));

    private int ticksUntilSwap;

    public AutoInventoryTotem() {
        super("Inv Totem", "Moves totems only while inventory (E) is open — click-based, not world-auto", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        this.ticksUntilSwap = 0;
    }

    @Override
    protected void onDisable() {
        this.ticksUntilSwap = 0;
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null && client.currentScreen instanceof InventoryScreen) {
            this.ticksUntilSwap++;
            int requiredDelay = this.hotbarTotem.get() && this.needsHotbarWork(client) && !this.needsOffhandWork(client) ? this.hotbarDelay.getInt() : this.delay.getInt();
            if (this.ticksUntilSwap >= requiredDelay) {
                this.ticksUntilSwap = 0;
                if (this.hotbarTotem.get() && this.needsHotbarWork(client)) {
                    int mainSlot = findTotemInMainInventory(client);
                    if (mainSlot != -1) {
                        int hotbarIndex = this.hotbarSlot.getInt() - 1;
                        if (hotbarIndex >= 0 && hotbarIndex <= 8) {
                            this.performHotbarSwap(client, mainSlot, hotbarIndex);
                        }
                    }
                } else if (this.needsOffhandWork(client)) {
                    int offhandSourceSlot = findTotemForOffhand(client);
                    if (offhandSourceSlot != -1) {
                        this.performOffhandSwap(client, offhandSourceSlot);
                    }
                }
            }
        }
    }

    private boolean needsOffhandWork(MinecraftClient client) {
        boolean hasTotemInOffhand = client.player.getOffHandStack().isOf(Items.field_8288);
        return this.forceTotem.get() || !hasTotemInOffhand;
    }

    private boolean needsHotbarWork(MinecraftClient client) {
        if (!this.hotbarTotem.get()) {
            return false;
        }
        int hotbarIndex = this.hotbarSlot.getInt() - 1;
        return !client.player.getInventory().getStack(hotbarIndex).isOf(Items.field_8288);
    }

    private static int findTotemInMainInventory(MinecraftClient client) {
        for (int slot = 9; slot < 36; slot++) {
            if (client.player.getInventory().getStack(slot).isOf(Items.field_8288)) {
                return slot;
            }
        }
        return -1;
    }

    private static int findTotemInHotbar(MinecraftClient client) {
        for (int index = 0; index < 9; index++) {
            if (client.player.getInventory().getStack(index).isOf(Items.field_8288)) {
                return index;
            }
        }
        return -1;
    }

    private static int findTotemForOffhand(MinecraftClient client) {
        int mainSlot = findTotemInMainInventory(client);
        return mainSlot != -1 ? mainSlot : findTotemInHotbar(client);
    }

    private static int toScreenSlot(int slot) {
        return slot < 9 ? slot + 36 : slot;
    }

    private void performOffhandSwap(MinecraftClient client, int sourceSlot) {
        int syncId = client.player.currentScreenHandler.syncId;
        int screenSlot = toScreenSlot(sourceSlot);
        client.interactionManager.clickSlot(syncId, screenSlot, 0, SlotActionType.PICKUP, client.player);
        client.interactionManager.clickSlot(syncId, 45, 0, SlotActionType.PICKUP, client.player);
        client.interactionManager.clickSlot(syncId, screenSlot, 0, SlotActionType.PICKUP, client.player);
    }

    private void performHotbarSwap(MinecraftClient client, int sourceSlot, int hotbarButton) {
        int syncId = client.player.currentScreenHandler.syncId;
        client.interactionManager.clickSlot(syncId, sourceSlot, hotbarButton, SlotActionType.SWAP, client.player);
    }
}
