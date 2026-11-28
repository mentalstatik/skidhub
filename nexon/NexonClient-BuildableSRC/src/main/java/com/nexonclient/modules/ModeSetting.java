package com.nexonclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class ModeSetting extends Setting<String> {
   private final String[] modes;

   public ModeSetting(String name, String[] modes, String defaultValue) {
      super(name, "Module setting.", defaultValue);
      this.modes = (String[])modes.clone();
   }

   public ModeSetting(String name, String description, String[] modes, String defaultValue) {
      super(name, description, defaultValue);
      this.modes = (String[])modes.clone();
   }

   @Override
   public void render(DrawContext context, int x, int y, double mouseX, double mouseY) {
      MinecraftClient client = MinecraftClient.getInstance();
      int boxW = 100;
      int boxH = 14;
      context.fill(x, y, x + boxW, y + boxH, 1612125975);
      String modeText = "[" + this.getValue() + "]";
      int modeWidth = client.textRenderer.getWidth(modeText);
      context.drawText(client.textRenderer, modeText, x + (boxW - modeWidth) / 2, y + 2, -2032641, false);
      context.fill(x, y, x + boxW, y + 1, 1086374080);
      context.fill(x, y + boxH - 1, x + boxW, y + boxH, 1086374080);
      context.fill(x, y, x + 1, y + boxH, 1086374080);
      context.fill(x + boxW - 1, y, x + boxW, y + boxH, 1086374080);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         int idx = -1;

         for (int i = 0; i < this.modes.length; i++) {
            if (this.modes[i].equals(this.getValue())) {
               idx = i;
               break;
            }
         }

         if (idx >= 0) {
            idx = (idx + 1) % this.modes.length;
            this.setValue(this.modes[idx]);
         }

         return true;
      }
   }

   public String[] getModes() {
      return (String[])this.modes.clone();
   }

   public String get() {
      return this.getValue();
   }

   public boolean is(String mode) {
      return this.getValue().equals(mode);
   }
}
