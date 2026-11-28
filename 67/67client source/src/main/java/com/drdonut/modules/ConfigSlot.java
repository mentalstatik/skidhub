package com.drdonut.modules;

public final class ConfigSlot {

    private final int slotIndex;

    public String name;

    public boolean filled;

    public long savedAtMillis;

    ConfigSlot(int x) {
        this.slotIndex = x;
        this.name = ConfigSlotManager.defaultName(x);
    }

    public int index() {
        return this.slotIndex;
    }

    public String name() {
        return this.name;
    }

    public boolean filled() {
        return this.filled;
    }

    public long savedAt() {
        return this.savedAtMillis;
    }
}
