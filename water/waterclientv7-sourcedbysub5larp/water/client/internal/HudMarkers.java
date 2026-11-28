package water.client.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.LongSupplier;
import water.client.module.FeatureModule;

public final class HudMarkers {
  public static final HudMarkers INSTANCE = new HudMarkers();
  private Object object;
  private final LongSupplier longSupplier;
  private final Map<HudMarkers.MarkerKey, Long> longValuesByMarkerKey = new HashMap<>();
  private final Map<HudMarkers.ChunkPosition, EnumSet<HudMarkers.Source>> sourcesByChunkPosition =
      new HashMap<>();
  private static final long elementCodec = 1000000L;

  public HudMarkers() {
    this(() -> System.nanoTime() / elementCodec);
  }

  public HudMarkers(LongSupplier longSupplier2) {
    this.longSupplier = longSupplier2;
  }

  public synchronized void clear(Object object2) {
    if (this.object != object2) {
      this.object = object2;
      this.sourcesByChunkPosition.clear();
      this.longValuesByMarkerKey.clear();
    }
  }

  public synchronized void recordValue(Object value, int x2, int z2, HudMarkers.Source SUS2) {
    if (value != null) {
      if (value == this.object) {
        this.sourcesByChunkPosition
            .computeIfAbsent(
                new HudMarkers.ChunkPosition(x2, z2),
                chunkPosition -> EnumSet.noneOf(HudMarkers.Source.class))
            .add(SUS2);
        return;
      }
    }
  }

  public synchronized void replaceSource(
      Object value, HudMarkers.Source source2, Collection<HudMarkers.ChunkPosition> collection) {
    if (value != null) {
      if (value == this.object) {
        this.sourcesByChunkPosition
            .entrySet()
            .removeIf(
                entry -> {
                  entry.getValue().remove(source2);
                  return entry.getValue().isEmpty();
                });
        var set = this.longValuesByMarkerKey.keySet();
        HudMarkers.Source source3 = source2;
        set.removeIf(markerKey -> markerKey.source() == source3);
        for (HudMarkers.ChunkPosition chunkPosition : collection) {
          this.sourcesByChunkPosition
              .computeIfAbsent(
                  chunkPosition, chunkPosition2 -> EnumSet.noneOf(HudMarkers.Source.class))
              .add(source2);
        }
        return;
      }
    }
  }

  public synchronized void getAsLong(
      Object value, int x2, int z2, HudMarkers.Source SUS2, long longValue) {
    if (value != null) {
      if (value == this.object) {
        this.recordValue(value, x2, z2, SUS2);
        var longValuesByMarkerKey2 = this.longValuesByMarkerKey;
        HudMarkers.MarkerKey markerKey =
            new HudMarkers.MarkerKey(new HudMarkers.ChunkPosition(x2, z2), SUS2);
        longValuesByMarkerKey2.put(markerKey, this.longSupplier.getAsLong() + longValue);
        return;
      }
    }
  }

  public synchronized List<HudMarkers.ChunkMarker> nearby(int intValue, int intValue2) {
    long asLong = this.longSupplier.getAsLong();
    var set = this.longValuesByMarkerKey.entrySet();
    set.removeIf(
        entry -> {
          if (asLong < (Long) ((java.util.Map.Entry) entry).getValue()) {
            return false;
          }
          var enumSet =
              this.sourcesByChunkPosition.get(
                  ((HudMarkers.MarkerKey) ((java.util.Map.Entry) entry).getKey()).cell());
          if (enumSet != null) {
            enumSet.remove(
                ((HudMarkers.MarkerKey) ((java.util.Map.Entry) entry).getKey()).source());
            if (enumSet.isEmpty()) {
              this.sourcesByChunkPosition.remove(
                  ((HudMarkers.MarkerKey) ((java.util.Map.Entry) entry).getKey()).cell());
            }
          }
          return true;
        });
    ArrayList arrayList = new ArrayList();
    for (int index = -17; index <= 17; index++) {
      for (int index2 = -17; index2 <= 17; index2++) {
        var enumSet2 =
            this.sourcesByChunkPosition.get(
                new HudMarkers.ChunkPosition(intValue + index, intValue2 + index2));
        if (enumSet2 != null) {
          arrayList.add(
              new HudMarkers.ChunkMarker(
                  intValue + index, intValue2 + index2, List.copyOf(enumSet2)));
        }
      }
    }
    FeatureModule.ensureInitialized();
    return arrayList;
  }

  public static void ensureInitialized() {}

  public record ChunkMarker(int x, int z, List<HudMarkers.Source> sources) {
    public int x() {
      return this.x;
    }

    public int z() {
      return this.z;
    }

    public List<HudMarkers.Source> sources() {
      return this.sources;
    }
  }

  public record ChunkPosition(int x, int z) {
    public int x() {
      return this.x;
    }

    public int z() {
      return this.z;
    }
  }

  private record MarkerKey(HudMarkers.ChunkPosition cell, HudMarkers.Source source) {
    public HudMarkers.ChunkPosition cell() {
      return this.cell;
    }

    public HudMarkers.Source source() {
      return this.source;
    }
  }

  public enum Source {
    OG(-14035665),
    SUS(-4493057),
    CHUNK(-11479570),
    NEON(-19379),
    FUTURE(-43691);
    public final int color;

    Source(int color2) {
      this.color = color2;
    }
  }
}
