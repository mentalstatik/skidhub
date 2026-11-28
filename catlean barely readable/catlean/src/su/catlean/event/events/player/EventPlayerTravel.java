package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class EventPlayerTravel extends Event {
   @NotNull
   public static final EventPlayerTravel INSTANCE = new EventPlayerTravel();

   private EventPlayerTravel() {
   }
}
