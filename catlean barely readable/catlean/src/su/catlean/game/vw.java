package su.catlean.game;

import java.lang.invoke.MethodHandles;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import net.minecraft.core.Direction;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/vw.txt]
public final class vw {
   public static final EnumEntries e = EnumEntriesKt.enumEntries((Enum[])Direction.values());
   private static boolean J;

   static {
      long i = xf.a(222593354891220514L, 2920352928955328257L, MethodHandles.lookup().lookupClass()).a(204338321716477L) ^ 130285692158799L;
      xm.a<"m">(true, -6150555590871257273L, i);
   }

   public static void k(boolean var0) {
      J = var0;
   }

   public static boolean l() {
      return J;
   }

   public static boolean M() {
      boolean flag = l();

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
