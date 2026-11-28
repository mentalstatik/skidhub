package com.drdonut.modules;

import net.minecraft.item.ItemStack;

public interface ItemPickerEntry {

    ItemStack icon();

    String label();

    boolean matches(String text);

    boolean isConfigured();

    boolean isEnabled();

    boolean isSelected();

    int color();

    void toggle();

    ColorSetting colorSetting();
}
