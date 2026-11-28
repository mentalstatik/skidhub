package water.client.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public final class ChunkRenderCache {
  private final Map<Long, ChunkRenderCache.CachedChunk> cachedChunksByLong = new HashMap<>();
  private final long timestamp;

  public ChunkRenderCache() {
    this(ThreadLocalRandom.current().nextLong());
  }

  public ChunkRenderCache(long timestamp2) {
    this.timestamp = timestamp2;
  }

  private static long computeTimestampWithTimestamp(long longValue) {
    longValue = (longValue ^ longValue >>> 30) * -4658895280553007687L;
    longValue = (longValue ^ longValue >>> 27) * -7723592293110705685L;
    return longValue ^ longValue >>> 31;
  }

  public static int[] computeTimestamp(long longValue) {
    long longValue2 = computeTimestampWithTimestamp(longValue);
    int[] intValues = new int[] {6 + Math.floorMod(longValue2, 11), 0};
    intValues[1] = 6 + Math.floorMod(computeTimestampWithTimestamp(longValue2), 11);
    return intValues;
  }

  public void add(long longValue, int intValue, int intValue2, long longValue2) {
    var cachedChunksByLong2 = this.cachedChunksByLong;
    Long longValue3 = longValue;
    int intValue3 = intValue2;
    int intValue4 = intValue;
    cachedChunksByLong2.computeIfAbsent(
        longValue3,
        longValue4 -> {
          int[] intValues = computeTimestamp(longValue4 ^ this.timestamp);
          int x2 = intValue4 - (intValues[0] - 1) / 2;
          int z2 = intValue3 - (intValues[1] - 1) / 2;
          int intValue5 = intValues[0];
          int intValue6 = intValues[1];
          long longValue5 = longValue4 ^ this.timestamp ^ 7146057691288625177L;
          int intValue7 = 4 + Math.floorMod(computeTimestampWithTimestamp(longValue5), 5);
          long longValue6 = longValue4 ^ this.timestamp ^ -3335678366873096957L;
          double doubleValue = 16 + Math.floorMod(computeTimestampWithTimestamp(longValue6), 25);
          longValue6 = longValue4 ^ this.timestamp ^ -6752110988234923001L;
          int intValue8 = Math.floorMod(computeTimestampWithTimestamp(longValue6), 7);
          long longValue9 = longValue4 ^ this.timestamp ^ -6939452855193903323L;
          return new ChunkRenderCache.CachedChunk(
              x2,
              z2,
              intValue5,
              intValue6,
              intValue7,
              doubleValue,
              intValue8,
              computeTimestampWithTimestamp(longValue9));
        });
  }

  public Map<ChunkRenderCache.ChunkPosition, Float> clamp(
      double doubleValue, double doubleValue2, long longValue) {
    HashMap hashMap = new HashMap();
    for (ChunkRenderCache.CachedChunk cachedChunk : this.cachedChunksByLong.values()) {
      cachedChunk.clamp(doubleValue, doubleValue2);
      cachedChunk.addAll(hashMap);
    }
    return hashMap;
  }

  public void clear() {
    this.cachedChunksByLong.clear();
  }

  private static final class CachedChunk {
    final int x;
    final int z;
    final int count;
    final int primaryCount;
    final int secondaryCount;
    final int tertiaryCount;
    final int quaternaryCount;
    final int quinaryCount;
    final long timestamp;
    final double distance;
    final List<List<ChunkRenderCache.ChunkPosition>> chunkPositions = new ArrayList<>();
    int senaryCount;
    private static final long elementCodec = -7046029254386353131L;

    CachedChunk(
        int x2,
        int z2,
        int count2,
        int primaryCount2,
        int intValue,
        double distance2,
        int tertiaryCount2,
        long timestamp2) {
      this.x = x2;
      this.z = z2;
      this.count = count2;
      this.primaryCount = primaryCount2;
      this.distance = distance2;
      this.tertiaryCount = tertiaryCount2;
      this.timestamp = timestamp2;
      int quaternaryCount2 = Math.floorMod(timestamp2, 4);
      int intValue2 = quaternaryCount2 < 2 ? count2 : primaryCount2;
      int intValue3 = (intValue2 - 1) / 2;
      if ((quaternaryCount2 & 1) == 1 && intValue2 - intValue3 >= intValue2 - 2) {
        quaternaryCount2 ^= 1;
      }
      this.quaternaryCount = quaternaryCount2;
      this.quinaryCount =
          Math.min(
              intValue2 - 2,
              ((quaternaryCount2 & 1) == 0 ? intValue3 + 1 : intValue2 - intValue3) + 2);
      this.secondaryCount = Math.max(intValue, this.quinaryCount);
      this.computeTimestamp();
    }

    void clamp(double doubleValue, double doubleValue2) {
      double doubleValue3 = (this.x + (this.count - 1) / 2) * 16.0 + 8.0;
      double doubleValue4 = (this.z + (this.primaryCount - 1) / 2) * 16.0 + 8.0;
      double doubleValue5 = Math.hypot(doubleValue - doubleValue3, doubleValue2 - doubleValue4);
      double doubleValue6 = Math.min(this.count, this.primaryCount) * 8.0 + this.distance;
      double doubleValue7 =
          Math.clamp((doubleValue6 - doubleValue5) / (doubleValue6 * 0.45), 0.0, 1.0);
      int intValue = Math.min(this.secondaryCount, this.chunkPositions.size());
      this.senaryCount = Math.min(intValue, (int) Math.floor(doubleValue7 * intValue + 1.0E-9));
    }

    private void computeTimestamp() {
      int x2 = this.x;
      int z2 = this.z;
      int index = this.x + this.count;
      int index2 = this.z + this.primaryCount;
      int quaternaryCount2 = this.quaternaryCount;
      for (int index3 = 0; index3 < this.secondaryCount; index3++) {
        ArrayList arrayList = new ArrayList();
        if (index - x2 > 2) {
          arrayList.add(0);
          arrayList.add(1);
        }
        if (index2 - z2 > 2) {
          arrayList.add(2);
          arrayList.add(3);
        }
        arrayList.remove(Integer.valueOf(quaternaryCount2 ^ 1));
        if (arrayList.isEmpty()) {
          break;
        }
        int intValue;
        if (index3 < this.quinaryCount) {
          intValue = quaternaryCount2;
        } else {
          switch (this.tertiaryCount) {
            case 0:
              intValue = quaternaryCount2;
              break;
            case 1:
              intValue = index3 % 2 == 0 ? quaternaryCount2 : quaternaryCount2 ^ 1;
              break;
            case 2:
              intValue = index3 % 2 == 0 ? quaternaryCount2 : (quaternaryCount2 + 2) % 4;
              break;
            case 3:
              intValue = (quaternaryCount2 + index3) % 4;
              break;
            default:
              long longValue = this.timestamp + index3 * elementCodec;
              intValue =
                  Math.floorMod(ChunkRenderCache.computeTimestampWithTimestamp(longValue), 4);
          }
        }
        int intValue2 = intValue;
        if (arrayList.contains(intValue2)) {
          intValue = intValue2;
        } else {
          long longValue2 = this.timestamp + index3;
          intValue =
              (Integer)
                  arrayList.get(
                      Math.floorMod(
                          ChunkRenderCache.computeTimestampWithTimestamp(longValue2),
                          arrayList.size()));
        }
        int intValue3 = intValue;
        ArrayList arrayList2 = new ArrayList();
        if (intValue3 < 2) {
          int x3 = intValue3 == 0 ? x2++ : --index;
          for (int index4 = z2; index4 < index2; index4++) {
            arrayList2.add(new ChunkRenderCache.ChunkPosition(x3, index4));
          }
        } else {
          int z3 = intValue3 == 2 ? z2++ : --index2;
          for (int index5 = x2; index5 < index; index5++) {
            arrayList2.add(new ChunkRenderCache.ChunkPosition(index5, z3));
          }
        }
        this.chunkPositions.add(List.copyOf(arrayList2));
      }
    }

    void addAll(Map<ChunkRenderCache.ChunkPosition, Float> map) {
      HashSet hashSet = new HashSet();
      for (int index = 0; index < Math.min(this.senaryCount, this.chunkPositions.size()); index++) {
        hashSet.addAll(this.chunkPositions.get(index));
      }
      for (int x2 = this.x; x2 < this.x + this.count; x2++) {
        for (int z2 = this.z; z2 < this.z + this.primaryCount; z2++) {
          ChunkRenderCache.ChunkPosition chunkPosition = new ChunkRenderCache.ChunkPosition(x2, z2);
          if (!hashSet.contains(chunkPosition)) {
            map.put(chunkPosition, 1.0F);
          }
        }
      }
    }
  }

  public record ChunkPosition(int x, int z) {}
}
