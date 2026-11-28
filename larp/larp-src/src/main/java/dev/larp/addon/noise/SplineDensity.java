package dev.larp.addon.noise;

public final class SplineDensity extends FloatDensity {
   final DensityFunction co;
   final float[] lo;
   final float[] de;
   final FloatDensity[] va;

   public SplineDensity(DensityFunction var1, float[] var2, FloatDensity[] var3, float[] var4) {
      this.co = var1;
      this.lo = var2;
      this.va = var3;
      this.de = var4;
   }

   @Override
   public float compute(int var1, int var2, int var3) {
      float var9 = (float)this.co.compute(var1, var2, var3);
      int var10 = this.lo.length;

      for (int var11 = 0; var11 < this.lo.length; var11++) {
         if (var9 < this.lo[var11]) {
            var10 = var11;
            break;
         }
      }

      int var35 = var10 - 1;
      int var39 = this.lo.length - 1;
      if (var35 < 0) {
         return this.va[0].compute(var1, var2, var3) + this.de[0] * (var9 - this.lo[0]);
      } else if (var35 == var39) {
         return this.va[var39].compute(var1, var2, var3) + this.de[var39] * (var9 - this.lo[var39]);
      } else {
         float var13 = this.lo[var35];
         float var14 = this.lo[var35 + 1];
         float var10000 = this.de[var35];
         float var16 = this.de[var35 + 1];
         float var17 = (var9 - var13) / (var14 - var13);
         float var18 = this.va[var35].compute(var1, var2, var3);
         float var19 = this.va[var35 + 1].compute(var1, var2, var3);
         float var20 = var10000 * (var14 - var13) - (var19 - var18);
         float var21 = var16 * (var14 - var13) + (var19 - var18);
         return fl(var17, var18, var19) + var17 * (1.0F - var17) * fl(var17, var20, var21);
      }
   }

   private static float fl(float t, float a, float b) {
      return a + t * (b - a);
   }

   static {
      byte[] var10000 = new byte[]{
         95,
         17,
         40,
         6,
         67,
         84,
         81,
         70,
         25,
         100,
         77,
         33,
         122,
         116,
         126,
         44,
         63,
         56,
         63,
         73,
         87,
         82,
         62,
         94,
         21,
         57,
         56,
         39,
         70,
         77,
         109,
         87,
         85,
         56,
         95,
         44,
         116,
         99,
         60,
         58,
         119,
         92,
         107,
         118,
         13,
         102,
         19,
         34,
         110,
         121,
         95,
         57,
         13,
         75,
         5,
         11,
         31,
         103,
         15,
         90,
         101,
         74,
         69,
         114,
         16
      };
   }
}
