package su.catlean.game;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.world.phys.BlockHitResult;

public final class yq implements Comparator {
   private static boolean h;
   private static final long a = xf.a(-5557956029761083375L, -7425340894572112111L, MethodHandles.lookup().lookupClass()).a(175243980010962L);

   public yq() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 100228425174549L;
      long j = i ^ 109411352640863L;
      BlockHitResult blockhitresult = (BlockHitResult)var1;
      boolean flag1 = false;
      int l = xm.a<"m">(-8491209272300817605L, i);
      Comparable comparable1 = lz.l(j).getEyePosition().distanceToSqr(blockhitresult.getLocation());
      blockhitresult = (BlockHitResult)var2;
      Comparable comparable = comparable1;
      boolean flag = (boolean)l;
      flag1 = false;
      l = ComparisonsKt.compareValues(comparable, lz.l(j).getEyePosition().distanceToSqr(blockhitresult.getLocation()));
      if (!flag) {
         int k = xm.a<"m">(-8481465263356709631L, i);
         xm.a<"m">(++k, -8483571553392590000L, i);
      }

      return l;
   }

   public static void l(boolean var0) {
      h = var0;
   }

   public static boolean L() {
      return h;
   }

   public static boolean u() {
      boolean flag = L();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long i = a ^ 87923245215686L;
      if (!xm.a<"m">(3168914525858566888L, i)) {
         xm.a<"m">(true, 3156218120465646982L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
