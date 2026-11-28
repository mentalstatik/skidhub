package water.client.module.features;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class ShieldBreakerModule extends FeatureModule {
  private final SettingValue<Boolean> switchBackSetting = new SettingValue<>("Switch Back", true);
  private final SettingValue<Float> switchDelaySetting =
      new SettingValue<>("Switch Delay", 0.0F, 0.0F, 500.0F);
  private boolean enabled;
  private long updatedAtMillis;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private int selectedSlot;

  public ShieldBreakerModule() {
    super("Shield Breaker", FeatureCategory.COMBAT);
    this.enabled = false;
    this.updatedAtMillis = -1L;
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
    this.selectedSlot = -1;
    this.addSetting(this.switchBackSetting);
    this.addSetting(this.switchDelaySetting);
  }

  @Override
  public void onEnable() {
    this.resetEnabled();
    super.onEnable();
  }

  @Override
  public void onDisable() {
    if (this.primaryEnabled) {
      if (this.switchBackSetting.getValue()) {
        if (this.secondaryEnabled && instance.player != null) {
          int selectedSlot2 = this.selectedSlot;
          this.getInventory(selectedSlot2);
        }
      }
    }
    this.resetEnabled();
    super.onDisable();
  }

  private void resetEnabled() {
    this.enabled = false;
    this.updatedAtMillis = -1L;
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
    this.selectedSlot = -1;
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.world != null) {
      PlayerEntity type = this.getType();
      if (type != null && type.isBlocking()) {
        if (!this.enabled) {
          this.enabled = true;
          this.updatedAtMillis = System.currentTimeMillis();
        }
        long longValue = this.switchDelaySetting.getValue().longValue();
        if (!this.primaryEnabled
            && this.updatedAtMillis >= 0L
            && System.currentTimeMillis() - this.updatedAtMillis >= longValue) {
          int inventory = this.getInventory();
          if (inventory != -1) {
            this.selectedSlot = instance.player.getInventory().getSelectedSlot();
            if (this.selectedSlot != inventory) {
              this.getInventory(inventory);
              this.secondaryEnabled = true;
            }
            instance.interactionManager.attackEntity(instance.player, type);
            instance.player.swingHand(Hand.MAIN_HAND);
            this.primaryEnabled = true;
          }
        }
      } else {
        if (this.enabled) {
          this.enabled = false;
          this.updatedAtMillis = -1L;
        }
        if (this.primaryEnabled) {
          if (this.switchBackSetting.getValue()
              && this.secondaryEnabled
              && this.selectedSlot != -1) {
            int selectedSlot2 = this.selectedSlot;
            this.getInventory(selectedSlot2);
          }
          this.primaryEnabled = false;
          this.secondaryEnabled = false;
          this.selectedSlot = -1;
        }
      }
    }
  }

  private PlayerEntity getType() {
    return instance.crosshairTarget != null
            && instance.crosshairTarget.getType() == Type.ENTITY
            && ((EntityHitResult) instance.crosshairTarget).getEntity()
                instanceof PlayerEntity playerEntity
            && playerEntity != instance.player
        ? playerEntity
        : null;
  }

  private int getInventory() {
    int intValue = -1;
    int intValue2 = -1;
    for (int index = 0; index < 9; index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      if (stack.getItem() instanceof AxeItem) {
        int of = this.isOf(stack);
        if (of > intValue) {
          intValue = of;
          intValue2 = index;
        }
      }
    }
    return intValue2;
  }

  private int isOf(ItemStack itemStack) {
    if (itemStack.isOf(Items.NETHERITE_AXE)) {
      return 6;
    } else if (itemStack.isOf(Items.DIAMOND_AXE)) {
      return 5;
    } else if (itemStack.isOf(Items.IRON_AXE)) {
      return 4;
    } else if (itemStack.isOf(Items.GOLDEN_AXE)) {
      return 3;
    } else if (itemStack.isOf(Items.STONE_AXE)) {
      return 2;
    } else {
      return itemStack.isOf(Items.WOODEN_AXE) ? 1 : 0;
    }
  }

  private void getInventory(int slot) {
    if (instance.player != null) {
      if (slot >= 0 && slot <= 8) {
        instance.player.getInventory().setSelectedSlot(slot);
      }
    }
  }
}
