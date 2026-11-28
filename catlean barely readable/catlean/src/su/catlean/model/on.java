package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/on.txt]
public final class on {
   public static final int[] d;
   public static final int[] U;
   private static boolean L;

   static {
      long i = xf.a(5188240583879226685L, 3325875194196042853L, MethodHandles.lookup().lookupClass()).a(218681934294106L) ^ 114239697449866L;
      int[] aint = new int[lp.values().length];
      xm.a<"m">(false, 6243934769717695938L, i);

      try {
         aint[lp.SEQUENTIAL.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[lp.VANILLA.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[lp.GRIM.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      d = aint;
      aint = new int[ib.values().length];

      try {
         aint[ib.Inventory.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[ib.Normal.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[ib.Silent.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      U = aint;
   }

   public static void T(boolean var0) {
      L = var0;
   }

   public static boolean I() {
      return L;
   }

   public static boolean R() {
      boolean flag = I();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
