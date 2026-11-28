package com.drdonut.modules;

public final class HitParticle {

    public final double originX;

    public final double originY;

    public final double originZ;

    public final float velocityX;

    public final float velocityY;

    public final float velocityZ;

    public final int color;

    public final int style;

    public final float size;

    public final float rotation;

    public final float rotationSpeed;

    public final float gravity;

    public final float lifetimeSeconds;

    public final long spawnTimeNanos;

    HitParticle(double originX, double originY, double originZ, float velocityX, float velocityY, float velocityZ, int color, int style, float size, float rotation, float rotationSpeed, float gravity, float lifetimeSeconds, long spawnTimeNanos) {
        this.originX = originX;
        this.originY = originY;
        this.originZ = originZ;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.velocityZ = velocityZ;
        this.color = color;
        this.style = style;
        this.size = size;
        this.rotation = rotation;
        this.rotationSpeed = rotationSpeed;
        this.gravity = gravity;
        this.lifetimeSeconds = lifetimeSeconds;
        this.spawnTimeNanos = spawnTimeNanos;
    }

    public float ageSeconds(long nowNanos) {
        return (float) (nowNanos - this.spawnTimeNanos) / 1.0E9F;
    }

    public double xAt(float elapsedSeconds) {
        return this.originX + this.velocityX * elapsedSeconds;
    }

    public double yAt(float elapsedSeconds) {
        return this.originY + this.velocityY * elapsedSeconds - 0.5 * this.gravity * elapsedSeconds * elapsedSeconds;
    }

    public double zAt(float elapsedSeconds) {
        return this.originZ + this.velocityZ * elapsedSeconds;
    }
}
