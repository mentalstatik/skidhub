package su.catlean.world;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.core.BlockPos;

public final class f_ implements Comparator {
   private static final long a = xf.a(-2100865202187572598L, -5200085325886046951L, MethodHandles.lookup().lookupClass()).a(140395668398098L);

   public f_() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 39744417203825L;
      long j = i ^ 3590686128590L;
      long k = i ^ 66715520801271L;
      int l = (int)((i ^ 110090333134678L) >>> 56);
      long i1 = (i ^ 110090333134678L) << 8 >>> 8;
      int j1 = (int)((i ^ 71631098879331L) >>> 32);
      int k1 = (int)((i ^ 71631098879331L) << 32 >>> 32);
      int i2 = xm.a<"m">(-8241187430918578041L, i);
      BlockPos blockpos = (BlockPos)var1;
      boolean flag = (boolean)i2;
      boolean flag1 = false;

      label35: {
         try {
            if (Nuker2.X(Nuker2.r, j) == ij.FOV) {
               f = DripstoneTrap.T.N((byte)l, i1, blockpos);
               break label35;
            }
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -8229550009313116279L, i);
         }

         f = kk.Q.s(n0.V(j1, blockpos, k1), k);
      }

      Comparable comparable1 = f;
      blockpos = (BlockPos)var2;
      Comparable comparable = comparable1;
      flag1 = false;

      label27: {
         try {
            if (Nuker2.X(Nuker2.r, j) == ij.FOV) {
               f1 = DripstoneTrap.T.N((byte)l, i1, blockpos);
               break label27;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -8229550009313116279L, i);
         }

         f1 = kk.Q.s(n0.V(j1, blockpos, k1), k);
      }

      i2 = ComparisonsKt.compareValues(comparable, f1);
      if (flag) {
         int l1 = xm.a<"m">(-8282439172063038908L, i);
         xm.a<"m">(++l1, -8286243236922194923L, i);
      }

      return i2;
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
