package com.nexonclient.modules;

import java.awt.Color;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class ColorSetting extends Setting<Integer> {
   public ColorSetting(String name, String description, int defaultValue) {
      super(name, description, defaultValue);
   }

   public ColorSetting(String name, int defaultValue) {
      super(name, "Module setting.", defaultValue);
   }

   public int get() {
      return this.getValue();
   }

   public void set(int value) {
      this.setValue(value);
   }

   public int red() {
      return this.get() >> 16 & 0xFF;
   }

   public int green() {
      return this.get() >> 8 & 0xFF;
   }

   public int blue() {
      return this.get() & 0xFF;
   }

   public int alpha() {
      return this.get() >>> 24 & 0xFF;
   }

   public void setRed(int r) {
      this.set(this.get() & -16711681 | (r & 0xFF) << 16);
   }

   public void setGreen(int g) {
      this.set(this.get() & -65281 | (g & 0xFF) << 8);
   }

   public void setBlue(int b) {
      this.set(this.get() & -256 | b & 0xFF);
   }

   public String hex() {
      return String.format("#%06X", this.get() & 16777215);
   }

   @Override
   public void render(DrawContext context, int x, int y, double mouseX, double mouseY) {
      int color = this.getValue();
      int previewSize = 14;
      int previewY = y + 2;
      context.fill(x, previewY, x + previewSize, previewY + previewSize, color);
      context.fill(x, previewY, x + previewSize, previewY + 1, -16777216);
      context.fill(x, previewY + previewSize - 1, x + previewSize, previewY + previewSize, -16777216);
      context.fill(x, previewY, x + 1, previewY + previewSize, -16777216);
      context.fill(x + previewSize - 1, previewY, x + previewSize, previewY + previewSize, -16777216);
      Text text = Text.literal(this.hex());
      context.drawText(MinecraftClient.getInstance().textRenderer, text, x + previewSize + 6, previewY - 2, -2032641, false);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0 && button != 1) {
         return false;
      } else {
         int hueStep = button == 0 ? 15 : -15;
         this.set(rotateHue(this.get(), hueStep));
         return true;
      }
   }

   private static int rotateHue(int argb, int degrees) {
      int a = argb >>> 24 & 0xFF;
      int r = argb >> 16 & 0xFF;
      int g = argb >> 8 & 0xFF;
      int b = argb & 0xFF;
      float[] hsv = Color.RGBtoHSB(r, g, b, null);
      hsv[0] = (hsv[0] + degrees / 360.0F) % 1.0F;
      if (hsv[0] < 0.0F) {
         hsv[0]++;
      }

      int rgb = Color.HSBtoRGB(hsv[0], hsv[1], hsv[2]);
      r = rgb >> 16 & 0xFF;
      g = rgb >> 8 & 0xFF;
      b = rgb & 0xFF;
      return a << 24 | r << 16 | g << 8 | b;
   }
}
