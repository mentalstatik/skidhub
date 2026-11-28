package com.nexonclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class StringSetting extends Setting<String> {
   private boolean focused = false;
   private String editBuffer = null;

   public StringSetting(String name, String description, String defaultValue) {
      super(name, description, defaultValue);
   }

   public StringSetting(String name, String defaultValue) {
      super(name, defaultValue);
   }

   public String get() {
      return this.getValue();
   }

   @Override
   public void render(DrawContext context, int x, int y, double mouseX, double mouseY) {
      MinecraftClient client = MinecraftClient.getInstance();
      String text;
      if (this.focused) {
         text = (this.editBuffer == null ? "" : this.editBuffer) + "|";
      } else {
         text = this.getValue() == null ? "" : this.getValue();
      }

      context.drawText(client.textRenderer, text, x, y, -2032641, false);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0) {
         return false;
      } else {
         this.focused = true;
         this.editBuffer = this.getValue() == null ? "" : this.getValue();
         return true;
      }
   }

   @Override
   public boolean charTyped(char chr, int modifiers) {
      if (!this.focused) {
         return false;
      } else if (chr >= ' ' && chr != 127) {
         this.editBuffer = (this.editBuffer == null ? "" : this.editBuffer) + chr;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
      if (!this.focused) {
         return false;
      } else if (keyCode != 257 && keyCode != 335) {
         if (keyCode == 256) {
            this.focused = false;
            this.editBuffer = null;
            return true;
         } else if (keyCode == 259) {
            if (this.editBuffer != null && !this.editBuffer.isEmpty()) {
               this.editBuffer = this.editBuffer.substring(0, this.editBuffer.length() - 1);
            }

            return true;
         } else {
            return false;
         }
      } else {
         this.setValue(this.editBuffer == null ? "" : this.editBuffer);
         this.focused = false;
         this.editBuffer = null;
         return true;
      }
   }

   @Override
   public void blur() {
      if (this.focused) {
         this.setValue(this.editBuffer == null ? "" : this.editBuffer);
         this.focused = false;
         this.editBuffer = null;
      }
   }
}
