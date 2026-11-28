package com.drdonut.modules;

final class ChunkScoreAccumulator {

    final long packedChunkKey;

    double suspicionScore;

    double evidenceWeight;

    double weightedXSum;

    double weightedZSum;

    ChunkScoreAccumulator(long x) {
        this.packedChunkKey = x;
    }
}
