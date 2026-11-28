package com.drdonut.modules;

import java.util.List;

public interface ItemPickerGroup {

    String title();

    long enabledCount();

    List<ItemPickerEntry> entries();
}
