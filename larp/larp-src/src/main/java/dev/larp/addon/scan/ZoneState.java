package dev.larp.addon.scan;

import java.util.List;

public record ZoneState(List<Long> sightings, ChunkBounds zone, long lastFed, ChunkBounds flags) {
}
