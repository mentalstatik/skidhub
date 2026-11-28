package com.drdonut.modules;

public final class JumpCircle {

    public final double x;

    public final double y;

    public final double z;

    public final float yaw;

    public final float heightOffset;

    public final long createdAtNanos;

    JumpCircle(double x, double y, double z, float yaw, float heightOffset, long createdAtNanos) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.yaw = yaw;
        this.heightOffset = heightOffset;
        this.createdAtNanos = createdAtNanos;
    }

    public float ageSeconds(long nowNanos) {
        return (float) (nowNanos - this.createdAtNanos) / 1.0E9F;
    }
}
