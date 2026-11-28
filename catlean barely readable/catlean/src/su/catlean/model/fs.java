package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/fs.txt]
public final class fs {
   public static final int[] A;
   public static final int[] h;
   private static Module[] M;

   static {
      long i = xf.a(-2993162516699967969L, 4676855216170006648L, MethodHandles.lookup().lookupClass()).a(276735616955348L) ^ 120771024595017L;
      int[] aint = new int[n2.values().length];
      xm.a<"m">(null, -8653157809754355942L, i);

      try {
         aint[n2.OFF.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror7) {
      }

      try {
         aint[n2.CRYSTAL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         aint[n2.GAPPLE.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      A = aint;
      aint = new int[cu.values().length];

      try {
         aint[cu.BALL_SHIELD.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[cu.GAPPLE_BALL.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[cu.GAPPLE_SHIELD.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[cu.BALL_TOTEM.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[cu.TOTEM_TOTEM.ordinal()] = 5;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      h = aint;
   }

   public static void T(Module[] var0) {
      M = var0;
   }

   public static Module[] M() {
      return M;
   }
}
