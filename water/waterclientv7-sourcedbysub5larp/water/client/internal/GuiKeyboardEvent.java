package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class GuiKeyboardEvent extends AlternateCancellableEvent {
  private final long timestamp;
  private final int count;
  private final int primaryCount;
  private final int secondaryCount;
  private final int tertiaryCount;

  public GuiKeyboardEvent(
      long timestamp2, int count2, int primaryCount2, int secondaryCount2, int tertiaryCount2) {
    this.timestamp = timestamp2;
    this.count = count2;
    GuiMouseScrollEvent.ensureInitialized();
    this.primaryCount = primaryCount2;
    this.secondaryCount = secondaryCount2;
    this.tertiaryCount = tertiaryCount2;
    FeatureModule.ensureInitialized();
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

  public int getTertiaryCount() {
    return this.tertiaryCount;
  }
}
