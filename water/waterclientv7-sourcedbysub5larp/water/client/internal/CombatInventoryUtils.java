package water.client.internal;

import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import water.client.mixin.ClientPlayerInteractionManagerSyncSlotMixin;
import water.client.module.FeatureModule;

public final class CombatInventoryUtils {
  public static void getInventory(int slot) {
    CombatText.ensureInitialized();
    if (slot >= 0 && slot <= 8) {
      MinecraftClient.getInstance().player.getInventory().setSelectedSlot(slot);
      ((ClientPlayerInteractionManagerSyncSlotMixin)
              MinecraftClient.getInstance().interactionManager)
          .syncSlot();
    }
  }

  public static boolean canInventory(Predicate<ItemStack> predicate) {
    PlayerInventory inventory = MinecraftClient.getInstance().player.getInventory();
    CombatText.ensureInitialized();
    for (int index = 0; index < 9; index++) {
      if (predicate.test(inventory.getStack(index))) {
        inventory.setSelectedSlot(index);
        return true;
      }
    }
    return false;
  }

  public static boolean canInventoryForPlayer(Predicate<Item> predicate) {
    PlayerInventory inventory = MinecraftClient.getInstance().player.getInventory();
    CombatText.ensureInitialized();
    for (int index = 0; index < 9; index++) {
      if (predicate.test(inventory.getStack(index).getItem())) {
        inventory.setSelectedSlot(index);
        return true;
      }
    }
    FeatureModule.ensureInitialized();
    return false;
  }

  public static boolean swap(Item item) {
    Item item2 = item;
    return canInventoryForPlayer(item3 -> item3 == item2);
  }

  public static int getRows(Item item) {
    CombatText.ensureInitialized();
    ScreenHandler currentScreenHandler = MinecraftClient.getInstance().player.currentScreenHandler;
    if (MinecraftClient.getInstance().player.currentScreenHandler
        instanceof GenericContainerScreenHandler) {
      int index = 0;
      for (int index2 = 0;
          index2
              < ((GenericContainerScreenHandler)
                          MinecraftClient.getInstance().player.currentScreenHandler)
                      .getRows()
                  * 9;
          index2++) {
        if (currentScreenHandler.getSlot(index2).getStack().getItem().equals(item)) {
          index++;
        }
      }
      return index;
    } else {
      return 0;
    }
  }
}
