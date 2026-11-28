package water.client.module.features;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.text.Text;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class HomeMethodModule extends FeatureModule {
  private final SettingValue<Float> homeSlotSetting =
      new SettingValue<>("Home Slot", 1.0F, 1.0F, 5.0F);
  private final SettingValue<Boolean> chatFeedbackSetting =
      new SettingValue<>("Chat Feedback", true);
  private final SettingValue<Integer> cooldownSetting =
      new SettingValue<>("Cooldown", 3500, 500, 10000);
  private boolean enabled;
  private long timestamp;

  public HomeMethodModule() {
    super("Home Method", FeatureCategory.DONUT);
    this.enabled = false;
    this.timestamp = 0L;
    this.addSetting(this.homeSlotSetting);
    this.addSetting(this.chatFeedbackSetting);
    this.addSetting(this.cooldownSetting);
  }

  @Override
  public void onDisable() {
    this.enabled = false;
    this.timestamp = 0L;
  }

  @Override
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.world != null && instance.player != null) {
      if (!this.enabled) {
        if (System.currentTimeMillis() >= this.timestamp) {
          double y = instance.player.getY();
          if (!(y >= -3.0)) {
            this.enabled = true;
            int intValue = Math.round(this.homeSlotSetting.getValue());
            if (this.chatFeedbackSetting.getValue() && instance.inGameHud != null) {
              instance.inGameHud.getChatHud().addMessage(Text.literal(""));
            }
            new Thread(
                    () -> {
                      try {
                        instance.execute(
                            () -> {
                              String text = "/delhome " + intValue;
                              this.getNetworkHandler(text);
                            });
                        Thread.sleep(800L);
                        instance.execute(
                            () -> {
                              SpawnerProtectModule.ensureInitialized();
                              String text2 = "/sethome " + intValue;
                              this.getNetworkHandler(text2);
                              HomeMethodModule homeMethodModule3 = this;
                              if (homeMethodModule3.chatFeedbackSetting.getValue()
                                  && instance.inGameHud != null) {
                                instance.inGameHud.getChatHud().addMessage(Text.literal(""));
                              }
                            });
                        Thread.sleep(300L);
                        instance.execute(
                            () -> {
                              SpawnerProtectModule.ensureInitialized();
                              this.getNetworkHandler("/home 3");
                              HomeMethodModule homeMethodModule5 = this;
                              if (homeMethodModule5.chatFeedbackSetting.getValue()
                                  && instance.inGameHud != null) {
                                instance.inGameHud.getChatHud().addMessage(Text.literal(""));
                              }
                            });
                        Thread.sleep(this.cooldownSetting.getValue().intValue());
                        instance.execute(
                            () -> {
                              SpawnerProtectModule.ensureInitialized();
                              String text3 = "/home " + intValue;
                              this.getNetworkHandler(text3);
                              HomeMethodModule homeMethodModule7 = this;
                              if (homeMethodModule7.chatFeedbackSetting.getValue()
                                  && instance.inGameHud != null) {
                                instance.inGameHud.getChatHud().addMessage(Text.literal(""));
                              }
                              this.timestamp = (System.currentTimeMillis() + 15000L);
                              this.enabled = false;
                            });
                      } catch (InterruptedException failure) {
                        this.enabled = false;
                      }
                    },
                    "RtpReset-Thread")
                .start();
          }
        }
      }
    }
  }

  private void getNetworkHandler(String content) {
    SpawnerProtectModule.ensureInitialized();
    if (instance != null && instance.player != null) {
      ClientPlayNetworkHandler clientPlayNetworkHandler = null;
      try {
        clientPlayNetworkHandler = instance.player.networkHandler;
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
