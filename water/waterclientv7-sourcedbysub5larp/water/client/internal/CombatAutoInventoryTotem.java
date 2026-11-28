package water.client.internal;

import java.util.ArrayList;
import java.util.Random;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public final class CombatAutoInventoryTotem extends CombatModule {
  private final CombatEnumSettingValue<CombatAutoInventoryTotem.EquipMode>
      alwaysKeepsTotemsEquippedOrOnlyRefillsAfterYourTotemPopsSetting;
  private final CombatNumberSettingValue ticksToWaitBeforeEachInventoryClickSetting;
  private final CombatBooleanSettingValue alsoKeepsATotemInYourTotemSlotSetting;
  private final CombatNumberSettingValue yourPreferredTotemSlotSetting;
  private final CombatBooleanSettingValue selectsTheTotemSlotAfterTheInventoryClosesSetting;
  private final CombatBooleanSettingValue
      putsTheTotemInTheSlotRegardlessIfItsSpaceIsTakenUpBySomethingElseSetting;
  private final CombatBooleanSettingValue automaticallyOpensAndClosesTheInventoryForYouSetting;
  private final CombatNumberSettingValue combatNumberSettingValue;
  private int count;
  private int primaryCount;
  private boolean enabled;

  public CombatAutoInventoryTotem() {
    String string = CombatText.computeString("Auto Inv Totem");
    CombatText.computeString("Automatically equips a totem in your offhand and main hand if empty");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
    this.count = -1;
    this.primaryCount = -1;
    this.alwaysKeepsTotemsEquippedOrOnlyRefillsAfterYourTotemPopsSetting =
        new CombatEnumSettingValue<>(
                CombatText.computeString("Equip Mode"),
                CombatAutoInventoryTotem.EquipMode.Always,
                CombatAutoInventoryTotem.EquipMode.class)
            .setDescription(
                CombatText.computeString(
                    "Always keeps totems equipped, or only refills after your totem pops"));
    this.ticksToWaitBeforeEachInventoryClickSetting =
        new CombatNumberSettingValue(CombatText.computeString("Delay"), 0.0, 20.0, 0.0, 1.0)
            .getDescription(CombatText.computeString("Ticks to wait before each inventory click"));
    this.alsoKeepsATotemInYourTotemSlotSetting =
        new CombatBooleanSettingValue(CombatText.computeString("Hotbar"), true)
            .setDescription(CombatText.computeString("Also keeps a totem in your Totem Slot"));
    this.yourPreferredTotemSlotSetting =
        new CombatNumberSettingValue(CombatText.computeString("Totem Slot"), 1.0, 9.0, 1.0, 1.0)
            .getDescription(CombatText.computeString("Your preferred totem slot"));
    this.selectsTheTotemSlotAfterTheInventoryClosesSetting =
        new CombatBooleanSettingValue(CombatText.computeString("Auto Switch"), false)
            .setDescription(
                CombatText.computeString("Selects the totem slot after the inventory closes"));
    this.putsTheTotemInTheSlotRegardlessIfItsSpaceIsTakenUpBySomethingElseSetting =
        new CombatBooleanSettingValue(CombatText.computeString("Force Totem"), false)
            .setDescription(
                CombatText.computeString(
                    "Puts the totem in the slot, regardless if its space is taken up by something"
                        + " else"));
    this.automaticallyOpensAndClosesTheInventoryForYouSetting =
        new CombatBooleanSettingValue(CombatText.computeString("Auto Open"), false)
            .setDescription(
                CombatText.computeString("Automatically opens and closes the inventory for you"));
    this.combatNumberSettingValue =
        new CombatNumberSettingValue(
            CombatText.computeString("Stay Open For"), 0.0, 20.0, 0.0, 1.0);
    CombatSettingValue[] combatSettingValueArray = new CombatSettingValue[8];
    combatSettingValueArray[0] =
        this.alwaysKeepsTotemsEquippedOrOnlyRefillsAfterYourTotemPopsSetting;
    combatSettingValueArray[1] = this.ticksToWaitBeforeEachInventoryClickSetting;
    combatSettingValueArray[2] = this.alsoKeepsATotemInYourTotemSlotSetting;
    combatSettingValueArray[3] = this.yourPreferredTotemSlotSetting;
    combatSettingValueArray[4] = this.selectsTheTotemSlotAfterTheInventoryClosesSetting;
    combatSettingValueArray[5] =
        this.putsTheTotemInTheSlotRegardlessIfItsSpaceIsTakenUpBySomethingElseSetting;
    combatSettingValueArray[6] = this.automaticallyOpensAndClosesTheInventoryForYouSetting;
    combatSettingValueArray[7] = this.combatNumberSettingValue;
    this.addAll(combatSettingValueArray);
  }

  @Override
  public void onEnable() {
    this.count = -1;
    this.primaryCount = -1;
    this.enabled = false;
    super.onEnable();
  }

  @Override
  public void onDisable() {
    this.enabled = false;
    super.onDisable();
  }

  @CombatSubscribe
  public void onTotemPop(TotemPopEvent totemPopEvent) {
    if (this.alwaysKeepsTotemsEquippedOrOnlyRefillsAfterYourTotemPopsSetting.matchesEnumValue(
        CombatAutoInventoryTotem.EquipMode.OnPop)) {
      this.enabled = true;
      this.count = this.ticksToWaitBeforeEachInventoryClickSetting.getCount();
    }
  }

  @CombatSubscribe
  public void onTick(CombatTickEvent combatTickEvent) {
    if (this.instance.player != null && this.instance.interactionManager != null) {
      if (!this.alwaysKeepsTotemsEquippedOrOnlyRefillsAfterYourTotemPopsSetting.matchesEnumValue(
              CombatAutoInventoryTotem.EquipMode.OnPop)
          || this.enabled) {
        if (this.isOf()
            && this.automaticallyOpensAndClosesTheInventoryForYouSetting.isEnabled()
            && this.instance.currentScreen == null) {
          this.instance.setScreen(new SilentInventoryScreen(this.instance.player));
        }
        if (!(this.instance.currentScreen instanceof InventoryScreen inventoryScreen)) {
          this.count = this.primaryCount = -1;
        } else {
          if (this.count == -1) {
            this.count = this.ticksToWaitBeforeEachInventoryClickSetting.getCount();
          }
          if (this.primaryCount == -1) {
            this.primaryCount = this.combatNumberSettingValue.getCount();
          }
          if (this.count > 0) {
            this.count--;
          }
          if (this.selectsTheTotemSlotAfterTheInventoryClosesSetting.isEnabled()) {
            this.instance
                .player
                .getInventory()
                .setSelectedSlot(this.yourPreferredTotemSlotSetting.getCount() - 1);
          }
          if (this.count <= 0) {
            if (!this.instance.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
              int inventory = this.getInventory();
              if (inventory != -1) {
                this.instance.interactionManager.clickSlot(
                    inventoryScreen.getScreenHandler().syncId,
                    computeCount(inventory),
                    40,
                    SlotActionType.SWAP,
                    this.instance.player);
                this.enabled = false;
                return;
              }
            }
            ItemStack mainHandStack = this.instance.player.getMainHandStack();
            if (this.alsoKeepsATotemInYourTotemSlotSetting.isEnabled()
                && (mainHandStack.isEmpty()
                    || this.putsTheTotemInTheSlotRegardlessIfItsSpaceIsTakenUpBySomethingElseSetting
                            .isEnabled()
                        && !mainHandStack.isOf(Items.TOTEM_OF_UNDYING))) {
              int inventory2 = this.getInventory();
              if (inventory2 != -1) {
                this.instance.interactionManager.clickSlot(
                    inventoryScreen.getScreenHandler().syncId,
                    computeCount(inventory2),
                    this.instance.player.getInventory().getSelectedSlot(),
                    SlotActionType.SWAP,
                    this.instance.player);
                return;
              }
            }
            if (!this.isOf()
                && this.automaticallyOpensAndClosesTheInventoryForYouSetting.isEnabled()) {
              if (this.primaryCount != 0) {
                this.primaryCount--;
              } else {
                this.instance.currentScreen.close();
                this.primaryCount = this.combatNumberSettingValue.getCount();
              }
            }
          }
        }
      }
    }
  }

  private int getInventory() {
    ArrayList arrayList = new ArrayList();
    for (int index = 9; index < 36; index++) {
      if (this.instance.player.getInventory().getStack(index).isOf(Items.TOTEM_OF_UNDYING)) {
        arrayList.add(index);
      }
    }
    return arrayList.isEmpty()
        ? -1
        : (Integer) arrayList.get(new Random().nextInt(arrayList.size()));
  }

  private boolean isOf() {
    boolean of = this.instance.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING);
    PlayerInventory inventory = this.instance.player.getInventory();
    boolean of2 =
        inventory
            .getStack(this.yourPreferredTotemSlotSetting.getCount() - 1)
            .isOf(Items.TOTEM_OF_UNDYING);
    if (of) {
      if (!this.alsoKeepsATotemInYourTotemSlotSetting.isEnabled() || of2) {
        return false;
      }
    }
    for (int index = 9; index < 36; index++) {
      if (this.instance.player.getInventory().getStack(index).isOf(Items.TOTEM_OF_UNDYING)) {
        return true;
      }
    }
    return false;
  }

  private static int computeCount(int intValue) {
    return intValue < 9 ? 36 + intValue : intValue;
  }

  public enum EquipMode {
    Always,
    OnPop;
  }
}
