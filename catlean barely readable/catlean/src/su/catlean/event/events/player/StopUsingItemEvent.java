package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class StopUsingItemEvent extends Event {
   @NotNull
   public static final StopUsingItemEvent INSTANCE = new StopUsingItemEvent();

   private StopUsingItemEvent() {
   }
}
