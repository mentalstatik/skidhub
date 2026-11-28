package water.client.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

@Environment(EnvType.CLIENT)
public final class OreExposureModel {
  private static final int[][][] COUNT_ARRAY_ARRAY_ARRAY = getApplyOreExposureModel();
  public final int count;
  public final int primaryCount;
  private final byte[] bytes;

  private OreExposureModel(int count2, int primaryCount2, byte[] bytes2) {
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.bytes = bytes2;
  }

  private static int computeCountForOreExposureModel(int intValue, int intValue2, int intValue3) {
    return intValue2 - -16 << 8 | (intValue3 & 15) << 4 | intValue & 15;
  }

  public static boolean matchesCount(int intValue) {
    StructureBlockClassifier.ensureInitialized();
    return intValue >= -16 && intValue <= 63;
  }

  public byte computeCount(int intValue, int intValue2, int intValue3) {
    return (byte)
        (this.bytes[computeCountForOreExposureModel(intValue, intValue2, intValue3)] & 15);
  }

  public int computeCountWithCountCountCount(int intValue, int intValue2, int intValue3) {
    return this.bytes[computeCountForOreExposureModel(intValue, intValue2, intValue3)] >> 4 & 15;
  }

  public static OreExposureModel computeByteValue(
      PredictedTerrainChunk predictedTerrainChunk,
      PredictedOreChunk[] predictedOreChunkArray,
      ChunkBlockSnapshot chunkBlockSnapshot) {
    byte[] bytes2 = new byte[20480];
    ArrayList arrayList = new ArrayList(9);
    long[] longValues = new long[9];
    int intValue = predictedTerrainChunk.count << 4;
    StructureBlockClassifier.ensureInitialized();
    int intValue2 = predictedTerrainChunk.primaryCount << 4;
    for (int index = -16; index <= 63; index++) {
      for (int index2 = intValue2; index2 < intValue2 + 16; index2++) {
        for (int index3 = intValue; index3 < intValue + 16; index3++) {
          byte byteValue = predictedTerrainChunk.computeByteValue(index3, index, index2);
          arrayList.clear();
          long longValue = BlockPos.asLong(index3, index, index2);
          for (PredictedOreChunk predictedOreChunk : predictedOreChunkArray) {
            if (predictedOreChunk != null) {
              short[] shortValues =
                  computeShortValue(predictedOreChunk, longValue, index3, index, index2);
              if (shortValues != null) {
                longValues[arrayList.size()] =
                    ChunkPos.toLong(predictedOreChunk.chunkX, predictedOreChunk.chunkZ);
                arrayList.add(shortValues);
              }
            }
          }
          int index4 = computeCountForOreExposureModel(index3, index, index2);
          bytes2[index4] = computeCount(byteValue, arrayList, longValues, chunkBlockSnapshot);
        }
      }
    }
    return new OreExposureModel(
        predictedTerrainChunk.count, predictedTerrainChunk.primaryCount, bytes2);
  }

  private static short[] computeShortValue(
      PredictedOreChunk predictedOreChunk,
      long longValue,
      int intValue,
      int intValue2,
      int intValue3) {
    StructureBlockClassifier.ensureInitialized();
    int intValue4 = predictedOreChunk.binarySearch(longValue);
    int intValue5 = intValue4 >= 0 ? predictedOreChunk.computeCount(intValue4) : 0;
    ArrayList arrayList = null;
    for (PredictedOreChunk.OreBounds oreBounds : predictedOreChunk.asList()) {
      if (oreBounds.contains(intValue, intValue2, intValue3)) {
        if (arrayList == null) {
          arrayList = new ArrayList(2);
        }
        arrayList.add(oreBounds);
      }
    }
    if (intValue5 == 0 && arrayList == null) {
      return null;
    }
    short[] shortValues = new short[intValue5 + (arrayList == null ? 0 : arrayList.size())];
    for (int index = 0; index < intValue5; index++) {
      shortValues[index] = predictedOreChunk.computeShortValue(intValue4, index);
    }
    if (arrayList != null) {
      int index2 = intValue5;
      for (PredictedOreChunk.OreBounds oreBounds2 :
          (java.lang.Iterable<PredictedOreChunk.OreBounds>) (java.lang.Iterable<?>) arrayList) {
        shortValues[index2++] =
            PredictedOreChunk.computeShortValue(oreBounds2.order(), oreBounds2.kind(), true);
      }
      Arrays.sort(shortValues, 0, shortValues.length);
    }
    return shortValues;
  }

  private static byte computeCount(
      byte byteValue, List list, long[] longValues, ChunkBlockSnapshot chunkBlockSnapshot) {
    StructureBlockClassifier.ensureInitialized();
    if (list.isEmpty()) {
      return (byte) (OreBlobKinds.computeCount(byteValue) << 4 | byteValue);
    }
    int index = 0;
    for (short[] shortValues : (java.lang.Iterable<short[]>) (java.lang.Iterable<?>) list) {
      for (short shortValue : shortValues) {
        if (PredictedOreChunk.matchesShortValue(shortValue)) {
          index++;
        }
      }
    }
    if (list.size() <= 4 && index <= 10) {
      int intValue = 0;
      for (int[] intValues : COUNT_ARRAY_ARRAY_ARRAY[list.size()]) {
        if (chunkBlockSnapshot != null) {
          if (!canComputeCount(intValues, longValues, chunkBlockSnapshot)) {
            continue;
          }
        }
        for (int index2 = 0; index2 < 1 << index; index2++) {
          byte byteValue2 = byteValue;
          int index3 = 0;
          for (int intValue2 : intValues) {
            for (short shortValue2 : (short[]) list.get(intValue2)) {
              boolean flag = true;
              if (PredictedOreChunk.matchesShortValue(shortValue2)) {
                flag = (index2 >> index3++ & 1) != 0;
              }
              if (flag && OreBlobKinds.matchesByteValue(byteValue2)) {
                byteValue2 = PredictedOreChunk.computeByteValue(shortValue2);
              }
            }
          }
          intValue |= 1 << byteValue2;
        }
      }
      if (intValue == 0) {
        Object value2 = null;
        return computeCount(byteValue, list, longValues, (ChunkBlockSnapshot) value2);
      }
      int intValue3 = 0;
      for (byte index4 = 0; index4 < 16; index4++) {
        if ((intValue >> index4 & 1) != 0) {
          intValue3 |= OreBlobKinds.computeCount(index4);
        }
      }
      byte byteValue3 =
          Integer.bitCount(intValue) == 1 ? (byte) Integer.numberOfTrailingZeros(intValue) : 15;
      return (byte) (intValue3 << 4 | byteValue3);
    } else {
      int count2 = OreBlobKinds.computeCount(byteValue);
      for (short[] shortValues2 : (java.lang.Iterable<short[]>) (java.lang.Iterable<?>) list) {
        for (short shortValue3 : shortValues2) {
          count2 |= OreBlobKinds.computeCount(PredictedOreChunk.computeByteValue(shortValue3));
        }
      }
      return (byte) (count2 << 4 | 15);
    }
  }

  private static boolean canComputeCount(
      int[] intValues, long[] longValues, ChunkBlockSnapshot chunkBlockSnapshot) {
    StructureBlockClassifier.ensureInitialized();
    for (int index = 0; index < intValues.length; index++) {
      for (int index2 = index + 1; index2 < intValues.length; index2++) {
        if (chunkBlockSnapshot.canComputeCount(
            longValues[intValues[index]], longValues[intValues[index2]])) {
          return false;
        }
      }
    }
    return true;
  }

  private static int[][][] getApplyOreExposureModel() {
    int[][][] intValuesArrayArray = new int[5][][];
    for (int index = 0; index <= 4; index++) {
      ArrayList arrayList = new ArrayList();
      int[] intValues = new int[index];
      boolean[] flags = new boolean[index];
      applyOreExposureModel(intValues, flags, 0, arrayList);
      intValuesArrayArray[index] = (int[][]) arrayList.toArray(new int[0][]);
    }
    return intValuesArrayArray;
  }

  private static void applyOreExposureModel(
      int[] intValues, boolean[] flags, int index, List list) {
    if (index == intValues.length) {
      list.add(intValues.clone());
    } else {
      for (int index2 = 0; index2 < intValues.length; index2++) {
        if (!flags[index2]) {
          flags[index2] = true;
          intValues[index] = index2;
          applyOreExposureModel(intValues, flags, (index + 1), list);
          flags[index2] = false;
        }
      }
    }
  }
}
