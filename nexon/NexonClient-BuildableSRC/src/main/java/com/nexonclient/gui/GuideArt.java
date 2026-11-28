package com.nexonclient.gui;

import com.nexonclient.util.Colors;
import com.nexonclient.util.Guide;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

final class GuideArt {
   private static final int STONE = -10788759;
   private static final int STONE_DARK = -12499635;

   private GuideArt() {
   }

   static void draw(DrawContext ctx, Guide.Step step, float x, float y, float w, float h, float t, int accent) {
      float cx = x + w / 2.0F;
      float cy = y + h / 2.0F;
      switch (step.visual()) {
         case KEY:
            key(ctx, cx, cy, step.keys().length > 0 ? step.keys()[0] : "?", t, accent);
            break;
         case AREA:
            area(ctx, cx, cy, t, accent);
            break;
         case TOOL:
            tool(ctx, cx, cy, t, accent);
            break;
         case MINE:
            layers(ctx, cx, cy, t, accent, true);
            break;
         case BUILD:
            layers(ctx, cx, cy, t, accent, false);
            break;
         case TUNNEL:
            tunnel(ctx, cx, cy, t, accent);
            break;
         case FLOOR:
            floor(ctx, cx, cy, t, accent);
            break;
         case CHEST:
            chest(ctx, cx, cy, t, accent);
            break;
         case CAMERA:
            camera(ctx, cx, cy, t, accent);
            break;
         case FILE:
            file(ctx, cx, cy, t, accent);
            break;
         case DONE:
            done(ctx, cx, cy, t, accent);
      }
   }

   private static void key(DrawContext ctx, float cx, float cy, String k, float t, int accent) {
      float phase = t % 1.4F;
      float press = phase < 0.18F ? phase / 0.18F : (phase < 0.4F ? 1.0F - (phase - 0.18F) / 0.22F : 0.0F);
      float ring = phase < 1.0F ? phase : 0.0F;
      if (ring > 0.0F) {
         Gfx.circle(ctx, cx, cy, 20.0F + ring * 26.0F, Colors.withAlpha(accent, 0.18F * (1.0F - ring)));
      }

      float s = 34.0F;
      Ui.round(ctx, cx - s / 2.0F, cy - s / 2.0F + 4.0F, s, s, 7.0F, Colors.withAlpha(0, 0.55F));
      float top = cy - s / 2.0F + press * 3.0F;
      Ui.round(ctx, cx - s / 2.0F, top, s, s - 3.0F, 7.0F, Ui.lerp(-13749701, accent, press));
      Ui.outline(ctx, cx - s / 2.0F, top, s, s - 3.0F, 7.0F, Colors.withAlpha(16777215, 0.16F));
      Text label = Ui.bold(k);
      float sc = k.length() > 3 ? 0.8F : 1.4F;
      Ui.text(ctx, label, cx - Ui.width(label) * sc / 2.0F, top + (s - 3.0F) / 2.0F - 4.5F * sc, sc, Ui.lerp(-1, -15724268, press));
   }

   private static void area(DrawContext ctx, float cx, float cy, float t, int accent) {
      float a = 26.0F;
      float b = 15.0F;
      float hgt = 26.0F;
      float[][] base = new float[][]{{cx, cy - b + 8.0F}, {cx + a, cy + 8.0F}, {cx, cy + b + 8.0F}, {cx - a, cy + 8.0F}};
      int edge = Colors.withAlpha(accent, 0.75F);

      for (int i = 0; i < 4; i++) {
         float[] p = base[i];
         float[] q = base[(i + 1) % 4];
         line(ctx, p[0], p[1], q[0], q[1], edge);
         line(ctx, p[0], p[1] - hgt, q[0], q[1] - hgt, edge);
         line(ctx, p[0], p[1], p[0], p[1] - hgt, Colors.withAlpha(accent, 0.45F));
      }

      float phase = t % 2.4F;
      boolean firstLit = phase < 1.2F;
      corner(ctx, base[3][0], base[3][1], "1", firstLit ? 1.0F : 0.35F, accent);
      corner(ctx, base[1][0], base[1][1] - hgt, "2", firstLit ? 0.35F : 1.0F, accent);
   }

   private static void corner(DrawContext ctx, float x, float y, String n, float lit, int accent) {
      Gfx.circle(ctx, x, y, 6.5F, Colors.withAlpha(accent, 0.25F * lit));
      Gfx.circle(ctx, x, y, 4.0F, Ui.lerp(-12959928, accent, lit));
      Text label = Ui.bold(n);
      Ui.text(ctx, label, x - Ui.width(label) * 0.6F / 2.0F, y - 2.5F, 0.6F, -15724268);
   }

   private static void tool(DrawContext ctx, float cx, float cy, float t, int accent) {
      float slot = 11.0F;
      float gap = 1.5F;
      float total = slot * 9.0F + gap * 8.0F;
      float x0 = cx - total / 2.0F;
      float y0 = cy - slot / 2.0F + 10.0F;
      float sel = 2.0F + 4.0F * (float)(0.5 - 0.5 * Math.cos(t * 1.4));

      for (int i = 0; i < 9; i++) {
         float sx = x0 + i * (slot + gap);
         Ui.round(ctx, sx, y0, slot, slot, 2.0F, Colors.withAlpha(16777215, 0.06F));
         if (i == 6) {
            line(ctx, sx + 3.0F, y0 + slot - 3.0F, sx + slot - 3.0F, y0 + 3.0F, -5010595);
            line(ctx, sx + 3.5F, y0 + 3.0F, sx + slot - 3.0F, y0 + 3.0F, -6652960);
            line(ctx, sx + slot - 3.0F, y0 + 3.0F, sx + slot - 3.0F, y0 + 7.5F, -6652960);
         } else if (i < 4) {
            Ui.round(ctx, sx + 2.5F, y0 + 2.5F, slot - 5.0F, slot - 5.0F, 1.0F, -10788759);
         }
      }

      float hx = x0 + Math.min(6.0F, sel) * (slot + gap);
      Ui.outline(ctx, hx - 1.0F, y0 - 1.0F, slot + 2.0F, slot + 2.0F, 2.5F, accent);
      Icons.draw(ctx, Icons.Type.WRENCH, cx - 9.0F, cy - 30.0F, 18.0F, Colors.withAlpha(accent, 0.9F));
   }

   private static void layers(DrawContext ctx, float cx, float cy, float t, int accent, boolean mining) {
      int cols = 6;
      int rows = 5;
      float s = 11.0F;
      float x0 = cx - cols * s / 2.0F;
      float y0 = cy - rows * s / 2.0F + 4.0F;
      float cycle = t % 4.0F / 3.2F;
      int done = (int)Math.min((double)rows, Math.floor(cycle * rows));
      float part = Math.min(1.0F, cycle * rows - done);

      for (int r = 0; r < rows; r++) {
         int order = mining ? r : rows - 1 - r;
         boolean gone = mining ? order < done : order >= done + 1;
         float a = mining ? (order < done ? 0.0F : (order == done ? 1.0F - part * 0.6F : 1.0F)) : (order < done ? 1.0F : (order == done ? part : 0.0F));
         if (gone && mining) {
            a = 0.0F;
         }

         for (int c = 0; c < cols; c++) {
            float bx = x0 + c * s;
            float by = y0 + r * s;
            Ui.round(ctx, bx + 0.5F, by + 0.5F, s - 1.0F, s - 1.0F, 1.5F, Colors.withAlpha(16777215, 0.04F));
            if (a > 0.01F) {
               Ui.round(ctx, bx + 0.5F, by + 0.5F, s - 1.0F, s - 1.0F, 1.5F, Colors.withAlpha((c + r) % 2 == 0 ? -10788759 : -12499635, a));
            }
         }

         if (order == done && a > 0.0F) {
            Ui.round(ctx, x0 - 3.0F, y0 + r * s + s / 2.0F - 1.0F, 2.0F, 2.0F, 1.0F, accent);
         }
      }

      Icons.draw(ctx, mining ? Icons.Type.CHEVRON_DOWN : Icons.Type.CHEVRON_UP, cx + cols * s / 2.0F + 4.0F, cy - 4.0F, 9.0F, Colors.withAlpha(accent, 0.8F));
   }

   private static void tunnel(DrawContext ctx, float cx, float cy, float t, int accent) {
      int cols = 8;
      int rows = 6;
      float s = 10.0F;
      float x0 = cx - cols * s / 2.0F;
      float y0 = cy - rows * s / 2.0F;
      float prog = t % 3.6F / 3.6F * (cols + 1);

      for (int r = 0; r < rows; r++) {
         for (int c = 0; c < cols; c++) {
            boolean lane = r >= 1 && r <= 3;
            boolean cleared = lane && c < prog;
            float bx = x0 + c * s;
            float by = y0 + r * s;
            Ui.round(
               ctx,
               bx + 0.5F,
               by + 0.5F,
               s - 1.0F,
               s - 1.0F,
               1.5F,
               cleared ? Colors.withAlpha(accent, 0.12F) : Colors.withAlpha((c + r) % 2 == 0 ? -10788759 : -12499635, 1.0F)
            );
         }
      }

      float px = x0 + Math.max(0.0F, prog - 1.0F) * s + s / 2.0F;
      float py = y0 + 2.0F * s + s / 2.0F;
      Gfx.circle(ctx, px, py, 3.2F, -1);
      Gfx.circle(ctx, px + 6.0F, py, 1.3F, Colors.withAlpha(-1, 0.7F));
      Gfx.circle(ctx, px + 9.0F, py, 1.0F, Colors.withAlpha(-1, 0.45F));
   }

   private static void floor(DrawContext ctx, float cx, float cy, float t, int accent) {
      int cols = 8;
      float s = 11.0F;
      float x0 = cx - cols * s / 2.0F;
      float y0 = cy + 4.0F;
      float fill = t % 3.0F / 2.2F;
      int[] holes = new int[]{1, 4, 6};

      for (int c = 0; c < cols; c++) {
         boolean hole = false;
         int which = 0;

         for (int i = 0; i < holes.length; i++) {
            if (holes[i] == c) {
               hole = true;
               which = i;
            }
         }

         float bx = x0 + c * s;
         float a = !hole ? 1.0F : Math.max(0.0F, Math.min(1.0F, fill * holes.length - which));
         Ui.round(ctx, bx + 0.5F, y0, s - 1.0F, s - 1.0F, 1.5F, Colors.withAlpha(16777215, 0.05F));
         if (a > 0.01F) {
            Ui.round(
               ctx, bx + 0.5F, y0 + (1.0F - a) * 5.0F, s - 1.0F, s - 1.0F, 1.5F, Colors.withAlpha(hole ? accent : -10788759, hole ? 0.55F + 0.45F * a : 1.0F)
            );
         }

         Ui.round(ctx, bx + 0.5F, y0 + s, s - 1.0F, s - 1.0F, 1.5F, -12499635);
      }

      Gfx.circle(ctx, x0 + 2.5F * s, y0 - 9.0F, 3.0F, -1);
   }

   private static void chest(DrawContext ctx, float cx, float cy, float t, int accent) {
      float w = 34.0F;
      float h = 24.0F;
      float x = cx - w / 2.0F;
      float y = cy - 2.0F;
      Ui.round(ctx, x, y, w, h, 3.0F, -7710165);
      Ui.round(ctx, x, y - 9.0F, w, 10.0F, 3.0F, -6264267);
      Ui.round(ctx, cx - 2.5F, y - 3.0F, 5.0F, 6.0F, 1.0F, -2500135);

      for (int i = 0; i < 3; i++) {
         float p = (t * 0.9F + i / 3.0F) % 1.0F;
         float bx = cx + (i - 1) * 14.0F * p;
         float by = y - 12.0F - (float)Math.sin(p * Math.PI) * 26.0F;
         Ui.round(ctx, bx - 3.5F, by - 3.5F, 7.0F, 7.0F, 1.5F, Colors.withAlpha(i == 1 ? accent : -10788759, 1.0F - p * 0.6F));
      }
   }

   private static void camera(DrawContext ctx, float cx, float cy, float t, int accent) {
      float sweep = (float)Math.sin(t * 1.3) * 0.8F;

      for (int i = 0; i < 14; i++) {
         double ang = (-Math.PI / 2) + sweep + (i - 7) * 0.07;
         float px = cx + (float)Math.cos(ang) * 30.0F;
         float py = cy + 6.0F + (float)Math.sin(ang) * 30.0F;
         Gfx.circle(ctx, px, py, 1.4F, Colors.withAlpha(accent, 0.15F + 0.06F * (7 - Math.abs(i - 7))));
      }

      Icons.draw(ctx, Icons.Type.EYE, cx - 13.0F, cy - 7.0F, 26.0F, accent);
   }

   private static void file(DrawContext ctx, float cx, float cy, float t, int accent) {
      Icons.draw(ctx, Icons.Type.FOLDER, cx - 34.0F, cy - 11.0F, 22.0F, Colors.withAlpha(-1, 0.85F));
      float p = t % 2.0F / 2.0F;

      for (int i = 0; i < 3; i++) {
         Gfx.circle(ctx, cx - 6.0F + i * 6.0F, cy, 1.4F, Colors.withAlpha(accent, p * 3.0F - i > 0.0F && p * 3.0F - i < 1.5F ? 0.9F : 0.25F));
      }

      Icons.draw(ctx, Icons.Type.CUBE, cx + 12.0F, cy - 11.0F, 22.0F, accent);
   }

   private static void done(DrawContext ctx, float cx, float cy, float t, int accent) {
      float p = Math.min(1.0F, t % 3.0F / 0.8F);
      int dots = (int)(36.0F * p);

      for (int i = 0; i < dots; i++) {
         double ang = (-Math.PI / 2) + i / 36.0 * Math.PI * 2.0;
         Gfx.circle(ctx, cx + (float)Math.cos(ang) * 24.0F, cy + (float)Math.sin(ang) * 24.0F, 1.6F, accent);
      }

      Gfx.circle(ctx, cx, cy, 17.0F, Colors.withAlpha(accent, 0.15F + 0.1F * p));
      Icons.draw(ctx, Icons.Type.CHECK, cx - 10.0F, cy - 10.0F, 20.0F, accent);
   }

   private static void line(DrawContext ctx, float x1, float y1, float x2, float y2, int color) {
      float len = (float)Math.hypot(x2 - x1, y2 - y1);
      int n = Math.max(1, (int)(len / 0.6F));

      for (int i = 0; i <= n; i++) {
         float f = (float)i / n;
         float x = x1 + (x2 - x1) * f;
         float y = y1 + (y2 - y1) * f;
         Gfx.fill(ctx, x - 0.5F, y - 0.5F, x + 0.5F, y + 0.5F, color);
      }
   }
}
