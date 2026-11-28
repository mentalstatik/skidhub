package water.client.internal;

import water.client.module.FeatureModule;

public class AnimationValue {
  public final AnimationValue.Timeline timeline;
  private long timestamp;
  private double distance;
  private EasingDirection IN;
  private static final long elementCodec = 200L;

  public AnimationValue() {
    EasingDirection.ensureInitialized();
    this.timeline = new AnimationValue.Timeline();
    this.timestamp = elementCodec;
    this.distance = 1.0;
    this.IN = EasingDirection.IN;
    FeatureModule.ensureInitialized();
  }

  public double getTimestamp() {
    EasingDirection.ensureInitialized();
    double timestamp2 = this.timeline.getTimestamp();
    double doubleValue;
    if (this.timestamp > 0L) {
      doubleValue = Math.min(timestamp2 / this.timestamp, 1.0);
    } else {
      doubleValue = 1.0;
    }
    double doubleValue2 = doubleValue;
    if (this.IN == EasingDirection.OUT) {
      return this.distance * (1.0 - (1.0 - (1.0 - doubleValue2) * (1.0 - doubleValue2)));
    } else {
      return this.distance * (1.0 - (1.0 - doubleValue2) * (1.0 - doubleValue2));
    }
  }

  public void resetDistance() {
    this.distance = 1.0;
  }

  public boolean canTimestamp() {
    EasingDirection.ensureInitialized();
    long timestamp2 = this.timeline.getTimestamp();
    return timestamp2 >= this.timestamp;
  }

  public void setTimestamp(long timestamp2) {
    this.timestamp = timestamp2;
  }

  public EasingDirection getIN() {
    return this.IN;
  }

  public void setIN(EasingDirection IN2) {
    this.IN = IN2;
  }

  public static class Timeline {
    private long updatedAtMillis;

    public Timeline() {
      this.updatedAtMillis = System.currentTimeMillis();
    }

    public void resetUpdatedAtMillis() {
      this.updatedAtMillis = System.currentTimeMillis();
    }

    public void setUpdatedAtMillis(long updatedAtMillis2) {
      this.updatedAtMillis = updatedAtMillis2;
    }

    public long getTimestamp() {
      long longValue = System.currentTimeMillis();
      return longValue - this.updatedAtMillis;
    }
  }
}
