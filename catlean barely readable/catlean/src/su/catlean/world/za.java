package su.catlean.world;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.core.BlockPos;

public final class za implements Comparator {
   final double[] a;
   private static final long b = xf.a(7431343515843395796L, -2116745869768249494L, MethodHandles.lookup().lookupClass()).a(151259912049828L);

   public za(double[] var1) {
      this.a = var1;
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = b ^ 70574498491815L;
      long j = i ^ 72377107136979L;
      int k = (int)((i ^ 130048129509034L) >>> 32);
      int l = (int)((i ^ 130048129509034L) << 32 >>> 32);
      BlockPos blockpos = (BlockPos)var1;
      boolean flag = false;
      Comparable comparable1 = n0.V(k, blockpos, l).distanceToSqr(lz.l(j).getX() + this.a[0], lz.l(j).getY(), lz.l(j).getZ() + this.a[1]);
      blockpos = (BlockPos)var2;
      Comparable comparable = comparable1;
      flag = false;
      return ComparisonsKt.compareValues(comparable, n0.V(k, blockpos, l).distanceToSqr(lz.l(j).getX() + this.a[0], lz.l(j).getY(), lz.l(j).getZ() + this.a[1]));
   }
}
