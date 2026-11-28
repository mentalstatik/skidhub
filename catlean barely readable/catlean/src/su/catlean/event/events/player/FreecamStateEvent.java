package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class FreecamStateEvent extends Event {
   @NotNull
   public static final FreecamStateEvent INSTANCE = new FreecamStateEvent();
   private static double x;
   private static double y;
   private static double z;
   private static float yaw;
   private static float pitch;

   private FreecamStateEvent() {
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

   public final float getYaw() {
      return yaw;
   }

   public final void setYaw(float var1) {
      yaw = var1;
   }

   public final float getPitch() {
      return pitch;
   }

   public final void setPitch(float var1) {
      pitch = var1;
   }
}
