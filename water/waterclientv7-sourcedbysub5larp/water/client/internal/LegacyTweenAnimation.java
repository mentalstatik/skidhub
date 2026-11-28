package water.client.internal;

import java.io.PrintStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class LegacyTweenAnimation {
  private long timestamp;
  private double distance;
  private double primaryDistance;
  private double secondaryDistance;
  private double tertiaryDistance;
  private double quaternaryDistance;
  private LegacyEasing legacyEasing = LegacyEasings.SINE_OUT;
  private boolean enabled = false;
  private Runnable runnable;

  public LegacyTweenAnimation computeLegacyTweenAnimation() {
    return this.isEnabled(0.0, 1.0E-13, LegacyEasings.SINE_OUT, false);
  }

  public LegacyTweenAnimation computeLegacyTweenAnimation(
      double doubleValue, LegacyEasing legacyEasing2) {
    return this.isEnabled(doubleValue, 0.32F, legacyEasing2, false);
  }

  public LegacyTweenAnimation computeLegacyTweenAnimation(
      double doubleValue, double doubleValue2, boolean flag) {
    return this.isEnabled(doubleValue, doubleValue2, LegacyEasings.SINE_OUT, flag);
  }

  public LegacyTweenAnimation isEnabled(
      double doubleValue, double doubleValue2, LegacyEasing legacyEasing2, boolean flag) {
    LegacyEasings.ensureInitialized();
    if (this.matchesState(flag, doubleValue)) {
      if (this.isEnabled()) {
        System.out.println("Animate cancelled due to target val equals from val");
      }
    } else {
      this.setLegacyEasing(legacyEasing2)
          .setDistance(doubleValue2 * 1000.0)
          .setTimestamp(System.currentTimeMillis())
          .setPrimaryDistance(this.getTertiaryDistance())
          .setSecondaryDistance(doubleValue);
      if (this.isEnabled()) {
        PrintStream out = System.out;
        double secondaryDistance2 = this.getSecondaryDistance();
        double distance2 = this.getDistance();
        double tertiaryDistance2 = this.getTertiaryDistance();
        out.println(
            "#animate {\n    to value: "
                + secondaryDistance2
                + "\n    from value: "
                + tertiaryDistance2
                + "\n    duration: "
                + distance2
                + "\n}");
      }
    }
    return this;
  }

  public boolean matchesState() {
    LegacyEasings.ensureInitialized();
    this.setQuaternaryDistance(this.getTertiaryDistance());
    boolean flag = this.matchesStateAndCanDistance();
    if (flag) {
      this.setTertiaryDistance(
          this.computeDistance(
              this.getPrimaryDistance(),
              this.getSecondaryDistance(),
              this.getLegacyEasing().computeDistance(this.getTimestampAndCurrentTimeMillis())));
    } else {
      this.setTimestamp(0L);
      this.setTertiaryDistance(this.getSecondaryDistance());
      if (this.runnable != null) {
        this.runnable.run();
        this.runnable = null;
      }
    }
    return flag;
  }

  public boolean matchesStateAndCanDistance() {
    LegacyEasings.ensureInitialized();
    return !this.canDistance();
  }

  public boolean canDistance() {
    LegacyEasings.ensureInitialized();
    return this.getTimestampAndCurrentTimeMillis() >= 1.0;
  }

  public double getTimestampAndCurrentTimeMillis() {
    LegacyEasings.ensureInitialized();
    return this.distance == 0.0
        ? 1.0
        : (System.currentTimeMillis() - this.getTimestamp()) / this.getDistance();
  }

  public boolean matchesState(boolean flag, double doubleValue) {
    LegacyEasings.ensureInitialized();
    return flag
        && this.matchesStateAndCanDistance()
        && (doubleValue == this.getPrimaryDistance()
            || doubleValue == this.getSecondaryDistance()
            || doubleValue == this.getTertiaryDistance());
  }

  public double computeDistance(double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue + (doubleValue2 - doubleValue) * doubleValue3;
  }

  public LegacyTweenAnimation setTimestamp(long timestamp2) {
    this.timestamp = timestamp2;
    return this;
  }

  public LegacyTweenAnimation setDistance(double distance2) {
    this.distance = distance2;
    return this;
  }

  public LegacyTweenAnimation setPrimaryDistance(double primaryDistance2) {
    this.primaryDistance = primaryDistance2;
    return this;
  }

  public LegacyTweenAnimation setSecondaryDistance(double secondaryDistance2) {
    this.secondaryDistance = secondaryDistance2;
    return this;
  }

  public LegacyTweenAnimation setTertiaryDistance(double tertiaryDistance2) {
    this.tertiaryDistance = tertiaryDistance2;
    return this;
  }

  public LegacyTweenAnimation setQuaternaryDistance(double quaternaryDistance2) {
    this.quaternaryDistance = quaternaryDistance2;
    return this;
  }

  public LegacyTweenAnimation setLegacyEasing(LegacyEasing legacyEasing2) {
    this.legacyEasing = legacyEasing2;
    return this;
  }

  public LegacyTweenAnimation setEnabled(boolean enabled2) {
    this.enabled = enabled2;
    return this;
  }

  public LegacyTweenAnimation setRunnable(Runnable runnable2) {
    this.runnable = runnable2;
    return this;
  }

  public float getTertiaryDistanceForLegacyTweenAnimation() {
    return (float) this.getTertiaryDistance();
  }

  public float getQuaternaryDistanceForLegacyTweenAnimation() {
    return (float) this.getQuaternaryDistance();
  }

  public void getLegacyTweenAnimation() {
    this.computeLegacyTweenAnimation();
    LegacyEasings.ensureInitialized();
    this.matchesState();
    this.setTertiaryDistance(0.0);
    FeatureModule.ensureInitialized();
  }

  public long getTimestamp() {
    return this.timestamp;
  }

  public double getDistance() {
    return this.distance;
  }

  public double getPrimaryDistance() {
    return this.primaryDistance;
  }

  public double getSecondaryDistance() {
    return this.secondaryDistance;
  }

  public double getTertiaryDistance() {
    return this.tertiaryDistance;
  }

  public double getQuaternaryDistance() {
    return this.quaternaryDistance;
  }

  public LegacyEasing getLegacyEasing() {
    return this.legacyEasing;
  }

  public boolean isEnabled() {
    return this.enabled;
  }
}
