package water.client.internal;

public class Timer {
  private long updatedAtMillis;
  private double distance;
  private double primaryDistance;
  private double secondaryDistance;
  private double tertiaryDistance;
  private double quaternaryDistance;
  private EasingFunction easingFunction;
  private boolean enabled;

  public Timer() {
    this.easingFunction = Easings.quaternaryEASING_FUNCTION;
    this.enabled = false;
  }

  public Timer matchesState(
      double secondaryDistance2, double doubleValue, EasingFunction easingFunction2, boolean flag) {
    if (this.matchesState(flag, secondaryDistance2)) {
      return this;
    }
    this.easingFunction = easingFunction2;
    this.updatedAtMillis = System.currentTimeMillis();
    this.distance = (doubleValue * 1000.0);
    this.primaryDistance = this.tertiaryDistance;
    this.secondaryDistance = secondaryDistance2;
    this.enabled = (this.primaryDistance == this.secondaryDistance);
    return this;
  }

  public Timer computeTimer(double doubleValue, double doubleValue2, boolean flag) {
    return this.matchesState(doubleValue, doubleValue2, Easings.quaternaryEASING_FUNCTION, flag);
  }

  public Timer computeTimer(double doubleValue, EasingFunction easingFunction2) {
    return this.matchesState(doubleValue, 0.2, easingFunction2, false);
  }

  public Timer computeTimer(double doubleValue) {
    return this.matchesState(doubleValue, 1.0E-4, Easings.quaternaryEASING_FUNCTION, false);
  }

  public boolean matchesState() {
    this.quaternaryDistance = this.tertiaryDistance;
    boolean flag = this.matchesStateAndCanDistance();
    long longValue = System.currentTimeMillis();
    double doubleValue = longValue - this.updatedAtMillis;
    if (doubleValue > this.distance / 1.5) {
      this.enabled = (this.primaryDistance == this.secondaryDistance);
    }
    if (flag) {
      double doubleValue2 = Math.min(1.0, Math.max(0.0, this.getDistanceAndCurrentTimeMillis()));
      this.tertiaryDistance =
          this.computeDistance(
              this.primaryDistance,
              this.secondaryDistance,
              this.easingFunction.computeDistance(doubleValue2));
    } else {
      this.updatedAtMillis = 0L;
      this.tertiaryDistance = this.secondaryDistance;
    }
    return flag;
  }

  public double getTertiaryDistance() {
    return this.tertiaryDistance;
  }

  public float getAmount() {
    return (float) this.tertiaryDistance;
  }

  public void computeTimerWithDistance(double tertiaryDistance2) {
    this.computeTimer(tertiaryDistance2);
    this.matchesState();
    this.tertiaryDistance = tertiaryDistance2;
  }

  public boolean matchesStateAndCanDistance() {
    return !this.canDistance();
  }

  public void setTertiaryDistance(double tertiaryDistance2) {
    this.tertiaryDistance = tertiaryDistance2;
  }

  public boolean matchesState(boolean flag, double doubleValue) {
    if (flag && this.matchesStateAndCanDistance()) {
      if (doubleValue == this.primaryDistance) {
        return true;
      }
      if (doubleValue == this.secondaryDistance) {
        return true;
      }
      if (doubleValue == this.tertiaryDistance) {
        return true;
      }
    }
    return false;
  }

  public double computeDistance(double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue + (doubleValue2 - doubleValue) * doubleValue3;
  }

  public double getDistance() {
    return this.distance;
  }

  public boolean canDistance() {
    return this.getDistanceAndCurrentTimeMillis() >= 1.0;
  }

  public EasingFunction getEasingFunction() {
    return this.easingFunction;
  }

  public double getSecondaryDistance() {
    return this.secondaryDistance;
  }

  public float getAmountForTimer() {
    return (float) this.quaternaryDistance;
  }

  public long getUpdatedAtMillis() {
    return this.updatedAtMillis;
  }

  public double getDistanceAndCurrentTimeMillis() {
    if (this.distance <= 0.0) {
      return 1.0;
    }
    long longValue = System.currentTimeMillis();
    double doubleValue = longValue - this.updatedAtMillis;
    return doubleValue / this.distance;
  }

  public double getPrimaryDistance() {
    return this.primaryDistance;
  }

  public double getQuaternaryDistance() {
    return this.quaternaryDistance;
  }
}
