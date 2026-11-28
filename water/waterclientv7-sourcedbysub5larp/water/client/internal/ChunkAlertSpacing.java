package water.client.internal;

import water.client.module.features.SpawnerProtectModule;

public final class ChunkAlertSpacing {
  private boolean enabled;
  private int count;
  private int primaryCount;

  public boolean matchesDistance(double doubleValue, double doubleValue2) {
    double doubleValue3 = doubleValue - (this.count * 16.0 + 8.0);
    SpawnerProtectModule.ensureInitialized();
    double doubleValue4 = doubleValue2 - (this.primaryCount * 16.0 + 8.0);
    return !this.enabled || doubleValue3 * doubleValue3 + doubleValue4 * doubleValue4 >= 147456.0;
  }

  public boolean matchesCount(
      int count2, int primaryCount2, double doubleValue, double doubleValue2) {
    SpawnerProtectModule.ensureInitialized();
    if (this.enabled) {
      double doubleValue3 = doubleValue - (this.count * 16.0 + 8.0);
      double doubleValue4 = doubleValue2 - (this.primaryCount * 16.0 + 8.0);
      if (doubleValue3 * doubleValue3 + doubleValue4 * doubleValue4 < 147456.0) {
        return false;
      }
      double doubleValue5 = count2;
      double doubleValue6 = (doubleValue5 - this.count) * 16.0;
      doubleValue5 = primaryCount2;
      double doubleValue7 = (doubleValue5 - this.primaryCount) * 16.0;
      if (doubleValue6 * doubleValue6 + doubleValue7 * doubleValue7 < 147456.0) {
        return false;
      }
    }
    this.enabled = true;
    this.count = count2;
    this.primaryCount = primaryCount2;
    return true;
  }

  public void resetEnabled() {
    this.enabled = false;
  }
}
