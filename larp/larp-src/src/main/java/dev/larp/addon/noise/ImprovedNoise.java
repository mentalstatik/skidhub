package dev.larp.addon.noise;

public final class ImprovedNoise {
   public final double originX;
   public final double originY;
   public final double originZ;
   private final byte[] p;

   public ImprovedNoise(Xoroshiro var1) {
      byte[] var30 = new byte[256];
      this.p = var30;
      double var34 = var1.nextDouble() * 256.0;
      this.originX = var34;
      double var39 = var1.nextDouble() * 256.0;
      this.originY = var39;
      double var44 = var1.nextDouble() * 256.0;
      this.originZ = var44;
      int var7 = 0;

      while (var7 < 256) {
         this.p[var7] = (byte)(var7++);
      }

      for (int var66 = 0; var66 < 256; var66++) {
         int var50 = 256 - var66;
         int var22 = var1.nextInt(var50) + var66;
         byte var25 = this.p[var66];
         this.p[var66] = this.p[var22];
         this.p[var22] = var25;
      }
   }

   private int lk(int var1) {
      return this.p[var1 & 0xFF] & 0xFF;
   }

   public double sample(double var1, double var3, double var5) {
      return this.sample(var1, var3, var5, 0.0, 0.0);
   }

   public double sample(double var1, double var3, double var5, double var7, double var9) {
      double var165 = this.originX;
      double var47 = var1 + var165;
      double var168 = this.originY;
      double var49 = var3 + var168;
      double var171 = this.originZ;
      double var51 = var5 + var171;
      int var87 = NoiseMath.floor(var47);
      int var90 = NoiseMath.floor(var49);
      int var93 = NoiseMath.floor(var51);
      double var56 = var47 - var87;
      double var58 = var49 - var90;
      double var60 = var51 - var93;
      double var62 = NoiseMath.ss(var56);
      double var64 = NoiseMath.ss(var58);
      double var66 = NoiseMath.ss(var60);
      if (var7 != 0.0) {
         double var193 = NoiseMath.floor(Math.min(var9, var58) / var7) * var7;
         var58 -= var193;
      }

      int var131 = this.lk(var87) + var90;
      int var153 = var87 + 1;
      int var134 = this.lk(var153) + var90;
      int var137 = this.lk(var131) + var93;
      int var140 = this.lk(var134) + var93;
      int var160 = var131 + 1;
      int var143 = this.lk(var160) + var93;
      int var163 = var134 + 1;
      int var146 = this.lk(var163) + var93;
      double var10003 = NoiseMath.grad(this.lk(var137), var56, var58, var60);
      double var10004 = NoiseMath.grad(this.lk(var140), var56 - 1.0, var58, var60);
      double var10005 = NoiseMath.grad(this.lk(var143), var56, var58 - 1.0, var60);
      double var10006 = NoiseMath.grad(this.lk(var146), var56 - 1.0, var58 - 1.0, var60);
      int var251 = var137 + 1;
      double var10007 = NoiseMath.grad(this.lk(var251), var56, var58, var60 - 1.0);
      int var263 = var140 + 1;
      double var10008 = NoiseMath.grad(this.lk(var263), var56 - 1.0, var58, var60 - 1.0);
      int var279 = var143 + 1;
      double var10009 = NoiseMath.grad(this.lk(var279), var56, var58 - 1.0, var60 - 1.0);
      int var295 = var146 + 1;
      return NoiseMath.lerp3(
         var62,
         var64,
         var66,
         var10003,
         var10004,
         var10005,
         var10006,
         var10007,
         var10008,
         var10009,
         NoiseMath.grad(this.lk(var295), var56 - 1.0, var58 - 1.0, var60 - 1.0)
      );
   }
}
