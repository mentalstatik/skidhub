package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.Identifier;

public final class SaturationBar extends Module {
  public static SaturationBar INSTANCE;

  public SaturationBar() {
    super("Saturation Bar", Category.VISUAL);
    INSTANCE = this;
    setDescription("Shows remaining saturation above the hunger bar.");
  }

  public static void render(DrawContext ctx) {
    if (INSTANCE == null
        || !INSTANCE.isEnabled()
        || mc.player == null
        || mc.options.hudHidden
        || mc.player.isCreative()
        || mc.player.isSpectator()
        || mc.player.getVehicle() instanceof net.minecraft.entity.LivingEntity) return;
    float value = mc.player.getHungerManager().getSaturationLevel();
    int right = ctx.getScaledWindowWidth() / 2 + 91, y = ctx.getScaledWindowHeight() - 49;
    for (int i = 0; i < 10; i++) {
      String sprite = value >= i * 2 + 2 ? "full" : value > i * 2 ? "half" : "empty";
      ctx.drawGuiTexture(
          RenderPipelines.GUI_TEXTURED,
          Identifier.ofVanilla("hud/food_" + sprite),
          right - i * 8 - 9,
          y,
          9,
          9);
    }
  }
}
