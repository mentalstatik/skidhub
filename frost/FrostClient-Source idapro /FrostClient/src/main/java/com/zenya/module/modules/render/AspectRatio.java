package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.setting.ModeSetting;

public final class AspectRatio extends Module {
  public static AspectRatio INSTANCE;
  public final Setting<Float> ratio = new Setting<>("Ratio", 1.7777778f, .5f, 5f);
  public final ModeSetting applyTo = new ModeSetting("Apply To", "World + Hands", "World + Hands", "World");

  public AspectRatio() {
    super("Aspect Ratio", Category.VISUAL);
    INSTANCE = this;
    addSetting(ratio);
    addSetting(applyTo);
    setDescription("Native-resolution world stretching with optional held items. Hotbar, HUD and menus retain their normal shape.");
  }

  public boolean fullScreen() { return false; }
}
