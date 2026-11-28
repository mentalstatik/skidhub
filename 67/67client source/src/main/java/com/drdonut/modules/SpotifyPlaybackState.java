package com.drdonut.modules;

public record SpotifyPlaybackState(boolean playbackActive, String trackTitle, String trackArtist, long positionMs, long durationMs, boolean isPlaying, boolean seekable, int artworkVersion, int volumePercent, long receivedAtNanos) {

    public static final SpotifyPlaybackState EMPTY = new SpotifyPlaybackState(false, "", "", 0L, 0L, false, false, 0, -1, 0L);

    public long livePosMs() {
        if (this.isPlaying && this.durationMs > 0L) {
            long timestamp = (System.nanoTime() - this.receivedAtNanos) / 1000000L;
            return Math.min(this.positionMs + timestamp, this.durationMs);
        } else {
            return this.positionMs;
        }
    }

    public boolean active() {
        return this.playbackActive;
    }

    public String title() {
        return this.trackTitle;
    }

    public String artist() {
        return this.trackArtist;
    }

    public long posMs() {
        return this.positionMs;
    }

    public long durMs() {
        return this.durationMs;
    }

    public boolean playing() {
        return this.isPlaying;
    }

    public boolean canSeek() {
        return this.seekable;
    }

    public int artVersion() {
        return this.artworkVersion;
    }

    public int volume() {
        return this.volumePercent;
    }

    public long receivedNanos() {
        return this.receivedAtNanos;
    }
}
