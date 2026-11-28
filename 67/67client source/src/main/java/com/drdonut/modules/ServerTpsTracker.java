package com.drdonut.modules;

public final class ServerTpsTracker {

    private static long lastPacketTimeNanos = -1L;

    private static float smoothedTps = 20.0F;

    private ServerTpsTracker() {
    }

    public static void onTimePacket() {
        long timestamp = System.nanoTime();
        if (lastPacketTimeNanos > 0L) {
            float intervalSeconds = (float) (timestamp - lastPacketTimeNanos) / 1.0E9F;
            if (intervalSeconds > 0.05F) {
                float instantTps = Math.clamp(20.0F / intervalSeconds, 0.0F, 20.0F);
                smoothedTps = smoothedTps * 0.7F + instantTps * 0.3F;
            }
        }
        lastPacketTimeNanos = timestamp;
    }

    public static void reset() {
        lastPacketTimeNanos = -1L;
        smoothedTps = 20.0F;
    }

    public static float get() {
        return smoothedTps;
    }
}
