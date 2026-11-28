package su.catlean.game;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.world.phys.BlockHitResult;

public final class gs implements Comparator {
   private static boolean D;
   private static final long a = xf.a(-8553807463922617449L, 6178937589672886468L, MethodHandles.lookup().lookupClass()).a(110078623797505L);

   public gs() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 635694426066L;
      long j = i ^ 83061878146699L;
      int l = xm.a<"m">(-5624601964074039088L, i);
      BlockHitResult blockhitresult = (BlockHitResult)var1;
      boolean flag1 = false;
      boolean flag = (boolean)l;
      Comparable comparable1 = lz.l(j).getEyePosition().distanceToSqr(blockhitresult.getLocation());
      blockhitresult = (BlockHitResult)var2;
      Comparable comparable = comparable1;
      flag1 = false;
      l = ComparisonsKt.compareValues(comparable, lz.l(j).getEyePosition().distanceToSqr(blockhitresult.getLocation()));
      if (flag) {
         int k = xm.a<"m">(-5664346905244858497L, i);
         xm.a<"m">(++k, -5651906929625253756L, i);
      }

      return l;
   }

   public static void f(boolean var0) {
      D = var0;
   }

   public static boolean k() {
      return D;
   }

   public static boolean D() {
      boolean flag = k();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long i = a ^ 99972183179024L;
      if (xm.a<"m">(-6254589310758612974L, i)) {
         xm.a<"m">(true, -6206823390159289603L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
