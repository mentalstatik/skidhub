package su.catlean.game;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.world.phys.Vec3;

public final class v2 implements Comparator {
   final Vec3 r;

   public v2(Vec3 var1) {
      this.r = var1;
   }

   @Override
   public final int compare(Object var1, Object var2) {
      Vec3 vec3 = (Vec3)var1;
      boolean flag = false;
      Comparable comparable1 = this.r.distanceTo(vec3);
      vec3 = (Vec3)var2;
      Comparable comparable = comparable1;
      flag = false;
      return ComparisonsKt.compareValues(comparable, this.r.distanceTo(vec3));
   }
}
