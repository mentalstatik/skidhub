package com.drdonut.modules;

import java.util.ArrayDeque;
import java.util.Deque;

public final class CpsTracker {

    private static final Deque<Long> leftClickTimes = new ArrayDeque<>();

    private static final Deque<Long> rightClickTimes = new ArrayDeque<>();

    private CpsTracker() {
    }

    public static void onClick(int button) {
        Deque<Long> clickTimes = button == 0 ? leftClickTimes : (button == 1 ? rightClickTimes : null);
        if (clickTimes != null) {
            synchronized (clickTimes) {
                clickTimes.addLast(System.nanoTime());
            }
        }
    }

    public static int get(int button) {
        Deque<Long> clickTimes = button == 0 ? leftClickTimes : rightClickTimes;
        long timestamp = System.nanoTime() - 1000000000L;
        synchronized (clickTimes) {
            while (!clickTimes.isEmpty() && clickTimes.peekFirst() < timestamp) {
                clickTimes.pollFirst();
            }
            return clickTimes.size();
        }
    }
}
