package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class FallFlyingEvent extends Event {
   @NotNull
   public static final FallFlyingEvent INSTANCE = new FallFlyingEvent();
   private static boolean value;

   private FallFlyingEvent() {
   }

   public final boolean getValue() {
      return value;
   }

   public final void setValue(boolean var1) {
      value = var1;
   }

   public final boolean call(boolean var1) {
      this.setCancelled(false);
      value = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
