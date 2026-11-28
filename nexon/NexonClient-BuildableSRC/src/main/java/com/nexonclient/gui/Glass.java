package com.nexonclient.gui;

import com.nexonclient.render.Frost;
import com.nexonclient.util.Colors;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.image.BufferedImage;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2fStack;

public final class Glass {
   private Glass() {
   }

   public static int tint() {
      return Ui.PANEL_BASE | 0xFF000000;
   }

   public static void panel(DrawContext ctx, float x, float y, float w, float h, float r, float opacity, boolean shadow) {
      if (!(w <= 0.5F) && !(h <= 0.5F)) {
         if (shadow) {
            shadow(ctx, x, y, w, h, r, 1.0F);
         }

         Ui.round(ctx, x, y, w, h, r, Colors.withAlpha(tint(), opacity));
         sheen(ctx, x, y, w, h, r, 0.075F);
         Ui.outline(ctx, x, y, w, h, r, Colors.withAlpha(16777215, 0.085F));
         highlight(ctx, x + r * 0.6F, y + 0.2F, w - r * 1.2F, 0.3F);
      }
   }

   public static void frosted(DrawContext ctx, float x, float y, float w, float h, float r, float opacity, boolean shadow) {
      if (!(w <= 0.5F) && !(h <= 0.5F)) {
         if (shadow) {
            shadow(ctx, x, y, w, h, r, 0.8F);
         }

         if (!Frost.behind(ctx, x, y, w, h, r, 1.0F)) {
            panel(ctx, x, y, w, h, r, opacity, false);
         } else {
            Ui.round(ctx, x, y, w, h, r, Colors.withAlpha(tint(), Math.min(1.0F, opacity * 0.62F)));
            sheen(ctx, x, y, w, h, r, 0.09F);
            Ui.outline(ctx, x, y, w, h, r, Colors.withAlpha(16777215, 0.12F));
            highlight(ctx, x + r * 0.6F, y + 0.2F, w - r * 1.2F, 0.36F);
         }
      }
   }

   public static void shadow(DrawContext ctx, float x, float y, float w, float h, float r, float strength) {
      Ui.round(ctx, x - 1.0F, y + 0.5F, w + 2.0F, h + 2.5F, r + 1.0F, Colors.withAlpha(0, 0.12F * strength));
      Ui.round(ctx, x - 2.5F, y + 1.0F, w + 5.0F, h + 5.0F, r + 2.5F, Colors.withAlpha(0, 0.06F * strength));
   }

   public static void sheen(DrawContext ctx, float x, float y, float w, float h, float r, float alpha) {
      float sh = Math.min(h * 0.6F, Math.max(6.0F, r * 1.6F));
      stretch(ctx, "glass_sheen", x + r * 0.3F, y, w - r * 0.6F, sh, Colors.withAlpha(16777215, alpha), Glass::paintSheen);
   }

   public static void highlight(DrawContext ctx, float x, float y, float w, float alpha) {
      if (w > 1.0F) {
         stretch(ctx, "glass_highlight", x, y, w, 0.75F, Colors.withAlpha(16777215, alpha), Glass::paintHighlight);
      }
   }

   public static void glow(DrawContext ctx, float cx, float cy, float rx, float ry, int color) {
      if (rx > 0.3F && ry > 0.3F && color >>> 24 >= 3) {
         stretch(ctx, "glass_glow", cx - rx, cy - ry, rx * 2.0F, ry * 2.0F, color, Glass::paintGlow);
      }
   }

   public static void bloom(DrawContext ctx, float x, float y, float w, float h, int color, float alpha) {
      if (alpha > 0.01F) {
         glow(ctx, x + w / 2.0F, y + h / 2.0F, w / 2.0F + h * 0.9F, h * 1.25F, Colors.withAlpha(color, alpha));
      }
   }

   public static void capsule(DrawContext ctx, float x, float y, float w, float h, float opacity, boolean shadow) {
      panel(ctx, x, y, w, h, h / 2.0F, opacity, shadow);
   }

   private static void stretch(DrawContext ctx, String key, float x, float y, float w, float h, int color, Gfx.Painter painter) {
      if (!(w <= 0.0F) && !(h <= 0.0F)) {
         Matrix3x2fStack m = ctx.getMatrices();
         m.pushMatrix();
         m.translate(x, y);
         m.scale(w / 64.0F, h / 64.0F);
         Gfx.image(ctx, key, 0.0F, 0.0F, 64.0F, 64.0F, color, painter);
         m.popMatrix();
      }
   }

   private static void paintSheen(Graphics2D g, int pw, int ph) {
      BufferedImage img = new BufferedImage(pw, ph, 2);

      for (int y = 0; y < ph; y++) {
         float v = 1.0F - (y + 0.5F) / ph;
         v *= v;

         for (int x = 0; x < pw; x++) {
            float u = (x + 0.5F) / pw;
            float side = Math.min(1.0F, Math.min(u, 1.0F - u) / 0.22F);
            side = side * side * (3.0F - 2.0F * side);
            img.setRGB(x, y, Math.round(255.0F * v * side) << 24 | 16777215);
         }
      }

      g.drawImage(img, 0, 0, null);
   }

   private static void paintHighlight(Graphics2D g, int pw, int ph) {
      BufferedImage img = new BufferedImage(pw, ph, 2);

      for (int x = 0; x < pw; x++) {
         float u = (x + 0.5F) / pw;
         float a = Math.min(1.0F, Math.min(u, 1.0F - u) / 0.3F);
         a = a * a * (3.0F - 2.0F * a);

         for (int y = 0; y < ph; y++) {
            img.setRGB(x, y, Math.round(255.0F * a) << 24 | 16777215);
         }
      }

      g.drawImage(img, 0, 0, null);
   }

   private static void paintGlow(Graphics2D g, int pw, int ph) {
      float r = Math.min(pw, ph) / 2.0F;
      g.setPaint(
         new RadialGradientPaint(
            pw / 2.0F,
            ph / 2.0F,
            r,
            new float[]{0.0F, 0.35F, 0.7F, 1.0F},
            new Color[]{new Color(255, 255, 255, 255), new Color(255, 255, 255, 150), new Color(255, 255, 255, 40), new Color(255, 255, 255, 0)}
         )
      );
      g.fillRect(0, 0, pw, ph);
   }
}
