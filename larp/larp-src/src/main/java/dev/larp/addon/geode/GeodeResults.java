package dev.larp.addon.geode;

import java.util.List;

public record GeodeResults(long generation, List<GeodeResult> results) {
}
