package su.catlean.model;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class q_ implements Comparator {
   public q_() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      Setting hs = (Setting)var1;
      boolean flag = false;
      Comparable comparable1 = hs.d().length();
      hs = (Setting)var2;
      Comparable comparable = comparable1;
      flag = false;
      return ComparisonsKt.compareValues(comparable, hs.d().length());
   }
}
