package com.drdonut.modules;

import net.minecraft.item.ItemStack;

final class ItemListPickerEntry implements ItemPickerEntry {

    private final ItemListEntry entry;

    private final ItemStack iconStack;

    ItemListPickerEntry(ItemListEntry itemListEntry) {
        this.entry = itemListEntry;
        this.iconStack = new ItemStack(itemListEntry.icon());
    }

    @Override
    public ItemStack icon() {
        return this.iconStack;
    }

    @Override
    public String label() {
        return this.entry.label();
    }

    @Override
    public boolean matches(String text) {
        return this.entry.matches(text);
    }

    @Override
    public boolean isConfigured() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.entry.enabledSetting.get();
    }

    @Override
    public boolean isSelected() {
        return this.entry.enabledSetting.get();
    }

    @Override
    public int color() {
        return this.entry.colorSetting.get();
    }

    @Override
    public void toggle() {
        this.entry.enabledSetting.toggle();
    }

    @Override
    public ColorSetting colorSetting() {
        return this.entry.colorSetting;
    }
}
