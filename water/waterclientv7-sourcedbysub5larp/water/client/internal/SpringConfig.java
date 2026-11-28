package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class SpringConfig {
  private final float amount;
  private final float primaryAmount;

  private SpringConfig(float amount2, float primaryAmount2) {
    if (amount2 <= 0.0F) {
      throw new IllegalArgumentException("frequencyHz must be > 0");
    }
    if (primaryAmount2 <= 0.0F) {
      throw new IllegalArgumentException("dampingRatio must be > 0");
    }
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
  }

  public static SpringConfig computeSpringConfig(float floatValue, float floatValue2) {
    return new SpringConfig(floatValue, floatValue2);
  }

  public float getAmount() {
    return this.amount;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }
}
