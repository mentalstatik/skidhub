package water.client.module.features;

import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import water.client.internal.ModeSetting;
import water.client.internal.NotificationManager;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class WeatherNotifierModule extends FeatureModule {
  private final ModeSetting notificationModeSetting =
      new ModeSetting("Notification Mode", "Both", "Chat", "Toast", "Both");
  private final SettingValue<Boolean> notifyThunderSetting =
      new SettingValue<>("Notify Thunder", true);
  private Boolean booleanValue;
  private Boolean primaryBooleanValue;

  public WeatherNotifierModule() {
    super("WeatherNotifier", FeatureCategory.MISC);
    Object value = null;
    this.booleanValue = (Boolean) value;
    Object value2 = null;
    this.primaryBooleanValue = (Boolean) value2;
    this.addSetting(this.notificationModeSetting);
    this.addSetting(this.notifyThunderSetting);
  }

  @Override
  public void onEnable() {
    Object value = null;
    this.booleanValue = (Boolean) value;
    Object value2 = null;
    this.primaryBooleanValue = (Boolean) value2;
  }

  @Override
  public void onDisable() {
    Object value = null;
    this.booleanValue = (Boolean) value;
    Object value2 = null;
    this.primaryBooleanValue = (Boolean) value2;
  }

  @Override
  public void onTick() {
    if (instance.world != null && instance.player != null) {
      boolean raining = instance.world.isRaining();
      boolean thundering = instance.world.isThundering();
      if (this.booleanValue == null) {
        this.booleanValue = raining;
        this.primaryBooleanValue = thundering;
      } else {
        if (raining && !this.booleanValue) {
          this.getChatHud("The rain started.", "Rain Started", -10835482);
        } else if (!raining && this.booleanValue) {
          this.getChatHud("The rain stopped.", "Rain Stopped", -340971);
        }
        if (this.notifyThunderSetting.getValue()) {
          if (thundering && !this.primaryBooleanValue) {
            this.getChatHud("A thunderstorm started.", "Thunder Started", -4879105);
          } else if (!thundering && this.primaryBooleanValue) {
            this.getChatHud("The thunderstorm ended.", "Thunder Ended", -340971);
          }
        }
        this.booleanValue = raining;
        this.primaryBooleanValue = thundering;
      }
    }
  }

  private void getChatHud(String text, String text2, int intValue) {
    String value = this.notificationModeSetting.getValue();
    boolean flag = "Chat".equalsIgnoreCase(value) || "Both".equalsIgnoreCase(value);
    boolean flag2 = "Toast".equalsIgnoreCase(value) || "Both".equalsIgnoreCase(value);
    if (flag) {
      try {
        instance.inGameHud.getChatHud().addMessage(Text.literal("[WeatherNotifier] " + text));
      } catch (Throwable failure) {
      }
    }
    if (flag2) {
      NotificationManager.INSTANCE.copy("WeatherNotifier", text2, ItemStack.EMPTY, intValue);
    }
  }
}
