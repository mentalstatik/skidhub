package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

/**
 * Disguises the hotbar.
 *
 * <p>Every slot is drawn as the same decoy item, so a spectator or a stream
 * viewer cannot read your real loadout. This is purely a render swap performed
 * by {@code HotbarHiderMixin}: the inventory itself is untouched, so what you
 * hold, use and swap is unchanged.
 */
public final class HotbarHider extends Module {
    private static HotbarHider instance;

    private final ModeSetting fakeItem = new ModeSetting("Fake Item", "Totem",
            "Totem", "Dirt", "Netherite", "Elytra", "Obsidian", "Empty");
    private final Setting<Boolean> fillEmptySlots = new Setting<>("Fill Empty Slots", true);
    private final Setting<Boolean> hideOffhand = new Setting<>("Hide Offhand", true);
    private final Setting<Boolean> hideSelected = new Setting<>("Hide Selected Slot", true);
    private final Setting<Boolean> hideDurability = new Setting<>("Hide Durability", true);

    public HotbarHider() {
        super("Hotbar Hider", Category.VISUAL);
        setDescription("Replaces every hotbar item with a decoy so your real loadout stays private.");
        addSetting(fakeItem);
        fillEmptySlots.visibleWhen(() -> !fakeItem.is("Empty"));
        addSetting(fillEmptySlots);
        addSetting(hideOffhand);
        addSetting(hideSelected);
        addSetting(hideDurability);
        instance = this;
    }

    private Item decoyItem() {
        return switch (fakeItem.getValue()) {
            case "Dirt" -> Items.DIRT;
            case "Netherite" -> Items.NETHERITE_INGOT;
            case "Elytra" -> Items.ELYTRA;
            case "Obsidian" -> Items.OBSIDIAN;
            default -> Items.TOTEM_OF_UNDYING;
        };
    }

    /**
     * Stack the HUD should draw in place of {@code original}.
     *
     * @param slot     hotbar index, or -1 for the offhand slot
     * @param selected whether this is the slot the player currently holds
     */
    public static ItemStack disguise(ItemStack original, int slot, boolean selected) {
        HotbarHider hider = instance;
        if (hider == null || !hider.isEnabled()) return original;
        if (slot < 0 && !hider.hideOffhand.getValue()) return original;
        if (selected && !hider.hideSelected.getValue()) return original;
        if (hider.fakeItem.is("Empty")) return ItemStack.EMPTY;
        // An empty slot only gains a decoy when the player wants a full-looking
        // bar; otherwise the gaps stay honest and just the items are swapped.
        if (original.isEmpty() && !hider.fillEmptySlots.getValue()) return original;

        ItemStack decoy = new ItemStack(hider.decoyItem());
        if (!hider.hideDurability.getValue() && original.isDamageable() && decoy.isDamageable()) {
            decoy.setDamage(Math.min(decoy.getMaxDamage() - 1, original.getDamage()));
        }
        return decoy;
    }

    public static boolean active() {
        return instance != null && instance.isEnabled();
    }
}
