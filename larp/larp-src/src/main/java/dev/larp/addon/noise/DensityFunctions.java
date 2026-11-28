package dev.larp.addon.noise;

public final class DensityFunctions {
   public DensityFunctions() {
   }

   public static DensityFunction abs(DensityFunction var0) {
      return (var1, var2, var3) -> Math.abs(var0.compute(var1, var2, var3));
   }

   public static DensityFunction min(DensityFunction var0, DensityFunction var1) {
      return (var2, var3, var4) -> Math.min(var0.compute(var2, var3, var4), var1.compute(var2, var3, var4));
   }

   public static DensityFunction max(DensityFunction var0, DensityFunction var1) {
      return (var2, var3, var4) -> Math.max(var0.compute(var2, var3, var4), var1.compute(var2, var3, var4));
   }

   public static DensityFunction add(DensityFunction var0, DensityFunction var1) {
      return (var2, var3, var4) -> var0.compute(var2, var3, var4) + var1.compute(var2, var3, var4);
   }

   static double cl(double var0, double var2, double var4) {
      return var0 < var2 ? var2 : Math.min(var0, var4);
   }

   public static DensityFunction shift(NoiseBlend var0) {
      return (var1, var2, var3) -> {
         double var20 = var1 * 0.25;
         double var25 = var2 * 0.25;
         double var30 = var3 * 0.25;
         return var0.sample(var20, var25, var30) * 4.0;
      };
   }

   public static DensityFunction square(DensityFunction var0) {
      return (var1, var2, var3) -> {
         double var8 = var0.compute(var1, var2, var3);
         return var8 * var8;
      };
   }

   public static DensityFunction mul(DensityFunction var0, DensityFunction var1) {
      return (var2, var3, var4) -> var0.compute(var2, var3, var4) * var1.compute(var2, var3, var4);
   }

   public static DensityFunction weirdScaled(DensityFunction var0, NoiseBlend var1, boolean var2) {
      return (var3, var4, var5) -> {
         double var16 = var0.compute(var3, var4, var5);
         double var31;
         if (var2) {
            double var59 = -0.5;
            double var78;
            int var61 = (var78 = var16 - var59) == 0.0 ? 0 : (var78 < 0.0 ? -1 : 1);
            double var68;
            if (var61 < 0) {
               var68 = 0.75;
            } else {
               double var70 = 0.0;
               double var79;
               int var64 = (var79 = var16 - var70) == 0.0 ? 0 : (var79 < 0.0 ? -1 : 1);
               if (var64 < 0) {
                  var68 = 1.0;
               } else {
                  double var80;
                  int var67 = (var80 = var16 - 0.5) == 0.0 ? 0 : (var80 < 0.0 ? -1 : 1);
                  if (var67 < 0) {
                     var68 = 1.5;
                  } else {
                     var68 = 2.0;
                  }
               }
            }

            var31 = var68;
         } else {
            double var73 = -0.75;
            double var81;
            int var74 = (var81 = var16 - var73) == 0.0 ? 0 : (var81 < 0.0 ? -1 : 1);
            double var71;
            if (var74 < 0) {
               var71 = 0.5;
            } else {
               double var82;
               int var75 = (var82 = var16 - -0.5) == 0.0 ? 0 : (var82 < 0.0 ? -1 : 1);
               if (var75 < 0) {
                  var71 = 0.75;
               } else {
                  double var83;
                  int var76 = (var83 = var16 - 0.5) == 0.0 ? 0 : (var83 < 0.0 ? -1 : 1);
                  if (var76 < 0) {
                     var71 = 1.0;
                  } else {
                     double var84;
                     int var77 = (var84 = var16 - 0.75) == 0.0 ? 0 : (var84 < 0.0 ? -1 : 1);
                     if (var77 < 0) {
                        var71 = 2.0;
                     } else {
                        var71 = 3.0;
                     }
                  }
               }
            }

            var31 = var71;
         }

         double var41 = var3 / var31;
         double var46 = var4 / var31;
         double var51 = var5 / var31;
         return var31 * Math.abs(var1.sample(var41, var46, var51));
      };
   }

   public static DensityFunction yClampedGradient(int var0, int var1, double var2, double var4) {
      return (var6, var7, var8) -> {
         if (var7 <= var0) {
            return var2;
         } else if (var7 >= var1) {
            return var4;
         } else {
            double var28 = (double)(var7 - var0) / (var1 - var0) * (var4 - var2);
            return var2 + var28;
         }
      };
   }

   public static DensityFunction halfNegative(DensityFunction var0) {
      return (var1, var2, var3) -> {
         double var8 = var0.compute(var1, var2, var3);
         return var8 > 0.0 ? var8 : var8 * 0.5;
      };
   }

   public static DensityFunction quarterNegative(DensityFunction var0) {
      return (var1, var2, var3) -> {
         double var8 = var0.compute(var1, var2, var3);
         return var8 > 0.0 ? var8 : var8 * 0.25;
      };
   }

   public static DensityFunction rangeChoice(DensityFunction var0, double var1, double var3, DensityFunction var5, DensityFunction var6) {
      return (var7, var8, var9) -> {
         double var14 = var0.compute(var7, var8, var9);
         return var14 >= var1 && var14 < var3 ? var5.compute(var7, var8, var9) : var6.compute(var7, var8, var9);
      };
   }

   public static DensityFunction shiftedNoise(NoiseBlend var0, double var1, double var3, DensityFunction var5, DensityFunction var6, DensityFunction var7) {
      return (var8, var9, var10) -> {
         double var28 = var8 * var1 + var5.compute(var8, var9, var10);
         double var38 = var9 * var3 + var6.compute(var8, var9, var10);
         double var50 = var10 * var1 + var7.compute(var8, var9, var10);
         return var0.sample(var28, var38, var50);
      };
   }

   public static DensityFunction noise(NoiseBlend var0, double var1, double var3) {
      return (var5, var6, var7) -> {
         double var20 = var5 * var1;
         double var25 = var6 * var3;
         double var30 = var7 * var1;
         return var0.sample(var20, var25, var30);
      };
   }

   public static DensityFunction interpolated(DensityFunction var0) {
      return new CachedDensity(var0);
   }

   public static DensityFunction cube(DensityFunction var0) {
      return (var1, var2, var3) -> {
         double var8 = var0.compute(var1, var2, var3);
         return var8 * var8 * var8;
      };
   }

   public static DensityFunction squeeze(DensityFunction var0) {
      return (var1, var2, var3) -> {
         double var10 = cl(var0.compute(var1, var2, var3), -1.0, 1.0);
         return var10 / 2.0 - var10 * var10 * var10 / 24.0;
      };
   }

   public static DensityFunction clampF(DensityFunction var0, double var1, double var3) {
      return (var5, var6, var7) -> cl(var0.compute(var5, var6, var7), var1, var3);
   }

   public static DensityFunction shiftA(NoiseBlend var0) {
      return (var1, var2, var3) -> {
         double var19 = var1 * 0.25;
         double var25 = var3 * 0.25;
         return var0.sample(var19, 0.0, var25) * 4.0;
      };
   }

   public static DensityFunction shiftB(NoiseBlend var0) {
      return (var1, var2, var3) -> {
         double var18 = var3 * 0.25;
         double var23 = var1 * 0.25;
         return var0.sample(var18, var23, 0.0) * 4.0;
      };
   }

   static {
      byte[] var10000 = new byte[]{
         51,
         88,
         80,
         29,
         12,
         37,
         24,
         3,
         99,
         71,
         95,
         54,
         8,
         9,
         70,
         125,
         81,
         8,
         119,
         122,
         117,
         11,
         51,
         44,
         55,
         34,
         60,
         38,
         17,
         103,
         86,
         23,
         90,
         79,
         68,
         71,
         63,
         62,
         62,
         121,
         34,
         92,
         33,
         1,
         113,
         111,
         127,
         104,
         44,
         115,
         108,
         39,
         46,
         48,
         125,
         103,
         83,
         27,
         102,
         78,
         103,
         23,
         78,
         12,
         83,
         38,
         106,
         80,
         24,
         46,
         117,
         28,
         5,
         99,
         51,
         83,
         76,
         16,
         39,
         24,
         88,
         50,
         99,
         75,
         47,
         51,
         105,
         121,
         89,
         77,
         99,
         104,
         77,
         51,
         67,
         17,
         61,
         75,
         121,
         56,
         24,
         95,
         109,
         86,
         31,
         90,
         120,
         97,
         116,
         112,
         125,
         52,
         54
      };
   }
}
