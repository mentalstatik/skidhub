package com.drdonut.modules;

record PackedLightSample(long packedPosition, int lightLevel) {

    public long packedPos() {
        return this.packedPosition;
    }

    public int light() {
        return this.lightLevel;
    }
}
