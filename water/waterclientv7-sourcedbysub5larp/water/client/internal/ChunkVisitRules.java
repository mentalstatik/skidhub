package water.client.internal;

import water.client.module.features.SpawnerProtectModule;

public final class ChunkVisitRules {
  private ChunkVisitRules() {}

  public static boolean matchesCount(int intValue, int intValue2, boolean flag, boolean flag2) {
    SpawnerProtectModule.ensureInitialized();
    if (intValue >= 0 && intValue < 4 && intValue2 == intValue + 1) {
      return intValue == 0 ? flag : flag2;
    } else {
      return false;
    }
  }

  public static boolean matchesCount(
      int intValue, int intValue2, double doubleValue, double doubleValue2) {
    SpawnerProtectModule.ensureInitialized();
    return (intValue * 16.0 + 8.0 - doubleValue) * (intValue * 16.0 + 8.0 - doubleValue)
            + (intValue2 * 16.0 + 8.0 - doubleValue2) * (intValue2 * 16.0 + 8.0 - doubleValue2)
        <= 16384.0;
  }
}
