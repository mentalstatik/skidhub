package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@FunctionalInterface
@Environment(EnvType.CLIENT)
public interface TweenEasing {
  double computeDistance(double doubleValue);
}
