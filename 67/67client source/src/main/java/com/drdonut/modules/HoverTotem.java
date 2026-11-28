package com.drdonut.modules;

import com.drdonut.mixin.AbstractContainerScreenAccessor;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class HoverTotem extends Module {

    public final NumberSetting tickDelay = this.addSetting(new NumberSetting("Tick Delay", "", 0.0, 0.0, 20.0, 1.0));

    public final BoolSetting hotbarTotem = this.addSetting(new BoolSetting("Hotbar Totem", "", true));

    public final NumberSetting hotbarSlot = this.addSetting(new NumberSetting("Hotbar Slot", "", 1.0, 1.0, 9.0, 1.0));

    public final BoolSetting autoSwitchToTotem = this.addSetting(new BoolSetting("Auto Switch To Totem", "", false));

    private int ticksUntilSwap;

    public HoverTotem() {
        super("Hover Totem", "Equip totem when hovering over one in inventory", Category.COMBAT);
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
        if (client.player != null && client.interactionManager != null) {
            if (this.autoSwitchToTotem.get() && this.hotbarTotem.get()) {
                int hotbarIndex = this.hotbarSlot.getInt() - 1;
                if (client.player.getInventory().getStack(hotbarIndex).isOf(Items.field_8288)) {
                    PlayerInventoryController.selectHotbarSlot(hotbarIndex);
                }
            }
            if (client.currentScreen instanceof HandledScreen handledScreen) {
                this.ticksUntilSwap++;
                if (this.ticksUntilSwap >= this.tickDelay.getInt()) {
                    this.ticksUntilSwap = 0;
                    Slot slot = this.getFocusedSlot(handledScreen);
                    if (slot != null && slot.hasStack() && slot.getStack().isOf(Items.field_8288)) {
                        int slotId = slot.id;
                        client.interactionManager.clickSlot(handledScreen.getScreenHandler().syncId, slotId, 0, SlotActionType.PICKUP, client.player);
                        client.interactionManager.clickSlot(handledScreen.getScreenHandler().syncId, 45, 0, SlotActionType.PICKUP, client.player);
                        client.interactionManager.clickSlot(handledScreen.getScreenHandler().syncId, slotId, 0, SlotActionType.PICKUP, client.player);
                    }
                }
            }
        }
    }

    private Slot getFocusedSlot(HandledScreen<?> screen) {
        return ((AbstractContainerScreenAccessor) screen).getHoveredSlot();
    }
}
