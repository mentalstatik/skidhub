package com.drdonut.modules;

import net.minecraft.util.math.BlockPos;

public record TrackedBlockEntity(BlockPos position, String blockEntityType, long lastSeenMillis) {

    public BlockPos pos() {
        return this.position;
    }

    public String typeKey() {
        return this.blockEntityType;
    }

    public long lastSeenMs() {
        return this.lastSeenMillis;
    }
}
