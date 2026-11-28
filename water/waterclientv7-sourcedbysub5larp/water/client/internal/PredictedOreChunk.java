package water.client.internal;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.shorts.ShortArrayList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.BlockPos;

@Environment(EnvType.CLIENT)
public final class PredictedOreChunk {
  public final int chunkX;
  public final int chunkZ;
  private final long[] timestampArray;
  private final int[] countArray;
  private final short[] entries;
  private final PredictedOreChunk.OreBounds[] oreBoundsArray;

  private PredictedOreChunk(
      int chunkX2,
      int chunkZ2,
      long[] timestampArray2,
      int[] countArray2,
      short[] entries2,
      PredictedOreChunk.OreBounds[] oreBoundsArray2) {
    this.chunkX = chunkX2;
    this.chunkZ = chunkZ2;
    this.timestampArray = timestampArray2;
    this.countArray = countArray2;
    this.entries = entries2;
    this.oreBoundsArray = oreBoundsArray2;
  }

  static short computeShortValue(int intValue, byte byteValue, boolean flag) {
    StructureBlockClassifier.ensureInitialized();
    return (short) (intValue << 5 | byteValue << 1 | (flag ? 1 : 0));
  }

  public static byte computeByteValue(short shortValue) {
    return (byte) (shortValue >> 1 & 15);
  }

  public static boolean matchesShortValue(short shortValue) {
    StructureBlockClassifier.ensureInitialized();
    return (shortValue & 1) != 0;
  }

  public int binarySearch(long longValue) {
    return Arrays.binarySearch(this.timestampArray, longValue);
  }

  public int computeCount(int index) {
    return this.countArray[index + 1] - this.countArray[index];
  }

  public short computeShortValue(int index, int intValue) {
    return this.entries[this.countArray[index] + intValue];
  }

  public List<PredictedOreChunk.OreBounds> asList() {
    return Arrays.asList(this.oreBoundsArray);
  }

  public int getCount() {
    return this.timestampArray.length;
  }

  public long computeTimestamp(int index) {
    return this.timestampArray[index];
  }

  public PredictedOreChunk getShort() {
    PredictedOreChunk.Builder builder = new PredictedOreChunk.Builder(this.chunkX, this.chunkZ);
    StructureBlockClassifier.ensureInitialized();
    for (int index = 0; index < this.timestampArray.length; index++) {
      int intValue = BlockPos.unpackLongY(this.timestampArray[index]);
      for (int index2 = this.countArray[index]; index2 < this.countArray[index + 1]; index2++) {
        if ((intValue >= -16 && intValue <= 63)) {
          builder.add(this.timestampArray[index], this.entries[index2]);
        }
      }
    }
    for (PredictedOreChunk.OreBounds oreBounds : this.oreBoundsArray) {
      builder.applyBuilder(oreBounds);
    }
    return builder.getShort();
  }

  @Environment(EnvType.CLIENT)
  static final class Builder {
    final int chunkX;
    final int chunkZ;
    private final Long2ObjectOpenHashMap<ShortArrayList> long2ObjectOpenHashMap =
        new Long2ObjectOpenHashMap<>();
    private final ArrayList<PredictedOreChunk.OreBounds> oreBoundss = new ArrayList<>();

    Builder(int chunkX2, int chunkZ2) {
      this.chunkX = chunkX2;
      this.chunkZ = chunkZ2;
    }

    void add(long key, short shortValue) {
      this.long2ObjectOpenHashMap
          .computeIfAbsent(key, longValue -> new ShortArrayList(2))
          .add(shortValue);
    }

    ShortArrayList computeShortArrayList(long longValue) {
      return this.long2ObjectOpenHashMap.get(longValue);
    }

    void applyBuilder(PredictedOreChunk.OreBounds oreBounds) {
      this.oreBoundss.add(oreBounds);
    }

    List<PredictedOreChunk.OreBounds> getOreBoundss() {
      return this.oreBoundss;
    }

    PredictedOreChunk getShort() {
      long[] longValues = this.long2ObjectOpenHashMap.keySet().toLongArray();
      Arrays.sort(longValues);
      StructureBlockClassifier.ensureInitialized();
      int[] intValues = new int[longValues.length + 1];
      int intValue = 0;
      for (Entry entry : this.long2ObjectOpenHashMap.long2ObjectEntrySet()) {
        intValue += ((ShortArrayList) entry.getValue()).size();
      }
      short[] shortValues = new short[intValue];
      int index = 0;
      for (int index2 = 0; index2 < longValues.length; index2++) {
        intValues[index2] = index;
        ShortArrayList shortArrayList = this.long2ObjectOpenHashMap.get(longValues[index2]);
        for (int index3 = 0; index3 < shortArrayList.size(); index3++) {
          shortValues[index++] = shortArrayList.getShort(index3);
        }
      }
      intValues[longValues.length] = index;
      return new PredictedOreChunk(
          this.chunkX,
          this.chunkZ,
          longValues,
          intValues,
          shortValues,
          this.oreBoundss.toArray(new PredictedOreChunk.OreBounds[0]));
    }
  }

  @Environment(EnvType.CLIENT)
  public record OreBounds(
      int order, byte kind, int minX, int minY, int minZ, int maxX, int maxY, int maxZ) {
    boolean contains(int intValue, int intValue2, int intValue3) {
      StructureBlockClassifier.ensureInitialized();
      return intValue >= this.minX
          && intValue <= this.maxX
          && intValue2 >= this.minY
          && intValue2 <= this.maxY
          && intValue3 >= this.minZ
          && intValue3 <= this.maxZ;
    }
  }
}
