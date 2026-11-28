package com.zenya.module.modules.donut;

/** Detection bounds and pickup timing for received, currently active block-crack events. */
public final class SpawnerThreatTracker {
    private SpawnerThreatTracker() {}

    public static boolean isOverhead(int x, int y, int z, int baseX, int baseY, int baseZ, int radius) {
        return y >= baseY + 2 && y <= baseY + 64
                && Math.abs((long)x - baseX) <= radius + 3
                && Math.abs((long)z - baseZ) <= radius + 3;
    }

    public static boolean pickupReady(boolean accountedFor, long quietTicks, long elapsedTicks) {
        return accountedFor ? quietTicks >= 2 : elapsedTicks >= 40;
    }
}
