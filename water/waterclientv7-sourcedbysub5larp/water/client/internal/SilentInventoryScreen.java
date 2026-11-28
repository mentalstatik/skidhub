package water.client.internal;

import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

public class SilentInventoryScreen extends InventoryScreen {
  public SilentInventoryScreen(PlayerEntity player) {
    super(player);
  }

  @Override
  protected void onMouseClick(
      Slot slot, int intValue, int intValue2, SlotActionType slotActionType) {}

  public boolean mouseClicked(double doubleValue, double doubleValue2, int intValue) {
    return false;
  }
}
