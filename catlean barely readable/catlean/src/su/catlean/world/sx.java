package su.catlean.world;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public final class sx implements Comparator {
   private static String[] K;
   private static final long a = xf.a(-2289053395231054565L, -8119429744799369703L, MethodHandles.lookup().lookupClass()).a(31046886504129L);

   public sx() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 33821369331883L;
      long j = i ^ 121991415599553L;
      long k = i ^ 24440011741101L;
      Entity entity = (Entity)var1;
      String[] astring1 = xm.a<"m">(7395837477595801888L, i);
      boolean flag = false;
      String[] astring = astring1;
      Vec3 vec3 = lz.l(j).getEyePosition();
      AutoShear rn = rn.e;
      Intrinsics.checkNotNull(entity);
      Comparable comparable1 = vec3.distanceToSqr(rn.h(entity, k));
      entity = (Entity)var2;
      Comparable comparable = comparable1;
      flag = false;
      Vec3 vec31 = lz.l(j).getEyePosition();
      rn = rn.e;
      Intrinsics.checkNotNull(entity);
      int i1 = ComparisonsKt.compareValues(comparable, vec31.distanceToSqr(rn.h(entity, k)));
      if (astring != null) {
         int l = xm.a<"m">(7410045600260823455L, i);
         xm.a<"m">(++l, 7411308634688057294L, i);
      }

      return i1;
   }

   public static void s(String[] var0) {
      K = var0;
   }

   public static String[] i() {
      return K;
   }

   static {
      long i = a ^ 26702248686513L;
      if (xm.a<"m">(2718289113653848634L, i) != null) {
         xm.a<"m">(new String[4], 2669720683196050036L, i);
      }
   }
}
