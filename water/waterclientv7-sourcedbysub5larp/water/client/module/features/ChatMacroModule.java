package water.client.module.features;

import java.util.HashMap;
import java.util.Map;
import org.lwjgl.glfw.GLFW;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class ChatMacroModule extends FeatureModule {
  private final SettingValue<String> macro1TextSetting = new SettingValue<>("Macro 1 Text", "");
  private final SettingValue<Integer> macro1KeySetting =
      new SettingValue<>("Macro 1 Key", 0, 0, 348);
  private final SettingValue<String> macro2TextSetting = new SettingValue<>("Macro 2 Text", "");
  private final SettingValue<Integer> macro2KeySetting =
      new SettingValue<>("Macro 2 Key", 0, 0, 348);
  private final SettingValue<String> macro3TextSetting = new SettingValue<>("Macro 3 Text", "");
  private final SettingValue<Integer> macro3KeySetting =
      new SettingValue<>("Macro 3 Key", 0, 0, 348);
  private final SettingValue<String> macro4TextSetting = new SettingValue<>("Macro 4 Text", "");
  private final SettingValue<Integer> macro4KeySetting =
      new SettingValue<>("Macro 4 Key", 0, 0, 348);
  private final SettingValue<String> macro5TextSetting = new SettingValue<>("Macro 5 Text", "");
  private final SettingValue<Integer> macro5KeySetting =
      new SettingValue<>("Macro 5 Key", 0, 0, 348);
  private final Map<Integer, Boolean> booleanValuesByInteger = new HashMap<>();

  public ChatMacroModule() {
    super("Chat Macro", FeatureCategory.MISC);
    this.addSetting(this.macro1TextSetting);
    this.addSetting(this.macro1KeySetting);
    this.addSetting(this.macro2TextSetting);
    this.addSetting(this.macro2KeySetting);
    this.addSetting(this.macro3TextSetting);
    this.addSetting(this.macro3KeySetting);
    this.addSetting(this.macro4TextSetting);
    this.addSetting(this.macro4KeySetting);
    this.addSetting(this.macro5TextSetting);
    this.addSetting(this.macro5KeySetting);
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.currentScreen == null) {
      int value = this.macro1KeySetting.getValue();
      String value2 = this.macro1TextSetting.getValue();
      this.isBlank(value, value2);
      value = this.macro2KeySetting.getValue();
      String value3 = this.macro2TextSetting.getValue();
      this.isBlank(value, value3);
      value = this.macro3KeySetting.getValue();
      String value4 = this.macro3TextSetting.getValue();
      this.isBlank(value, value4);
      value = this.macro4KeySetting.getValue();
      String value5 = this.macro4TextSetting.getValue();
      this.isBlank(value, value5);
      value = this.macro5KeySetting.getValue();
      String value6 = this.macro5TextSetting.getValue();
      this.isBlank(value, value6);
    }
  }

  private void isBlank(int key, String text) {
    if (key > 0 && text != null && !text.isBlank()) {
      ChatMacroModule chatMacroModule = this;
      boolean flag = this.canWindow(key);
      boolean orDefault = this.booleanValuesByInteger.getOrDefault(key, false);
      if (flag && !orDefault) {
        String text2 = text.trim();
        chatMacroModule = this;
        this.send(text2);
      }
      this.booleanValuesByInteger.put(key, flag);
    }
  }

  private boolean canWindow(int key) {
    if (instance.getWindow() == null) {
      return false;
    }
    try {
      return GLFW.glfwGetKey(instance.getWindow().getHandle(), key) == 1;
    } catch (Exception failure) {
      return false;
    }
  }

  private void send(String text) {
    String content = text;
    instance.execute(
        () -> {
          if (instance.player != null && instance.getNetworkHandler() != null) {
            if (content.startsWith("/")) {
              instance.getNetworkHandler().sendChatCommand(content.substring(1));
            } else {
              instance.getNetworkHandler().sendChatMessage(content);
            }
          }
        });
  }
}
