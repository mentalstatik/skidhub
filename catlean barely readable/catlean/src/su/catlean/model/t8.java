package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/t8.txt]
public final class t8 {
   public static final int[] T;
   private static Module[] u;

   static {
      long i = xf.a(4686162643384382935L, 8065547098845053810L, MethodHandles.lookup().lookupClass()).a(38813602127233L) ^ 6577595143508L;
      int[] aint = new int[ol.values().length];
      xm.a<"m">(null, 7898573266700632041L, i);

      try {
         aint[ol.GLOBAL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[ol.LOCAL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[ol.WHISPERS.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[ol.SILENT.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      T = aint;
   }

   public static void B(Module[] var0) {
      u = var0;
   }

   public static Module[] z() {
      return u;
   }
}
