package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class CombatCooldown implements AlternateMinecraftAccess {
  public static float getAmount(float floatValue) {
    return getAmountWithAmount(floatValue) * getMouseSensitivity();
  }

  public static float getMouseSensitivity() {
    return (float) (getMouseSensitivityForOptions() * 0.15);
  }

  public static float getMouseSensitivityForOptions() {
    float floatValue;
    return (floatValue = (float) (instance.options.getMouseSensitivity().getValue() * 0.6 + 0.2))
        * floatValue
        * floatValue
        * 8.0F;
  }

  public static float getAmountWithAmount(float floatValue) {
    return Math.round(floatValue / getMouseSensitivity());
  }
}
