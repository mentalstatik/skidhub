package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.screen.slot.Slot;
import water.client.module.FeatureModule;

public final class SlotRenderEvent extends CancellableEvent {
  private final Slot focusedSlot;
  private final DrawContext drawContext;
  private final int x;
  private final int y;

  public SlotRenderEvent(Slot focusedSlot2) {
    this.focusedSlot = focusedSlot2;
    this.drawContext = null;
    this.x = 0;
    this.y = 0;
  }

  public SlotRenderEvent(DrawContext drawContext2, int x2, int y2, Slot focusedSlot2) {
    this.drawContext = drawContext2;
    this.x = x2;
    this.y = y2;
    this.focusedSlot = focusedSlot2;
    FeatureModule.ensureInitialized();
  }

  public Slot getFocusedSlot() {
    return this.focusedSlot;
  }

  public DrawContext getDrawContext() {
    return this.drawContext;
  }

  public int getX() {
    return this.x;
  }

  public int getY() {
    return this.y;
  }

  public static void ensureInitialized() {}
}
