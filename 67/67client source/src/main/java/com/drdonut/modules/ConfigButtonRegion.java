package com.drdonut.modules;

final class ConfigButtonRegion {

    final ConfigAction action;

    final int slotIndex;

    final float x;

    final float y;

    final float width;

    final float height;

    final boolean primary;

    ConfigButtonRegion(ConfigAction configAction, int slotIndex, float x, float y, float width, float height, boolean primary) {
        this.action = configAction;
        this.slotIndex = slotIndex;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.primary = primary;
    }

    boolean contains(float x, float y) {
        return x >= this.x && x <= this.x + this.width && y >= this.y && y <= this.y + this.height;
    }
}
