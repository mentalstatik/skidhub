package su.catlean.world;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

public final class ok implements Comparator {
   final Player y;
   private static boolean n;
   private static final long a = xf.a(-9019790110376892390L, 4261964235557764955L, MethodHandles.lookup().lookupClass()).a(261458462824230L);

   public ok(Player var1) {
      this.y = var1;
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 65735534613294L;
      int j = (int)((i ^ 105012096312496L) >>> 32);
      int k = (int)((i ^ 105012096312496L) << 32 >>> 32);
      BlockPos blockpos = (BlockPos)var1;
      int i1 = xm.a<"m">(3750549522121479987L, i);
      boolean flag1 = false;
      Comparable comparable1 = this.y.getEyePosition().distanceTo(n0.V(j, blockpos, k));
      blockpos = (BlockPos)var2;
      Comparable comparable = comparable1;
      flag1 = false;
      boolean flag = (boolean)i1;
      i1 = ComparisonsKt.compareValues(comparable, this.y.getEyePosition().distanceTo(n0.V(j, blockpos, k)));
      if (!flag) {
         int l = xm.a<"m">(3809416172607130519L, i);
         xm.a<"m">(++l, 3806182744669797830L, i);
      }

      return i1;
   }

   public static void r(boolean var0) {
      n = var0;
   }

   public static boolean A() {
      return n;
   }

   public static boolean j() {
      boolean flag = A();

      try {
         return !flag;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long i = a ^ 59812592373247L;
      if (xm.a<"m">(-1522550309217309232L, i)) {
         xm.a<"m">(true, -1572036450505777111L, i);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
