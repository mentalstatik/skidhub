package com.drdonut.modules;

import net.minecraft.block.Block;

record MatchedBlock(int blockX, int blockY, int blockZ, Block blockType) {

    public int x() {
        return this.blockX;
    }

    public int y() {
        return this.blockY;
    }

    public int z() {
        return this.blockZ;
    }

    public Block block() {
        return this.blockType;
    }
}
