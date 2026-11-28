package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class GuiMouseScrollEvent extends AlternateCancellableEvent {
  private final long timestamp;
  private final double distance;
  private final double primaryDistance;
  private final double secondaryDistance;
  private final double tertiaryDistance;

  public GuiMouseScrollEvent(
      long timestamp2,
      double distance2,
      double primaryDistance2,
      double secondaryDistance2,
      double tertiaryDistance2) {
    this.timestamp = timestamp2;
    this.distance = distance2;
    this.primaryDistance = primaryDistance2;
    this.secondaryDistance = secondaryDistance2;
    this.tertiaryDistance = tertiaryDistance2;
  }

  public long getTimestamp() {
    return this.timestamp;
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

  public double getTertiaryDistance() {
    return this.tertiaryDistance;
  }

  public static void ensureInitialized() {}
}
