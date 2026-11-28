package com.drdonut.modules;

public record HudComponentPlacement(HudComponent hudComponent, float screenX, float screenY, float width, float height) {

    public boolean contains(float x, float y) {
        return x >= this.screenX && x <= this.screenX + this.width && y >= this.screenY && y <= this.screenY + this.height;
    }

    public HudComponent component() {
        return this.hudComponent;
    }

    public float x() {
        return this.screenX;
    }

    public float y() {
        return this.screenY;
    }

    public float w() {
        return this.width;
    }

    public float h() {
        return this.height;
    }
}
