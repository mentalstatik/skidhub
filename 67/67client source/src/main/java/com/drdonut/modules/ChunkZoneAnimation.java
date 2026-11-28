package com.drdonut.modules;

final class ChunkZoneAnimation {

    double currentX;

    double currentZ;

    double targetX;

    double targetZ;

    float currentSize = 16.0F;

    float targetSize = 16.0F;

    float visibility;

    float confidence = 1.0F;

    boolean present;

    ChunkZoneAnimation(double x, double y) {
        this.currentX = this.targetX = x;
        this.currentZ = this.targetZ = y;
    }
}
