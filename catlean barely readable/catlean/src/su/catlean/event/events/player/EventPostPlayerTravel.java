package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class EventPostPlayerTravel extends Event {
   @NotNull
   public static final EventPostPlayerTravel INSTANCE = new EventPostPlayerTravel();

   private EventPostPlayerTravel() {
   }
}
