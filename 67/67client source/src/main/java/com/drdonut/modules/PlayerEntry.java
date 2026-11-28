package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public record PlayerEntry(String name, String rankLabel, int color, boolean vanished, int latency, int priority) {

    public boolean hasColor() {
        return (this.color & 16777215) != 0;
    }

    public String getName() {
        return this.name;
    }

    public String getRankLabel() {
        return this.rankLabel;
    }

    public int getColor() {
        return this.color;
    }

    public boolean isVanished() {
        return this.vanished;
    }

    public int getLatency() {
        return this.latency;
    }

    public int getPriority() {
        return this.priority;
    }
}
