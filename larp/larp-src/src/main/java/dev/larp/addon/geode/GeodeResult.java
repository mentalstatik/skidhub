package dev.larp.addon.geode;

public record GeodeResult(long key, Geode geode, Throwable failure) {
}
