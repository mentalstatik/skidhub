package water.client.internal;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import water.client.mixin.HandledScreenCombatAccessMixin;

public final class CombatHoverTotem extends CombatModule {
  private final CombatNumberSettingValue ticksToWaitBetweenOperationsSetting;
  private final CombatBooleanSettingValue alsoPlacesATotemInYourPreferredHotbarSlotSetting;
  private final CombatNumberSettingValue yourPreferredHotbarSlotForTotem19Setting;
  private final CombatBooleanSettingValue
      automaticallySwitchesToTotemSlotWhenInventoryIsOpenedSetting;
  private int count;

  public CombatHoverTotem() {
    String string = CombatText.computeString("Hover Totem");
    CombatText.computeString(
        "Equips a totem in offhand and optionally hotbar when hovering over one in inventory");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
    this.ticksToWaitBetweenOperationsSetting =
        new CombatNumberSettingValue(CombatText.computeString("Tick Delay"), 0.0, 20.0, 0.0, 1.0)
            .getDescription(CombatText.computeString("Ticks to wait between operations"));
    this.alsoPlacesATotemInYourPreferredHotbarSlotSetting =
        new CombatBooleanSettingValue(CombatText.computeString("Hotbar Totem"), true)
            .setDescription(
                CombatText.computeString("Also places a totem in your preferred hotbar slot"));
    this.yourPreferredHotbarSlotForTotem19Setting =
        new CombatNumberSettingValue(CombatText.computeString("Hotbar Slot"), 1.0, 9.0, 1.0, 1.0)
            .getDescription(CombatText.computeString("Your preferred hotbar slot for totem (1-9)"));
    this.automaticallySwitchesToTotemSlotWhenInventoryIsOpenedSetting =
        new CombatBooleanSettingValue(CombatText.computeString("Auto Switch To Totem"), false)
            .setDescription(
                CombatText.computeString(
                    "Automatically switches to totem slot when inventory is opened"));
    CombatSettingValue[] combatSettingValueArray = new CombatSettingValue[4];
    combatSettingValueArray[0] = this.ticksToWaitBetweenOperationsSetting;
    combatSettingValueArray[1] = this.alsoPlacesATotemInYourPreferredHotbarSlotSetting;
    combatSettingValueArray[2] = this.yourPreferredHotbarSlotForTotem19Setting;
    combatSettingValueArray[3] = this.automaticallySwitchesToTotemSlotWhenInventoryIsOpenedSetting;
    this.addAll(combatSettingValueArray);
  }

  @Override
  public void onEnable() {
    this.getCount();
    super.onEnable();
  }

  @CombatSubscribe
  public void onTick(CombatTickEvent combatTickEvent) {
    if (this.instance.player != null) {
      Screen currentScreen = this.instance.currentScreen;
      if (currentScreen instanceof InventoryScreen inventoryScreen) {
        Slot focusedSlot = ((HandledScreenCombatAccessMixin) currentScreen).getFocusedSlot();
        if (focusedSlot != null && focusedSlot.getIndex() <= 35) {
          if (this.automaticallySwitchesToTotemSlotWhenInventoryIsOpenedSetting.isEnabled()) {
            this.instance
                .player
                .getInventory()
                .setSelectedSlot(this.yourPreferredHotbarSlotForTotem19Setting.getCount() - 1);
          }
          if (focusedSlot.getStack().getItem() == Items.TOTEM_OF_UNDYING) {
            if (this.count > 0) {
              this.count--;
            } else {
              int index = focusedSlot.getIndex();
              int syncId = inventoryScreen.getScreenHandler().syncId;
              if (!this.instance.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
                this.resetCount(syncId, index);
              } else if (this.alsoPlacesATotemInYourPreferredHotbarSlotSetting.isEnabled()) {
                int slot = this.yourPreferredHotbarSlotForTotem19Setting.getCount() - 1;
                if (!this.instance
                    .player
                    .getInventory()
                    .getStack(slot)
                    .isOf(Items.TOTEM_OF_UNDYING)) {
                  this.resetCount(syncId, index, slot);
                }
              }
            }
          }
        }
      } else {
        this.getCount();
      }
    }
  }

  private void resetCount(int syncId, int slotId) {
    this.instance.interactionManager.clickSlot(
        syncId, slotId, 40, SlotActionType.SWAP, this.instance.player);
    this.getCount();
  }

  private void resetCount(int syncId, int slotId, int button) {
    this.instance.interactionManager.clickSlot(
        syncId, slotId, button, SlotActionType.SWAP, this.instance.player);
    this.getCount();
  }

  private void getCount() {
    this.count = this.ticksToWaitBetweenOperationsSetting.getCount();
  }
}
