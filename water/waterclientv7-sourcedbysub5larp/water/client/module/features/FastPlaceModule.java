package water.client.module.features;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.RangedWeaponItem;
import water.client.internal.SettingValue;
import water.client.mixin.MinecraftClientUseItemMixin;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class FastPlaceModule extends FeatureModule {
  private final SettingValue<Boolean> onlyXpSetting = new SettingValue<>("Only XP", false);
  private final SettingValue<Boolean> blocksSetting = new SettingValue<>("Blocks", true);
  private final SettingValue<Boolean> itemsSetting = new SettingValue<>("Items", true);
  private final SettingValue<Float> delaySetting = new SettingValue<>("Delay", 0.0F, 0.0F, 10.0F);

  public FastPlaceModule() {
    super("Fast Place", FeatureCategory.MISC);
    this.addSetting(this.onlyXpSetting);
    this.addSetting(this.blocksSetting);
    this.addSetting(this.itemsSetting);
    this.addSetting(this.delaySetting);
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.currentScreen == null) {
      if (instance.options.useKey.isPressed()) {
        ItemStack mainHandStack = instance.player.getMainHandStack();
        ItemStack offHandStack = instance.player.getOffHandStack();
        if (this.isOf(mainHandStack, offHandStack)) {
          MinecraftClientUseItemMixin minecraftClientUseItemMixin =
              (MinecraftClientUseItemMixin) instance;
          int intValue = Math.max(0, this.delaySetting.getValue().intValue());
          if (minecraftClientUseItemMixin.water$getItemUseCooldown() != intValue) {
            minecraftClientUseItemMixin.water$setItemUseCooldown(intValue);
          }
        }
      }
    }
  }

  private boolean isOf(ItemStack itemStack, ItemStack itemStack2) {
    boolean of = itemStack.isOf(Items.EXPERIENCE_BOTTLE);
    boolean of2 = itemStack2.isOf(Items.EXPERIENCE_BOTTLE);
    if (this.onlyXpSetting.getValue()) {
      return of || of2;
    }
    Item item = itemStack.getItem();
    Item item2 = itemStack2.getItem();
    if (!this.canComponents(itemStack)) {
      if (!this.canComponents(itemStack2)) {
        if (!itemStack.isOf(Items.RESPAWN_ANCHOR)
            && !itemStack.isOf(Items.GLOWSTONE)
            && !itemStack2.isOf(Items.RESPAWN_ANCHOR)
            && !itemStack2.isOf(Items.GLOWSTONE)) {
          if (!(item instanceof RangedWeaponItem) && !(item2 instanceof RangedWeaponItem)) {
            boolean flag = item instanceof BlockItem || item2 instanceof BlockItem;
            if (flag) {
              return this.blocksSetting.getValue();
            }
            return this.itemsSetting.getValue();
          }
          return false;
        }
        return false;
      }
    }
    return false;
  }

  private boolean canComponents(ItemStack itemStack) {
    return itemStack.getComponents().contains(DataComponentTypes.FOOD);
  }
}
