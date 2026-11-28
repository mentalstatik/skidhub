package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;

public class Zoom extends Module {

    private static final double SMOOTH_RATE;

    public final NumberSetting factor = this.addSetting(new NumberSetting("Factor", "Zoom factor", 4.0, 2.0, 10.0, 0.5, "x"));

    public final BoolSetting smooth = this.addSetting(new BoolSetting("Smooth", "Smooth zoom in/out", true));

    private double currentZoomFactor = 1.0;

    private long lastFrameNanos = 0L;

    public Zoom() {
        super("Zoom", "Optical zoom on a key", Category.MISC);
    }

    public double currentFactor() {
        long timestamp = System.nanoTime();
        double elapsedSeconds = this.lastFrameNanos == 0L ? 0.0 : (timestamp - this.lastFrameNanos) / 1.0E9;
        this.lastFrameNanos = timestamp;
        double targetFactor = this.isEnabled() ? this.factor.getFloat() : 1.0;
        if (!this.smooth.get()) {
            this.currentZoomFactor = targetFactor;
            return this.currentZoomFactor;
        }
        double blend = 1.0 - Math.exp(-14.0 * Math.max(0.0, elapsedSeconds));
        this.currentZoomFactor = this.currentZoomFactor + (targetFactor - this.currentZoomFactor) * blend;
        if (Math.abs(this.currentZoomFactor - targetFactor) < 0.001) {
            this.currentZoomFactor = targetFactor;
        }
        return this.currentZoomFactor;
    }

    static {
        SMOOTH_RATE = 14.0;
    }
}
