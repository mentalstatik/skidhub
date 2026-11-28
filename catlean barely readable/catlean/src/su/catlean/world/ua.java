package su.catlean.world;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.core.BlockPos;

public final class ua implements Comparator {
   final double[] Z;
   private static final long a = xf.a(3805657343286671278L, 5402703985891866702L, MethodHandles.lookup().lookupClass()).a(89952483762730L);

   public ua(double[] var1) {
      this.Z = var1;
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 124043005889626L;
      long j = i ^ 51195713516943L;
      int k = (int)((i ^ 27604912673526L) >>> 32);
      int l = (int)((i ^ 27604912673526L) << 32 >>> 32);
      BlockPos blockpos = (BlockPos)var1;
      boolean flag1 = false;
      Comparable comparable1 = n0.V(k, blockpos, l).distanceToSqr(lz.l(j).getX() + this.Z[0], lz.l(j).getY(), lz.l(j).getZ() + this.Z[1]);
      blockpos = (BlockPos)var2;
      Comparable comparable = comparable1;
      boolean flag2 = xm.a<"m">(182549666768771782L, i);
      flag1 = false;
      boolean flag = flag2;
      int j1 = ComparisonsKt.compareValues(
         comparable, n0.V(k, blockpos, l).distanceToSqr(lz.l(j).getX() + this.Z[0], lz.l(j).getY(), lz.l(j).getZ() + this.Z[1])
      );
      if (!flag) {
         int i1 = xm.a<"m">(187890362949402065L, i);
         xm.a<"m">(++i1, 185775215567080320L, i);
      }

      return j1;
   }
}
