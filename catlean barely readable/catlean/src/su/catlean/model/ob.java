package su.catlean.model;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

public final class ob implements Comparator {
   private static final long a = xf.a(-6861832818787476277L, -6622529006077901166L, MethodHandles.lookup().lookupClass()).a(109474551771049L);

   public ob() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 38034198232894L;
      long j = i ^ 21734839162262L;
      qc qc = (qc)var1;
      boolean flag = false;
      su su = su.r;
      Intrinsics.checkNotNull(qc);
      Comparable comparable1 = su.B(j, su, qc);
      qc = (qc)var2;
      Comparable comparable = comparable1;
      flag = false;
      su = su.r;
      Intrinsics.checkNotNull(qc);
      return ComparisonsKt.compareValues(comparable, su.B(j, su, qc));
   }
}
