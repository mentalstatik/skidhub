package com.drdonut.modules;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntSupplier;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;

public final class BlockPickerCategory implements ItemPickerGroup {

    private static List<Block> registryBlocks;

    final BlockListSetting blockListSetting;

    final IntSupplier defaultColorSupplier;

    private final String title;

    private List<ItemPickerEntry> pickerEntries;

    public BlockPickerCategory(BlockListSetting blockListSetting, IntSupplier defaultColorSupplier, String title) {
        this.blockListSetting = blockListSetting;
        this.defaultColorSupplier = defaultColorSupplier;
        this.title = title;
    }

    private static List<Block> registryBlocks() {
        if (registryBlocks == null) {
            ArrayList<Block> blocks = new ArrayList<>();
            for (Block block : Registries.BLOCK) {
                if (block != Blocks.field_10124 && block != Blocks.field_10543 && block != Blocks.field_10243) {
                    blocks.add(block);
                }
            }
            registryBlocks = blocks;
        }
        return registryBlocks;
    }

    @Override
    public String title() {
        return this.title;
    }

    @Override
    public long enabledCount() {
        return this.blockListSetting.enabledCount();
    }

    @Override
    public List<ItemPickerEntry> entries() {
        if (this.pickerEntries == null) {
            ArrayList<ItemPickerEntry> entries = new ArrayList<>(registryBlocks().size());
            for (Block block : registryBlocks()) {
                entries.add(new BlockPickerEntry(this, block));
            }
            this.pickerEntries = entries;
        }
        return this.pickerEntries;
    }
}
