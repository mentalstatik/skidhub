package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/iv.txt]
public final class iv {
   public static final int[] o;
   private static String r;

   static {
      long i = xf.a(340099849813791033L, -8245637056884999116L, MethodHandles.lookup().lookupClass()).a(64102045050550L) ^ 3769903264275L;
      int[] aint = new int[hd.values().length];
      xm.a<"m">("rXetM", 8317639254849015138L, i);

      try {
         aint[hd.DEFAULT.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[hd.GROW.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[hd.SHRINK.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[hd.FILL.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[hd.EMPTY.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      o = aint;
   }

   public static void v(String var0) {
      r = var0;
   }

   public static String w() {
      return r;
   }
}
