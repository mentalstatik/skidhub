package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/o7.txt]
public final class o7 {
   public static final int[] x;
   private static String X;

   static {
      long i = xf.a(-8261397558509611920L, 2273300740350652292L, MethodHandles.lookup().lookupClass()).a(39883875154674L) ^ 114916437216177L;
      int[] aint = new int[ql.values().length];
      xm.a<"m">(null, -230009276204710517L, i);

      try {
         aint[ql.Command.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[ql.Leave.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[ql.None.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      x = aint;
   }

   public static void I(String var0) {
      X = var0;
   }

   public static String l() {
      return X;
   }
}
