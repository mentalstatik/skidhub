package dev.larp.addon.util;

public enum DonutRole {
   Staff("\u2605", 64648, "staff"),
   Dev("\u2605", 10814460, "dev"),
   Media("\ud83d\udcf9", 16711846, "media");

   public final String glyph;
   public final int rgb;
   private final String label;

   private DonutRole(String var3, int var4, String var5) {
      this.glyph = var3;
      this.rgb = var4;
      this.label = var5;
   }

   @Override
   public String toString() {
      return this.label;
   }
}
