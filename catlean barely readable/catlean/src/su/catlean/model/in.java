package su.catlean.model;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class in implements Comparator {
   public in() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      String s = (String)var1;
      boolean flag = false;
      Comparable comparable1 = s;
      s = (String)var2;
      Comparable comparable = comparable1;
      flag = false;
      return ComparisonsKt.compareValues(comparable, s);
   }
}
