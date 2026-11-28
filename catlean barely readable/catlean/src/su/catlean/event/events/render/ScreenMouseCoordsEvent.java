package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class ScreenMouseCoordsEvent extends Event {
   @NotNull
   public static final ScreenMouseCoordsEvent INSTANCE = new ScreenMouseCoordsEvent();
   private static int x;
   private static int y;

   private ScreenMouseCoordsEvent() {
   }

   public final int getX() {
      return x;
   }

   public final void setX(int var1) {
      x = var1;
   }

   public final int getY() {
      return y;
   }

   public final void setY(int var1) {
      y = var1;
   }

   public final boolean call(int var1, int var2) {
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      x = var1;
      y = var2;
      return this.getCancelled();
   }
}
