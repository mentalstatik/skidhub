package dev.larp.addon.scan;

public final class Suspect {
   public final int cx;
   public final int cz;
   public final double angle;
   private final boolean high;

   public Suspect(int var1, int var2, double var3, boolean var5) {
      this.cx = var1;
      this.cz = var2;
      this.angle = var3;
      this.high = var5;
   }

   public double centerX() {
      return this.cx * 16.0 + 8.0;
   }

   public double centerZ() {
      return this.cz * 16.0 + 8.0;
   }

   public boolean highSuspicion() {
      return this.high;
   }
}
