package dev.larp.addon.noise;

public final class NoiseBlend {
   private final double vf;
   private final OctaveNoise f1;
   private final OctaveNoise f2;

   public NoiseBlend(Xoroshiro var1, int var2, double[] var3) {
      OctaveNoise var5 = new OctaveNoise(var1, var2, var3);
      this.f1 = var5;
      OctaveNoise var31 = new OctaveNoise(var1, var2, var3);
      this.f2 = var31;
      int var13 = Integer.MAX_VALUE;
      int var14 = Integer.MIN_VALUE;

      for (int var15 = 0; var15 < var3.length; var15++) {
         if (var3[var15] != 0.0) {
            var13 = Math.min(var13, var15);
            var14 = Math.max(var14, var15);
         }
      }

      double var58 = var14 - var13 + 1;
      double var54 = 1.0 / var58;
      double var52 = 1.0 + var54;
      double var46 = 0.1 * var52;
      double var39 = 0.16666666666666666 / var46;
      this.vf = var39;
   }

   public double sample(double var1, double var3, double var5) {
      return (this.f1.sample(var1, var3, var5) + this.f2.sample(var1 * 1.0181268882175227, var3 * 1.0181268882175227, var5 * 1.0181268882175227)) * this.vf;
   }
}
