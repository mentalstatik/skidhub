package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class EntityAlphaEvent extends Event {
   @NotNull
   public static final EntityAlphaEvent INSTANCE = new EntityAlphaEvent();
   @NotNull
   private static Vec3 pos;
   private static float alpha = 1.0F;

   private EntityAlphaEvent() {
   }

   @NotNull
   public final Vec3 getPos() {
      return pos;
   }

   public final void setPos(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      pos = var1;
   }

   public final float getAlpha() {
      return alpha;
   }

   public final void setAlpha(float var1) {
      alpha = var1;
   }

   public final boolean call(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "pos");
      pos = var1;
      alpha = 1.0F;
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      Vec3 vec3 = Vec3.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, "ZERO");
      pos = vec3;
   }
}
