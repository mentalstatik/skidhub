package su.catlean.game;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.world.phys.BlockHitResult;

public final class _f implements Comparator {
   private static final long a = xf.a(1437055207051701939L, 1682382335572075146L, MethodHandles.lookup().lookupClass()).a(56391847661373L);

   public _f() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 85967689584942L;
      long j = i ^ 102263970277439L;
      BlockHitResult blockhitresult = (BlockHitResult)var1;
      boolean flag = false;
      Comparable comparable1 = lz.l(j).getEyePosition().distanceToSqr(blockhitresult.getLocation());
      blockhitresult = (BlockHitResult)var2;
      Comparable comparable = comparable1;
      flag = false;
      return ComparisonsKt.compareValues(comparable, lz.l(j).getEyePosition().distanceToSqr(blockhitresult.getLocation()));
   }
}
