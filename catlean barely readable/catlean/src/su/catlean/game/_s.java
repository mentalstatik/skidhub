package su.catlean.game;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import net.minecraft.world.phys.Vec3;

public final class _s implements Comparator {
   final Vec3 Q;
   private static boolean O;
   private static final long a = xf.a(-3484744616152056698L, -2430909568325905984L, MethodHandles.lookup().lookupClass()).a(258561838964497L);

   public _s(Vec3 var1) {
      this.Q = var1;
   }

   @Override
   public final int compare(Object param1, Object param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_s.txt]
   }

   public static void o(boolean var0) {
      O = var0;
   }

   public static boolean z() {
      return O;
   }

   public static boolean G() {
      boolean flag = z();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long i = a ^ 35628257478085L;
      if (!xm.a<"m">(4663063394766559480L, i)) {
         xm.a<"m">(true, 4632162384724133850L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
