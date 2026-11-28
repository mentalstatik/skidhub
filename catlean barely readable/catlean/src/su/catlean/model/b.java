package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/b.txt]
public final class b {
   public static final int[] m;
   private static String[] S;

   static {
      long i = xf.a(-6725196696775847963L, -2212410324799641206L, MethodHandles.lookup().lookupClass()).a(103428427083052L) ^ 112837328138301L;
      String[] astring = new String[2];
      int[] aint = new int[fa.values().length];
      xm.a<"m">(astring, -8575268811682862516L, i);

      try {
         aint[fa.FLAT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[fa.BOX.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[fa.WIRE_FRAME.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[fa.CROSS.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      m = aint;
   }

   public static void W(String[] var0) {
      S = var0;
   }

   public static String[] R() {
      return S;
   }
}
