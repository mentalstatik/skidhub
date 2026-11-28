package water.client.internal;

public final class MouseScrollEvent extends CancellableEvent {
  private double distance;

  public MouseScrollEvent(double distance2) {
    this.distance = distance2;
  }

  public double getDistance() {
    return this.distance;
  }

  public void setDistance(double distance2) {
    this.distance = distance2;
  }
}
