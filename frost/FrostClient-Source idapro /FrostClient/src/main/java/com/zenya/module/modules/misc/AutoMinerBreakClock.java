package com.zenya.module.modules.misc;

/** Active-time breaks; defer a due break until the player has safely finished descending. */
public final class AutoMinerBreakClock {
    private static final long WORK = 180_000_000_000L, REST = 10_000_000_000L;
    private long last = -1, worked, remaining;
    public void reset() { last = -1; worked = remaining = 0; }
    public void suspend() { last = -1; }
    public boolean isResting() { return remaining > 0; }
    public long secondsRemaining() { return (remaining + 999_999_999L) / 1_000_000_000L; }
    public boolean update(long now, boolean safeToRest) {
        long elapsed = last < 0 ? 0 : Math.max(0, now - last);
        last = now;
        if (remaining > 0) {
            remaining = Math.max(0, remaining - elapsed);
            return remaining > 0;
        }
        worked += elapsed;
        if (worked >= WORK && safeToRest) { worked = 0; remaining = REST; return true; }
        return false;
    }
}
