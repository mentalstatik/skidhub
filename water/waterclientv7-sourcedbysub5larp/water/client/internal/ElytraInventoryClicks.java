package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.screen.slot.SlotActionType;

public final class ElytraInventoryClicks {
  private ElytraInventoryClicks() {}

  public static void applyElytraInventoryClicks(int slotId) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null
        && instance.interactionManager != null
        && instance.player.currentScreenHandler != null) {
      instance.interactionManager.clickSlot(
          instance.player.currentScreenHandler.syncId,
          slotId,
          0,
          SlotActionType.PICKUP,
          instance.player);
    }
  }
}
