package su.catlean.event.events.client;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class TickEvent extends Event {
   @NotNull
   public static final TickEvent INSTANCE = new TickEvent();

   private TickEvent() {
   }
}
