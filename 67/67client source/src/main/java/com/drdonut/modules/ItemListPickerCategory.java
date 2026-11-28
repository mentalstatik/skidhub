package com.drdonut.modules;

import java.util.ArrayList;
import java.util.List;

public final class ItemListPickerCategory implements ItemPickerGroup {

    private final ItemListSetting itemListSetting;

    private List<ItemPickerEntry> pickerEntries;

    public ItemListPickerCategory(ItemListSetting itemListSetting2) {
        this.itemListSetting = itemListSetting2;
    }

    @Override
    public String title() {
        return this.itemListSetting.getName();
    }

    @Override
    public long enabledCount() {
        return this.itemListSetting.enabledCount();
    }

    @Override
    public List<ItemPickerEntry> entries() {
        if (this.pickerEntries == null) {
            ArrayList<ItemPickerEntry> list = new ArrayList<>(this.itemListSetting.entries().size());
            for (ItemListEntry entry : this.itemListSetting.entries()) {
                list.add(new ItemListPickerEntry(entry));
            }
            this.pickerEntries = list;
        }
        return this.pickerEntries;
    }
}
