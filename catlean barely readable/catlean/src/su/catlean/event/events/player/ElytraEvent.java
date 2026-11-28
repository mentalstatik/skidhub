package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public class ElytraEvent extends Event {
   @NotNull
   private Vec3 vec;

   public ElytraEvent() {
      Vec3 vec3 = Vec3.ZERO;
      Intrinsics.checkNotNullExpressionValue(Vec3.ZERO, "ZERO");
      this.vec = vec3;
   }

   @NotNull
   public final Vec3 getVec() {
      return this.vec;
   }

   public final void setVec(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.vec = var1;
   }
}
