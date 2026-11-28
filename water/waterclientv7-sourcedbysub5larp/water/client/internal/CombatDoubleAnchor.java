package water.client.internal;

import net.minecraft.block.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public final class CombatDoubleAnchor extends CombatModule {
  private final CombatKeySettingValue keyThatStartsDoubleAnchoringSetting;
  private final CombatNumberSettingValue combatNumberSettingValue;
  private final CombatNumberSettingValue primaryCombatNumberSettingValue;
  private int count;
  private int primaryCount;
  private boolean enabled;

  public CombatDoubleAnchor() {
    String string = CombatText.computeString("Double Anchor");
    CombatText.computeString("Automatically Places 2 anchors");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
    String string2 = CombatText.computeString("Activate Key");
    this.keyThatStartsDoubleAnchoringSetting =
        new CombatKeySettingValue(string2, 71)
            .setDescription(CombatText.computeString("Key that starts double anchoring"));
    this.combatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Switch Delay"), 0.0, 20.0, 0.0, 1.0);
    this.primaryCombatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Totem Slot"), 1.0, 9.0, 1.0, 1.0);
    this.count = 0;
    this.primaryCount = 0;
    this.enabled = false;
    CombatSettingValue[] combatSettingValueArray = new CombatSettingValue[3];
    combatSettingValueArray[0] = this.combatNumberSettingValue;
    combatSettingValueArray[1] = this.primaryCombatNumberSettingValue;
    combatSettingValueArray[2] = this.keyThatStartsDoubleAnchoringSetting;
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
    if (this.instance.currentScreen == null
        && this.instance.player != null
        && this.canItem()
        && (this.enabled || this.canPrimaryCount())) {
      HitResult crosshairTarget = this.instance.crosshairTarget;
      if (!(this.instance.crosshairTarget instanceof BlockHitResult)
          || CombatBlockUtils.canBlockState(
              ((BlockHitResult) crosshairTarget).getBlockPos(), Blocks.AIR)) {
        this.enabled = false;
        this.resetCount();
      } else if (this.count < this.combatNumberSettingValue.getCount()) {
        this.count++;
      } else {
        if (this.primaryCount == 0) {
          CombatInventoryUtils.swap(Items.RESPAWN_ANCHOR);
        } else if (this.primaryCount == 1) {
          BlockHitResult hitResult = (BlockHitResult) crosshairTarget;
          CombatBlockUtils.isAccepted(hitResult);
        } else if (this.primaryCount == 2) {
          CombatInventoryUtils.swap(Items.GLOWSTONE);
        } else if (this.primaryCount == 3) {
          BlockHitResult hitResult2 = (BlockHitResult) crosshairTarget;
          CombatBlockUtils.isAccepted(hitResult2);
        } else if (this.primaryCount == 4) {
          CombatInventoryUtils.swap(Items.RESPAWN_ANCHOR);
        } else if (this.primaryCount == 5) {
          BlockHitResult hitResult3 = (BlockHitResult) crosshairTarget;
          CombatBlockUtils.isAccepted(hitResult3);
          BlockHitResult hitResult4 = (BlockHitResult) crosshairTarget;
          CombatBlockUtils.isAccepted(hitResult4);
        } else if (this.primaryCount == 6) {
          CombatInventoryUtils.swap(Items.GLOWSTONE);
        } else if (this.primaryCount == 7) {
          BlockHitResult hitResult5 = (BlockHitResult) crosshairTarget;
          CombatBlockUtils.isAccepted(hitResult5);
        } else if (this.primaryCount == 8) {
          CombatInventoryUtils.getInventory(this.primaryCombatNumberSettingValue.getCount() - 1);
        } else if (this.primaryCount == 9) {
          BlockHitResult hitResult6 = (BlockHitResult) crosshairTarget;
          CombatBlockUtils.isAccepted(hitResult6);
        } else if (this.primaryCount == 10) {
          this.enabled = false;
          this.primaryCount = 0;
          this.resetCount();
          return;
        }
        this.primaryCount++;
      }
    }
  }

  private boolean canItem() {
    boolean flag = false;
    boolean flag2 = false;
    for (int index = 0; index < 9; index++) {
      ItemStack stack = this.instance.player.getInventory().getStack(index);
      if (stack.getItem().equals(Items.RESPAWN_ANCHOR)) {
        flag = true;
      }
      if (stack.getItem().equals(Items.GLOWSTONE)) {
        flag2 = true;
      }
    }
    return flag && flag2;
  }

  private boolean canPrimaryCount() {
    int primaryCount2 = this.keyThatStartsDoubleAnchoringSetting.getPrimaryCount();
    if (primaryCount2 != -1 && CombatKeyNames.canWindow(primaryCount2)) {
      this.enabled = true;
      return true;
    } else {
      this.resetCount();
      return false;
    }
  }

  private void resetCount() {
    this.count = 0;
  }

  public boolean isEnabledForEnabled() {
    return this.enabled;
  }
}
