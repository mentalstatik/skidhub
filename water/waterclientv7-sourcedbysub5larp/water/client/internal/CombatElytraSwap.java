package water.client.internal;

import java.util.function.Predicate;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import water.client.module.FeatureModule;

public final class CombatElytraSwap extends CombatModule {
  private final CombatKeySettingValue combatKeySettingValue;
  private final CombatNumberSettingValue combatNumberSettingValue;
  private final CombatBooleanSettingValue combatBooleanSettingValue;
  private final CombatNumberSettingValue primaryCombatNumberSettingValue;
  private final CombatBooleanSettingValue
      ifElytraIsNotInHotbarItWillMoveItFromInventoryToPreferredSlotSetting;
  private final CombatNumberSettingValue yourPreferredElytraSlotSetting;
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private int selectedSlot;

  public CombatElytraSwap() {
    String string = CombatText.computeString("Elytra Swap");
    CombatText.computeString(
        "Seamlessly swap between an Elytra and a Chestplate with a configurable keybinding");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
    String string2 = CombatText.computeString("Activate Key");
    this.combatKeySettingValue = new CombatKeySettingValue(string2, 71);
    this.combatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Delay"), 0.0, 20.0, 0.0, 1.0);
    this.combatBooleanSettingValue =
        new CombatBooleanSettingValue(CombatText.computeString("Switch Back"), true);
    this.primaryCombatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Switch Delay"), 0.0, 20.0, 0.0, 1.0);
    this.ifElytraIsNotInHotbarItWillMoveItFromInventoryToPreferredSlotSetting =
        new CombatBooleanSettingValue(CombatText.computeString("Move to slot"), true)
            .setDescription(
                "If elytra is not in hotbar it will move it from inventory to preferred slot");
    this.yourPreferredElytraSlotSetting =
        new CombatNumberSettingValue(CombatText.computeString("Elytra Slot"), 1.0, 9.0, 9.0, 1.0)
            .getDescription(CombatText.computeString("Your preferred elytra slot"));
    CombatSettingValue[] combatSettingValueArray = new CombatSettingValue[6];
    combatSettingValueArray[0] = this.combatKeySettingValue;
    combatSettingValueArray[1] = this.combatNumberSettingValue;
    combatSettingValueArray[2] = this.combatBooleanSettingValue;
    combatSettingValueArray[3] = this.primaryCombatNumberSettingValue;
    combatSettingValueArray[4] =
        this.ifElytraIsNotInHotbarItWillMoveItFromInventoryToPreferredSlotSetting;
    combatSettingValueArray[5] = this.yourPreferredElytraSlotSetting;
    this.addAll(combatSettingValueArray);
    FeatureModule.ensureInitialized();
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
    if (this.instance.currentScreen == null && this.instance.player != null) {
      if (this.secondaryCount > 0) {
        this.secondaryCount--;
      } else if (CombatKeyNames.canWindow(this.combatKeySettingValue.getPrimaryCount())) {
        this.enabled = true;
        this.secondaryCount = 4;
      }
      if (this.enabled) {
        if (this.selectedSlot == -1) {
          this.selectedSlot = this.instance.player.getInventory().getSelectedSlot();
        }
        if (this.count < this.combatNumberSettingValue.getCount()) {
          this.count++;
        } else {
          boolean of =
              this.instance.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
          Predicate predicate =
              of
                  ? value ->
                      value != Items.ELYTRA
                          && ((net.minecraft.item.Item) value)
                              .getComponents()
                              .contains(DataComponentTypes.EQUIPPABLE)
                  : value2 -> value2.equals(Items.ELYTRA);
          if (!this.secondaryEnabled) {
            if (!CombatInventoryUtils.canInventoryForPlayer(predicate)) {
              if (!this.ifElytraIsNotInHotbarItWillMoveItFromInventoryToPreferredSlotSetting
                  .isEnabled()) {
                this.resetSelectedSlot();
                return;
              }
              this.instance.interactionManager.clickSlot(
                  this.instance.player.currentScreenHandler.syncId,
                  9,
                  this.yourPreferredElytraSlotSetting.getCount() - 1,
                  SlotActionType.SWAP,
                  this.instance.player);
              this.count = 0;
              return;
            }
            this.secondaryEnabled = true;
          }
          if (!this.primaryEnabled) {
            this.instance.interactionManager.interactItem(this.instance.player, Hand.MAIN_HAND);
            this.instance.player.swingHand(Hand.MAIN_HAND);
            this.primaryEnabled = true;
          }
          if (this.combatBooleanSettingValue.isEnabled()) {
            this.getCount();
          } else {
            this.resetSelectedSlot();
          }
        }
      }
    }
  }

  private void getCount() {
    if (this.primaryCount < this.primaryCombatNumberSettingValue.getCount()) {
      this.primaryCount = (this.primaryCount + 1);
    } else {
      CombatInventoryUtils.getInventory(this.selectedSlot);
      this.resetSelectedSlot();
    }
  }

  private void resetSelectedSlot() {
    this.selectedSlot = -1;
    this.primaryCount = 0;
    this.count = 0;
    this.enabled = false;
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
  }
}
