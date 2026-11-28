package su.catlean.model;

import java.lang.invoke.MethodHandles;

public final class fm implements Runnable {
   final int Y;
   private static int[] H;
   private static final long a = xf.a(5823534571876758804L, -3022356612742048608L, MethodHandles.lookup().lookupClass()).a(33009671089448L);

   public fm(int var1) {
      this.Y = var1;
   }

   @Override
   public final void run() {
      long i = a ^ 3490482250548L;
      long j1 = i ^ 81873648806519L;
      int j = (int)((i ^ 81873648806519L) >>> 32);
      int k = (int)((i ^ 81873648806519L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      int[] aint1 = xm.a<"m">(8402200599441439835L, i);
      Thread.sleep(this.Y);
      int[] aint = aint1;
      boolean flag = false;
      AutoRespawn.T.i(j, (char)k, (short)l);
      if (aint == null) {
         int i1 = xm.a<"m">(8361476136748911427L, i);
         xm.a<"m">(++i1, 8360487302781271314L, i);
      }
   }

   public static void Q(int[] var0) {
      H = var0;
   }

   public static int[] x() {
      return H;
   }

   static {
      long i = a ^ 66344796508311L;
      if (xm.a<"m">(5132313115135102968L, i) == null) {
         xm.a<"m">(new int[2], 5128525116507781947L, i);
      }
   }
}
