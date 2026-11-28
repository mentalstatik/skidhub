package com.drdonut.modules;

import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

final class BlockPickerEntry implements ItemPickerEntry {

    private final BlockPickerCategory group;

    private final Block block;

    private final String searchText;

    private ItemStack iconStack;

    BlockPickerEntry(BlockPickerCategory blockPickerCategory, Block block) {
        this.group = blockPickerCategory;
        this.block = block;
        Identifier id = Registries.BLOCK.getId(block);
        String path = id != null ? id.getPath() : "";
        String namespace = id != null ? id.getNamespace() : "";
        this.searchText = (path + " " + namespace + " " + BlockListSetting.displayName(block)).toLowerCase(Locale.ROOT);
    }

    @Override
    public ItemStack icon() {
        if (this.iconStack == null) {
            Item item = this.block.asItem();
            this.iconStack = new ItemStack(item == Items.AIR ? Items.BARRIER : item);
        }
        return this.iconStack;
    }

    @Override
    public String label() {
        return BlockListSetting.displayName(this.block);
    }

    @Override
    public boolean matches(String query) {
        return this.searchText.contains(query);
    }

    @Override
    public boolean isConfigured() {
        return this.group.blockListSetting.find(this.block) != null;
    }

    @Override
    public boolean isEnabled() {
        BlockHighlightEntry entry = this.group.blockListSetting.find(this.block);
        return entry != null && entry.enabled.get();
    }

    @Override
    public boolean isSelected() {
        return this.group.blockListSetting.find(this.block) != null;
    }

    @Override
    public int color() {
        BlockHighlightEntry entry = this.group.blockListSetting.find(this.block);
        return entry != null ? entry.color.get() : this.group.defaultColorSupplier.getAsInt();
    }

    @Override
    public void toggle() {
        BlockHighlightEntry entry = this.group.blockListSetting.find(this.block);
        if (entry == null) {
            this.group.blockListSetting.add(this.block, true, this.group.defaultColorSupplier.getAsInt());
        } else {
            entry.enabled.toggle();
        }
    }

    @Override
    public ColorSetting colorSetting() {
        BlockHighlightEntry entry = this.group.blockListSetting.find(this.block);
        if (entry == null) {
            entry = this.group.blockListSetting.add(this.block, true, this.group.defaultColorSupplier.getAsInt());
        }
        return entry != null ? entry.color : null;
    }
}
