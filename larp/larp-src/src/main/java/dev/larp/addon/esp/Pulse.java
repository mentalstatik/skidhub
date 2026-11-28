package dev.larp.addon.esp;

public final class Pulse {
   private Pulse() {
   }

   public static int pulseAlpha(long var0) {
      double var13 = wave(var0);
      int var12 = (int)Math.round(50.0 * var13);
      return 100 + var12;
   }

   public static double slabY(double var0, double var2, long var4) {
      double var22 = var2 - var0 - 0.05;
      double var18 = Math.max(0.0, var22) * wave(var4);
      return var0 + var18;
   }

   public static int whiteAlpha(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var59 = Math.abs(var0 + 0.5 - var6) - 0.5;
      double var19 = Math.max(0.0, var59);
      double var69 = Math.abs(var2 + 0.5 - var8) - 0.5;
      double var21 = Math.max(0.0, var69);
      double var79 = Math.abs(var4 + 0.5 - var10) - 0.5;
      double var23 = Math.max(0.0, var79);
      double var25 = Math.sqrt(var19 * var19 + var21 * var21 + var23 * var23);
      if (var25 < 4.0) {
         int var95 = (int)var25;
         int var52 = 5 * var95;
         return 20 - var52;
      } else {
         return 0;
      }
   }

   public static double wave(long var0) {
      double var6 = Math.floorMod(var0, 1000L) / 500.0;
      return var6 <= 1.0 ? var6 : 2.0 - var6;
   }
}
