package water.client.internal;

import dev.wateroffline.OfflinePolicy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public final class RemoteScanBridge {
  private static final Map<String, String> STRINGS_BY_STRING = new HashMap<>();

  private static final long[] TIMESTAMP_ARRAY = new long[0];

  private static int[] countArray = new int[0];

  private RemoteScanBridge() {}

  public static synchronized void initialize() {}

  public static synchronized void initializeForRemoteScanBridge() {}

  public static synchronized void acceptCount(int intValue, String text) {}

  public static synchronized void primaryInitialize() {}

  public static synchronized long[] getTimestampArray() {
    return new long[0];
  }

  public static synchronized void acceptCountWithCountString(int intValue, String text) {}

  static synchronized long[] computeTimestampArray(
      int intValue, int[] intValues, int intValue2, int intValue3) {
    return new long[0];
  }

  static synchronized long[] computeTimestampArray(
      int intValue, int[] intValues, int intValue2, int intValue3, String text) {
    throw OfflinePolicy.denied();
  }

  public static void acceptCountArray(int[] intValues) {}

  public static int[] getCountArray() {
    return new int[0];
  }

  private static final class PendingScan {
    final CompletableFuture<long[]> completableFuture;
    final long timestamp;
    final int count;
    boolean enabled;

    PendingScan(CompletableFuture<long[]> completableFuture2, long timestamp2, int count2) {
      this.completableFuture = completableFuture2;
      this.timestamp = timestamp2;
      this.count = count2;
    }
  }

  public static final class ScanUnavailableException extends RuntimeException {
    private ScanUnavailableException() {
      super(null, null, false, false);
    }
  }
}
