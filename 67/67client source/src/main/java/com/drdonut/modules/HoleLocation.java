package com.drdonut.modules;

record HoleLocation(int blockX, int blockY, int blockZ, boolean hasSafeWalls) {

    public int x() {
        return this.blockX;
    }

    public int y() {
        return this.blockY;
    }

    public int z() {
        return this.blockZ;
    }

    public boolean safe() {
        return this.hasSafeWalls;
    }
}
