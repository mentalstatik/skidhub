package water.client.internal;

import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

public final class SlotAnimation {
  private static final SlotAnimation INSTANCE = new SlotAnimation();

  public static SlotAnimation getINSTANCE() {
    return INSTANCE;
  }

  public boolean matchesState() {
    return false;
  }

  public static void initialize() {}

  public static float[] getAmountArray() {
    return null;
  }

  public void acceptCount(int intValue, int intValue2, int intValue3) {}

  public void acceptSlot(Slot slot, ItemStack itemStack, int intValue, int intValue2) {}
}
