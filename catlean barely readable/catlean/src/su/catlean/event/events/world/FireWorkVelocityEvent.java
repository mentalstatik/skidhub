package su.catlean.event.events.world;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class FireWorkVelocityEvent extends Event {
   @NotNull
   public static final FireWorkVelocityEvent INSTANCE = new FireWorkVelocityEvent();
   @Nullable
   private static Vec3 velocity;

   private FireWorkVelocityEvent() {
   }

   @Nullable
   public final Vec3 getVelocity() {
      return velocity;
   }

   public final void setVelocity(@Nullable Vec3 var1) {
      velocity = var1;
   }

   public final boolean call(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "vec");
      velocity = var1;
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
