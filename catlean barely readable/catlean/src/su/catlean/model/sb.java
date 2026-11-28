package su.catlean.model;

import java.lang.invoke.MethodHandles;

public final class sb implements Runnable {
   final int D;
   private static final long a = xf.a(3667588000094885121L, 3221337023947927145L, MethodHandles.lookup().lookupClass()).a(213615985105356L);

   public sb(int var1) {
      this.D = var1;
   }

   @Override
   public final void run() {
      long i = a ^ 93864373413899L;
      long j = i ^ 78005609643204L;
      Module[] a_71 = xm.a<"m">(2967578820948625442L, i);
      Thread.sleep(this.D);
      boolean flag = false;
      lz.B(j).executeIfPossible(sg.h);
      Module[] a_7 = a_71;
      if (a_7 != null) {
         int k = xm.a<"m">(2964247026242789176L, i);
         xm.a<"m">(++k, 3014958604771369155L, i);
      }
   }
}
