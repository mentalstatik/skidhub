package su.catlean.world;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.world.level.block.Block;

public final class mw implements Comparator {
   public mw() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      Block block = (Block)var1;
      boolean flag = false;
      Comparable comparable1 = block.getName().getString();
      block = (Block)var2;
      Comparable comparable = comparable1;
      flag = false;
      return ComparisonsKt.compareValues(comparable, block.getName().getString());
   }
}
