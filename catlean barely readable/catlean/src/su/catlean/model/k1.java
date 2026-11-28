package su.catlean.model;

import java.lang.invoke.MethodHandles;

public final class k1 extends Thread {
   private static int[] e;
   private static final long a = xf.a(1450261738932153545L, -7384343791393848600L, MethodHandles.lookup().lookupClass()).a(165048252003828L);

   public k1() {
   }

   @Override
   public void run() {
      long i = a ^ 59798767736441L;
      long j = i ^ 27203108979819L;
      long k = i ^ 116704873467972L;
      int[] aint1 = xm.a<"m">(765503583179789014L, i);
      un.W.j(j);
      int[] aint = aint1;
      p1.o.a(k);
      super.run();
      if (aint == null) {
         int l = xm.a<"m">(777569324439682257L, i);
         xm.a<"m">(++l, 738077115314176810L, i);
      }
   }

   public static void z(int[] var0) {
      e = var0;
   }

   public static int[] w() {
      return e;
   }

   static {
      long i = a ^ 15697367621456L;
      if (xm.a<"m">(4879269042972662783L, i) == null) {
         xm.a<"m">(new int[3], 4876899603546035067L, i);
      }
   }
}
