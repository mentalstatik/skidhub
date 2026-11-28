package su.catlean.model;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import su.catlean.module.Module;

public final class oo implements Comparator {
   private static final long a = xf.a(-3523582957436684743L, -3677131204628611569L, MethodHandles.lookup().lookupClass()).a(96096674231253L);

   public oo() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 62010301184487L;
      long k1 = i ^ 116065384642506L;
      int j = (int)((i ^ 116065384642506L) >>> 48);
      int k = (int)((i ^ 116065384642506L) << 16 >>> 48);
      int l = (int)(k1 << 32 >>> 32);
      long i1 = i ^ 106609435939956L;
      xm.a<"m">(7202508622502613124L, i);
      ux ux = (ux)var2;
      boolean flag = false;
      Comparable comparable1 = lz.l(i1).distanceToSqr(ux.y((short)j, (char)k, l));
      ux = (ux)var1;
      Comparable comparable = comparable1;
      flag = false;

      try {
         int j1 = ComparisonsKt.compareValues(comparable, lz.l(i1).distanceToSqr(ux.y((short)j, (char)k, l)));
         if (xm.a<"m">(7160946815537191978L, i) != 0) {
            xm.a<"m">(new Module[3], 7185794490854802162L, i);
         }

         return j1;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7181722406115091486L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
