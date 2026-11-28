package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class MouseLookEvent extends AlternateCancellableEvent {
  public double distance;
  public double primaryDistance;

  public MouseLookEvent(double distance2, double primaryDistance2) {
    this.distance = distance2;
    this.primaryDistance = primaryDistance2;
  }

  public double getDistance() {
    return this.distance;
  }

  public void setDistance(double distance2) {
    this.distance = distance2;
  }

  public double getPrimaryDistance() {
    return this.primaryDistance;
  }

  public void setPrimaryDistance(double primaryDistance2) {
    this.primaryDistance = primaryDistance2;
  }
}
