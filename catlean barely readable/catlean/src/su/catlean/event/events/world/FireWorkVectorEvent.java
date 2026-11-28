package su.catlean.event.events.world;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class FireWorkVectorEvent extends Event {
   @NotNull
   public static final FireWorkVectorEvent INSTANCE = new FireWorkVectorEvent();
   public static Vec3 vector;

   private FireWorkVectorEvent() {
   }

   @NotNull
   public final Vec3 getVector() {
      if (vector != null) {
         return vector;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("vector");
         return null;
      }
   }

   public final void setVector(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      vector = var1;
   }

   public final boolean call(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "vec");
      this.setVector(var1);
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
