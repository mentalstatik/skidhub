package water.client.module.features;

import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class AutoDoubleHandModule extends FeatureModule {
  private final SettingValue<Boolean> onTotemPopSetting = new SettingValue<>("On Totem Pop", true);
  private final SettingValue<Boolean> onHealthSetting = new SettingValue<>("On Health", true);
  private final SettingValue<Float> healthThresholdSetting =
      new SettingValue<>("Health Threshold", 6.0F, 1.0F, 20.0F);
  private final SettingValue<Float> cooldownSetting =
      new SettingValue<>("Cooldown", 5.0F, 0.0F, 40.0F);
  private boolean enabled;
  private int count;
  private int selectedSlot;

  public AutoDoubleHandModule() {
    super("AutoDoubleHand", FeatureCategory.COMBAT);
    this.enabled = false;
    this.count = 0;
    this.selectedSlot = -1;
    this.addSetting(this.onTotemPopSetting);
    this.addSetting(this.onHealthSetting);
    this.addSetting(this.healthThresholdSetting);
    this.addSetting(this.cooldownSetting);
  }

  @Override
  public void onEnable() {
    this.enabled = false;
    this.count = 0;
    this.selectedSlot = -1;
  }

  @Override
  public void onDisable() {
    this.enabled = false;
    this.count = 0;
    this.selectedSlot = -1;
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.interactionManager != null) {
      if (this.count > 0) {
        this.count--;
      }
      PlayerInventory inventory = instance.player.getInventory();
      boolean flag = instance.player.getMainHandStack().getItem() == Items.TOTEM_OF_UNDYING;
      boolean flag2 = instance.player.getOffHandStack().getItem() == Items.TOTEM_OF_UNDYING;
      boolean flag3 = this.enabled && !(flag || flag2);
      this.enabled = (flag || flag2);
      if (this.count <= 0) {
        boolean flag4 = false;
        if (this.onTotemPopSetting.getValue() && flag3) {
          flag4 = true;
        }
        if (this.onHealthSetting.getValue()
            && instance.player.getHealth() <= this.healthThresholdSetting.getValue()) {
          flag4 = true;
        }
        if (flag4) {
          if (!flag) {
            int inventory2 = this.getInventory();
            if (inventory2 >= 0) {
              if (inventory.getSelectedSlot() != inventory2) {
                this.selectedSlot = inventory.getSelectedSlot();
                inventory.setSelectedSlot(inventory2);
                this.count = this.cooldownSetting.getValue().intValue();
              }
            }
          }
        }
      }
    }
  }

  private int getInventory() {
    PlayerInventory inventory = instance.player.getInventory();
    for (int index = 0; index < 9; index++) {
      if (inventory.getStack(index).isOf(Items.TOTEM_OF_UNDYING)) {
        return index;
      }
    }
    return -1;
  }
}
