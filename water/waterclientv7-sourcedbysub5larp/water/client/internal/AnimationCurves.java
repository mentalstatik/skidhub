package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@FunctionalInterface
@Environment(EnvType.CLIENT)
public interface AnimationCurves {
  float computeAmount(float floatValue);

  static AnimationCurves identity() {
    return floatValue -> floatValue;
  }

  default AnimationCurves compose(AnimationCurves animationCurves) {
    AnimationSystem.ensureInitialized();
    return animationCurves == null
        ? this
        : floatValue -> animationCurves.computeAmount(this.computeAmount(floatValue));
  }
}
