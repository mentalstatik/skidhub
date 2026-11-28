package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class LegacyTimer {
  private long updatedAtMillis = -1L;

  public LegacyTimer() {
    this.updatedAtMillis = System.currentTimeMillis();
  }

  public boolean matchesDistance(double doubleValue) {
    LegacyAnimation.ensureInitialized();
    return System.currentTimeMillis() - this.updatedAtMillis >= doubleValue;
  }

  public boolean matchesDistance(boolean flag, double doubleValue) {
    LegacyAnimation.ensureInitialized();
    return flag || this.matchesDistance(doubleValue);
  }

  public long getUpdatedAtMillis() {
    return this.updatedAtMillis;
  }

  public void resetUpdatedAtMillis() {
    this.updatedAtMillis = System.currentTimeMillis();
  }

  public long getTimestamp() {
    return System.currentTimeMillis() - this.updatedAtMillis;
  }

  public long getTimestampAndNanoTime() {
    return System.nanoTime() / 1000000L;
  }

  public void setUpdatedAtMillis(long updatedAtMillis2) {
    this.updatedAtMillis = updatedAtMillis2;
  }
}
