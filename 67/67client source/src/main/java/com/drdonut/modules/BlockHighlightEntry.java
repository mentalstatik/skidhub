package com.drdonut.modules;

import net.minecraft.block.Block;
import net.minecraft.util.Identifier;

public final class BlockHighlightEntry {

    private final Identifier blockId;

    private final Block block;

    public final BoolSetting enabled;

    public final ColorSetting color;

    BlockHighlightEntry(Identifier id, Block block, boolean enabled, int color) {
        this.blockId = id;
        this.block = block;
        this.enabled = new BoolSetting("Enabled", "Highlight this block", enabled);
        this.color = new ColorSetting(BlockListSetting.displayName(block), "Highlight color", color);
    }

    public Identifier id() {
        return this.blockId;
    }

    public Block block() {
        return this.block;
    }

    public String label() {
        return this.color.getName();
    }
}
