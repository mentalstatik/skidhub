package water.client.internal;

import water.client.module.features.WaterModule;

public class GuiTransitions {
  public static void isUiSounds() {
    if (WaterModule.isUiSounds()) {
      GuiSounds.getSoundManager("gui_open");
    }
  }

  public static void isUiSoundsAndSoundManager() {
    if (WaterModule.isUiSounds()) {
      GuiSounds.getSoundManager("gui_close");
    }
  }

  public static void initialize() {}

  public static void initializeForGuiTransitions() {}

  public static void primaryInitialize() {}

  public static void secondaryInitialize() {}

  public static void tertiaryInitialize() {}

  public static void acceptEnabled(boolean flag) {}

  public static void quaternaryInitialize() {}

  public static void quinaryInitialize() {}

  public static void senaryInitialize() {}

  public static void septenaryInitialize() {}
}
