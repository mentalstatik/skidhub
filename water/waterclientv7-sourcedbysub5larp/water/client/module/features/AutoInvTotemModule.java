package water.client.module.features;

import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import water.client.internal.InventoryTotemPrediction;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class AutoInvTotemModule extends FeatureModule {
  private final SettingValue<Integer> delaySetting = new SettingValue<>("Delay", 1, 1, 40);
  private int count;
  private static AutoInvTotemModule INSTANCE;
  private InventoryScreen inventoryScreen;
  private boolean enabled;
  private long timestamp;
  private ClientPlayerEntity clientPlayerEntity;
  private static final long o = 1000000000L;

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null
        && INSTANCE.isEnabled()
        && instance.currentScreen instanceof InventoryScreen;
  }

  public AutoInvTotemModule() {
    super("Auto Inv Totem", FeatureCategory.COMBAT);
    INSTANCE = this;
    this.addSetting(this.delaySetting);
  }

  @Override
  public void onEnable() {
    this.count = 0;
    Object value = null;
    this.inventoryScreen = (InventoryScreen) value;
    this.enabled = false;
    this.timestamp = 0L;
    this.clientPlayerEntity = instance.player;
  }

  @Override
  public void onDisable() {
    this.count = 0;
    Object value = null;
    this.inventoryScreen = (InventoryScreen) value;
    this.enabled = false;
  }

  @Override
  public void onTick() {
    if (this.clientPlayerEntity != instance.player) {
      this.clientPlayerEntity = instance.player;
      this.inventoryScreen = null;
      this.enabled = false;
      this.timestamp = 0L;
    }
    if (instance.player != null
        && instance.interactionManager != null
        && instance.currentScreen instanceof InventoryScreen
        && instance.player.currentScreenHandler == instance.player.playerScreenHandler) {
      InventoryScreen inventoryScreen2 = (InventoryScreen) instance.currentScreen;
      if (this.inventoryScreen != inventoryScreen2) {
        this.inventoryScreen = inventoryScreen2;
        this.count = 0;
        this.enabled = false;
      }
      if (!this.enabled
          && System.nanoTime() >= this.timestamp
          && !AutoTotemModule.isEnabledAndMatchesClientPlayerEntity()
          && !InventoryTotemPrediction.matchesState()) {
        if (!instance.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
            && instance.player.currentScreenHandler.getCursorStack().isEmpty()) {
          if (++this.count >= this.delaySetting.getValue()) {
            this.count = 0;
            for (int index = 9; index < 36; index++) {
              if (instance.player.getInventory().getStack(index).isOf(Items.TOTEM_OF_UNDYING)) {
                if (instance.player.playerScreenHandler.getSlot(index).canTakeItems(instance.player)
                    && instance
                        .player
                        .playerScreenHandler
                        .getSlot(45)
                        .canInsert(instance.player.getInventory().getStack(index))) {
                  this.enabled = InventoryTotemPrediction.canInventory(index, 40);
                  if (this.enabled) {
                    this.timestamp = System.nanoTime() + o;
                  }
                  return;
                }
                return;
              }
            }
          }
        } else {
          this.count = 0;
        }
      }
    } else {
      this.count = 0;
      this.inventoryScreen = null;
    }
  }
}
