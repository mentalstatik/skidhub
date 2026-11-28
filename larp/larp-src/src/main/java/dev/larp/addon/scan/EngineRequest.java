package dev.larp.addon.scan;

public record EngineRequest(int op, int[] ints, double[] values, byte[][] bytes, ChunkSnapshot snapshot) {
}
