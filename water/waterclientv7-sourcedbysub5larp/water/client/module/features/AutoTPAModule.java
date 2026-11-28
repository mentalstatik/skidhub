package water.client.module.features;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class AutoTPAModule extends FeatureModule {
  private final SettingValue<String> playerSetting = new SettingValue<>("Player", "Player");
  private final ModeSetting modeSetting = new ModeSetting("Mode", "tpahere", "tpa", "tpahere");
  private final SettingValue<Float> minDelaySetting =
      new SettingValue<>("Min Delay", 10.0F, 1.0F, 100.0F);
  private final SettingValue<Float> maxDelaySetting =
      new SettingValue<>("Max Delay", 30.0F, 1.0F, 100.0F);
  private int count;
  private int primaryCount;
  private boolean enabled;
  private int lastAttackedTime;
  private int lastAttackTime;

  public AutoTPAModule() {
    super("AutoTPA", FeatureCategory.MISC);
    this.count = 0;
    this.primaryCount = 0;
    this.enabled = false;
    this.lastAttackedTime = -1;
    this.lastAttackTime = -1;
    this.addSetting(this.playerSetting);
    this.addSetting(this.modeSetting);
    this.addSetting(this.minDelaySetting);
    this.addSetting(this.maxDelaySetting);
  }

  @Override
  public void onEnable() {
    this.count = 0;
    this.primaryCount = 0;
    this.enabled = false;
    this.lastAttackedTime = (instance.player != null ? instance.player.getLastAttackedTime() : -1);
    this.lastAttackTime = (instance.player != null ? instance.player.getLastAttackTime() : -1);
  }

  @Override
  public void onDisable() {
    this.count = 0;
    this.primaryCount = 0;
    this.enabled = false;
    this.lastAttackedTime = -1;
    this.lastAttackTime = -1;
  }

  @Override
  public void onPacketReceive(Packet<?> packet) {
    if (instance.player != null) {
      if (packet instanceof EntityVelocityUpdateS2CPacket entityVelocityUpdateS2CPacket
          && entityVelocityUpdateS2CPacket.getEntityId() == instance.player.getId()) {
        this.resetEnabled();
      }
    }
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.getNetworkHandler() != null) {
      int lastAttackedTime2 = instance.player.getLastAttackedTime();
      if (lastAttackedTime2 > 0 && lastAttackedTime2 != this.lastAttackedTime) {
        this.lastAttackedTime = lastAttackedTime2;
        if (instance.player.getLastAttacker() instanceof PlayerEntity playerEntity
            && playerEntity != instance.player
            && !playerEntity.isSpectator()) {
          this.resetEnabled();
        }
      }
      int lastAttackTime2 = instance.player.getLastAttackTime();
      if (lastAttackTime2 > 0 && lastAttackTime2 != this.lastAttackTime) {
        this.lastAttackTime = lastAttackTime2;
        this.resetEnabled();
      }
      if (this.enabled) {
        if (this.primaryCount > 0) {
          this.primaryCount--;
          return;
        }
        this.enabled = false;
        this.count = 0;
      }
      if (this.count > 0) {
        this.count--;
      } else {
        instance
            .getNetworkHandler()
            .sendChatCommand(
                this.modeSetting.getValue() + " " + this.playerSetting.getValue().trim());
        int intValue = this.minDelaySetting.getValue().intValue();
        int intValue2 = Math.max(intValue, this.maxDelaySetting.getValue().intValue());
        this.count = intValue + (int) (Math.random() * (intValue2 - intValue + 1));
      }
    }
  }

  private void resetEnabled() {
    this.enabled = true;
    this.primaryCount = 400;
    this.count = 0;
  }
}
