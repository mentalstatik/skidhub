package su.catlean.world;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.core.BlockPos;
import su.catlean.module.Module;

public final class yn implements Comparator {
   private static Module[] C;
   private static final long a = xf.a(-3211511000923281783L, 6954801760866867525L, MethodHandles.lookup().lookupClass()).a(47828848352599L);

   public yn() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 110813745206694L;
      long j = i ^ 23965137065959L;
      int k = (int)((i ^ 37793466790046L) >>> 32);
      int l = (int)((i ^ 37793466790046L) << 32 >>> 32);
      Module[] a_71 = xm.a<"m">(2334375616481692278L, i);
      BlockPos blockpos = (BlockPos)var1;
      Module[] a_7 = a_71;
      boolean flag = false;
      Comparable comparable1 = lz.l(j).distanceToSqr(n0.V(k, blockpos, l));
      blockpos = (BlockPos)var2;
      Comparable comparable = comparable1;
      flag = false;
      int j1 = ComparisonsKt.compareValues(comparable, lz.l(j).distanceToSqr(n0.V(k, blockpos, l)));
      if (a_7 == null) {
         int i1 = xm.a<"m">(2374450396354273209L, i);
         xm.a<"m">(++i1, 2376839399457991144L, i);
      }

      return j1;
   }

   public static void z(Module[] var0) {
      C = var0;
   }

   public static Module[] e() {
      return C;
   }

   static {
      long i = a ^ 9623468936619L;
      if (xm.a<"m">(-547132064971861381L, i) == null) {
         xm.a<"m">(new Module[1], -489784124076974399L, i);
      }
   }
}
