package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class JumpEvent extends Event {
   @NotNull
   public static final JumpEvent INSTANCE = new JumpEvent();
   private static float yaw;
   private static float y;
   private static float xz;

   private JumpEvent() {
   }

   public final float getYaw() {
      return yaw;
   }

   public final void setYaw(float var1) {
      yaw = var1;
   }

   public final float getY() {
      return y;
   }

   public final void setY(float var1) {
      y = var1;
   }

   public final float getXz() {
      return xz;
   }

   public final void setXz(float var1) {
      xz = var1;
   }

   public final boolean call(float var1, float var2, float var3) {
      this.setCancelled(false);
      yaw = var1;
      y = var2;
      xz = var3;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
