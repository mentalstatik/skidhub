package com.drdonut.modules;

import net.minecraft.util.math.BlockPos;

public record LightRungEntry(BlockPos position, int lightLevel) {

    public BlockPos pos() {
        return this.position;
    }

    public int light() {
        return this.lightLevel;
    }
}
