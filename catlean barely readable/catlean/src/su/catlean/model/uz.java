package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/uz.txt]
public final class uz {
   public static final int[] K;
   private static String c;

   static {
      long i = xf.a(-6134805870950825071L, 8667936527694235201L, MethodHandles.lookup().lookupClass()).a(45116021121666L) ^ 75814371269565L;
      int[] aint = new int[o3.values().length];
      xm.a<"m">(null, -1154996299285130304L, i);

      try {
         aint[o3.GHOST.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[o3.DEFAULT.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      K = aint;
   }

   public static void e(String var0) {
      c = var0;
   }

   public static String d() {
      return c;
   }
}
