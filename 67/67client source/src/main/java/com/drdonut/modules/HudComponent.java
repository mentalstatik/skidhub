package com.drdonut.modules;

import java.util.function.BooleanSupplier;

public abstract class HudComponent {

    public static final float MIN_SCALE = 0.5F;

    public static final float MAX_SCALE = 2.0F;

    private final String id;

    private final BooleanSupplier visibilitySupplier;

    private float fractionalX;

    private float fractionalY;

    private float scale = 1.0F;

    protected HudComponent(String id, float fractionalX, float fractionalY, BooleanSupplier visibilitySupplier) {
        this.id = id;
        this.fractionalX = fractionalX;
        this.fractionalY = fractionalY;
        this.visibilitySupplier = visibilitySupplier;
    }

    public String getId() {
        return this.id;
    }

    public float getFx() {
        return this.fractionalX;
    }

    public float getFy() {
        return this.fractionalY;
    }

    public void setPosition(float fractionalX, float fractionalY) {
        this.fractionalX = Math.clamp(fractionalX, 0.0F, 1.0F);
        this.fractionalY = Math.clamp(fractionalY, 0.0F, 1.0F);
    }

    public float getScale() {
        return this.scale;
    }

    public void setScale(float scale) {
        this.scale = Math.clamp(scale, 0.5F, 2.0F);
    }

    public final boolean visible() {
        return this.visibilitySupplier.getAsBoolean();
    }

    public abstract float measureWidth(NanoVGRenderer renderer);

    public abstract float measureHeight(NanoVGRenderer renderer);

    public abstract void render(NanoVGRenderer renderer, float mouseX, float mouseY, float width, float height);

    public boolean onEditClick(float localX, float localY) {
        return false;
    }

    public boolean rightAnchored() {
        return this.fractionalX > 0.5F;
    }
}
