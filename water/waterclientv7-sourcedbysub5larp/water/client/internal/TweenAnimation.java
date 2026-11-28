package water.client.internal;

import java.io.PrintStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class TweenAnimation {
  private long start;
  private double duration;
  private double fromValue;
  private double toValue;
  private double value;
  private double prevValue;
  private TweenEasing easing;
  private boolean debug;
  private Runnable finishAction;

  public TweenAnimation() {
    this.easing = TweenEasings.LINEAR;
    this.debug = false;
  }

  public TweenAnimation isDebug(double toValue2) {
    return this.isDebug(toValue2, 0.0, TweenEasings.LINEAR, false);
  }

  public TweenAnimation isDebug(double toValue2, double doubleValue, TweenEasing easing2) {
    return this.isDebug(toValue2, doubleValue, easing2, false);
  }

  public TweenAnimation isDebug(double toValue2, double doubleValue, boolean flag) {
    return this.isDebug(toValue2, doubleValue, TweenEasings.LINEAR, flag);
  }

  public TweenAnimation isDebug(
      double toValue2, double doubleValue, TweenEasing easing2, boolean flag) {
    if (this.matchesState(flag, toValue2)) {
      if (this.isDebug()) {
        System.out.println("Animate cancelled due to target val equals from val");
      }
    } else {
      this.setEasing(easing2)
          .setDuration(doubleValue * 1000.0)
          .setStart(System.currentTimeMillis())
          .setFromValue(this.getValue())
          .setToValue(toValue2);
      if (this.isDebug()) {
        PrintStream out = System.out;
        double toValue3 = this.getToValue();
        double duration2 = this.getDuration();
        double value2 = this.getValue();
        out.println(
            "#animate {\n    to value: "
                + toValue3
                + "\n    from value: "
                + value2
                + "\n    duration: "
                + duration2
                + "\n}");
      }
    }
    return this;
  }

  public boolean matchesState() {
    this.setPrevValue(this.getValue());
    boolean flag = this.matchesStateAndCanStart();
    if (flag) {
      this.setValue(
          this.computeDistance(
              this.getFromValue(),
              this.getToValue(),
              this.getEasing().computeDistance(this.getStartAndCurrentTimeMillis())));
    } else {
      this.setStart(0L);
      this.setValue(this.getToValue());
      if (this.finishAction != null) {
        this.finishAction.run();
        this.finishAction = null;
      }
    }
    return flag;
  }

  public boolean matchesStateAndCanStart() {
    return !this.canStart();
  }

  public boolean canStart() {
    return this.getStartAndCurrentTimeMillis() >= 1.0;
  }

  public double getStartAndCurrentTimeMillis() {
    return (System.currentTimeMillis() - this.getStart()) / this.getDuration();
  }

  public boolean matchesState(boolean flag, double doubleValue) {
    return flag
        && this.matchesStateAndCanStart()
        && (doubleValue == this.getFromValue()
            || doubleValue == this.getToValue()
            || doubleValue == this.getValue());
  }

  public double computeDistance(double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue + (doubleValue2 - doubleValue) * doubleValue3;
  }

  public TweenAnimation setStart(long start2) {
    this.start = start2;
    return this;
  }

  public TweenAnimation setDuration(double duration2) {
    this.duration = duration2;
    return this;
  }

  public TweenAnimation setFromValue(double fromValue2) {
    this.fromValue = fromValue2;
    return this;
  }

  public TweenAnimation setToValue(double toValue2) {
    this.toValue = toValue2;
    return this;
  }

  public TweenAnimation setValue(double value2) {
    this.value = value2;
    return this;
  }

  public TweenAnimation setPrevValue(double prevValue2) {
    this.prevValue = prevValue2;
    return this;
  }

  public TweenAnimation setEasing(TweenEasing easing2) {
    this.easing = easing2;
    return this;
  }

  public TweenAnimation setDebug(boolean debug2) {
    this.debug = debug2;
    return this;
  }

  public TweenAnimation setFinishAction(Runnable finishAction2) {
    this.finishAction = finishAction2;
    return this;
  }

  public float getAmount() {
    return (float) this.getValue();
  }

  public float getPrevValueForTweenAnimation() {
    return (float) this.getPrevValue();
  }

  public void computeTweenAnimation(double toValue2) {
    this.isDebug(toValue2);
    this.matchesState();
    this.setValue(toValue2);
    FeatureModule.ensureInitialized();
  }

  public long getStart() {
    return this.start;
  }

  public double getDuration() {
    return this.duration;
  }

  public double getFromValue() {
    return this.fromValue;
  }

  public double getToValue() {
    return this.toValue;
  }

  public double getValue() {
    return this.value;
  }

  public double getPrevValue() {
    return this.prevValue;
  }

  public TweenEasing getEasing() {
    return this.easing;
  }

  public boolean isDebug() {
    return this.debug;
  }

  public Runnable getFinishAction() {
    return this.finishAction;
  }
}
