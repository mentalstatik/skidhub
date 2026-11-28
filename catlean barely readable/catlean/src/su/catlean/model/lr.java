package su.catlean.model;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;

public final class lr implements Comparator {
   public lr() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      Enum oenum = (Enum)var1;
      boolean flag = false;
      Comparable comparable1 = oenum.name().length();
      oenum = (Enum)var2;
      Comparable comparable = comparable1;
      flag = false;
      return ComparisonsKt.compareValues(comparable, oenum.name().length());
   }
}
