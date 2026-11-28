package su.catlean.model;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;

public final class m9 implements Comparator {
   private static boolean r;
   private static final long a = xf.a(3266415239288249887L, 8332886366476552621L, MethodHandles.lookup().lookupClass()).a(61365807435493L);

   public m9() {
   }

   @Override
   public final int compare(Object param1, Object param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/m9.txt]
   }

   public static void A(boolean var0) {
      r = var0;
   }

   public static boolean A() {
      return r;
   }

   public static boolean Y() {
      boolean flag = A();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long i = a ^ 3041834530645L;
      if (xm.a<"m">(2751788564530826006L, i)) {
         xm.a<"m">(true, 2754856430385509529L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
