package water.client.internal;

import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public final class CombatAutoTotem extends CombatModule {
  private final CombatNumberSettingValue combatNumberSettingValue;
  private int count;

  public CombatAutoTotem() {
    String string = CombatText.computeString("Auto Totem");
    CombatText.computeString("Automatically holds totem in your off hand");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
    this.combatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Delay"), 0.0, 5.0, 1.0, 1.0);
    CombatSettingValue[] combatSettingValueArray = new CombatSettingValue[1];
    combatSettingValueArray[0] = this.combatNumberSettingValue;
    this.addAll(combatSettingValueArray);
  }

  @Override
  public void onEnable() {
    super.onEnable();
  }

  @Override
  public void onDisable() {
    super.onDisable();
  }

  @CombatSubscribe
  public void onTick(CombatTickEvent combatTickEvent) {
    if (this.instance.player != null) {
      if (this.instance.player.getInventory().getStack(40).getItem() == Items.TOTEM_OF_UNDYING) {
        this.count = this.combatNumberSettingValue.getCount();
      } else if (this.count > 0) {
        this.count--;
      } else {
        int inventory = this.getInventory(Items.TOTEM_OF_UNDYING);
        if (inventory != -1) {
          this.instance.interactionManager.clickSlot(
              this.instance.player.currentScreenHandler.syncId,
              computeCount(inventory),
              40,
              SlotActionType.SWAP,
              this.instance.player);
          this.count = this.combatNumberSettingValue.getCount();
        }
      }
    }
  }

  public int getInventory(Item item) {
    if (this.instance.player == null) {
      return -1;
    }
    for (int index = 0; index < 36; index++) {
      if (this.instance.player.getInventory().getStack(index).isOf(item)) {
        return index;
      }
    }
    return -1;
  }

  private static int computeCount(int intValue) {
    return intValue < 9 ? intValue + 36 : intValue;
  }
}
