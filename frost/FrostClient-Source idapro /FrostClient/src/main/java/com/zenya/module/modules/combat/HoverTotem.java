package com.zenya.module.modules.combat;

import com.zenya.mixin.HandledScreenAccessor;
import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

/** Moves a hovered totem to the configured hotbar slot and/or offhand. */
public final class HoverTotem extends Module {
    private final Setting<Float> delay = new Setting<>("Delay", 0.0f, 0.0f, 20.0f);
    private final Setting<Boolean> hotbar = new Setting<>("Hotbar", true);
    private final Setting<Integer> totemSlot = new Setting<>("Totem Slot", 1, 1, 9);
    private final Setting<Boolean> autoSwitch = new Setting<>("Auto Switch", false);
    private int delayClock;

    public HoverTotem() {
        super("Hover Totem", Category.COMBAT);
        setDescription("Moves a hovered totem into the configured hotbar slot or offhand");
        addSetting(delay);
        addSetting(hotbar);
        addSetting(totemSlot);
        addSetting(autoSwitch);
    }

    @Override
    public void onEnable() { delayClock = 0; }

    @Override
    public void onTick() {
        if (!(mc.currentScreen instanceof InventoryScreen inv) || mc.player == null || mc.interactionManager == null) {
            delayClock = delay.getValue().intValue();
            return;
        }
        if (autoSwitch.getValue()) mc.player.getInventory().setSelectedSlot(totemSlot.getValue() - 1);
        if (delayClock > 0) { delayClock--; return; }
        Slot hovered = ((HandledScreenAccessor) inv).zenya$getFocusedSlot();
        if (hovered == null || hovered.id > 35 || !hovered.getStack().isOf(Items.TOTEM_OF_UNDYING)) return;
        int preferred = totemSlot.getValue() - 1;
        if (hotbar.getValue() && !mc.player.getInventory().getStack(preferred).isOf(Items.TOTEM_OF_UNDYING)) {
            mc.interactionManager.clickSlot(inv.getScreenHandler().syncId, hovered.id, preferred, SlotActionType.SWAP, mc.player);
            delayClock = delay.getValue().intValue();
        } else if (!mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            mc.interactionManager.clickSlot(inv.getScreenHandler().syncId, hovered.id, 40, SlotActionType.SWAP, mc.player);
            delayClock = delay.getValue().intValue();
        }
    }
}
