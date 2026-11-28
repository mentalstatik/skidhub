package dev.larp.addon.noise;

public final class ConstantDensity extends FloatDensity {
   private final float v;

   public ConstantDensity(float var1) {
      this.v = var1;
   }

   @Override
   public float compute(int var1, int var2, int var3) {
      return this.v;
   }
}
