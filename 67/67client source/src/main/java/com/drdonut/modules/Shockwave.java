package com.drdonut.modules;

public final class Shockwave {

    public final double x;

    public final double y;

    public final double z;

    public final int rgb;

    public final int styleId;

    public final long createdAtNanos;

    Shockwave(double x, double y, double z, int rgb, int styleId, long createdAtNanos) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.rgb = rgb;
        this.styleId = styleId;
        this.createdAtNanos = createdAtNanos;
    }

    public float ageSeconds(long nowNanos) {
        return (float) (nowNanos - this.createdAtNanos) / 1.0E9F;
    }
}
