package water.client.internal;

import water.client.module.FeatureModule;

public class AnimationTimer {
  private long updatedAtMillis;

  public AnimationTimer() {
    this.updatedAtMillis = System.currentTimeMillis();
    this.resetUpdatedAtMillis();
  }

  public static AnimationTimer getAnimationTimer() {
    return new AnimationTimer();
  }

  public long getTimestamp() {
    long longValue = System.currentTimeMillis();
    return longValue - this.updatedAtMillis;
  }

  public void setUpdatedAtMillis(long updatedAtMillis2) {
    this.updatedAtMillis = updatedAtMillis2;
  }

  public boolean matchesState() {
    long longValue = System.currentTimeMillis();
    return longValue - this.updatedAtMillis <= 0L;
  }

  public void updateUpdatedAtMillis(long longValue) {
    this.updatedAtMillis = (System.currentTimeMillis() + longValue);
  }

  public long getUpdatedAtMillis() {
    return this.updatedAtMillis;
  }

  public boolean matchesTimestamp(long longValue) {
    long longValue2 = System.currentTimeMillis();
    return longValue2 - this.updatedAtMillis > longValue;
  }

  public void resetUpdatedAtMillis() {
    this.updatedAtMillis = System.currentTimeMillis();
  }

  public boolean matchesStateAndCurrentTimeMillis() {
    return this.updatedAtMillis < System.currentTimeMillis();
  }

  public boolean matchesTimestampWithTimestamp(long longValue) {
    long longValue2 = System.currentTimeMillis();
    boolean flag = longValue2 - this.updatedAtMillis > longValue;
    FeatureModule.ensureInitialized();
    return flag;
  }
}
