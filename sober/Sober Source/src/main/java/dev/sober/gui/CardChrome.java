package dev.sober.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

final class CardChrome {
   static final int TEXT_VALUE = GuiPalette.abgr(-723723);
   static final int TEXT_NAME = GuiPalette.abgr(-723723);
   static final int TEXT_LABEL = GuiPalette.abgr(-5329226);
   static final float ROUNDING = 8.0F;
   private static final float FONT_PX = 9.0F;
   private static final int GUARD = -1946157056;
   private static final int BORDER = GuiPalette.abgr(-13750733);

   private CardChrome() {
   }

   static int accent() {
      return GuiPalette.accent();
   }

   static int px(float base, float scale) {
      return Math.max(6, Math.round(base * scale));
   }

   static int scaleAlpha(int color, float alphaScale) {
      int alpha = color >>> 24 & 0xFF;
      int scaled = Math.round(alpha * Math.max(0.0F, Math.min(1.0F, alphaScale)));
      return scaled << 24 | color & 16777215;
   }

   static int lerpColor(int c1, int c2, float t) {
      int r1 = c1 & 0xFF;
      int r2 = c2 & 0xFF;
      int g1 = c1 >> 8 & 0xFF;
      int g2 = c2 >> 8 & 0xFF;
      int b1 = c1 >> 16 & 0xFF;
      int b2 = c2 >> 16 & 0xFF;
      int a1 = c1 >>> 24;
      int a2 = c2 >>> 24;
      return (int)(a1 + (a2 - a1) * t) << 24 | (int)(b1 + (b2 - b1) * t) << 16 | (int)(g1 + (g2 - g1) * t) << 8 | (int)(r1 + (r2 - r1) * t);
   }

   static float width(CardFont font, int size, String text) {
      return text.isEmpty() ? 0.0F : MinecraftClient.getInstance().textRenderer.getWidth(Text.literal(text).setStyle(font.style())) * size / 9.0F;
   }

   static float ascent(CardFont font, int size) {
      return size * font.ascent();
   }

   static float baselineOffset(CardFont big, int bigSize, CardFont small, int smallSize) {
      return Math.round(ascent(big, bigSize) - ascent(small, smallSize));
   }

   static float tabularWidth(CardFont font, int size, String text) {
      return width(font, size, text);
   }

   static void tabular(OverlayCanvas dl, CardFont font, int size, float x, float y, int color, String text, boolean guard) {
      text(dl, font, size, x, y, color, text, guard);
   }

   static void text(OverlayCanvas dl, CardFont font, int size, float x, float y, int color, String text, boolean guard) {
      if (!text.isEmpty() && (color >>> 24 & 0xFF) != 0) {
         if (guard) {
            raw(dl.context(), font, size, x + 1.0F, y + 1.0F, scaleAlpha(-1946157056, (color >>> 24 & 0xFF) / 255.0F), text);
         }

         raw(dl.context(), font, size, x, y, color, text);
      }
   }

   private static void raw(DrawContext context, CardFont font, int size, float x, float y, int abgr, String text) {
      float scale = size / 9.0F;
      Matrix3x2fStack matrices = context.getMatrices();
      matrices.pushMatrix();
      matrices.translate(x, y);
      matrices.scale(scale, scale);
      context.drawText(MinecraftClient.getInstance().textRenderer, Text.literal(text).setStyle(font.style()), 0, 0, OverlayCanvas.argb(abgr), false);
      matrices.popMatrix();
   }

   static void card(OverlayCanvas dl, float x, float y, float w, float h, float r, float alpha, boolean shadow, float scale) {
      dl.addRectFilled(x, y, x + w, y + h, scaleAlpha(GuiPalette.abgr(HudPalette.widget()), alpha), r);
      dl.addRect(x, y, x + w, y + h, scaleAlpha(GuiPalette.abgr(486539263), alpha), r, 0, 1.0F);
   }
}
