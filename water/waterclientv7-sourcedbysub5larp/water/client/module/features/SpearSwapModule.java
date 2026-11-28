package water.client.module.features;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SpearSwapModule extends FeatureModule {
  public static SpearSwapModule INSTANCE;
  private final SettingValue<Boolean> lungeSetting = new SettingValue<>("Lunge", true);
  private final SettingValue<Boolean> sharpnessSetting = new SettingValue<>("Sharpness", false);
  private final SettingValue<Boolean> onlySwordSetting = new SettingValue<>("Only Sword", false);
  private final SettingValue<Boolean> onlyAxeSetting = new SettingValue<>("Only Axe", false);
  private final SettingValue<Boolean> switchBackSetting = new SettingValue<>("Switch Back", true);
  private final SettingValue<Float> switchDelaySetting =
      new SettingValue<>("Switch Delay", 1.0F, 1.0F, 20.0F);
  private int selectedSlot;
  private int count;
  private boolean enabled;

  public SpearSwapModule() {
    super("SpearSwap", FeatureCategory.COMBAT);
    this.selectedSlot = -1;
    this.count = 0;
    this.enabled = false;
    this.addSetting(this.lungeSetting);
    this.addSetting(this.sharpnessSetting);
    this.addSetting(this.onlySwordSetting);
    this.addSetting(this.onlyAxeSetting);
    this.addSetting(this.switchBackSetting);
    this.addSetting(this.switchDelaySetting);
    INSTANCE = this;
  }

  public void getSelectedSlot() {
    if (instance.player != null) {
      boolean enabled2 = this.enabled;
      this.enabled = true;
      if (!enabled2) {
        if (this.count <= 0) {
          PlayerInventory inventory = instance.player.getInventory();
          int item = this.getItem();
          if (item >= 0) {
            if (inventory.getSelectedSlot() != item) {
              this.selectedSlot = inventory.getSelectedSlot();
              inventory.setSelectedSlot(item);
              this.count = Math.max(1, this.switchDelaySetting.getValue().intValue());
            }
          }
        }
      }
    }
  }

  public void resetEnabled() {
    this.enabled = false;
  }

  @Override
  public void onEnable() {
    this.selectedSlot = -1;
    this.count = 0;
  }

  @Override
  public void onDisable() {
    this.selectedSlot = -1;
    this.count = 0;
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.options != null) {
      PlayerInventory inventory = instance.player.getInventory();
      if (this.count > 0) {
        this.count--;
        if (this.count == 0) {
          if (this.switchBackSetting.getValue()
              && this.selectedSlot >= 0
              && this.selectedSlot < 9
              && inventory.getSelectedSlot() != this.selectedSlot) {
            inventory.setSelectedSlot(this.selectedSlot);
          }
          this.selectedSlot = -1;
        }
      }
      if (instance.options.attackKey.isPressed()) {
        this.getSelectedSlot();
      } else {
        this.resetEnabled();
      }
    }
  }

  private int getItem() {
    PlayerInventory inventory = instance.player.getInventory();
    boolean value = this.onlySwordSetting.getValue();
    boolean value2 = this.onlyAxeSetting.getValue();
    boolean value3 = this.lungeSetting.getValue();
    boolean value4 = this.sharpnessSetting.getValue();
    int intValue = -1;
    int MIN_VALUE = Integer.MIN_VALUE;
    for (int index = 0; index < 9; index++) {
      ItemStack stack = inventory.getStack(index);
      if (!stack.isEmpty()) {
        String path = Registries.ITEM.getId(stack.getItem()).getPath();
        String text = "";
        try {
          text = stack.getName().getString().toLowerCase();
        } catch (Throwable failure) {
        }
        boolean flag = path.endsWith("_sword");
        boolean flag2 = stack.getItem() instanceof AxeItem;
        boolean flag3 =
            stack.getItem() == Items.TRIDENT
                || stack.getItem() == Items.MACE
                || path.contains("spear")
                || text.contains("spear");
        boolean flag4 = this.canEnchantments(stack);
        if ((!value || flag)
            && (!value2 || flag2)
            && (value || value2 || flag || flag2 || flag3 || (value3 && flag4))) {
          int intValue2 = 0;
          if ((value3 && flag4)) {
            intValue2 += 500;
          }
          if (flag3) {
            intValue2 += 300;
          } else if (flag) {
            intValue2 += 200;
          } else if (flag2) {
            intValue2 += 100;
          }
          if (value4) {
            intValue2 += this.getEnchantments(stack) * 60;
          }
          if (intValue2 > MIN_VALUE) {
            MIN_VALUE = intValue2;
            intValue = index;
          }
        }
      }
    }
    return intValue;
  }

  private boolean canEnchantments(ItemStack itemStack) {
    try {
      ItemEnchantmentsComponent itemEnchantmentsComponent =
          itemStack.get(DataComponentTypes.ENCHANTMENTS);
      if (itemEnchantmentsComponent == null) {
        return false;
      }
      for (RegistryEntry registryEntry : itemEnchantmentsComponent.getEnchantments()) {
        RegistryKey registryKey = (RegistryKey) registryEntry.getKey().orElse(null);
        if (registryKey != null) {
          if (registryKey.equals(Enchantments.WIND_BURST)
              || registryKey.equals(Enchantments.DENSITY)
              || registryKey.equals(Enchantments.RIPTIDE)) {
            return true;
          }
          String text = registryKey.getValue().toString().toLowerCase();
          if (text.contains("lunge")) {
            return true;
          }
        }
      }
    } catch (Throwable failure) {
    }
    return false;
  }

  private int getEnchantments(ItemStack itemStack) {
    try {
      ItemEnchantmentsComponent itemEnchantmentsComponent =
          itemStack.get(DataComponentTypes.ENCHANTMENTS);
      if (itemEnchantmentsComponent == null) {
        return 0;
      }
      for (RegistryEntry enchantment : itemEnchantmentsComponent.getEnchantments()) {
        RegistryKey registryKey = (RegistryKey) enchantment.getKey().orElse(null);
        if (registryKey != null && registryKey.equals(Enchantments.SHARPNESS)) {
          return itemEnchantmentsComponent.getLevel(enchantment);
        }
      }
    } catch (Throwable failure) {
    }
    return 0;
  }
}
