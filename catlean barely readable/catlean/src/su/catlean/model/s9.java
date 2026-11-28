package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/s9.txt]
public final class s9 {
   public static final int[] L;
   private static int[] g;

   static {
      long i = xf.a(-1433903383350315967L, -5018637922082338127L, MethodHandles.lookup().lookupClass()).a(90778967284825L) ^ 66142837092154L;
      int[] aint = new int[ik.values().length];
      xm.a<"m">(null, -6160993656900000185L, i);

      try {
         aint[ik.NONE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[ik.WHITE_LIST.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      L = aint;
   }

   public static void x(int[] var0) {
      g = var0;
   }

   public static int[] R() {
      return g;
   }
}
