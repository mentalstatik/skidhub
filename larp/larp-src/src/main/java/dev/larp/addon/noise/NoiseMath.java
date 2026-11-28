package dev.larp.addon.noise;

public final class NoiseMath {
   public NoiseMath() {
   }

   public static int floor(double var0) {
      int var7 = (int)var0;
      double var13 = var7;
      return var0 < var13 ? var7 - 1 : var7;
   }

   public static double ss(double var0) {
      double var10000 = var0 * var0 * var0;
      double var26 = var0 * 6.0 - 15.0;
      return var10000 * (var0 * var26 + 10.0);
   }

   public static double lerp(double var0, double var2, double var4) {
      double var18 = var4 - var2;
      double var16 = var0 * var18;
      return var2 + var16;
   }

   public static double mp(double var0) {
      double var26 = var0 / 3.3554432E7 + 0.5;
      long var32 = (long)var26;
      long var39;
      if (var26 < var32) {
         var39 = var32 - 1L;
      } else {
         var39 = var32;
      }

      double var18 = var39 * 3.3554432E7;
      return var0 - var18;
   }

   public static double lerp2(double var0, double var2, double var4, double var6, double var8, double var10) {
      double var24 = lerp(var0, var4, var6);
      double var28 = lerp(var0, var8, var10);
      return lerp(var2, var24, var28);
   }

   public static double grad(int var0, double var1, double var3, double var5) {
      switch (var0 & 15) {
         case 0:
            return var1 + var3;
         case 1:
            return -var1 + var3;
         case 2:
            return var1 - var3;
         case 3:
            return -var1 - var3;
         case 4:
            return var1 + var5;
         case 5:
            return -var1 + var5;
         case 6:
            return var1 - var5;
         case 7:
            return -var1 - var5;
         case 8:
            return var3 + var5;
         case 9:
         case 13:
            return -var3 + var5;
         case 10:
            return var3 - var5;
         case 11:
         case 15:
            return -var3 - var5;
         case 12:
            return var3 + var1;
         case 14:
            return var3 - var1;
         default:
            return 0.0;
      }
   }

   public static double lerp3(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, double var14, double var16, double var18, double var20
   ) {
      double var40 = lerp2(var0, var2, var6, var8, var10, var12);
      double var44 = lerp2(var0, var2, var14, var16, var18, var20);
      return lerp(var4, var40, var44);
   }
}
