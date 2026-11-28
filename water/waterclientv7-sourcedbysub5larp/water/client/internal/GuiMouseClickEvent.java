package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class GuiMouseClickEvent extends AlternateCancellableEvent {
  private final long timestamp;
  private final int count;
  private final int primaryCount;
  private final int secondaryCount;
  private final double distance;
  private final double primaryDistance;

  public GuiMouseClickEvent(
      long timestamp2,
      int count2,
      int primaryCount2,
      int secondaryCount2,
      double distance2,
      double primaryDistance2) {
    this.timestamp = timestamp2;
    this.count = count2;
    this.primaryCount = primaryCount2;
    GuiMouseScrollEvent.ensureInitialized();
    this.secondaryCount = secondaryCount2;
    this.distance = distance2;
    this.primaryDistance = primaryDistance2;
  }

  public long getTimestamp() {
    return this.timestamp;
  }

  public int getCount() {
    return this.count;
  }

  public int getPrimaryCount() {
    return this.primaryCount;
  }

  public int getSecondaryCount() {
    return this.secondaryCount;
  }

  public double getDistance() {
    return this.distance;
  }

  public double getPrimaryDistance() {
    return this.primaryDistance;
  }

  public boolean matchesState() {
    GuiMouseScrollEvent.ensureInitialized();
    return this.primaryCount == 1;
  }

  public boolean matchesStateForGuiMouseClickEvent() {
    GuiMouseScrollEvent.ensureInitialized();
    return this.primaryCount == 0;
  }
}
