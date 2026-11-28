package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public enum StorageType {

    CHEST("chest", "Chest", Items.CHEST, -22016, true),
    TRAPPED_CHEST("trapped", "Trapped Chest", Items.TRAPPED_CHEST, -65536, true),
    ENDER_CHEST("ender", "Ender Chest", Items.ENDER_CHEST, -8912641, true),
    SHULKER_BOX("shulker", "Shulker Box", Items.SHULKER_BOX, -47873, true),
    BARREL("barrel", "Barrel", Items.BARREL, -7842560, true),
    SPAWNER("spawner", "Spawner", Items.SPAWNER, -16711936, true),
    HOPPER("hopper", "Hopper", Items.HOPPER, -7829368, false),
    FURNACE("furnace", "Furnace", Items.FURNACE, -7566196, false);

    final String key;

    final String label;

    final Item icon;

    final int color;

    final boolean enabledByDefault;

    StorageType(String key, String label, Item icon, int color, boolean enabledByDefault) {
        this.key = key;
        this.label = label;
        this.icon = icon;
        this.color = color;
        this.enabledByDefault = enabledByDefault;
    }
}
