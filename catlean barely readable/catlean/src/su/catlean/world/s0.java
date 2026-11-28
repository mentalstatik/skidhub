package su.catlean.world;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.core.BlockPos;

public final class s0 implements Comparator {
   private static final long a = xf.a(9049370766526730108L, -6571617691821215020L, MethodHandles.lookup().lookupClass()).a(96611201092629L);

   public s0() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 41655167721115L;
      long j = i ^ 19241427556934L;
      int k = (int)((i ^ 42792187772223L) >>> 32);
      int l = (int)((i ^ 42792187772223L) << 32 >>> 32);
      BlockPos blockpos = (BlockPos)var2;
      boolean flag = false;
      Comparable comparable1 = lz.l(j).getEyePosition().distanceTo(n0.V(k, blockpos, l));
      blockpos = (BlockPos)var1;
      Comparable comparable = comparable1;
      flag = false;
      return ComparisonsKt.compareValues(comparable, lz.l(j).getEyePosition().distanceTo(n0.V(k, blockpos, l)));
   }
}
