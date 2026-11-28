package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@FunctionalInterface
@Environment(EnvType.CLIENT)
public interface LegacyEasing {
  double computeDistance(double doubleValue);
}
