package water.client.internal;

import net.minecraft.screen.slot.SlotActionType;

public final class SlotClickEvent extends CancellableEvent {
  private final int count;
  private final int primaryCount;
  private final int secondaryCount;
  private final SlotActionType slotActionType;

  public SlotClickEvent(
      int count2, int primaryCount2, int secondaryCount2, SlotActionType slotActionType2) {
    SlotRenderEvent.ensureInitialized();
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.secondaryCount = secondaryCount2;
    this.slotActionType = slotActionType2;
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

  public SlotActionType getSlotActionType() {
    return this.slotActionType;
  }
}
