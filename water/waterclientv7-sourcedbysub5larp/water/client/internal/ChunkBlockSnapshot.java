package water.client.internal;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

@Environment(EnvType.CLIENT)
public final class ChunkBlockSnapshot {
  private final Map<ChunkBlockSnapshot.HashPair, int[]> hashPairs = new HashMap<>();
  private final Long2ObjectOpenHashMap<Map<ChunkBlockSnapshot.HashPair, int[]>>
      long2ObjectOpenHashMap = new Long2ObjectOpenHashMap<>();

  public int computeHashPair(long longValue, long longValue2) {
    StructureBlockClassifier.ensureInitialized();
    if (longValue == longValue2) {
      return 0;
    } else {
      int[] intValues =
          this.hashPairs.get(ChunkBlockSnapshot.HashPair.computeHashPair(longValue, longValue2));
      if (intValues == null) {
        return 0;
      } else {
        if (intValues[0] >= 3 && intValues[1] == 0) {
          return (longValue < longValue2) ? 1 : -1;
        } else if (intValues[1] >= 3 && intValues[0] == 0) {
          return (longValue < longValue2) ? -1 : 1;
        } else {
          return 0;
        }
      }
    }
  }

  public boolean canComputeCount(long longValue, long val$self) {
    StructureBlockClassifier.ensureInitialized();
    return this.computeHashPair(longValue, val$self) > 0;
  }

  public Set<long[]> collect(
      PredictedOreChunk predictedOreChunk,
      Long2ObjectMap<PredictedOreChunk> long2ObjectMap,
      ChunkBlockSnapshot.ChunkProvider chunkProvider,
      ChunkBlockSnapshot.BlockPredicate blockPredicate) {
    long longValue = ChunkPos.toLong(predictedOreChunk.chunkX, predictedOreChunk.chunkZ);
    StructureBlockClassifier.ensureInitialized();
    HashMap v = new HashMap();
    for (int index = 0; index < predictedOreChunk.getCount(); index++) {
      long timestamp = predictedOreChunk.computeTimestamp(index);
      byte byteValue = computeCount(predictedOreChunk, index);
      if (byteValue >= 0) {
        int intValue2 = BlockPos.unpackLongX(timestamp);
        int intValue3 = BlockPos.unpackLongY(timestamp);
        int intValue4 = BlockPos.unpackLongZ(timestamp);
        byte byteValue2 = -1;
        long longValue2 = 0L;
        boolean flag = true;
        boolean flag2 = false;
        for (int index2 = -1; index2 <= 1 && flag; index2++) {
          for (int index3 = -1; index3 <= 1 && flag; index3++) {
            long longValue3 = ChunkPos.toLong((intValue2 >> 4) + index2, (intValue4 >> 4) + index3);
            PredictedOreChunk predictedOreChunk2 = long2ObjectMap.get(longValue3);
            if (predictedOreChunk2 != null) {
              for (PredictedOreChunk.OreBounds oreBounds : predictedOreChunk2.asList()) {
                if (oreBounds.contains(intValue2, intValue3, intValue4)) {
                  flag = false;
                }
              }
              if (longValue3 != longValue) {
                int intValue5 = predictedOreChunk2.binarySearch(timestamp);
                if (intValue5 >= 0) {
                  if (flag2) {
                    flag = false;
                  } else {
                    flag2 = true;
                    byteValue2 = computeCount(predictedOreChunk2, intValue5);
                    longValue2 = longValue3;
                    if (byteValue2 < 0) {
                      flag = false;
                    }
                  }
                }
              }
            }
          }
        }
        if (flag && flag2 && byteValue2 != byteValue && longValue2 >= longValue) {
          PredictedTerrainChunk predictedTerrainChunk =
              chunkProvider.computePredictedTerrainChunk(intValue2 >> 4, intValue4 >> 4);
          if (predictedTerrainChunk != null
              && OreBlobKinds.matchesByteValue(
                  predictedTerrainChunk.computeByteValue(intValue2, intValue3, intValue4))) {
            byte byteValue3 = blockPredicate.computeByteValue(intValue2, intValue3, intValue4);
            int[] intValues =
                (int[])
                    v.computeIfAbsent(
                        ChunkBlockSnapshot.HashPair.computeHashPair(longValue, longValue2),
                        value2 -> new int[2]);
            if (byteValue3 == byteValue) {
              intValues[0]++;
            } else if (byteValue3 == byteValue2) {
              intValues[1]++;
            }
          }
        }
      }
    }
    HashSet hashSet = new HashSet(v.keySet());
    Map map = this.long2ObjectOpenHashMap.put(longValue, v);
    if (map != null) {
      hashSet.addAll(map.keySet());
    }
    HashSet hashSet2 = new HashSet();
    for (ChunkBlockSnapshot.HashPair hashPair :
        (java.lang.Iterable<ChunkBlockSnapshot.HashPair>) (java.lang.Iterable<?>) hashSet) {
      int hashPair2 = this.computeHashPair(hashPair.first(), hashPair.second());
      int[] ifAbsent = this.hashPairs.computeIfAbsent(hashPair, hashPair3 -> new int[2]);
      int[] intValues2 = map == null ? null : (int[]) map.get(hashPair);
      int[] intValues3 = (int[]) v.get(hashPair);
      if (intValues2 != null) {
        ifAbsent[0] -= intValues2[0];
        ifAbsent[1] -= intValues2[1];
      }
      if (intValues3 != null) {
        ifAbsent[0] += intValues3[0];
        ifAbsent[1] += intValues3[1];
      }
      if (ifAbsent[0] == 0 && ifAbsent[1] == 0) {
        this.hashPairs.remove(hashPair);
      }
      if (this.computeHashPair(hashPair.first(), hashPair.second()) != hashPair2) {
        hashSet2.add(new long[] {hashPair.first(), hashPair.second()});
      }
    }
    return hashSet2;
  }

  static long getCount(PredictedOreChunk predictedOreChunk) {
    long longValue = 1125899906842597L;
    StructureBlockClassifier.ensureInitialized();
    for (int index = 0; index < predictedOreChunk.getCount(); index++) {
      byte byteValue = computeCount(predictedOreChunk, index);
      if (byteValue >= 0) {
        longValue = 31L * longValue + predictedOreChunk.computeTimestamp(index);
        longValue = 31L * longValue + byteValue;
      }
    }
    return 31L * longValue + predictedOreChunk.asList().hashCode();
  }

  private static byte computeCount(PredictedOreChunk predictedOreChunk, int intValue) {
    byte byteValue = -1;
    StructureBlockClassifier.ensureInitialized();
    for (int index = 0; index < predictedOreChunk.computeCount(intValue); index++) {
      short shortValue = predictedOreChunk.computeShortValue(intValue, index);
      byte byteValue2 = PredictedOreChunk.computeByteValue(shortValue);
      if (PredictedOreChunk.matchesShortValue(shortValue)
          || !OreBlobKinds.matchesByteValue(byteValue2)) {
        return -1;
      }
      byteValue = byteValue2;
    }
    return byteValue;
  }

  @Environment(EnvType.CLIENT)
  public interface BlockPredicate {
    byte computeByteValue(int intValue, int intValue2, int intValue3);
  }

  @Environment(EnvType.CLIENT)
  public interface ChunkProvider {
    PredictedTerrainChunk computePredictedTerrainChunk(int intValue, int intValue2);
  }

  @Environment(EnvType.CLIENT)
  private record HashPair(long first, long second) {
    static ChunkBlockSnapshot.HashPair computeHashPair(long first2, long second2) {
      return first2 < second2
          ? new ChunkBlockSnapshot.HashPair(first2, second2)
          : new ChunkBlockSnapshot.HashPair(second2, first2);
    }
  }
}
