package su.catlean.model;

import java.lang.invoke.MethodHandles;

public final class qw implements Runnable {
   final int U;
   private static final long a = xf.a(4377995949274423957L, 6357089726084657434L, MethodHandles.lookup().lookupClass()).a(115103817823606L);

   public qw(int var1) {
      this.U = var1;
   }

   @Override
   public final void run() {
      long i = a ^ 49361912653133L;
      long j = i ^ 41807405020870L;
      Thread.sleep(this.U);
      boolean flag = false;
      cn.X(cn.N(cn.z, j));
   }
}
