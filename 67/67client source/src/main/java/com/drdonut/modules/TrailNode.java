package com.drdonut.modules;

public final class TrailNode {

    public final double x;

    public final double y;

    public final double z;

    public final long createdAtNanos;

    TrailNode(double x, double y, double z, long createdAtNanos) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.createdAtNanos = createdAtNanos;
    }

    public float ageSeconds(long nowNanos) {
        return (float) (nowNanos - this.createdAtNanos) / 1.0E9F;
    }
}
