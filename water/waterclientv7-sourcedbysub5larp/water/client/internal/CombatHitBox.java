package water.client.internal;

import net.minecraft.entity.player.PlayerEntity;

public final class CombatHitBox extends CombatModule {
  private final CombatNumberSettingValue combatNumberSettingValue;
  private final CombatBooleanSettingValue enableRenderSetting;

  public CombatHitBox() {
    String string = CombatText.computeString("HitBox");
    CombatText.computeString("Expands a player's hitbox.");
    CombatModuleCategory COMBAT = CombatModuleCategory.COMBAT;
    super(string, COMBAT);
    this.combatNumberSettingValue =
        new CombatNumberSettingValue(CombatText.computeString("Expand"), 0.0, 2.0, 0.5, 0.05);
    this.enableRenderSetting = new CombatBooleanSettingValue("Enable Render", true);
    CombatSettingValue[] combatSettingValueArray = new CombatSettingValue[2];
    combatSettingValueArray[0] = this.enableRenderSetting;
    combatSettingValueArray[1] = this.combatNumberSettingValue;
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
  public void onTargetMargin(TargetMarginEvent targetMarginEvent) {
    if (targetMarginEvent.entity instanceof PlayerEntity) {
      targetMarginEvent.callbackInfoReturnable.setReturnValue(
          (float) this.combatNumberSettingValue.getSecondaryDistance());
    }
  }

  public double isEnabledForEnableRenderSetting() {
    double doubleValue;
    if (this.enableRenderSetting.isEnabled()) {
      doubleValue = this.combatNumberSettingValue.getSecondaryDistance();
    } else {
      doubleValue = 0.0;
    }
    return doubleValue;
  }
}
