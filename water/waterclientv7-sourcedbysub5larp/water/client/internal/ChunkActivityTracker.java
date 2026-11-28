package water.client.internal;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.LongSupplier;
import water.client.module.features.SpawnerProtectModule;

public final class ChunkActivityTracker {
  private final Set<Long> longValues = new HashSet<>();
  private final Map<Long, Long> longValuesByLong = new HashMap<>();
  private final Map<Long, Map<Long, Long>> longValuesByLongMap = new HashMap<>();
  private final Map<Long, ChunkActivityTracker.BlockUpdate> blockUpdatesByLong = new HashMap<>();
  private final Map<Long, Map<Long, Long>> primaryLongValuesByLong = new HashMap<>();
  private final LongSupplier longSupplier;

  public ChunkActivityTracker() {
    this(() -> System.nanoTime() / 1000000L);
  }

  public ChunkActivityTracker(LongSupplier longSupplier2) {
    this.longSupplier = longSupplier2;
  }

  public void applyChunkActivityTrackerForLongValues(long longValue) {
    this.longValues.add(longValue);
  }

  public void applyChunkActivityTracker(long longValue) {
    this.applyChunkActivityTrackerForLongValues(longValue);
  }

  public static boolean matchesCount(int intValue) {
    SpawnerProtectModule.ensureInitialized();
    return intValue >= 0 && intValue <= 63;
  }

  public static boolean matchesCount(int intValue, int intValue2, int intValue3, int intValue4) {
    SpawnerProtectModule.ensureInitialized();
    return Math.abs((long) intValue - intValue3) <= 16L
        && Math.abs((long) intValue2 - intValue4) <= 16L;
  }

  public boolean blockUpdateWithTimestampEnabled(long longValue, boolean flag) {
    return this.blockUpdateForChunkActivityTracker(longValue, flag);
  }

  public boolean blockUpdateForChunkActivityTracker(long longValue, boolean flag) {
    return this.blockUpdate(longValue, flag);
  }

  public boolean blockUpdate(long longValue, boolean flag) {
    SpawnerProtectModule.ensureInitialized();
    if (flag) {
      if (this.longValues.contains(longValue)) {
        long asLong = this.longSupplier.getAsLong();
        Set set = this.blockUpdatesByLong.entrySet();
        set.removeIf(
            value -> {
              SpawnerProtectModule.ensureInitialized();
              return asLong
                      - ((ChunkActivityTracker.BlockUpdate)
                              ((java.util.Map.Entry) value).getValue())
                          .time()
                  > 8000L;
            });
        var ifAbsent =
            this.longValuesByLongMap.computeIfAbsent(longValue, longValue2 -> new HashMap<>());
        set = ifAbsent.entrySet();
        set.removeIf(
            value2 -> {
              SpawnerProtectModule.ensureInitialized();
              return asLong - (Long) ((java.util.Map.Entry) value2).getValue() > 120000L;
            });
        Long longValue3 = ifAbsent.put(0L, asLong);
        if (ifAbsent.size() > 4096) {
          Entry entry =
              (Entry) ifAbsent.entrySet().stream().min(Entry.comparingByValue()).orElseThrow();
          ifAbsent.remove(entry.getKey());
        }
        Long longValue4 = this.longValuesByLong.get(longValue);
        if (longValue4 != null && asLong - longValue4 < 30000L) {
          this.blockUpdatesByLong.remove(longValue);
          this.primaryLongValuesByLong.remove(longValue);
          return false;
        }
        ChunkActivityTracker.BlockUpdate blockUpdate2 = this.blockUpdatesByLong.get(longValue);
        if (longValue3 != null && asLong - longValue3 < 10000L) {
          return false;
        }
        this.longValuesByLong.put(longValue, asLong);
        this.blockUpdatesByLong.remove(longValue);
        this.primaryLongValuesByLong.remove(longValue);
        return true;
      }
    }
    return false;
  }

  public void remove(long longValue) {
    this.longValues.remove(longValue);
    this.blockUpdatesByLong.remove(longValue);
    this.primaryLongValuesByLong.remove(longValue);
    this.longValuesByLongMap.remove(longValue);
  }

  public void clear() {
    this.longValues.clear();
    this.longValuesByLong.clear();
    this.longValuesByLongMap.clear();
    this.blockUpdatesByLong.clear();
    this.primaryLongValuesByLong.clear();
  }

  private record BlockUpdate(long position, long time) {
    public long position() {
      return this.position;
    }

    public long time() {
      return this.time;
    }
  }
}
