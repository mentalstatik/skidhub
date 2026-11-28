package water.client.internal.alternate;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AlternateNumberSetting;
import water.client.internal.AlternateSubscribe;
import water.client.internal.ModuleInfo;
import water.client.internal.PlayerTickHeadEvent;
import water.client.mixin.ClientPlayerInteractionManagerSetBlockBreakingCooldownMixin;
import water.client.mixin.MinecraftClientSetAttackCooldownMixin;
import water.client.module.FeatureModule;

@ModuleInfo(
    name = "No Delay",
    description = "Removes delay",
    category = AlternateModuleCategory.Client,
    bind = -1)
@Environment(EnvType.CLIENT)
public class NoDelayModule extends AlternateModule {
  public static AlternateBooleanSetting jumpSetting = new AlternateBooleanSetting("Jump", true);
  public static AlternateBooleanSetting blockDestroySetting =
      new AlternateBooleanSetting("Block Destroy", false);
  public static AlternateBooleanSetting leftClickSetting =
      new AlternateBooleanSetting("Left Click", false);
  public static AlternateBooleanSetting rightClickSetting =
      new AlternateBooleanSetting("Right Click", false);
  public static AlternateNumberSetting jumpDelaySetting =
      new AlternateNumberSetting("Jump Delay", 0.0F, 0.0F, 10.0F, 1.0F, false);
  public static AlternateNumberSetting blockDelaySetting =
      new AlternateNumberSetting("Block Delay", 0.0F, 0.0F, 5.0F, 1.0F, false);
  public static AlternateNumberSetting lClickDelaySetting =
      new AlternateNumberSetting("LClick Delay", 0.0F, 0.0F, 10.0F, 1.0F, false);
  public static AlternateNumberSetting rClickDelaySetting =
      new AlternateNumberSetting("RClick Delay", 0.0F, 0.0F, 4.0F, 1.0F, false);

  public NoDelayModule() {
    this.addAll(
        jumpSetting,
        jumpDelaySetting,
        blockDestroySetting,
        blockDelaySetting,
        leftClickSetting,
        lClickDelaySetting,
        rightClickSetting,
        rClickDelaySetting);
    FeatureModule.ensureInitialized();
  }

  @AlternateSubscribe
  public void onEvent(PlayerTickHeadEvent playerTickHeadEvent) {
    if (instance.player != null) {
      if (blockDestroySetting.isEnabled() && instance.interactionManager != null) {
        ((ClientPlayerInteractionManagerSetBlockBreakingCooldownMixin) instance.interactionManager)
            .setBlockBreakingCooldown((int) blockDelaySetting.getSettings());
      }
      if (leftClickSetting.isEnabled()) {
        ((MinecraftClientSetAttackCooldownMixin) instance)
            .setAttackCooldown((int) lClickDelaySetting.getSettings());
      }
      if (rightClickSetting.isEnabled()) {
        ((MinecraftClientSetAttackCooldownMixin) instance)
            .setItemUseCooldown((int) rClickDelaySetting.getSettings());
      }
    }
  }

  @Override
  public void onDisable() {
    super.onDisable();
    if (instance.interactionManager != null) {
      ((ClientPlayerInteractionManagerSetBlockBreakingCooldownMixin) instance.interactionManager)
          .setBlockBreakingCooldown(5);
    }
    ((MinecraftClientSetAttackCooldownMixin) instance).setAttackCooldown(10);
    ((MinecraftClientSetAttackCooldownMixin) instance).setItemUseCooldown(4);
  }
}
