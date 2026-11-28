package su.catlean.model;

import java.lang.invoke.MethodHandles;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/gn.txt]
public final class gn {
   public static final int[] B;
   private static int E;

   static {
      long i = xf.a(-5146722143006462486L, 4322840581194761287L, MethodHandles.lookup().lookupClass()).a(280675843483866L) ^ 8981712180745L;
      int[] aint = new int[uy.values().length];
      xm.a<"m">(68, -2010982707642929185L, i);

      try {
         aint[uy.Vanilla.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[uy.GRIM_GLIDE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      B = aint;
   }

   public static void M(int var0) {
      E = var0;
   }

   public static int C() {
      return E;
   }

   public static int L() {
      int i = C();

      try {
         return i == 0 ? 54 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
