package com.nexonclient.gui;

import net.minecraft.text.MutableText;
import net.minecraft.text.StyleSpriteSource.Font;
import net.minecraft.util.Identifier;

public final class ClientFont {
   private ClientFont() {
   }

   public static ClientFont.Choice current() {
      return UiSettings.font;
   }

   public static MutableText apply(MutableText t) {
      ClientFont.Choice c = UiSettings.font;
      return c != null && c.source != null ? t.setStyle(t.getStyle().withFont(c.source)) : t;
   }

   public static int key() {
      return UiSettings.font == null ? 0 : UiSettings.font.ordinal();
   }

   public static enum Choice {
      MINECRAFT("Minecraft", null),
      INTER("Inter", "ui"),
      XUONG("Xuong", "xuong");

      public final String label;
      private final Font source;

      private Choice(String label, String fontId) {
         this.label = label;
         this.source = fontId == null ? null : new Font(Identifier.of("nexonclient", fontId));
      }

      public ClientFont.Choice next() {
         ClientFont.Choice[] all = values();
         return all[(this.ordinal() + 1) % all.length];
      }

      public static ClientFont.Choice byName(String name) {
         for (ClientFont.Choice c : values()) {
            if (c.name().equalsIgnoreCase(name) || c.label.equalsIgnoreCase(name)) {
               return c;
            }
         }

         return MINECRAFT;
      }
   }
}
