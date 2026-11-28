package su.catlean.game;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.world.phys.BlockHitResult;

public final class x implements Comparator {
   private static String[] K;
   private static final long a = xf.a(-6143968933737183948L, -2299082386188206070L, MethodHandles.lookup().lookupClass()).a(183798878721560L);

   public x() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 31459594205784L;
      long j = i ^ 105468605812657L;
      BlockHitResult blockhitresult = (BlockHitResult)var1;
      boolean flag = false;
      String[] astring1 = xm.a<"m">(-5134723900471394473L, i);
      Comparable comparable1 = lz.l(j).getEyePosition().distanceToSqr(blockhitresult.getLocation());
      blockhitresult = (BlockHitResult)var2;
      Comparable comparable = comparable1;
      flag = false;
      String[] astring = astring1;
      int l = ComparisonsKt.compareValues(comparable, lz.l(j).getEyePosition().distanceToSqr(blockhitresult.getLocation()));
      if (astring == null) {
         int k = xm.a<"m">(-5161645348682658235L, i);
         xm.a<"m">(++k, -5140171845384064578L, i);
      }

      return l;
   }

   public static void p(String[] var0) {
      K = var0;
   }

   public static String[] c() {
      return K;
   }

   static {
      long i = a ^ 105546837990541L;
      if (xm.a<"m">(6802837539734903170L, i) == null) {
         xm.a<"m">(new String[5], 6796093419325580486L, i);
      }
   }
}
