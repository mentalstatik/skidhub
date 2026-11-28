package com.nexonclient.gui;

import java.util.function.IntPredicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public final class TextField {
   private final int maxLength;
   private IntPredicate filter = c -> true;
   private boolean upperCase;
   private String text = "";
   private boolean focused;
   private float focusAnim;
   private float hoverAnim;
   private long lastNanos = -1L;
   private long lastEdit;

   public TextField(int maxLength) {
      this.maxLength = maxLength;
   }

   public TextField filter(IntPredicate filter) {
      this.filter = filter;
      return this;
   }

   public TextField upperCase() {
      this.upperCase = true;
      return this;
   }

   public String getText() {
      return this.text;
   }

   public boolean isEmpty() {
      return this.text.isEmpty();
   }

   public boolean isFocused() {
      return this.focused;
   }

   public void setFocused(boolean focused) {
      this.focused = focused;
   }

   public void clear() {
      this.text = "";
   }

   public void setText(String value) {
      this.text = "";
      this.insert(value == null ? "" : value);
   }

   public boolean charTyped(int codepoint) {
      if (this.focused && codepoint >= 32 && codepoint != 127) {
         this.insert(new String(Character.toChars(codepoint)));
         return true;
      } else {
         return false;
      }
   }

   public boolean keyPressed(int key, int modifiers) {
      if (!this.focused) {
         return false;
      } else {
         boolean ctrl = (modifiers & 10) != 0;
         if (key == 259) {
            this.lastEdit = System.currentTimeMillis();
            if (ctrl) {
               this.text = this.text.stripTrailing();
               int cut = Math.max(this.text.lastIndexOf(32), this.text.lastIndexOf(45));
               this.text = cut < 0 ? "" : this.text.substring(0, cut + 1);
            } else if (!this.text.isEmpty()) {
               this.text = this.text.substring(0, this.text.offsetByCodePoints(this.text.length(), -1));
            }

            return true;
         } else if (ctrl && key == 86) {
            String clip = MinecraftClient.getInstance().keyboard.getClipboard();
            this.insert(clip == null ? "" : clip.replaceAll("[\\r\\n\\t]", " ").trim());
            return true;
         } else if (ctrl && key == 67) {
            MinecraftClient.getInstance().keyboard.setClipboard(this.text);
            return true;
         } else if (ctrl && key == 65) {
            return true;
         } else if (key == 261) {
            this.text = "";
            return true;
         } else {
            return false;
         }
      }
   }

   private void insert(String value) {
      this.lastEdit = System.currentTimeMillis();
      StringBuilder sb = new StringBuilder(this.text);
      value.codePoints().forEach(c -> {
         if (sb.length() < this.maxLength && c >= 32 && c != 127 && this.filter.test(c)) {
            sb.appendCodePoint(this.upperCase ? Character.toUpperCase(c) : c);
         }
      });
      this.text = sb.toString();
   }

   public void render(DrawContext ctx, float x, float y, float w, float h, String placeholder, boolean hovered) {
      long now = System.nanoTime();
      float dt = this.lastNanos < 0L ? 0.0F : Math.min(0.1F, (float)(now - this.lastNanos) / 1.0E9F);
      this.lastNanos = now;
      this.focusAnim = Ui.approach(this.focusAnim, this.focused ? 1.0F : 0.0F, dt, 14.0F);
      this.hoverAnim = Ui.approach(this.hoverAnim, hovered ? 1.0F : 0.0F, dt, 14.0F);
      Ui.round(ctx, x, y, w, h, 6.0F, Ui.FIELD_BG);
      Ui.outline(ctx, x, y, w, h, 6.0F, Ui.lerp(Ui.lerp(788529151, 1308622847, this.hoverAnim), -1929379841, this.focusAnim));
      this.renderText(ctx, x + 8.0F, y + (h - 8.0F) / 2.0F, w - 16.0F, placeholder);
   }

   public void renderText(DrawContext ctx, float x, float y, float maxWidth, String placeholder) {
      if (this.text.isEmpty() && !this.focused) {
         Ui.text(ctx, Ui.fit(Ui.t(placeholder), placeholder, false, (int)maxWidth, 1.0F), x, y, -10131602);
      } else {
         String shown = this.text;

         while (!shown.isEmpty() && Ui.width(shown) > maxWidth - 4.0F) {
            shown = shown.substring(1);
         }

         if (this.text.isEmpty()) {
            Ui.text(ctx, Ui.fit(Ui.t(placeholder), placeholder, false, (int)maxWidth - 6, 1.0F), x + 4.0F, y, -10131602);
         } else {
            Ui.text(ctx, shown, x, y, -1447444);
         }

         if (this.focused) {
            long since = System.currentTimeMillis() - this.lastEdit;
            float blink = since < 500L ? 1.0F : 0.5F + 0.5F * (float)Math.cos((since - 500L) / 1000.0 * Math.PI * 2.0 * 0.9);
            int a = Math.round(255.0F * Math.max(0.0F, Math.min(1.0F, blink * 1.4F)));
            float cx = x + (this.text.isEmpty() ? 0 : Ui.width(shown)) + 1.0F;
            Gfx.fill(ctx, cx, y - 1.0F, cx + 1.0F, y + 9.0F, a << 24 | 15329772);
         }
      }
   }
}
