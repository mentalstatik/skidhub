package water.client.internal;

import water.client.module.features.SpawnerProtectModule;

public final class ChunkDirectionScore {
  private ChunkDirectionScore() {}

  public static boolean matchesDistance(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    SpawnerProtectModule.ensureInitialized();
    return doubleValue * doubleValue3 + doubleValue2 * doubleValue4 >= 0.0;
  }

  public static double computeDistance(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    double doubleValue5 = Math.hypot(doubleValue, doubleValue2);
    SpawnerProtectModule.ensureInitialized();
    return doubleValue5
        - (doubleValue * doubleValue3 + doubleValue2 * doubleValue4) * 0.35
        + ((doubleValue * doubleValue3 + doubleValue2 * doubleValue4) < 0.0 ? 512 : 0);
  }
}
