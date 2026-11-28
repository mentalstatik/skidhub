package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class FixVelocityEvent extends Event {
   @NotNull
   public static final FixVelocityEvent INSTANCE = new FixVelocityEvent();
   @NotNull
   private static Vec3 movementInput = new Vec3(0.0, 0.0, 0.0);
   private static float speed;
   private static float yaw;
   @NotNull
   private static Vec3 velocity = new Vec3(0.0, 0.0, 0.0);

   private FixVelocityEvent() {
   }

   @NotNull
   public final Vec3 getMovementInput() {
      return movementInput;
   }

   public final void setMovementInput(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      movementInput = var1;
   }

   public final float getSpeed() {
      return speed;
   }

   public final void setSpeed(float var1) {
      speed = var1;
   }

   public final float getYaw() {
      return yaw;
   }

   public final void setYaw(float var1) {
      yaw = var1;
   }

   @NotNull
   public final Vec3 getVelocity() {
      return velocity;
   }

   public final void setVelocity(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      velocity = var1;
   }

   public final boolean call(@NotNull Vec3 var1, float var2, float var3) {
      Intrinsics.checkNotNullParameter(var1, "movementInput");
      this.setCancelled(false);
      movementInput = var1;
      speed = var2;
      yaw = var3;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
