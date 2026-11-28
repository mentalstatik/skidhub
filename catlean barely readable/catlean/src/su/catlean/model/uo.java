package su.catlean.model;

import java.lang.invoke.MethodHandles;
import su.catlean.module.Module;

public final class uo implements Runnable {
   final int L;
   private static Module[] w;
   private static final long a = xf.a(-6671611887192918510L, 8248094729330004436L, MethodHandles.lookup().lookupClass()).a(96444431228723L);

   public uo(int var1) {
      this.L = var1;
   }

   @Override
   public final void run() {
      long i = a ^ 139355687283167L;
      long j = i ^ 62928799860780L;
      Thread.sleep(this.L);
      xm.a<"m">(2145555100879928522L, i);
      boolean flag = false;
      lz.B(j).executeIfPossible(qt.C);

      try {
         if (xm.a<"m">(2146916569674001360L, i) == 0) {
            xm.a<"m">(new Module[3], 2103225573352166502L, i);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 2114623813425595179L, i);
      }
   }

   public static void I(Module[] var0) {
      w = var0;
   }

   public static Module[] w() {
      return w;
   }

   static {
      long i = a ^ 40165215559521L;
      if (xm.a<"m">(3132483093259258484L, i) != null) {
         xm.a<"m">(new Module[5], 3138572133672116952L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
