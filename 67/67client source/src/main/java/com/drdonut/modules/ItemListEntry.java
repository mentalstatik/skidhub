package com.drdonut.modules;

import java.util.Locale;
import net.minecraft.item.Item;

public final class ItemListEntry {

    private final String key;

    private final String label;

    private final Item iconItem;

    public final BoolSetting enabledSetting;

    public final ColorSetting colorSetting;

    ItemListEntry(String key, String label, Item item, boolean enabled, int color) {
        this.key = key;
        this.label = label;
        this.iconItem = item;
        this.enabledSetting = new BoolSetting("Enabled", "Highlight this type", enabled);
        this.colorSetting = new ColorSetting(label, "Highlight color", color);
    }

    public String key() {
        return this.key;
    }

    public String label() {
        return this.label;
    }

    public Item icon() {
        return this.iconItem;
    }

    public boolean matches(String query) {
        return this.label.toLowerCase(Locale.ROOT).contains(query) || this.key.contains(query);
    }
}
