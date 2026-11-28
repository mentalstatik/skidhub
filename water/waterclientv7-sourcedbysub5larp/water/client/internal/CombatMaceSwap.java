package water.client.internal;

import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;

public final class CombatMaceSwap extends CombatModule {
  private final CombatBooleanSettingValue combatBooleanSettingValue;
  private final CombatBooleanSettingValue primaryCombatBooleanSettingValue;
  private final CombatBooleanSettingValue secondaryCombatBooleanSettingValue;
  private final CombatBooleanSettingValue tertiaryCombatBooleanSettingValue;
  private final CombatBooleanSettingValue quaternaryCombatBooleanSettingValue;
  private final CombatNumberSettingValue combatNumberSettingValue;
  private boolean enabled;
  private int selectedSlot;
  private int count;

  public CombatMaceSwap() {
    String string = CombatText.computeString("Mace Swap");
    CombatText.computeString("Switches to a mace when attacking.");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
    this.combatBooleanSettingValue =
        new CombatBooleanSettingValue(CombatText.computeString("Wind Burst"), true);
    this.primaryCombatBooleanSettingValue =
        new CombatBooleanSettingValue(CombatText.computeString("Breach"), true);
    this.secondaryCombatBooleanSettingValue =
        new CombatBooleanSettingValue(CombatText.computeString("Only Sword"), false);
    this.tertiaryCombatBooleanSettingValue =
        new CombatBooleanSettingValue(CombatText.computeString("Only Axe"), false);
    this.quaternaryCombatBooleanSettingValue =
        new CombatBooleanSettingValue(CombatText.computeString("Switch Back"), true);
    this.combatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Switch Delay"), 0.0, 20.0, 0.0, 1.0);
    CombatSettingValue[] combatSettingValueArray = new CombatSettingValue[6];
    combatSettingValueArray[0] = this.combatBooleanSettingValue;
    combatSettingValueArray[1] = this.primaryCombatBooleanSettingValue;
    combatSettingValueArray[2] = this.secondaryCombatBooleanSettingValue;
    combatSettingValueArray[3] = this.tertiaryCombatBooleanSettingValue;
    combatSettingValueArray[4] = this.quaternaryCombatBooleanSettingValue;
    combatSettingValueArray[5] = this.combatNumberSettingValue;
    this.addAll(combatSettingValueArray);
  }

  @Override
  public void onEnable() {
    this.resetSelectedSlot();
    super.onEnable();
  }

  @Override
  public void onDisable() {
    super.onDisable();
  }

  @CombatSubscribe
  public void onTick(CombatTickEvent combatTickEvent) {
    if (this.instance.currentScreen == null && this.instance.player != null && this.enabled) {
      if (this.quaternaryCombatBooleanSettingValue.isEnabled()) {
        this.getCount();
      } else {
        this.resetSelectedSlot();
      }
    }
  }

  @CombatSubscribe
  public void onAttack(CombatAttackEvent combatAttackEvent) {
    if (this.instance.player != null) {
      if (this.canRegistryEntry()) {
        if (this.selectedSlot == -1) {
          this.selectedSlot = this.instance.player.getInventory().getSelectedSlot();
        }
        boolean enabled2 = this.combatBooleanSettingValue.isEnabled();
        boolean enabled3 = this.primaryCombatBooleanSettingValue.isEnabled();
        if (enabled2 != enabled3) {
          if (this.combatBooleanSettingValue.isEnabled()) {
            CombatInventoryUtils.canInventory(
                itemStack ->
                    CombatEnchantments.canEnchantmentEntries(itemStack, Enchantments.WIND_BURST));
          }
          if (this.primaryCombatBooleanSettingValue.isEnabled()) {
            CombatInventoryUtils.canInventory(
                itemStack2 ->
                    CombatEnchantments.canEnchantmentEntries(itemStack2, Enchantments.BREACH));
          }
        } else {
          CombatInventoryUtils.swap(Items.MACE);
        }
        this.enabled = true;
        return;
      }
    }
  }

  private boolean canRegistryEntry() {
    Item item = this.instance.player.getMainHandStack().getItem();
    if (this.secondaryCombatBooleanSettingValue.isEnabled()) {
      if (this.tertiaryCombatBooleanSettingValue.isEnabled()) {
        return item.getRegistryEntry().isIn(ItemTags.SWORDS) || item instanceof AxeItem;
      }
    }
    if (this.secondaryCombatBooleanSettingValue.isEnabled()
        && !item.getRegistryEntry().isIn(ItemTags.SWORDS)) {
      return false;
    }
    return !this.tertiaryCombatBooleanSettingValue.isEnabled() || item instanceof AxeItem;
  }

  private void getCount() {
    if (this.count < this.combatNumberSettingValue.getCount()) {
      this.count = (this.count + 1);
    } else {
      CombatInventoryUtils.getInventory(this.selectedSlot);
      this.resetSelectedSlot();
    }
  }

  private void resetSelectedSlot() {
    this.selectedSlot = -1;
    this.count = 0;
    this.enabled = false;
  }
}
