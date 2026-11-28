package su.catlean.model;

import java.lang.invoke.MethodHandles;
import su.catlean.module.Module;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/ti.txt]
public final class ti {
   public static final int[] I;
   private static Module[] A;

   static {
      long i = xf.a(2962320653702577850L, 8055959032380251404L, MethodHandles.lookup().lookupClass()).a(139556001990268L) ^ 70079141724837L;
      Module[] a_7 = new Module[2];
      int[] aint = new int[c4.values().length];
      xm.a<"m">(a_7, 6207537138090599112L, i);

      try {
         aint[c4.GLOBAL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[c4.LOCAL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[c4.WHISPERS.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      I = aint;
   }

   public static void h(Module[] var0) {
      A = var0;
   }

   public static Module[] A() {
      return A;
   }
}
