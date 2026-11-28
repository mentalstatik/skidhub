package su.catlean.model;

import java.lang.invoke.MethodHandles;

public final class wj implements Runnable {
   final int u;
   final boolean R;
   private static String F;
   private static final long a = xf.a(5645856180056174878L, 2988008431658709479L, MethodHandles.lookup().lookupClass()).a(233299473952970L);

   public wj(int var1, boolean var2) {
      this.u = var1;
      this.R = var2;
   }

   @Override
   public final void run() {
      long i = a ^ 131208062596889L;
      long j = i ^ 85185266150933L;
      long k1 = i ^ 130838820652242L;
      int k = (int)((i ^ 130838820652242L) >>> 32);
      int l = (int)((i ^ 130838820652242L) << 32 >>> 48);
      int i1 = (int)(k1 << 48 >>> 48);
      Thread.sleep(this.u);
      String s1 = xm.a<"m">(689179914441049236L, i);
      boolean flag = false;
      _c.Y(tq.c(Blink.V, _c.B(_c.R, k, (short)l, (char)i1), this.R, j));
      String s = s1;
      if (s != null) {
         int j1 = xm.a<"m">(657904365492485946L, i);
         xm.a<"m">(++j1, 708488594473976001L, i);
      }
   }

   public static void s(String var0) {
      F = var0;
   }

   public static String I() {
      return F;
   }

   static {
      long i = a ^ 98231157020457L;
      if (xm.a<"m">(2999497928862196900L, i) != null) {
         xm.a<"m">("y71uDb", 2975396148226149962L, i);
      }
   }
}
