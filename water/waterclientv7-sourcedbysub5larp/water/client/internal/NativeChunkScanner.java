package water.client.internal;

import com.sun.jna.Function;
import com.sun.jna.NativeLibrary;
import it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.chunk.ChunkSection;

public final class NativeChunkScanner {
  private static Function function = null;

  private static NativeLibrary nativeLibrary = null;

  private static List<String> strings = new ArrayList<>();

  private NativeChunkScanner() {}

  static long[] computeTimestampArray(int intValue, int[] intValues, int intValue2, int intValue3) {
    return new long[0];
  }

  static long[] computeTimestampArray(
      int intValue, int[] intValues, int intValue2, int intValue3, String text) {
    return new long[0];
  }

  public static void initialize() {}

  public static long[] getTimestampArray() {
    return new long[0];
  }

  static void acceptCountArray(
      int[] intValues,
      IdentityHashMap<BlockState, Integer> identityHashMap,
      ChunkSection chunkSection,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6,
      int intValue7,
      int intValue8) {}

  public static long[] getTimestampArrayForNativeChunkScanner() {
    return new long[0];
  }

  public static LongOpenHashSet computeLongOpenHashSet(
      Long2IntOpenHashMap long2IntOpenHashMap, int intValue) {
    return new LongOpenHashSet();
  }

  public static LongOpenHashSet getLongOpenHashSet() {
    return new LongOpenHashSet();
  }

  public static Long2IntOpenHashMap computeLong2IntOpenHashMap(
      ClientWorld clientWorld,
      Long2IntOpenHashMap long2IntOpenHashMap,
      Long2IntOpenHashMap long2IntOpenHashMap2,
      LongOpenHashSet longOpenHashSet,
      Long2BooleanOpenHashMap long2BooleanOpenHashMap,
      int intValue,
      int intValue2,
      boolean flag) {
    return new Long2IntOpenHashMap();
  }

  public static LongOpenHashSet computeLongOpenHashSet(
      Long2IntOpenHashMap long2IntOpenHashMap, boolean flag) {
    return new LongOpenHashSet();
  }
}
