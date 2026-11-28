package water.client.module.features;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.text.Text;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class HomeSetterModule extends FeatureModule {
  private final SettingValue<Boolean> chatFeedbackSetting =
      new SettingValue<>("Chat Feedback", true);
  private final SettingValue<Float> homeSlotSetting =
      new SettingValue<>("Home Slot", 1.0F, 1.0F, 5.0F);
  private volatile boolean enabled;
  private static final long j = 750L;

  public HomeSetterModule() {
    super("HomeSetter", FeatureCategory.MISC);
    this.enabled = false;
    this.addSetting(this.chatFeedbackSetting);
    this.addSetting(this.homeSlotSetting);
  }

  @Override
  public void onEnable() {
    super.onEnable();
    if (!this.enabled) {
      if (instance != null && instance.player != null && instance.world != null) {
        this.enabled = true;
        int intValue = Math.round(this.homeSlotSetting.getValue());
        instance.execute(
            () -> {
              String text = "/delhome " + intValue;
              this.getNetworkHandler(text);
              new Thread(
                      () -> {
                        try {
                          Thread.sleep(j);
                        } catch (InterruptedException failure) {
                        }
                        instance.execute(
                            () -> {
                              String text2 = "/sethome " + intValue;
                              this.getNetworkHandler(text2);
                              if (this.chatFeedbackSetting.getValue()) {
                                try {
                                  instance
                                      .inGameHud
                                      .getChatHud()
                                      .addMessage(
                                          Text.literal(
                                              "§aHome "
                                                  + intValue
                                                  + " deleted and set successfully!"));
                                } catch (Exception failure2) {
                                }
                              }
                              this.enabled = false;
                              this.toggle();
                            });
                      },
                      "HomeSetter-DelayThread")
                  .start();
            });
      } else {
        this.toggle();
      }
    }
  }

  @Override
  public void onDisable() {
    super.onDisable();
    this.enabled = false;
  }

  private void getNetworkHandler(String content) {
    if (instance != null) {
      ClientPlayNetworkHandler clientPlayNetworkHandler = null;
      try {
        if (instance.player != null) {
          clientPlayNetworkHandler = instance.player.networkHandler;
        }
      } catch (Throwable failure) {
      }
      if (clientPlayNetworkHandler == null) {
        try {
          clientPlayNetworkHandler = instance.getNetworkHandler();
        } catch (Throwable failure2) {
        }
      }
      if (clientPlayNetworkHandler != null) {
        String command = content.startsWith("/") ? content.substring(1) : content;
        try {
          clientPlayNetworkHandler.sendChatCommand(command);
        } catch (Throwable failure3) {
          try {
            clientPlayNetworkHandler.sendChatMessage(content);
          } catch (Throwable failure4) {
          }
        }
      }
    }
  }
}
