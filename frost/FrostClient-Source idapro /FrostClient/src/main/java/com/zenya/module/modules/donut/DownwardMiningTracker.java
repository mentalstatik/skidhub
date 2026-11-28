package com.zenya.module.modules.donut;

import java.util.*;

/** Per-actor five-second windows of distinct crack positions, independent of world height. */
public final class DownwardMiningTracker {
    private record Point(int x, int y, int z, long time) {}
    private static final class Track {
        final ArrayDeque<Point> points = new ArrayDeque<>();
        long lastAlert = Long.MIN_VALUE / 2;
    }
    private final Map<Integer, Track> tracks = new HashMap<>();

    public boolean observe(int entity, int x, int y, int z, int stage, long now, int required) {
        tracks.values().removeIf(t -> t.points.isEmpty() || now - t.points.peekLast().time > 5000);
        if (stage < 0 || stage > 9) return false;
        if (tracks.size() >= 256 && !tracks.containsKey(entity)) return false;
        Track track = tracks.computeIfAbsent(entity, ignored -> new Track());
        // Old crack stages and duplicate delivery must not reset or advance the sequence.
        for (Point p : track.points) if (p.x == x && p.y == y && p.z == z) return false;
        Point last = track.points.peekLast();
        if (last != null && (last.y - (long)y != 1 || Math.abs(last.x - (long)x) > 1
                || Math.abs(last.z - (long)z) > 1)) track.points.clear();
        track.points.addLast(new Point(x, y, z, now));
        while (!track.points.isEmpty() && now - track.points.peekFirst().time > 5000) track.points.removeFirst();
        while (track.points.size() > 3) track.points.removeFirst();
        if (track.points.size() < Math.clamp(required, 2, 3) || now - track.lastAlert < 5000) return false;
        track.lastAlert = now;
        return true;
    }

    public void clear() { tracks.clear(); }
}
