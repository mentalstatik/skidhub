package su.catlean.world;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.Entity;

public final class tl implements Comparator {
   private static final long a = xf.a(-3193767968960530113L, -1426663278010571282L, MethodHandles.lookup().lookupClass()).a(73463950422033L);

   public tl() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 20288460727408L;
      long j = i ^ 35377775726428L;
      AbstractClientPlayer abstractclientplayer = (AbstractClientPlayer)var1;
      boolean flag = false;
      Comparable comparable1 = lz.l(j).distanceTo((Entity)abstractclientplayer);
      abstractclientplayer = (AbstractClientPlayer)var2;
      Comparable comparable = comparable1;
      flag = false;
      return ComparisonsKt.compareValues(comparable, lz.l(j).distanceTo((Entity)abstractclientplayer));
   }
}
