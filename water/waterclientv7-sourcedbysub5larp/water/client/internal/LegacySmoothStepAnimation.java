package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class LegacySmoothStepAnimation extends LegacyAnimation {
  public LegacySmoothStepAnimation(int intValue) {
    super(intValue);
  }

  public LegacySmoothStepAnimation(
      int intValue, double doubleValue, LegacyAnimationDirection legacyAnimationDirection) {
    super(intValue, doubleValue, legacyAnimationDirection);
  }

  @Override
  protected double getEquation(double doubleValue) {
    double doubleValue2 = doubleValue / this.count;
    return doubleValue2 < 0.5
        ? 2.0 * Math.pow(doubleValue2, 2.0)
        : 1.0 - Math.pow(-2.0 * doubleValue2 + 2.0, 2.0) / 2.0;
  }
}
