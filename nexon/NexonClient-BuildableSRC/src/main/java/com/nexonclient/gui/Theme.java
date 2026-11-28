package com.nexonclient.gui;

import com.nexonclient.util.Colors;

public class Theme {
   private final String name;
   private int accent;
   private final boolean custom;

   public Theme(String name, int accent, boolean custom) {
      this.name = name;
      this.accent = accent;
      this.custom = custom;
   }

   public String getName() {
      return this.name;
   }

   public int accent() {
      return this.accent;
   }

   public void setAccent(int accent) {
      this.accent = accent;
   }

   public boolean isCustom() {
      return this.custom;
   }

   public int accentBright() {
      return Colors.lighten(this.accent(), 0.35F);
   }

   public int accentHover() {
      return Colors.withAlpha(this.accent(), 0.35F);
   }

   public int background() {
      return Colors.withAlpha(-15790321, 0.9F);
   }

   public int backgroundTo() {
      return Colors.withAlpha(-15066598, 0.9F);
   }

   public int headerTop() {
      return Colors.withAlpha(-14342875, 0.95F);
   }

   public int headerBottom() {
      return Colors.withAlpha(-15066598, 0.95F);
   }

   public int moduleActiveFill() {
      return Colors.withAlpha(Colors.lerp(-15790321, this.accent(), 0.22F), 0.95F);
   }

   public int textPrimary() {
      return -2032641;
   }

   public int textMuted() {
      return -8395536;
   }

   public int textDisabled() {
      return -9455420;
   }

   public int statusEnabled() {
      return -12255420;
   }

   public int statusDisabled() {
      return -12303275;
   }
}
