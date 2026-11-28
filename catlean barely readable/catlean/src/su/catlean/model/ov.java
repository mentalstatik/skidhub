package su.catlean.model;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class ov implements Comparator {
   private static final long a = xf.a(-535223599871054696L, -639529734347141126L, MethodHandles.lookup().lookupClass()).a(52855419058199L);

   public ov() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 105313651233506L;
      long j = i ^ 26040019156793L;
      int k = (int)((i ^ 35434575272000L) >>> 32);
      int l = (int)((i ^ 35434575272000L) << 32 >>> 32);
      me me = (me)var1;
      boolean flag = false;
      xm.a<"m">(583130145215358799L, i);
      Comparable comparable1 = lz.l(j).distanceToSqr(n0.V(k, me.b(), l));
      me = (me)var2;
      Comparable comparable = comparable1;
      flag = false;

      try {
         int i1 = ComparisonsKt.compareValues(comparable, lz.l(j).distanceToSqr(n0.V(k, me.b(), l)));
         if (xm.a<"m">(589334294541334375L, i) != 0) {
            xm.a<"m">("mOCJwc", 717179883551175754L, i);
         }

         return i1;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 624750436915537796L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
