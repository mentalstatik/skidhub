package water.client.legacy.module;

import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import water.client.internal.BindSetting;
import water.client.internal.ChatUtils;
import water.client.internal.ElytraInventoryChecks;
import water.client.internal.ElytraInventoryClicks;
import water.client.internal.InventoryClickQueue;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.Stopwatch;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public final class ElytraSwapModule extends LegacyModule {
  private final BindSetting swapKeySetting =
      this.getRunnable(
          new BindSetting(
                  "Клавиша свапа", "Открывает инвентарь, меняет элитру на нагрудник и закрывает.")
              .setKey(-1));
  private final InventoryClickQueue inventoryClickQueue = new InventoryClickQueue();
  private final Stopwatch stopwatch = new Stopwatch();
  private boolean enabled;
  private boolean primaryEnabled;
  private int slotId;

  public ElytraSwapModule() {
    super(
        "Elytra Swap",
        "Легитный свап элитры на нагрудник через открытие инвентаря.",
        LegacyCategory.UTILS);
    this.slotId = -1;
  }

  private void applyElytraInventoryClicks(int slotId2) {
    OptimizationModule.ensureInitialized();
    if (this.instance.currentScreen instanceof InventoryScreen) {
      ElytraInventoryClicks.applyElytraInventoryClicks(slotId2);
    }
  }

  private void setScreen() {
    OptimizationModule.ensureInitialized();
    if (this.instance.player != null && this.instance.currentScreen == null) {
      this.instance.setScreen(new InventoryScreen(this.instance.player));
      this.primaryEnabled = true;
    }
  }

  @Override
  protected void onDisable() {
    OptimizationModule.ensureInitialized();
    this.inventoryClickQueue.clear();
    if (this.primaryEnabled) {
      this.setScreenForPlayer();
    }
    this.slotId = -1;
    this.enabled = false;
  }

  @Subscribe
  private void onTick(PlayerUpdateEvent playerUpdateEvent) {
    OptimizationModule.ensureInitialized();
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      this.inventoryClickQueue.resetEnabledForClickActions();
      if (this.instance.player != null
          && this.instance.world != null
          && this.instance.getWindow() != null) {
        boolean enabled2 =
            this.swapKeySetting.isBound()
                && this.swapKeySetting
                    .getValue()
                    .canBindDevice(this.instance.getWindow().getHandle());
        boolean flag =
            !this.inventoryClickQueue.matchesState()
                && this.instance.currentScreen == null
                && this.stopwatch.matchesDistanceWithDistance(350.0);
        if (enabled2 && !this.enabled && flag) {
          this.triggerSwap();
          this.stopwatch.resetUpdatedAtMillis();
        }
        this.enabled = enabled2;
      } else {
        this.enabled = false;
      }
    }
  }

  private void setScreenForPlayer() {
    OptimizationModule.ensureInitialized();
    if (this.instance.player != null && this.instance.currentScreen instanceof InventoryScreen) {
      this.instance.player.closeHandledScreen();
      this.instance.setScreen(null);
    }
    this.primaryEnabled = false;
    this.slotId = -1;
  }

  private void triggerSwap() {
    OptimizationModule.ensureInitialized();
    this.slotId = ElytraInventoryChecks.isOf();
    if (this.slotId == -1) {
      ChatUtils.append("Нет элитры или нагрудника для свапа.");
    } else {
      this.inventoryClickQueue.clear();
      InventoryClickQueue inventoryClickQueue2 =
          this.inventoryClickQueue.computeInventoryClickQueue(this::setScreen);
      inventoryClickQueue2 =
          inventoryClickQueue2.computeInventoryClickQueue(
              70L,
              () -> {
                this.applyElytraInventoryClicks(6);
              });
      inventoryClickQueue2 =
          inventoryClickQueue2.computeInventoryClickQueue(
              70L,
              () -> {
                int slotId2 = this.slotId;
                this.applyElytraInventoryClicks(slotId2);
              });
      inventoryClickQueue2 =
          inventoryClickQueue2.computeInventoryClickQueue(
              70L,
              () -> {
                this.applyElytraInventoryClicks(6);
              });
      inventoryClickQueue2.computeInventoryClickQueue(70L, this::setScreenForPlayer).resetEnabled();
    }
  }
}
