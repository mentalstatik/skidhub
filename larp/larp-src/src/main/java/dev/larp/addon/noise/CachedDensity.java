package dev.larp.addon.noise;

final class CachedDensity implements DensityFunction {
   private final DensityFunction a;
   private final ThreadLocal<int[]> k;
   private final ThreadLocal<double[]> c;

   CachedDensity(DensityFunction var1) {
      ThreadLocal var7 = ThreadLocal.withInitial(() -> new int[]{Integer.MIN_VALUE, 0, 0});
      this.k = var7;
      ThreadLocal var9 = ThreadLocal.withInitial(() -> new double[8]);
      this.c = var9;
      this.a = var1;
   }

   @Override
   public double compute(int var1, int var2, int var3) {
      int var36 = Math.floorDiv(var1, 4) * 4;
      int var39 = Math.floorDiv(var2, 8) * 8;
      int var42 = Math.floorDiv(var3, 4) * 4;
      int[] var46 = this.k.get();
      double[] var50 = this.c.get();
      if (var46[0] != var36 || var46[1] != var39 || var46[2] != var42) {
         double var148 = this.a.compute(var36, var39, var42);
         var50[0] = var148;
         double var152 = this.a.compute(var36, var39, var42 + 4);
         var50[1] = var152;
         double var156 = this.a.compute(var36, var39 + 8, var42);
         var50[2] = var156;
         double var160 = this.a.compute(var36, var39 + 8, var42 + 4);
         var50[3] = var160;
         double var164 = this.a.compute(var36 + 4, var39, var42);
         var50[4] = var164;
         double var168 = this.a.compute(var36 + 4, var39, var42 + 4);
         var50[5] = var168;
         double var172 = this.a.compute(var36 + 4, var39 + 8, var42);
         var50[6] = var172;
         double var176 = this.a.compute(var36 + 4, var39 + 8, var42 + 4);
         var50[7] = var176;
         var46[0] = var36;
         var46[1] = var39;
         var46[2] = var42;
      }

      double var17 = (var1 - var36) / 4.0;
      double var19 = (var2 - var39) / 8.0;
      double var21 = (var3 - var42) / 4.0;
      double var23 = var50[0] + var17 * (var50[4] - var50[0]);
      double var25 = var50[1] + var17 * (var50[5] - var50[1]);
      double var27 = var50[2] + var17 * (var50[6] - var50[2]);
      double var29 = var50[3] + var17 * (var50[7] - var50[3]);
      double var31 = var23 + var19 * (var27 - var23);
      double var271 = var25 + var19 * (var29 - var25) - var31;
      double var213 = var21 * var271;
      return var31 + var213;
   }

   static {
      byte[] var10000 = new byte[]{
         90,
         99,
         73,
         10,
         88,
         113,
         22,
         69,
         51,
         25,
         67,
         98,
         57,
         48,
         119,
         113,
         58,
         1,
         25,
         89,
         2,
         3,
         125,
         88,
         81,
         64,
         59,
         48,
         123,
         121,
         19,
         1,
         81,
         76,
         124,
         91,
         24,
         118,
         55,
         21,
         116,
         13,
         107,
         37,
         32,
         104,
         44,
         29,
         118,
         69,
         70,
         99,
         72,
         25,
         12,
         84,
         18,
         82,
         106,
         67,
         23,
         71,
         5,
         37,
         76,
         60,
         27,
         123,
         25,
         94,
         35,
         112,
         37,
         20,
         40,
         22,
         95,
         46,
         109
      };
   }
}
