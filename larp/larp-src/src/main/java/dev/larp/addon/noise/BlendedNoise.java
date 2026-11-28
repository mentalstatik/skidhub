package dev.larp.addon.noise;

public final class BlendedNoise {
   private final ImprovedNoise[] mn;
   private final ImprovedNoise[] mx;
   private final ImprovedNoise[] ma;
   private final double xm;
   private final double ym;
   private final double xf;
   private final double yf;
   private final double sm;

   public BlendedNoise(Xoroshiro var1, double var2, double var4, double var6, double var8, double var10) {
      ImprovedNoise[] var27 = new ImprovedNoise[16];
      this.mn = var27;
      ImprovedNoise[] var29 = new ImprovedNoise[16];
      this.mx = var29;
      ImprovedNoise[] var31 = new ImprovedNoise[8];
      this.ma = var31;
      bl(var1, this.mn);
      bl(var1, this.mx);
      bl(var1, this.ma);
      double var40 = 684.412 * var2;
      this.xm = var40;
      double var44 = 684.412 * var4;
      this.ym = var44;
      this.xf = var6;
      this.yf = var8;
      this.sm = var10;
   }

   private static ImprovedNoise oc(ImprovedNoise[] var0, int var1) {
      int var8 = var0.length - 1 - var1;
      return var0[var8];
   }

   private static void bl(Xoroshiro var0, ImprovedNoise[] var1) {
      for (int var6 = var1.length - 1; var6 >= 0; var6--) {
         ImprovedNoise var4 = new ImprovedNoise(var0);
         var1[var6] = var4;
      }
   }

   public double sample(double var1, double var3, double var5) {
      double var183 = this.xm;
      double var25 = var1 * var183;
      double var186 = this.ym;
      double var27 = var3 * var186;
      double var189 = this.xm;
      double var29 = var5 * var189;
      double var31 = var25 / this.xf;
      double var33 = var27 / this.yf;
      double var35 = var29 / this.xf;
      double var37 = this.ym * this.sm / this.yf;
      double var39 = 0.0;
      double var41 = 1.0;

      for (int var43 = 0; var43 < 8; var43++) {
         ImprovedNoise var94 = oc(this.ma, var43);
         if (var94 != null) {
            var39 += var94.sample(NoiseMath.mp(var31 * var41), NoiseMath.mp(var33 * var41), NoiseMath.mp(var35 * var41), var37 * var41, var33 * var41) / var41;
         }

         var41 /= 2.0;
      }

      double var314 = (var39 / 10.0 + 1.0) / 2.0;
      double var316 = 1.0;
      double var318 = 0.0;
      double var45 = 0.0;

      for (int var47 = 0; var47 < 16; var47++) {
         double var48 = NoiseMath.mp(var25 * var316);
         double var50 = NoiseMath.mp(var27 * var316);
         double var52 = NoiseMath.mp(var29 * var316);
         double var54 = this.ym * this.sm * var316;
         if (var314 < 1.0) {
            ImprovedNoise var158 = oc(this.mn, var47);
            if (var158 != null) {
               var318 += var158.sample(var48, var50, var52, var54, var27 * var316) / var316;
            }
         }

         if (var314 > 0.0) {
            ImprovedNoise var169 = oc(this.mx, var47);
            if (var169 != null) {
               var45 += var169.sample(var48, var50, var52, var54, var27 * var316) / var316;
            }
         }

         var316 /= 2.0;
      }

      double var10000 = var318 / 512.0;
      double var326 = var45 / 512.0;
      double var342;
      if (var314 < 0.0) {
         var342 = 0.0;
      } else if (var314 > 1.0) {
         var342 = 1.0;
      } else {
         var342 = var314;
      }

      double var352 = var342 * (var326 - var10000);
      return (var10000 + var352) / 128.0;
   }
}
