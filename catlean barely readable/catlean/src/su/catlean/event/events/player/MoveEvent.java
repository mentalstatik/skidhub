package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class MoveEvent extends Event {
   @NotNull
   public static final MoveEvent INSTANCE = new MoveEvent();
   private static double x;
   private static double y;
   private static double z;

   private MoveEvent() {
   }

   public final double getX() {
      return x;
   }

   public final void setX(double var1) {
      x = var1;
   }

   public final double getY() {
      return y;
   }

   public final void setY(double var1) {
      y = var1;
   }

   public final double getZ() {
      return z;
   }

   public final void setZ(double var1) {
      z = var1;
   }

   public final boolean call(double var1, double var3, double var5) {
      this.setCancelled(false);
      x = var1;
      y = var3;
      z = var5;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
