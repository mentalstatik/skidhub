package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.util.math.Box;

@Environment(EnvType.CLIENT)
public class WalkingPlayerUpdateEvent extends AlternateCancellableEvent {
  private float amount;
  private float primaryAmount;
  private double distance;
  private double primaryDistance;
  private double secondaryDistance;
  private boolean enabled;
  private Box box;
  Runnable runnable;

  public WalkingPlayerUpdateEvent(
      float amount2,
      float primaryAmount2,
      double distance2,
      double primaryDistance2,
      double secondaryDistance2,
      boolean enabled2,
      Box box2,
      Runnable runnable2) {
    CameraRotationEvent.ensureInitialized();
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.distance = distance2;
    this.primaryDistance = primaryDistance2;
    this.secondaryDistance = secondaryDistance2;
    this.enabled = enabled2;
    this.box = box2;
    this.runnable = runnable2;
  }

  public void setAmount(Vector2f vector2f) {
    this.setAmount(vector2f.x());
    this.setPrimaryAmount(vector2f.y());
  }

  public Box getBox() {
    return this.box;
  }

  public void setBox(Box box2) {
    this.box = box2;
  }

  public Runnable getRunnable() {
    return this.runnable;
  }

  public float getAmount() {
    return this.amount;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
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

  public boolean isEnabled() {
    return this.enabled;
  }

  public void setRunnable(Runnable runnable2) {
    this.runnable = runnable2;
  }

  public void setAmount(float amount2) {
    this.amount = amount2;
  }

  public void setPrimaryAmount(float primaryAmount2) {
    this.primaryAmount = primaryAmount2;
  }

  public void setDistance(double distance2) {
    this.distance = distance2;
  }

  public void setPrimaryDistance(double primaryDistance2) {
    this.primaryDistance = primaryDistance2;
  }

  public void setSecondaryDistance(double secondaryDistance2) {
    this.secondaryDistance = secondaryDistance2;
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }
}
