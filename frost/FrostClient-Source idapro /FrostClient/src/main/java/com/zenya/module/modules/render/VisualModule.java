package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.setting.Setting;
import java.awt.Color;

public abstract class VisualModule extends Module {
  protected final Setting<Boolean> theme = new Setting<>("Theme Color", true);
  protected final Setting<Color> color = new Setting<>("Color", new Color(130, 180, 255, 220));

  protected VisualModule(String name) {
    this(name, Category.VISUAL);
  }

  protected VisualModule(String name, Category category) {
    super(name, category);
    addSetting(theme);
    color.visibleWhen(() -> !theme.getValue());
    addSetting(color);
  }

  @Override
  public void onWorldChange() {
    onDisable();
  }

  protected Color tint(float alpha) {
    Color c = theme.getValue() ? new Color(ZenyaPlus.getAccentARGB(), true) : color.getValue();
    return new Color(
        c.getRed(),
        c.getGreen(),
        c.getBlue(),
        Math.max(0, Math.min(255, Math.round(c.getAlpha() * alpha))));
  }
}
