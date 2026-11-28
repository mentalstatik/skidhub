package com.drdonut.modules;

import java.util.Set;

public record SuspiciousZone(Set<Long> memberChunks, double centerX, double centerZ, double combinedScore, double peakScore) {

    public Set<Long> members() {
        return this.memberChunks;
    }

    public double centroidX() {
        return this.centerX;
    }

    public double centroidZ() {
        return this.centerZ;
    }

    public double totalScore() {
        return this.combinedScore;
    }

    public double maxScore() {
        return this.peakScore;
    }
}
