package water.client.internal;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BiPredicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

@Environment(EnvType.CLIENT)
final class AutoSellController {
  private final CombatNotificationModule combatNotificationModule;
  private final CombatStringListSetting neverSellSetting;
  private final BiPredicate<Integer, ItemStack> itemStacks;
  private final Runnable runnable;
  private AutoSellController.SellPhase sellPhase;
  private long timestamp;
  private long primaryTimestamp;
  private long duration;
  private boolean enabled;
  private boolean primaryEnabled;
  private int count;
  private int primaryCount;
  private final Map<Item, Integer> integersByItem;
  private final Map<Item, Integer> integersByItemMap;
  private final Map<Item, Long> longValuesByItem;

  AutoSellController(
      CombatNotificationModule combatNotificationModule2,
      CombatStringListSetting neverSellSetting2,
      BiPredicate<Integer, ItemStack> itemStacks2,
      Runnable runnable2) {
    this.sellPhase = AutoSellController.SellPhase.IDLE;
    this.count = -1;
    this.integersByItem = new LinkedHashMap<>();
    this.integersByItemMap = new HashMap<>();
    this.longValuesByItem = new HashMap<>();
    this.combatNotificationModule = combatNotificationModule2;
    this.neverSellSetting = neverSellSetting2;
    this.itemStacks = itemStacks2;
    this.runnable = runnable2;
  }

  void clear() {
    this.sellPhase = AutoSellController.SellPhase.IDLE;
    this.timestamp = 0L;
    this.primaryTimestamp = 0L;
    this.enabled = false;
    this.count = -1;
    this.integersByItem.clear();
    this.primaryEnabled = false;
    this.integersByItemMap.clear();
    this.longValuesByItem.clear();
  }

  boolean matchesState() {
    return this.sellPhase != AutoSellController.SellPhase.IDLE;
  }

  void updateEnabled(long longValue) {
    TpaHereBotModule.ensureInitialized();
    if (this.sellPhase == AutoSellController.SellPhase.OPENING) {
      this.enabled = true;
      this.duration = Math.min(this.duration, longValue + 2500L);
    }
  }

  void clear(MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    if (this.sellPhase != AutoSellController.SellPhase.IDLE) {
      ClientPlayerEntity player = minecraftClient.player;
      if (player != null && player.currentScreenHandler != player.playerScreenHandler) {
        if (player.currentScreenHandler.syncId == this.count) {
          player.closeHandledScreen();
        }
      }
      this.sellPhase = AutoSellController.SellPhase.IDLE;
      this.count = -1;
      this.integersByItem.clear();
      this.timestamp = (System.currentTimeMillis() + 500L);
    }
  }

  boolean matchesMinecraftClient(
      MinecraftClient minecraftClient,
      ClientPlayerEntity player,
      ClientPlayNetworkHandler clientPlayNetworkHandler,
      long duration2,
      boolean flag) {
    TpaHereBotModule.ensureInitialized();
    boolean flag2;
    switch (this.sellPhase) {
      case IDLE:
        boolean flag3 = flag;
        long longValue = duration2;
        ClientPlayNetworkHandler clientPlayNetworkHandler2 = clientPlayNetworkHandler;
        ClientPlayerEntity clientPlayerEntity = player;
        MinecraftClient minecraftClient2 = minecraftClient;
        flag2 =
            this.canInventory(
                minecraftClient2, clientPlayerEntity, clientPlayNetworkHandler2, longValue, flag3);
        break;
      case OPENING:
        long longValue2 = duration2;
        ClientPlayerEntity clientPlayerEntity2 = player;
        MinecraftClient minecraftClient3 = minecraftClient;
        flag2 = this.canActionKey(minecraftClient3, clientPlayerEntity2, longValue2);
        break;
      case MOVING:
        long duration3 = duration2;
        ClientPlayerEntity player2 = player;
        MinecraftClient minecraftClient4 = minecraftClient;
        flag2 = this.canStack(minecraftClient4, player2, duration3);
        break;
      case CONFIRMING:
        long longValue3 = duration2;
        ClientPlayerEntity player3 = player;
        MinecraftClient minecraftClient5 = minecraftClient;
        flag2 = this.matchesClientPlayerEntity(minecraftClient5, player3, longValue3);
        break;
      default:
        throw new MatchException(null, null);
    }
    return flag2;
  }

  private boolean canInventory(
      MinecraftClient minecraftClient,
      ClientPlayerEntity clientPlayerEntity,
      ClientPlayNetworkHandler clientPlayNetworkHandler,
      long primaryTimestamp2,
      boolean flag) {
    TpaHereBotModule.ensureInitialized();
    if (primaryTimestamp2 < this.timestamp) {
      return false;
    }
    boolean flag2;
    label29:
    {
      this.timestamp = (primaryTimestamp2 + 500L);
      if (canStack(clientPlayerEntity.getInventory())) {
        PlayerInventory inventory = clientPlayerEntity.getInventory();
        if (this.getStack(inventory, primaryTimestamp2) >= 6) {
          flag2 = true;
          break label29;
        }
      }
      flag2 = false;
    }
    this.primaryEnabled = flag2;
    if (minecraftClient.currentScreen == null && flag) {
      if (primaryTimestamp2 - this.primaryTimestamp >= 4000L) {
        if (!this.primaryEnabled) {
          PlayerInventory inventory2 = clientPlayerEntity.getInventory();
          if (!this.canStack(inventory2, primaryTimestamp2)) {
            return false;
          }
        }
        clientPlayNetworkHandler.sendChatCommand("sell");
        this.primaryTimestamp = primaryTimestamp2;
        this.runnable.run();
        this.duration = (primaryTimestamp2 + 10000L);
        this.enabled = false;
        this.sellPhase = AutoSellController.SellPhase.OPENING;
        return true;
      }
    }
    return false;
  }

  private boolean canActionKey(
      MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity, long timestamp2) {
    TpaHereBotModule.ensureInitialized();
    ScreenHandler currentScreenHandler = clientPlayerEntity.currentScreenHandler;
    if (currentScreenHandler != clientPlayerEntity.playerScreenHandler
        && minecraftClient.currentScreen instanceof HandledScreen) {
      if (computeCount(currentScreenHandler) > 53) {
        this.count = currentScreenHandler.syncId;
        this.sellPhase = AutoSellController.SellPhase.MOVING;
        return true;
      }
    }
    if (timestamp2 < this.duration) {
      return true;
    } else {
      this.sellPhase = AutoSellController.SellPhase.IDLE;
      if (this.enabled) {
        this.primaryTimestamp = 0L;
        this.timestamp = timestamp2;
        return false;
      } else {
        DeferredActionQueue.getActionKey().tertiaryGetActionKey().getActionKey();
        this.timestamp = (timestamp2 + 30000L);
        return false;
      }
    }
  }

  private boolean canStack(
      MinecraftClient minecraftClient, ClientPlayerEntity player, long duration2) {
    TpaHereBotModule.ensureInitialized();
    ScreenHandler currentScreenHandler = player.currentScreenHandler;
    AutoSellController autoSellController = this;
    if (!autoSellController.matchesClientPlayerEntity(player)) {
      Object value2 = null;
      autoSellController = this;
      Map map = (Map) value2;
      return this.canClear(map, duration2);
    }
    int index = 0;
    for (Slot slot : currentScreenHandler.slots) {
      if (slot.inventory instanceof PlayerInventory && slot.hasStack()) {
        int index2 = slot.getIndex();
        if (index2 < 36) {
          if (this.primaryEnabled) {
            if (index2 == player.getInventory().getSelectedSlot()
                || !slot.getStack().isOf(Items.TOTEM_OF_UNDYING)
                || slot.getStack().getCount() != 1) {
              continue;
            }
            Item TOTEM_OF_UNDYING = Items.TOTEM_OF_UNDYING;
            autoSellController = this;
            if (autoSellController.canRemove(TOTEM_OF_UNDYING, duration2)) {
              continue;
            }
          } else {
            ItemStack stack = slot.getStack();
            autoSellController = this;
            ItemStack itemStack2 = stack;
            if (!autoSellController.canItem(index2, itemStack2, duration2)) {
              continue;
            }
          }
          minecraftClient.interactionManager.clickSlot(
              currentScreenHandler.syncId, slot.id, 0, SlotActionType.QUICK_MOVE, player);
          index++;
          if (this.primaryEnabled && index >= 6) {
            break;
          }
        }
      }
    }
    if (index == 0) {
      Object value3 = null;
      autoSellController = this;
      Map map2 = (Map) value3;
      return this.canClear(player, map2, duration2);
    } else {
      this.integersByItem.clear();
      this.integersByItem.putAll(getStack(currentScreenHandler));
      this.primaryCount = 0;
      this.duration = duration2;
      this.sellPhase = AutoSellController.SellPhase.CONFIRMING;
      return true;
    }
  }

  private boolean matchesClientPlayerEntity(
      MinecraftClient minecraftClient, ClientPlayerEntity player, long longValue) {
    TpaHereBotModule.ensureInitialized();
    AutoSellController autoSellController = this;
    if (!autoSellController.matchesClientPlayerEntity(player)) {
      Object value2 = null;
      autoSellController = this;
      Map map = (Map) value2;
      return this.canClear(map, longValue);
    }
    if (longValue < this.duration) {
      return true;
    }
    ScreenHandler currentScreenHandler = player.currentScreenHandler;
    if (this.primaryCount < 3) {
      if (hasStack(currentScreenHandler)) {
        minecraftClient.interactionManager.clickSlot(
            currentScreenHandler.syncId, 53, 0, SlotActionType.PICKUP, player);
        this.primaryCount = (this.primaryCount + 1);
        this.duration = (longValue + (this.primaryCount == 1 ? 250L : 900L));
        return true;
      }
    }
    Map map2 = getStack(currentScreenHandler);
    autoSellController = this;
    return this.canClear(player, map2, longValue);
  }

  private boolean canClear(ClientPlayerEntity clientPlayerEntity, Map map, long longValue) {
    TpaHereBotModule.ensureInitialized();
    AutoSellController autoSellController = this;
    if (autoSellController.matchesClientPlayerEntity(clientPlayerEntity)) {
      clientPlayerEntity.closeHandledScreen();
    }
    autoSellController = this;
    return this.canClear(map, longValue);
  }

  private boolean canClear(Map map, long longValue) {
    TpaHereBotModule.ensureInitialized();
    if (map != null) {
      this.remove(map, longValue);
    }
    this.integersByItem.clear();
    this.count = -1;
    this.sellPhase = AutoSellController.SellPhase.IDLE;
    this.timestamp = (longValue + (this.primaryEnabled ? 2000L : 500L));
    this.primaryEnabled = false;
    return false;
  }

  private void remove(Map map, long longValue) {
    int intValue = 0;
    TpaHereBotModule.ensureInitialized();
    for (Entry entry : this.integersByItem.entrySet()) {
      Item item = (Item) entry.getKey();
      int intValue2 = (java.lang.Integer) map.getOrDefault(item, 0);
      intValue += Math.max(0, (Integer) entry.getValue() - intValue2);
      if (intValue2 <= 0) {
        this.integersByItemMap.remove(item);
      } else {
        if (this.integersByItemMap.merge(item, 1, Integer::sum) >= 2) {
          this.integersByItemMap.remove(item);
          this.longValuesByItem.put(item, longValue + 600000L);
          DeferredActionQueue.ActionKey actionKey =
              DeferredActionQueue.getActionKey().tertiaryGetActionKey();
          item.getName().getString();
          actionKey.getActionKeyForActionKey().getActionKey();
        }
      }
    }
    if (intValue > 0) {
      DeferredActionQueue.ActionKey actionKey2 = DeferredActionQueue.getActionKey().getActionKey();
      Integer.valueOf(intValue);
      actionKey2 = actionKey2.quaternaryGetActionKey();
      if (intValue == 1) {
      } else {
      }
      actionKey2.getActionKey();
    }
  }

  private boolean matchesClientPlayerEntity(ClientPlayerEntity clientPlayerEntity) {
    TpaHereBotModule.ensureInitialized();
    if (clientPlayerEntity.currentScreenHandler != clientPlayerEntity.playerScreenHandler) {
      if (clientPlayerEntity.currentScreenHandler.syncId == this.count) {
        return true;
      }
    }
    return false;
  }

  static boolean canStack(PlayerInventory playerInventory) {
    TpaHereBotModule.ensureInitialized();
    for (int index = 0; index < 36; index++) {
      if (playerInventory.getStack(index).isEmpty()) {
        return false;
      }
    }
    return true;
  }

  private int getStack(PlayerInventory playerInventory, long longValue) {
    TpaHereBotModule.ensureInitialized();
    Item TOTEM_OF_UNDYING = Items.TOTEM_OF_UNDYING;
    if (this.canRemove(TOTEM_OF_UNDYING, longValue)) {
      return 0;
    }
    int index = 0;
    for (int index2 = 0; index2 < 36; index2++) {
      if (index2 != playerInventory.getSelectedSlot()
          && playerInventory.getStack(index2).isOf(Items.TOTEM_OF_UNDYING)
          && playerInventory.getStack(index2).getCount() == 1) {
        index++;
      }
    }
    return index;
  }

  private boolean canStack(PlayerInventory playerInventory, long longValue) {
    TpaHereBotModule.ensureInitialized();
    for (int index = 0; index < 36; index++) {
      ItemStack stack = playerInventory.getStack(index);
      if (!stack.isEmpty()) {
        int intValue = index;
        if (this.canItem(intValue, stack, longValue)) {
          return true;
        }
      }
    }
    return false;
  }

  private boolean canItem(int intValue, ItemStack itemStack, long longValue) {
    TpaHereBotModule.ensureInitialized();
    Item item = itemStack.getItem();
    AutoSellController autoSellController = this;
    Item item3 = item;
    if (!autoSellController.canRemove(item3, longValue)) {
      if (!this.itemStacks.test(intValue, itemStack)) {
        autoSellController = this;
        if (!autoSellController.canItem(itemStack)) {
          return true;
        }
      }
    }
    return false;
  }

  private boolean canRemove(Item item, long longValue) {
    TpaHereBotModule.ensureInitialized();
    Long longValue2 = this.longValuesByItem.get(item);
    if (longValue2 == null) {
      return false;
    }
    if (longValue < longValue2) {
      return true;
    }
    this.longValuesByItem.remove(item);
    return false;
  }

  private boolean canItem(ItemStack itemStack) {
    return canItem(itemStack, this.neverSellSetting.get());
  }

  static boolean canItem(ItemStack itemStack, List<String> list) {
    String text = Registries.ITEM.getId(itemStack.getItem()).toString().toLowerCase(Locale.ROOT);
    TpaHereBotModule.ensureInitialized();
    String text2 = text.substring(text.indexOf(58) + 1);
    for (String text3 : list) {
      String text4 = text3.trim().toLowerCase(Locale.ROOT);
      if (!text4.isEmpty()) {
        if (text.equals(text4) || text2.equals(text4)) {
          return true;
        }
        if (text4.indexOf(58) < 0 && text.contains(text4)) {
          return true;
        }
      }
    }
    return false;
  }

  private static boolean hasStack(ScreenHandler screenHandler) {
    TpaHereBotModule.ensureInitialized();
    for (Slot slot : screenHandler.slots) {
      if (!(slot.inventory instanceof PlayerInventory) && slot.id != 53 && slot.hasStack()) {
        return true;
      }
    }
    return false;
  }

  private static Map getStack(ScreenHandler screenHandler) {
    LinkedHashMap<net.minecraft.item.Item, Integer> linkedHashMap = new LinkedHashMap<>();
    TpaHereBotModule.ensureInitialized();
    for (Slot slot : screenHandler.slots) {
      if (!(slot.inventory instanceof PlayerInventory) && slot.id != 53 && slot.hasStack()) {
        linkedHashMap.merge(slot.getStack().getItem(), slot.getStack().getCount(), Integer::sum);
      }
    }
    return linkedHashMap;
  }

  private static int computeCount(ScreenHandler screenHandler) {
    int index = 0;
    TpaHereBotModule.ensureInitialized();
    for (Slot slot : screenHandler.slots) {
      if (!(slot.inventory instanceof PlayerInventory)) {
        index++;
      }
    }
    return index;
  }

  @Environment(EnvType.CLIENT)
  private enum SellPhase {
    IDLE,
    OPENING,
    MOVING,
    CONFIRMING;
  }
}
