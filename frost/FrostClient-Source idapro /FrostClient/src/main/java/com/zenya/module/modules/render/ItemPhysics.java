package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;

public final class ItemPhysics extends Module {
  public static ItemPhysics INSTANCE;
  public final Setting<Float> speed = new Setting<>("Tumble Speed", 1f, .1f, 3f);

  public ItemPhysics() {
    super("Item Physics", Category.VISUAL);
    INSTANCE = this;
    addSetting(speed);
    setDescription("Dropped items lie flat on the ground and tumble in the air.");
  }
}
