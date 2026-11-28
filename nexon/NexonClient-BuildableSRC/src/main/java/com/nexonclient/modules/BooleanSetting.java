package com.nexonclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public class BooleanSetting extends Setting<Boolean> {
   private static final int TOGGLE_W = 28;
   private static final int TOGGLE_H = 12;

   public BooleanSetting(String name, boolean defaultValue) {
      super(name, "Module setting.", defaultValue);
   }

   public boolean get() {
      return this.getValue();
   }

   public BooleanSetting(String name, String description, boolean defaultValue) {
      super(name, description, defaultValue);
   }

   @Override
   public void render(DrawContext context, int x, int y, double mouseX, double mouseY) {
      MinecraftClient client = MinecraftClient.getInstance();
      float t = this.getValue() ? 1.0F : 0.0F;
      int trackY = y + 2;
      int trackColor = lerpColor(-14013910, -4144960, t);
      context.fill(x, trackY, x + 28, trackY + 12, withAlpha(trackColor, 0.8F));
      int knobSize = 8;
      int knobTravel = 28 - knobSize - 4;
      int knobX = x + 2 + (int)(knobTravel * t);
      context.fill(knobX, trackY + 2, knobX + knobSize, trackY + 2 + knobSize, -1);
      Text stateText = Text.literal(this.getValue() ? "ON" : "OFF");
      int stateColor = lerpColor(-9455420, -16718337, t);
      context.drawText(client.textRenderer, stateText, x + 28 + 6, trackY - 1, stateColor, false);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button == 0) {
         this.setValue(!this.getValue());
         return true;
      } else {
         return false;
      }
   }

   private static int lerpColor(int colorA, int colorB, float t) {
      t = Math.max(0.0F, Math.min(1.0F, t));
      int aA = colorA >>> 24 & 0xFF;
      int rA = colorA >> 16 & 0xFF;
      int gA = colorA >> 8 & 0xFF;
      int bA = colorA & 0xFF;
      int aB = colorB >>> 24 & 0xFF;
      int rB = colorB >> 16 & 0xFF;
      int gB = colorB >> 8 & 0xFF;
      int bB = colorB & 0xFF;
      int a = (int)(aA + (aB - aA) * t);
      int r = (int)(rA + (rB - rA) * t);
      int g = (int)(gA + (gB - gA) * t);
      int b = (int)(bA + (bB - bA) * t);
      return a << 24 | r << 16 | g << 8 | b;
   }

   private static int withAlpha(int argb, float opacity) {
      opacity = Math.max(0.0F, Math.min(1.0F, opacity));
      int a = argb >>> 24 & 0xFF;
      int newA = (int)(a * opacity);
      return newA << 24 | argb & 16777215;
   }
}
