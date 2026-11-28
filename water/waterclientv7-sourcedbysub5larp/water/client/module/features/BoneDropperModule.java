package water.client.module.features;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class BoneDropperModule extends FeatureModule {
  private final ModeSetting modeSetting = new ModeSetting("Mode", "Spawner", "Spawner", "Orders");
  private final SettingValue<Integer> delaySetting = new SettingValue<>("Delay", 300, 100, 2000);
  private BoneDropperModule.DropPhase dropPhase;
  private String value;
  private long timestamp;
  private int count;
  private long updatedAtMillis;
  private boolean enabled;

  public BoneDropperModule() {
    super("BoneDropper", FeatureCategory.DONUT);
    this.dropPhase = BoneDropperModule.DropPhase.SPAWNER_OPEN_MENU;
    this.value = this.modeSetting.getValue();
    this.addSetting(this.modeSetting);
    this.addSetting(this.delaySetting);
  }

  @Override
  public void onEnable() {
    this.resetValue();
  }

  @Override
  public void onDisable() {
    this.dropPhase = BoneDropperModule.DropPhase.SPAWNER_OPEN_MENU;
    this.timestamp = 0L;
  }

  @Override
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.player != null && instance.world != null && instance.interactionManager != null) {
      if (instance.currentScreen == null || instance.currentScreen instanceof HandledScreen) {
        if (!this.modeSetting.getValue().equalsIgnoreCase(this.value)) {
          this.resetValue();
        }
        long longValue = System.currentTimeMillis();
        if (longValue >= this.timestamp) {
          if (this.modeSetting.equalsIgnoreCase("Spawner")) {
            this.findSpawnerDropperSlot();
          } else {
            this.updateDropPhase();
          }
        }
      }
    }
  }

  private void findSpawnerDropperSlot() {
    SpawnerProtectModule.ensureInitialized();
    switch (this.dropPhase) {
      case SPAWNER_OPEN_MENU:
        if (this.canScreenHandler()) {
          this.dropPhase = BoneDropperModule.DropPhase.SPAWNER_WAIT_MENU;
          this.resetTimestamp();
          return;
        }
        this.getType();
        BoneDropperModule.DropPhase SPAWNER_WAIT_MENU3 =
            BoneDropperModule.DropPhase.SPAWNER_WAIT_MENU;
        this.dropPhase = SPAWNER_WAIT_MENU3;
        this.resetTimestamp();
        break;
      case SPAWNER_WAIT_MENU:
        if (!this.canScreenHandler()) {
          this.dropPhase = BoneDropperModule.DropPhase.SPAWNER_OPEN_MENU;
          this.resetTimestamp();
          return;
        }
        BoneDropperModule.DropPhase SPAWNER_SCAN_GRID2 =
            BoneDropperModule.DropPhase.SPAWNER_SCAN_GRID;
        this.dropPhase = SPAWNER_SCAN_GRID2;
        this.resetTimestamp();
        break;
      case SPAWNER_SCAN_GRID:
        ScreenHandler screenHandler = this.getScreenHandler();
        if (screenHandler == null) {
          this.dropPhase = BoneDropperModule.DropPhase.SPAWNER_OPEN_MENU;
          this.resetTimestamp();
          return;
        }
        if (!this.canSpawnerGridSlots(screenHandler)) {
          this.resetTimestamp();
          return;
        }
        BoneDropperModule.DropPhase SPAWNER_CLICK_DROPPER2 =
            BoneDropperModule.DropPhase.SPAWNER_CLICK_DROPPER;
        this.dropPhase = SPAWNER_CLICK_DROPPER2;
        this.resetTimestamp();
        break;
      case SPAWNER_CLICK_DROPPER:
        ScreenHandler screenHandler2 = this.getScreenHandler();
        if (screenHandler2 == null) {
          this.dropPhase = BoneDropperModule.DropPhase.SPAWNER_OPEN_MENU;
          this.resetTimestamp();
          return;
        }
        BoneDropperModule boneDropperModule = this;
        Slot spawnerDropperSlot = boneDropperModule.findSpawnerDropperSlot(screenHandler2);
        if (spawnerDropperSlot == null) {
          this.resetTimestamp();
          return;
        }
        BoneDropperModule boneDropperModule2 = this;
        boolean enabled2 = boneDropperModule2.canSpawnerGridSlots(screenHandler2);
        this.enabled = enabled2;
        if (!this.enabled) {
          this.dropPhase = BoneDropperModule.DropPhase.SPAWNER_SCAN_GRID;
          this.resetTimestamp();
          return;
        }
        Item BONE2 = Items.BONE;
        boneDropperModule2 = this;
        int inventory = boneDropperModule2.getInventory(BONE2);
        this.count = inventory;
        long updatedAtMillis2 = System.currentTimeMillis();
        this.updatedAtMillis = updatedAtMillis2;
        boneDropperModule = this;
        boneDropperModule.applyBoneDropperModule(spawnerDropperSlot);
        BoneDropperModule.DropPhase SPAWNER_WAIT_DROP_CONFIRM2 =
            BoneDropperModule.DropPhase.SPAWNER_WAIT_DROP_CONFIRM;
        this.dropPhase = SPAWNER_WAIT_DROP_CONFIRM2;
        this.resetTimestamp();
        break;
      case SPAWNER_WAIT_DROP_CONFIRM:
        long longValue;
        ScreenHandler screenHandler3;
        boolean flag;
        label80:
        {
          longValue = System.currentTimeMillis();
          screenHandler3 = this.getScreenHandler();
          if (this.enabled && screenHandler3 != null) {
            ScreenHandler screenHandler4 = screenHandler3;
            if (!this.canSpawnerGridSlots(screenHandler4)) {
              flag = true;
              break label80;
            }
          }
          flag = false;
        }
        boolean flag2 = flag;
        Item BONE3 = Items.BONE;
        flag = (this.getInventory(BONE3) != 0);
        boolean flag3 = (flag ? 1 : 0) > this.count;
        if (flag2 || flag3) {
          if (screenHandler3 != null) {
            this.setScreen();
          }
          this.dropPhase = BoneDropperModule.DropPhase.SPAWNER_DONE;
          this.timestamp = Long.MAX_VALUE;
          return;
        }
        if (this.updatedAtMillis > 0L) {
          if (longValue - this.updatedAtMillis > 4000L) {
            this.dropPhase =
                (screenHandler3 == null
                    ? BoneDropperModule.DropPhase.SPAWNER_OPEN_MENU
                    : BoneDropperModule.DropPhase.SPAWNER_SCAN_GRID);
            this.resetTimestamp();
            return;
          }
        }
        this.resetTimestamp();
      case SPAWNER_DONE:
        break;
      default:
        BoneDropperModule.DropPhase SPAWNER_OPEN_MENU5 =
            BoneDropperModule.DropPhase.SPAWNER_OPEN_MENU;
        this.dropPhase = SPAWNER_OPEN_MENU5;
        this.resetTimestamp();
    }
  }

  private void updateDropPhase() {
    SpawnerProtectModule.ensureInitialized();
    switch (this.dropPhase) {
      case ORDERS_SEND_COMMAND:
        if (!this.canScreenHandler()) {
          this.getNetworkHandler("/order");
          this.dropPhase = BoneDropperModule.DropPhase.ORDERS_WAIT_MENU;
          this.resetTimestamp();
          return;
        }
        BoneDropperModule.DropPhase ORDERS_CLICK_CHEST_ONE2 =
            BoneDropperModule.DropPhase.ORDERS_CLICK_CHEST_ONE;
        this.dropPhase = ORDERS_CLICK_CHEST_ONE2;
        this.resetTimestamp();
        break;
      case ORDERS_WAIT_MENU:
        if (!this.canScreenHandler()) {
          this.getNetworkHandler("/order");
          this.resetTimestamp();
          return;
        }
        BoneDropperModule.DropPhase ORDERS_CLICK_CHEST_ONE3 =
            BoneDropperModule.DropPhase.ORDERS_CLICK_CHEST_ONE;
        this.dropPhase = ORDERS_CLICK_CHEST_ONE3;
        this.resetTimestamp();
        break;
      case ORDERS_CLICK_CHEST_ONE:
        BoneDropperModule.DropPhase ORDERS_CLICK_BONE2 =
            BoneDropperModule.DropPhase.ORDERS_CLICK_BONE;
        BoneDropperModule.MenuItem CHEST2 = BoneDropperModule.MenuItem.CHEST;
        this.resetTimestamp(CHEST2, ORDERS_CLICK_BONE2);
        break;
      case ORDERS_CLICK_BONE:
        BoneDropperModule.DropPhase ORDERS_CLICK_CHEST_TWO2 =
            BoneDropperModule.DropPhase.ORDERS_CLICK_CHEST_TWO;
        BoneDropperModule.MenuItem BONE2 = BoneDropperModule.MenuItem.BONE;
        this.resetTimestamp(BONE2, ORDERS_CLICK_CHEST_TWO2);
        break;
      case ORDERS_CLICK_CHEST_TWO:
        BoneDropperModule.DropPhase ORDERS_CLICK_DROPPER_ONE2 =
            BoneDropperModule.DropPhase.ORDERS_CLICK_DROPPER_ONE;
        BoneDropperModule.MenuItem CHEST3 = BoneDropperModule.MenuItem.CHEST;
        this.resetTimestamp(CHEST3, ORDERS_CLICK_DROPPER_ONE2);
        break;
      case ORDERS_CLICK_DROPPER_ONE:
        BoneDropperModule.DropPhase ORDERS_CLICK_ARROW2 =
            BoneDropperModule.DropPhase.ORDERS_CLICK_ARROW;
        BoneDropperModule.MenuItem DROPPER2 = BoneDropperModule.MenuItem.DROPPER;
        this.resetTimestamp(DROPPER2, ORDERS_CLICK_ARROW2);
        break;
      case ORDERS_CLICK_ARROW:
        BoneDropperModule.DropPhase ORDERS_CLICK_DROPPER_TWO2 =
            BoneDropperModule.DropPhase.ORDERS_CLICK_DROPPER_TWO;
        BoneDropperModule.MenuItem ARROW2 = BoneDropperModule.MenuItem.ARROW;
        this.resetTimestamp(ARROW2, ORDERS_CLICK_DROPPER_TWO2);
        break;
      case ORDERS_CLICK_DROPPER_TWO:
        BoneDropperModule.DropPhase ORDERS_CLICK_CHEST_ONE4 =
            BoneDropperModule.DropPhase.ORDERS_CLICK_CHEST_ONE;
        BoneDropperModule.MenuItem DROPPER3 = BoneDropperModule.MenuItem.DROPPER;
        this.resetTimestamp(DROPPER3, ORDERS_CLICK_CHEST_ONE4);
        break;
      default:
        BoneDropperModule.DropPhase ORDERS_SEND_COMMAND2 =
            BoneDropperModule.DropPhase.ORDERS_SEND_COMMAND;
        this.dropPhase = ORDERS_SEND_COMMAND2;
        this.resetTimestamp();
    }
  }

  private void resetTimestamp(
      BoneDropperModule.MenuItem DROPPER2, BoneDropperModule.DropPhase dropPhase2) {
    SpawnerProtectModule.ensureInitialized();
    ScreenHandler screenHandler = this.getScreenHandler();
    if (screenHandler == null) {
      this.getNetworkHandler("/order");
      this.resetTimestamp();
    } else {
      boolean flag =
          DROPPER2 == BoneDropperModule.MenuItem.DROPPER
              || DROPPER2 == BoneDropperModule.MenuItem.ARROW;
      BoneDropperModule boneDropperModule = this;
      Slot enabled2 = this.isEnabled(screenHandler, DROPPER2, flag);
      if (enabled2 == null) {
        this.resetTimestamp();
      } else {
        boneDropperModule = this;
        this.applyBoneDropperModule(enabled2);
        this.dropPhase = dropPhase2;
        this.resetTimestamp();
      }
    }
  }

  private boolean canSpawnerGridSlots(ScreenHandler screenHandler) {
    SpawnerProtectModule.ensureInitialized();
    BoneDropperModule boneDropperModule = this;
    List spawnerGridSlots = this.getSpawnerGridSlots(screenHandler);
    if (spawnerGridSlots.isEmpty()) {
      return false;
    }
    Iterator iterator = spawnerGridSlots.iterator();
    while (true) {
      if (!iterator.hasNext()) {
        return true;
      }
      Slot slot = (Slot) iterator.next();
      if (slot.isEnabled()) {
        ItemStack stack = slot.getStack();
        if (stack.isEmpty()) {
          break;
        }
        BoneDropperModule.MenuItem BONE2 = BoneDropperModule.MenuItem.BONE;
        boneDropperModule = this;
        if (!boneDropperModule.canItem(stack, BONE2)) {
          break;
        }
      }
    }
    return false;
  }

  private List getSpawnerGridSlots(ScreenHandler screenHandler) {
    SpawnerProtectModule.ensureInitialized();
    List list = this.computeList(screenHandler);
    if (list.isEmpty()) {
      return List.of();
    }
    int intValue =
        list.stream()
            .mapToInt(value2 -> ((net.minecraft.screen.slot.Slot) value2).y)
            .max()
            .orElse(Integer.MIN_VALUE);
    ArrayList arrayList = new ArrayList();
    for (Slot slot : (java.lang.Iterable<Slot>) (java.lang.Iterable<?>) list) {
      if (slot.y < intValue) {
        arrayList.add(slot);
      }
    }
    return arrayList.isEmpty() ? list : arrayList;
  }

  private Slot findSpawnerDropperSlot(ScreenHandler screenHandler) {
    SpawnerProtectModule.ensureInitialized();
    BoneDropperModule boneDropperModule = this;
    List list = this.computeList(screenHandler);
    if (list.isEmpty()) {
      return null;
    }
    int intValue =
        list.stream()
            .mapToInt(value2 -> ((net.minecraft.screen.slot.Slot) value2).y)
            .max()
            .orElse(Integer.MIN_VALUE);
    BoneDropperModule.MenuItem DROPPER2 = BoneDropperModule.MenuItem.DROPPER;
    boneDropperModule = this;
    List list2 = list;
    Slot enabled2 = this.isEnabled(list, DROPPER2, true, intValue);
    if (enabled2 != null) {
      return enabled2;
    }
    BoneDropperModule.MenuItem DROPPER3 = BoneDropperModule.MenuItem.DROPPER;
    boneDropperModule = this;
    list2 = list;
    Slot enabled3 = this.isEnabled(list, DROPPER3, true, Integer.MIN_VALUE);
    if (enabled3 != null) {
      return enabled3;
    }
    for (int index = list.size() - 1; index >= 0; index--) {
      Slot slot = (Slot) list.get(index);
      if (slot.isEnabled()) {
        return slot;
      }
    }
    return null;
  }

  private Slot isEnabled(
      ScreenHandler screenHandler, BoneDropperModule.MenuItem DROPPER2, boolean flag) {
    List list = this.computeList(screenHandler);
    return this.isEnabled(list, DROPPER2, flag, Integer.MIN_VALUE);
  }

  private Slot isEnabled(
      List list, BoneDropperModule.MenuItem DROPPER2, boolean flag, int intValue) {
    Slot slot = null;
    SpawnerProtectModule.ensureInitialized();
    for (Slot slot2 : (java.lang.Iterable<Slot>) (java.lang.Iterable<?>) list) {
      if (slot2.isEnabled() && (intValue == Integer.MIN_VALUE || slot2.y == intValue)) {
        ItemStack stack = slot2.getStack();
        if (this.canItem(stack, DROPPER2)) {
          if (slot == null) {
            slot = slot2;
          } else if (flag) {
            if (slot2.y > slot.y || slot2.y == slot.y && slot2.x >= slot.x) {
              slot = slot2;
            }
          } else if (slot2.y < slot.y || slot2.y == slot.y && slot2.x < slot.x) {
            slot = slot2;
          }
        }
      }
    }
    return slot;
  }

  private boolean canItem(ItemStack itemStack, BoneDropperModule.MenuItem BONE2) {
    SpawnerProtectModule.ensureInitialized();
    if (itemStack != null && !itemStack.isEmpty()) {
      Item item = itemStack.getItem();
      String text = itemStack.getName().getString().toLowerCase(Locale.ROOT);
      boolean flag;
      switch (BONE2) {
        case BONE:
          flag = item == Items.BONE || text.contains("bone");
          break;
        case CHEST:
          flag =
              item == Items.CHEST
                  || item == Items.TRAPPED_CHEST
                  || item == Items.ENDER_CHEST
                  || text.contains("chest")
                  || text.contains("truhe");
          break;
        case DROPPER:
          flag = item == Items.DROPPER || text.contains("dropper");
          break;
        case ARROW:
          flag = item == Items.ARROW || text.contains("arrow") || text.contains("pfeil");
          break;
        default:
          throw new MatchException(null, null);
      }
      return flag;
    } else {
      return false;
    }
  }

  private List computeList(ScreenHandler screenHandler) {
    SpawnerProtectModule.ensureInitialized();
    if (screenHandler != null && screenHandler.slots != null && !screenHandler.slots.isEmpty()) {
      int intValue = Math.max(0, screenHandler.slots.size() - 36);
      if (intValue == 0) {
        intValue = screenHandler.slots.size();
      }
      ArrayList arrayList = new ArrayList(intValue);
      for (int index = 0; index < intValue; index++) {
        arrayList.add(screenHandler.slots.get(index));
      }
      return arrayList;
    } else {
      return List.of();
    }
  }

  private int getInventory(Item item) {
    SpawnerProtectModule.ensureInitialized();
    if (instance.player == null) {
      return 0;
    }
    int intValue = 0;
    for (int index = 0; index < instance.player.getInventory().size(); index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      if (!stack.isEmpty() && stack.isOf(item)) {
        intValue += stack.getCount();
      }
    }
    return intValue;
  }

  private void applyBoneDropperModule(Slot slot) {
    SpawnerProtectModule.ensureInitialized();
    if (slot != null && instance.player != null && instance.interactionManager != null) {
      instance.interactionManager.clickSlot(
          instance.player.currentScreenHandler.syncId,
          slot.id,
          0,
          SlotActionType.PICKUP,
          instance.player);
    }
  }

  private void getType() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.crosshairTarget instanceof BlockHitResult hitResult
        && instance.crosshairTarget.getType() == Type.BLOCK) {
      instance.interactionManager.interactBlock(instance.player, Hand.MAIN_HAND, hitResult);
      instance.player.swingHand(Hand.MAIN_HAND);
    }
  }

  private void setScreen() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.player != null) {
      if (instance.currentScreen instanceof HandledScreen) {
        instance.player.closeHandledScreen();
        instance.setScreen(null);
      }
    }
  }

  private ScreenHandler getScreenHandler() {
    SpawnerProtectModule.ensureInitialized();
    return instance.currentScreen instanceof HandledScreen && instance.player != null
        ? instance.player.currentScreenHandler
        : null;
  }

  private boolean canScreenHandler() {
    return this.getScreenHandler() != null;
  }

  private void getNetworkHandler(String content) {
    SpawnerProtectModule.ensureInitialized();
    ClientPlayNetworkHandler clientPlayNetworkHandler =
        instance.player != null ? instance.player.networkHandler : instance.getNetworkHandler();
    if (clientPlayNetworkHandler != null) {
      String command = content.startsWith("/") ? content.substring(1) : content;
      try {
        clientPlayNetworkHandler.sendChatCommand(command);
      } catch (Throwable failure) {
        clientPlayNetworkHandler.sendChatMessage(content);
      }
    }
  }

  private void resetValue() {
    this.value = this.modeSetting.getValue();
    this.dropPhase =
        (this.modeSetting.equalsIgnoreCase("Spawner")
            ? BoneDropperModule.DropPhase.SPAWNER_OPEN_MENU
            : BoneDropperModule.DropPhase.ORDERS_SEND_COMMAND);
    this.timestamp = 0L;
    this.count = 0;
    this.updatedAtMillis = 0L;
    this.enabled = false;
  }

  private void resetTimestamp() {
    long longValue = System.currentTimeMillis();
    this.timestamp = (longValue + this.delaySetting.getValue().intValue());
  }

  private enum DropPhase {
    SPAWNER_OPEN_MENU,
    SPAWNER_WAIT_MENU,
    SPAWNER_SCAN_GRID,
    SPAWNER_CLICK_DROPPER,
    SPAWNER_WAIT_DROP_CONFIRM,
    SPAWNER_DONE,
    ORDERS_SEND_COMMAND,
    ORDERS_WAIT_MENU,
    ORDERS_CLICK_CHEST_ONE,
    ORDERS_CLICK_BONE,
    ORDERS_CLICK_CHEST_TWO,
    ORDERS_CLICK_DROPPER_ONE,
    ORDERS_CLICK_ARROW,
    ORDERS_CLICK_DROPPER_TWO;
  }

  private enum MenuItem {
    BONE,
    CHEST,
    DROPPER,
    ARROW;
  }
}
