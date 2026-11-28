package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternatePlayerInputEvent extends AlternateCancellableEvent {
  private float amount;
  private float primaryAmount;
  private boolean enabled;
  private boolean primaryEnabled;
  private double distance;

  public AlternatePlayerInputEvent(
      float amount2, float primaryAmount2, boolean enabled2, boolean primaryEnabled2) {
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.enabled = enabled2;
    this.primaryEnabled = primaryEnabled2;
    this.distance = 0.3;
  }

  public float getAmount() {
    return this.amount;
  }

  public void setAmount(float amount2) {
    this.amount = amount2;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  public void setPrimaryAmount(float primaryAmount2) {
    this.primaryAmount = primaryAmount2;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public void setPrimaryEnabled(boolean primaryEnabled2) {
    this.primaryEnabled = primaryEnabled2;
  }

  public double getDistance() {
    return this.distance;
  }

  public void setDistance(double distance2) {
    this.distance = distance2;
  }
}
