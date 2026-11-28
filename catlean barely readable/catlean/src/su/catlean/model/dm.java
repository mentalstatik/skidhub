package su.catlean.model;

import java.lang.invoke.MethodHandles;
import su.catlean.module.Module;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/dm.txt]
public final class dm {
   public static final int[] T;
   private static Module[] u;

   static {
      long i = xf.a(703181315466600262L, -5602946478738598164L, MethodHandles.lookup().lookupClass()).a(139449369407468L) ^ 124781811882968L;
      Module[] a_7 = new Module[1];
      int[] aint = new int[si.values().length];
      xm.a<"m">(a_7, 3425065482004271608L, i);

      try {
         aint[si.SMART.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[si.CUSTOM.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[si.OFF.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      T = aint;
   }

   public static void Z(Module[] var0) {
      u = var0;
   }

   public static Module[] d() {
      return u;
   }
}
