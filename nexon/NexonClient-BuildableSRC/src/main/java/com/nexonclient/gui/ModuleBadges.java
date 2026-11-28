package com.nexonclient.gui;

import com.nexonclient.modules.Module;
import com.nexonclient.util.Colors;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.MutableText;

public final class ModuleBadges {
   public static final String BETA_TIP = "Beta - still being worked on, but you can use it";
   public static final int AMBER = -19372;

   private ModuleBadges() {
   }

   public static boolean beta(Module m) {
      return m != null && !m.isUnderMaintenance() && "Schematic Builder".equals(m.getName());
   }

   public static float betaWidth(float textScale) {
      return Ui.width(Ui.bold("BETA"), textScale) + 8.0F * textScale / 0.6F;
   }

   public static float drawBeta(DrawContext ctx, float x, float cy, float h, float textScale) {
      MutableText t = Ui.bold("BETA");
      float w = betaWidth(textScale);
      float y = cy - h / 2.0F;
      Ui.round(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(-19372, 0.16F));
      Ui.outline(ctx, x, y, w, h, h / 2.0F, Colors.withAlpha(-19372, 0.55F));
      Ui.text(ctx, t, x + (w - Ui.width(t, textScale)) / 2.0F, cy - 4.0F * textScale, textScale, Colors.lighten(-19372, 0.3F));
      return w;
   }

   public static void drawLock(DrawContext ctx, float x, float cy, float size, int color) {
      Icons.draw(ctx, Icons.Type.LOCK, x, cy - size / 2.0F, size, color);
   }
}
