package water.client.module.features;

import java.util.OptionalInt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.math.MathHelper;
import water.client.internal.HotbarSlotTracker;
import water.client.internal.InputSuppression;
import water.client.internal.SettingValue;
import water.client.internal.TotemSwapController;
import water.client.mixin.ClientPlayerInteractionManagerMixin;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

@Environment(EnvType.CLIENT)
public final class AutoTotemModule extends FeatureModule {
  private static AutoTotemModule INSTANCE;
  private static boolean enabled;
  private final HotbarSlotTracker hotbarSlotTracker = new HotbarSlotTracker();
  private ClientPlayerEntity clientPlayerEntity;
  private InventoryScreen screen;
  private final SettingValue<Integer> inventoryTotemSlotSetting =
      new SettingValue<>("Inventory Totem Slot", 10, 1, 36);
  private final SettingValue<Boolean> hotbarRefillSetting =
      new SettingValue<>("Hotbar Refill", false);
  private final SettingValue<Integer> hotbarSlotSetting =
      new SettingValue<>("Hotbar Slot", 1, 1, 9);
  private final SettingValue<Integer> delaySetting = new SettingValue<>("Delay", 0, 0, 10);
  private final SettingValue<Boolean> doubleHandSetting = new SettingValue<>("Double Hand", false);
  private final TotemSwapController totemSwapController = new TotemSwapController();
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private int tertiaryCount;
  private int quaternaryCount;
  private boolean primaryEnabled;
  private int quinaryCount;
  private int slot;
  private int slotCount;
  private int primarySlot;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private ItemStack right;
  private ItemStack rightItemStack;
  private ItemStack itemStack;
  private ClientPlayerEntity primaryClientPlayerEntity;
  private boolean quaternaryEnabled;

  public AutoTotemModule() {
    super("Auto Totem", FeatureCategory.COMBAT);
    this.primaryCount = -1;
    this.tertiaryCount = -1;
    this.quaternaryCount = -1;
    this.quinaryCount = -1;
    this.slot = -1;
    this.slotCount = -1;
    this.primarySlot = -1;
    this.right = ItemStack.EMPTY;
    this.rightItemStack = ItemStack.EMPTY;
    this.itemStack = ItemStack.EMPTY;
    this.addSetting(this.inventoryTotemSlotSetting);
    this.addSetting(this.hotbarRefillSetting);
    this.addSetting(this.hotbarSlotSetting);
    this.addSetting(this.delaySetting);
    this.addSetting(this.doubleHandSetting);
    INSTANCE = this;
    this.hotbarSlotSetting.visibleWhen(this.hotbarRefillSetting::getValue);
  }

  public static boolean isEnabledForINSTANCE() {
    AutoTotemModule autoTotemModule = INSTANCE;
    if (autoTotemModule != null && (autoTotemModule.isEnabled() || enabled)) {
      if (autoTotemModule.quinaryCount != -1) {
        return true;
      }
      if (autoTotemModule.totemSwapController.isEnabled()) {
        return true;
      }
    }
    return false;
  }

  public static boolean isEnabledForPlayer() {
    AutoTotemModule autoTotemModule = INSTANCE;
    ClientPlayerEntity player = MinecraftClient.getInstance().player;
    if (autoTotemModule != null
        && (autoTotemModule.isEnabled() || enabled)
        && player != null
        && !player.isSpectator()
        && !player.isInCreativeMode()) {
      PlayerInventory inventory = player.getInventory();
      if (!isEnabledForINSTANCE()) {
        if (!autoTotemModule.matchesClientPlayerEntity(player)) {
          if (autoTotemModule.quaternaryCount != autoTotemModule.count) {
            if (player.getOffHandStack().isEmpty()) {
              if (getStackWithPlayerInventory(inventory) != -1) {
                return true;
              }
              if (getStackAndSelectedSlot(inventory) != -1) {
                return true;
              }
            }
            return false;
          }
        }
      }
      return true;
    } else {
      return false;
    }
  }

  @Override
  public void onEnable() {
    AutoInvTotemModule autoInvTotemModule =
        ModuleManager.INSTANCE.getFeatureModules().stream()
            .filter(featureModule -> featureModule instanceof AutoInvTotemModule)
            .map(featureModule2 -> (AutoInvTotemModule) featureModule2)
            .findFirst()
            .orElse(null);
    if (autoInvTotemModule != null) {
      autoInvTotemModule.updateEnabled(false);
    }
    this.resetCount();
    this.secondaryCount = 0;
  }

  @Override
  public void onDisable() {
    ClientPlayerEntity player = MinecraftClient.getInstance().player;
    if (player != null) {
      PlayerInventory inventory = player.getInventory();
      if (this.quinaryCount != -1) {
        this.getSelectedSlot(inventory);
      }
      this.totemSwapController.getSelectedSlot(inventory);
    }
    this.resetScreen();
    this.resetCount();
  }

  @Override
  public void onTick() {
    this.count++;
    MinecraftClient instance2 = MinecraftClient.getInstance();
    ClientPlayerEntity player = instance2.player;
    this.primaryEnabled = false;
    if (player != null
        && instance2.world != null
        && instance2.interactionManager != null
        && instance2.getNetworkHandler() != null
        && !player.isDead()
        && !player.isSpectator()
        && !player.isInCreativeMode()) {
      if (this.clientPlayerEntity != player) {
        this.hotbarSlotTracker.resetCount();
        this.clientPlayerEntity = player;
      }
      if (this.slotCount == -1) {
        PlayerInventory inventory = player.getInventory();
        this.getStackForHotbarSlotTracker(inventory);
      }
      if (this.quinaryCount != -1) {
        PlayerInventory inventory2 = player.getInventory();
        this.getSelectedSlot(inventory2);
      }
      if (this.slotCount != -1) {
        if (this.primaryClientPlayerEntity != player) {
          this.resetCount();
          return;
        }
        if (this.count < this.tertiaryCount) {
          return;
        }
        if (this.primarySlot == 40
            && ItemStack.areEqual(player.getOffHandStack(), this.rightItemStack)) {
          player.getInventory().setStack(40, this.itemStack.copy());
        }
        this.slotCount = this.primarySlot = -1;
        this.secondaryCount = this.count + 10;
      }
      if (this.count < this.secondaryCount) {
        return;
      }
      this.totemSwapController.isOf(
          instance2, player, this.doubleHandSetting.getValue() || enabled);
      if (player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
          && this.slotCount == -1
          && (!this.hotbarRefillSetting.getValue() && !enabled
              || player
                  .getInventory()
                  .getStack(this.computeCount())
                  .isOf(Items.TOTEM_OF_UNDYING))) {
        this.resetScreen();
      }
      if (!player.getOffHandStack().isEmpty()) {
        this.primaryCount = -1;
        this.tertiaryCount = -1;
        if (this.hotbarRefillSetting.getValue() || enabled) {
          this.getStack(instance2, player);
        }
      } else {
        if (!this.matchesClientPlayerEntity(player)) {
          if (this.primaryCount < 0) {
            this.primaryCount = this.count + this.delaySetting.getValue();
          }
          if (this.count >= this.primaryCount) {
            this.getInventory(instance2, player);
          }
        }
      }
    } else {
      this.resetCount();
    }
  }

  private void getInventory(
      MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity2) {
    PlayerInventory inventory = clientPlayerEntity2.getInventory();
    AutoTotemModule autoTotemModule = this;
    int stack = this.getStack(inventory);
    if (stack < 0) {
      this.resetScreen();
    } else {
      if (this.isUsingItem()) {
        if (!InputSuppression.matchesClientPlayerEntity(clientPlayerEntity2)) {
          InputSuppression.resetEnabled();
        } else {
          autoTotemModule = this;
          this.click(minecraftClient, clientPlayerEntity2, stack, 40);
          this.quaternaryCount = this.count;
        }
      }
    }
  }

  private int getStack(PlayerInventory playerInventory) {
    int slot2 = this.inventoryTotemSlotSetting.getValue() - 1;
    if (playerInventory.getStack(slot2).isOf(Items.TOTEM_OF_UNDYING)) {
      return slot2;
    }
    int intValue = getStackWithPlayerInventory(playerInventory);
    int intValue2;
    if (intValue != -1) {
      intValue2 = intValue;
    } else {
      intValue2 = getStackAndSelectedSlot(playerInventory);
    }
    return intValue2;
  }

  private boolean isUsingItem() {
    if (instance.player == null
        || instance.player.isUsingItem()
        || instance.player.currentScreenHandler != instance.player.playerScreenHandler) {
      return false;
    } else if (instance.currentScreen == null) {
      this.screen = new InventoryScreen(instance.player);
      instance.setScreen(this.screen);
      InputSuppression.resetEnabled();
      return false;
    } else {
      return instance.currentScreen instanceof InventoryScreen
          && instance.player.currentScreenHandler.getCursorStack().isEmpty();
    }
  }

  private void resetScreen() {
    if (this.screen != null) {
      if (instance.currentScreen == this.screen && instance.player != null) {
        instance.player.closeHandledScreen();
      }
    }
    Object value2 = null;
    this.screen = (InventoryScreen) value2;
  }

  public static void resetScreen(boolean enabled2) {
    enabled = enabled2;
    if (!enabled2 && INSTANCE != null) {
      AutoTotemModule autoTotemModule = INSTANCE;
      autoTotemModule.resetScreen();
    }
  }

  public static void isEnabledAndOnTick() {
    if (INSTANCE != null && !INSTANCE.isEnabled()) {
      INSTANCE.onTick();
    }
  }

  private void getStackForHotbarSlotTracker(PlayerInventory playerInventory) {
    int intValue = 0;
    for (int index = 0; index < 9; index++) {
      if (playerInventory.getStack(index).isOf(Items.TOTEM_OF_UNDYING)) {
        intValue |= 1 << index;
      }
    }
    this.hotbarSlotTracker.updateCount(intValue, playerInventory.getSelectedSlot());
  }

  private int computeCount() {
    return this.hotbarSlotTracker.computeCount(this.hotbarSlotSetting.getValue() - 1);
  }

  private void getStack(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity2) {
    PlayerInventory inventory = clientPlayerEntity2.getInventory();
    int count2 = this.computeCount();
    if (!inventory.getStack(count2).isOf(Items.TOTEM_OF_UNDYING)) {
      AutoTotemModule autoTotemModule = this;
      int stack = this.getStack(inventory);
      if (stack == -1 || stack == count2) {
        this.resetScreen();
        return;
      }
      if (!this.isUsingItem()) {
        return;
      }
      if (!InputSuppression.matchesClientPlayerEntity(clientPlayerEntity2)) {
        InputSuppression.resetEnabled();
        return;
      }
      if (stack != -1 && stack != count2) {
        autoTotemModule = this;
        this.click(minecraftClient, clientPlayerEntity2, stack, count2);
        this.quaternaryCount = this.count;
      }
    }
  }

  private void getSelectedSlot(PlayerInventory playerInventory) {
    int selectedSlot = playerInventory.getSelectedSlot();
    if (selectedSlot == this.quinaryCount) {
      playerInventory.setSelectedSlot(this.slot);
    }
    this.quinaryCount = -1;
    this.slot = -1;
  }

  private void click(
      MinecraftClient minecraftClient,
      ClientPlayerEntity clientPlayerEntity2,
      int index,
      int intValue) {
    ScreenHandler currentScreenHandler = clientPlayerEntity2.currentScreenHandler;
    if (currentScreenHandler.getCursorStack().isEmpty()) {
      ((ClientPlayerInteractionManagerMixin) minecraftClient.interactionManager)
          .waterclient_ensureHasSentCarriedItem();
      OptionalInt slotIndex =
          currentScreenHandler.getSlotIndex(clientPlayerEntity2.getInventory(), index);
      MinecraftClient minecraftClient2 = minecraftClient;
      int slot2 = intValue;
      int slot3 = index;
      ClientPlayerEntity player = clientPlayerEntity2;
      slotIndex.ifPresent(
          slotId -> {
            this.copy(player, slot3, slot2);
            this.quaternaryEnabled = true;
            try {
              minecraftClient2.interactionManager.clickSlot(
                  currentScreenHandler.syncId, slotId, slot2, SlotActionType.SWAP, player);
            } finally {
              this.quaternaryEnabled = false;
            }
          });
    }
  }

  private static int getStackWithPlayerInventory(PlayerInventory playerInventory) {
    for (int index = 9; index < 36; index++) {
      if (playerInventory.getStack(index).isOf(Items.TOTEM_OF_UNDYING)) {
        return index;
      }
    }
    return -1;
  }

  private static int getStackAndSelectedSlot(PlayerInventory playerInventory) {
    int selectedSlot = playerInventory.getSelectedSlot();
    for (int index = 0; index < 9; index++) {
      if (index != selectedSlot && playerInventory.getStack(index).isOf(Items.TOTEM_OF_UNDYING)) {
        return index;
      }
    }
    return playerInventory.getStack(selectedSlot).isOf(Items.TOTEM_OF_UNDYING) ? selectedSlot : -1;
  }

  private static int clamp(
      ClientPlayNetworkHandler clientPlayNetworkHandler, ClientPlayerEntity clientPlayerEntity2) {
    PlayerListEntry playerListEntry =
        clientPlayNetworkHandler.getPlayerListEntry(clientPlayerEntity2.getUuid());
    int intValue = playerListEntry != null ? playerListEntry.getLatency() : 0;
    return MathHelper.clamp(intValue / 25 + 4, 10, 40);
  }

  private boolean matchesClientPlayerEntity(ClientPlayerEntity clientPlayerEntity2) {
    if (this.primaryClientPlayerEntity == clientPlayerEntity2) {
      if (this.slotCount != -1) {
        return true;
      }
    }
    return false;
  }

  private void resetCount() {
    this.hotbarSlotTracker.resetCount();
    Object value2 = null;
    this.clientPlayerEntity = (ClientPlayerEntity) value2;
    this.primaryCount = -1;
    this.tertiaryCount = -1;
    this.primarySlot = -1;
    this.slotCount = -1;
    Object value3 = null;
    this.primaryClientPlayerEntity = (ClientPlayerEntity) value3;
    this.primaryEnabled = false;
    this.quinaryCount = -1;
    this.slot = -1;
    this.totemSwapController.resetEnabled();
  }

  public static boolean matchesScreenHandler(ScreenHandler screenHandler) {
    if (INSTANCE != null) {
      AutoTotemModule autoTotemModule = INSTANCE;
      if (autoTotemModule.quaternaryEnabled
          && instance.player != null
          && screenHandler == instance.player.currentScreenHandler) {
        return true;
      }
    }
    return false;
  }

  public static boolean isEnabledAndMatchesClientPlayerEntity() {
    if (INSTANCE != null && (INSTANCE.isEnabled() || enabled) && instance.player != null) {
      ClientPlayerEntity player = instance.player;
      AutoTotemModule autoTotemModule = INSTANCE;
      if (autoTotemModule.matchesClientPlayerEntity(player)) {
        return true;
      }
    }
    return false;
  }

  public static void initialize() {}

  private void copy(ClientPlayerEntity primaryClientPlayerEntity2, int slot2, int slot3) {
    this.primaryClientPlayerEntity = primaryClientPlayerEntity2;
    this.slotCount = slot2;
    this.primarySlot = slot3;
    int intValue = 0;
    this.tertiaryEnabled = false;
    this.secondaryEnabled = false;
    this.right = primaryClientPlayerEntity2.getInventory().getStack(slot3).copy();
    this.rightItemStack = primaryClientPlayerEntity2.getInventory().getStack(slot2).copy();
    this.itemStack = primaryClientPlayerEntity2.getOffHandStack().copy();
    intValue = this.count;
    ClientPlayNetworkHandler networkHandler = instance.getNetworkHandler();
    this.tertiaryCount = (intValue + clamp(networkHandler, primaryClientPlayerEntity2));
  }

  public static void updateSecondaryEnabled(int intValue, ItemStack left) {
    AutoTotemModule autoTotemModule = INSTANCE;
    if (autoTotemModule != null) {
      if (autoTotemModule.slotCount >= 0) {
        if (autoTotemModule.primaryClientPlayerEntity == instance.player) {
          if (intValue == autoTotemModule.slotCount) {
            boolean secondaryEnabled2 = ItemStack.areEqual(left, autoTotemModule.right);
            autoTotemModule.secondaryEnabled = secondaryEnabled2;
          }
          if (intValue == autoTotemModule.primarySlot) {
            boolean tertiaryEnabled2 = ItemStack.areEqual(left, autoTotemModule.rightItemStack);
            autoTotemModule.tertiaryEnabled = tertiaryEnabled2;
          }
          if (autoTotemModule.secondaryEnabled) {
            if (autoTotemModule.tertiaryEnabled) {
              autoTotemModule.primarySlot = -1;
              autoTotemModule.slotCount = -1;
              autoTotemModule.tertiaryCount = -1;
              autoTotemModule.primaryCount = -1;
            }
          }
          return;
        }
      }
    }
  }
}
