package su.catlean.model;

import java.lang.invoke.MethodHandles;

public final class ii {
   private long e;
   private static boolean M;
   private static final long a = xf.a(-3712641650010242530L, -7882342224803877936L, MethodHandles.lookup().lookupClass()).a(202181157384318L);

   public ii() {
      this.l();
   }

   public final boolean X(long var1, int var3) {
      var1 = a ^ var1;
      boolean flag = xm.a<"m">(-5380899726345879516L, var1);

      try {
         long i;
         int j = (i = lz.S() - this.e - var3) == 0L ? 0 : (i < 0L ? -1 : 1);
         if (flag) {
            return (boolean)j;
         }

         if (j >= 0) {
            return (boolean)1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -5356417177012409892L, var1);
      }

      return (boolean)0;
   }

   public final boolean m(short param1, char param2, int param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ii.txt]
   }

   public final void k(int var1) {
      this.e = System.currentTimeMillis() - var1;
   }

   public final long V() {
      return lz.S() - this.e;
   }

   public final void l() {
      this.e = lz.S();
   }

   public static void k(boolean var0) {
      M = var0;
   }

   public static boolean E() {
      return M;
   }

   public static boolean p() {
      boolean flag = E();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long i = a ^ 94174264400378L;
      if (xm.a<"m">(640187582226103701L, i)) {
         xm.a<"m">(true, 627091667978478966L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
