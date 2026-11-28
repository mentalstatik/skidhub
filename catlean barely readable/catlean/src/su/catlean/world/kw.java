package su.catlean.world;

import java.lang.invoke.MethodHandles;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;

public final class kw implements Comparator {
   private static final long a = xf.a(988688427625161818L, -9002708161575551010L, MethodHandles.lookup().lookupClass()).a(158915162051469L);

   public kw() {
   }

   @Override
   public final int compare(Object var1, Object var2) {
      long i = a ^ 17635938964531L;
      long j = i ^ 64409537972147L;
      long k = i ^ 72970276454879L;
      int j1 = xm.a<"m">(-1097816048320027399L, i);
      AbstractClientPlayer abstractclientplayer = (AbstractClientPlayer)var2;
      int l = j1;
      boolean flag = false;
      Vec3 vec3 = e6.i.h((Entity)lz.l(j), k);
      HUD e6 = e6.i;
      Intrinsics.checkNotNull(abstractclientplayer);
      Comparable comparable1 = vec3.distanceToSqr(e6.h((Entity)abstractclientplayer, k));
      abstractclientplayer = (AbstractClientPlayer)var1;
      Comparable comparable = comparable1;
      flag = false;
      Vec3 vec31 = e6.i.h((Entity)lz.l(j), k);
      e6 = e6.i;
      Intrinsics.checkNotNull(abstractclientplayer);
      j1 = ComparisonsKt.compareValues(comparable, vec31.distanceToSqr(e6.h((Entity)abstractclientplayer, k)));
      if (l == 0) {
         int i1 = xm.a<"m">(-1126951452438149561L, i);
         xm.a<"m">(++i1, -1105610032814065220L, i);
      }

      return j1;
   }
}
