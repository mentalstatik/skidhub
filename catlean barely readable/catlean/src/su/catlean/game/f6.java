package su.catlean.game;

import java.lang.invoke.MethodHandles;
import net.minecraft.core.Direction;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/f6.txt]
public final class f6 {
   public static final int[] U;
   private static boolean N;

   static {
      long i = xf.a(-1466750871856979090L, -599270394645400488L, MethodHandles.lookup().lookupClass()).a(152338010871860L) ^ 49112607779643L;
      int[] aint = new int[Direction.values().length];
      xm.a<"m">(true, 165937074869375070L, i);

      try {
         aint[Direction.EAST.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      try {
         aint[Direction.NORTH.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[Direction.SOUTH.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[Direction.WEST.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      U = aint;
   }

   public static void W(boolean var0) {
      N = var0;
   }

   public static boolean W() {
      return N;
   }

   public static boolean K() {
      boolean flag = W();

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
