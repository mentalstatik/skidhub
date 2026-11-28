package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/kq.txt]
public final class kq {
   public static final int[] q;
   private static Module[] n;

   static {
      long i = xf.a(5192854614745816720L, 6122645859103845806L, MethodHandles.lookup().lookupClass()).a(116485190718669L) ^ 129321022665852L;
      int[] aint = new int[ya.values().length];
      xm.a<"m">(null, -6142170615168921885L, i);

      try {
         aint[ya.BREACH.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[ya.DENSITY.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      q = aint;
   }

   public static void k(Module[] var0) {
      n = var0;
   }

   public static Module[] d() {
      return n;
   }
}
