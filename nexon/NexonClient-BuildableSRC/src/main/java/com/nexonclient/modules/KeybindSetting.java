package com.nexonclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class KeybindSetting extends Setting<Integer> {
   private boolean listening = false;

   public KeybindSetting(String name, String description, int defaultKey) {
      super(name, description, defaultKey);
   }

   public KeybindSetting(String name, int defaultKey) {
      super(name, "Toggles the module.", defaultKey);
   }

   public boolean isListening() {
      return this.listening;
   }

   public void setListening(boolean listening) {
      this.listening = listening;
   }

   public String getKeyName() {
      if (this.getValue() != -1 && this.getValue() != 0) {
         String name = GLFW.glfwGetKeyName(this.getValue(), 0);
         return name == null ? "KEY_" + this.getValue() : name.toUpperCase();
      } else {
         return "NONE";
      }
   }

   @Override
   public void render(DrawContext context, int x, int y, double mouseX, double mouseY) {
      MinecraftClient client = MinecraftClient.getInstance();
      String display = this.listening ? "..." : this.getKeyName();
      int boxW = 80;
      int boxH = 14;
      context.fill(x, y, x + boxW, y + boxH, 1612125975);
      Text text = Text.literal(display).styled(s -> s.withColor(this.listening ? 0 : 14744575));
      context.drawText(client.textRenderer, text, x + (boxW - client.textRenderer.getWidth(text)) / 2, y + (boxH - 8) / 2, -1, false);
      context.fill(x, y, x + boxW, y + 1, this.listening ? -2039584 : 1086374080);
      context.fill(x, y + boxH - 1, x + boxW, y + boxH, this.listening ? -2039584 : 1086374080);
      context.fill(x, y, x + 1, y + boxH, this.listening ? -2039584 : 1086374080);
      context.fill(x + boxW - 1, y, x + boxW, y + boxH, this.listening ? -2039584 : 1086374080);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button == 0) {
         this.listening = !this.listening;
         return true;
      } else {
         return false;
      }
   }
}
