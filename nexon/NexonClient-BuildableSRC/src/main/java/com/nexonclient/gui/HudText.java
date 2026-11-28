package com.nexonclient.gui;

import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class HudText {
   private HudText() {
   }

   public static MutableText t(String s) {
      return Text.literal(s);
   }

   public static MutableText bold(String s) {
      return Text.literal(s);
   }

   public static float s(float target) {
      float gs = Math.max(1.0F, Gfx.scale());
      int k = Math.max(1, Math.round(target * gs));
      return k / gs;
   }
}
