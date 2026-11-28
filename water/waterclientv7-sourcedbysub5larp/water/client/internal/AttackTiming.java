package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AttackTiming {
  private long startTime;

  public AttackTiming() {
    this.resetStartTime();
  }

  public boolean matchesDistanceWithDistance(double doubleValue) {
    AlternateMathUtils.ensureInitialized();
    double doubleValue2 = System.currentTimeMillis() - doubleValue;
    return doubleValue2 >= this.startTime;
  }

  public boolean matchesDistance(double doubleValue) {
    AlternateMathUtils.ensureInitialized();
    boolean flag = this.matchesDistanceWithDistance(doubleValue);
    if (flag) {
      this.resetStartTime();
    }
    return flag;
  }

  public void resetStartTime() {
    this.startTime = System.currentTimeMillis();
  }

  public long getTimestamp() {
    long longValue = System.currentTimeMillis();
    return longValue - this.startTime;
  }

  public void updateStartTime(long longValue) {
    this.startTime = (System.currentTimeMillis() - longValue);
  }

  public long getStartTime() {
    return this.startTime;
  }
}
