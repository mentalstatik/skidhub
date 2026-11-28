package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public abstract class LegacyAnimation {
  public LegacyTimer legacyTimer = new LegacyTimer();
  protected int count;
  protected double distance;
  protected LegacyAnimationDirection legacyAnimationDirection;

  public LegacyAnimation(int count2) {
    this.count = count2;
    this.distance = 1.0;
    this.legacyAnimationDirection = LegacyAnimationDirection.FORWARDS;
  }

  public LegacyAnimation(
      int count2, double distance2, LegacyAnimationDirection legacyAnimationDirection2) {
    this.count = count2;
    this.distance = distance2;
    this.legacyAnimationDirection = legacyAnimationDirection2;
  }

  public boolean matchesState(LegacyAnimationDirection legacyAnimationDirection2) {
    return this.matchesDistance()
        && this.legacyAnimationDirection.equals(legacyAnimationDirection2);
  }

  public double getTimestampForLegacyTimer() {
    return 1.0 - (double) this.legacyTimer.getTimestamp() / this.count * this.distance;
  }

  public double getDistance() {
    return this.distance;
  }

  public void setDistance(double distance2) {
    this.distance = distance2;
  }

  public void resetUpdatedAtMillis() {
    this.legacyTimer.resetUpdatedAtMillis();
  }

  public boolean matchesDistance() {
    return this.legacyTimer.matchesDistance(this.count);
  }

  public void updateLegacyAnimationDirection() {
    this.getTimestamp(this.legacyAnimationDirection.opposite());
  }

  public LegacyAnimationDirection getLegacyAnimationDirection() {
    return this.legacyAnimationDirection;
  }

  public void getTimestamp(LegacyAnimationDirection legacyAnimationDirection2) {
    if (this.legacyAnimationDirection != legacyAnimationDirection2) {
      this.legacyAnimationDirection = legacyAnimationDirection2;
      this.legacyTimer.setUpdatedAtMillis(
          System.currentTimeMillis()
              - (this.count - Math.min(this.count, this.legacyTimer.getTimestamp())));
    }
  }

  public void setCount(int count2) {
    this.count = count2;
  }

  protected boolean matchesStateForLegacyAnimation() {
    return false;
  }

  public long getTimestamp() {
    return this.legacyTimer.getTimestamp();
  }

  public float matchesState() {
    if (this.legacyAnimationDirection == LegacyAnimationDirection.FORWARDS) {
      return this.matchesDistance()
          ? (float) this.distance
          : (float) (this.getEquation(this.legacyTimer.getTimestamp()) * this.distance);
    }
    if (this.matchesDistance()) {
      return 0.0F;
    }
    this.matchesStateForLegacyAnimation();
    return (float) ((1.0 - this.getEquation(this.legacyTimer.getTimestamp())) * this.distance);
  }

  protected abstract double getEquation(double doubleValue);

  public static void ensureInitialized() {}
}
