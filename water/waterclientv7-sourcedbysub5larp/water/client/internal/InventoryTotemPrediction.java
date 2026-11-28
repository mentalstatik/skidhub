package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import water.client.module.features.AutoTotemModule;

public final class InventoryTotemPrediction {
  private static ClientPlayerEntity player;
  private static ScreenHandler screenHandler;
  private static int slotId;
  private static int count;
  private static int button;
  private static boolean enabled;
  private static boolean primaryEnabled;
  private static boolean secondaryEnabled;

  private InventoryTotemPrediction() {}

  public static boolean matchesState() {
    if (player != MinecraftClient.getInstance().player) {
      Object value = null;
      player = (ClientPlayerEntity) value;
      Object value2 = null;
      screenHandler = (ScreenHandler) value2;
    }
    return screenHandler != null;
  }

  public static boolean matchesScreenHandler(ScreenHandler screenHandler2) {
    return secondaryEnabled && screenHandler2 == screenHandler;
  }

  public static boolean canInventory(int slotId2, int button2) {
    StorageRenderer.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (!matchesState()
        && !AutoTotemModule.isEnabledAndMatchesClientPlayerEntity()
        && instance.player != null
        && instance.interactionManager != null
        && instance.currentScreen instanceof HandledScreen handledScreen
        && handledScreen.getScreenHandler() == instance.player.currentScreenHandler
        && (button2 == 40 || button2 >= 0 && button2 <= 8)) {
      ScreenHandler currentScreenHandler = instance.player.currentScreenHandler;
      if (currentScreenHandler.getCursorStack().isEmpty()
          && slotId2 >= 0
          && slotId2 < currentScreenHandler.slots.size()
          && instance.player.isAlive()
          && !instance.player.isSpectator()
          && !instance.player.isUsingItem()) {
        Slot slot = currentScreenHandler.getSlot(slotId2);
        if (!slot.getStack().isOf(Items.TOTEM_OF_UNDYING) || !slot.canTakeItems(instance.player)) {
          return false;
        }
        if (slot.inventory == instance.player.getInventory() && slot.getIndex() == button2) {
          return false;
        }
        player = instance.player;
        screenHandler = currentScreenHandler;
        slotId = slotId2;
        count = (slot.inventory == player.getInventory() ? slot.getIndex() : -1);
        button = button2;
        enabled = false;
        primaryEnabled = false;
        secondaryEnabled = true;
        try {
          instance.interactionManager.clickSlot(
              currentScreenHandler.syncId, slotId2, button2, SlotActionType.SWAP, player);
        } catch (RuntimeException failure) {
          Object value = null;
          screenHandler = (ScreenHandler) value;
          throw failure;
        } finally {
          secondaryEnabled = false;
        }
        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  public static void matchesState(int intValue, int index) {
    StorageRenderer.ensureInitialized();
    if (matchesState()) {
      if (intValue == screenHandler.syncId && index == slotId) {
        enabled = true;
      }
      if (intValue == 0) {
        if (index >= 36 && index <= 44) {
          matchesState(index - 36);
        } else if (index == 45) {
          matchesState(40);
        } else if (index >= 9 && index <= 35) {
          matchesState(index);
        }
      } else if (intValue == screenHandler.syncId
          && index >= 0
          && index < screenHandler.slots.size()) {
        Slot slot = screenHandler.getSlot(index);
        if (slot.inventory == player.getInventory()) {
          matchesState(slot.getIndex());
        }
      }
      resetScreenHandler();
    }
  }

  public static void matchesState(int intValue) {
    StorageRenderer.ensureInitialized();
    if (matchesState()) {
      if (intValue == count) {
        enabled = true;
      }
      if (intValue == button) {
        primaryEnabled = true;
      }
      resetScreenHandler();
    }
  }

  private static void resetScreenHandler() {
    StorageRenderer.ensureInitialized();
    if (enabled && primaryEnabled) {
      Object value = null;
      screenHandler = (ScreenHandler) value;
    }
  }
}
