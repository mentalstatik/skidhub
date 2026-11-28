package com.drdonut.modules;

record StorageBlockLocation(int blockX, int blockY, int blockZ, StorageType storageType) {

    public int x() {
        return this.blockX;
    }

    public int y() {
        return this.blockY;
    }

    public int z() {
        return this.blockZ;
    }

    public StorageType type() {
        return this.storageType;
    }
}
