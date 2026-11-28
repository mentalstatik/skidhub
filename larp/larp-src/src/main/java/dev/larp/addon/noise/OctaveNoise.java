package dev.larp.addon.noise;

public final class OctaveNoise {
   private final ImprovedNoise[] oc;
   private final double[] am;
   private final double lif;
   private final double lvf;

   public OctaveNoise(Xoroshiro var1, int var2, double[] var3) {
      this.am = var3;
      ImprovedNoise[] var30 = new ImprovedNoise[var3.length];
      this.oc = var30;
      RandomSplitter var17 = RandomSplitter.forkPositional(var1);

      for (int var13 = 0; var13 < var3.length; var13++) {
         if (var3[var13] != 0.0) {
            ImprovedNoise[] var10000 = this.oc;
            int var67 = var2 + var13;
            Xoroshiro var60 = var17.fromHashOf("octave_" + var67);
            var10000[var13] = new ImprovedNoise(var60);
         }
      }

      double var46 = var2;
      double var35 = Math.pow(2.0, var46);
      this.lif = var35;
      double var51 = var3.length - 1;
      double var68 = Math.pow(2.0, var51);
      double var62 = var3.length;
      double var41 = var68 / (Math.pow(2.0, var62) - 1.0);
      this.lvf = var41;
   }

   public double sample(double var1, double var3, double var5) {
      double var21 = 0.0;
      double var23 = this.lif;
      double var25 = this.lvf;

      for (int var27 = 0; var27 < this.oc.length; var27++) {
         if (this.oc[var27] != null) {
            var21 += this.am[var27] * var25 * this.oc[var27].sample(NoiseMath.mp(var1 * var23), NoiseMath.mp(var3 * var23), NoiseMath.mp(var5 * var23));
         }

         var23 *= 2.0;
         var25 /= 2.0;
      }

      return var21;
   }
}
