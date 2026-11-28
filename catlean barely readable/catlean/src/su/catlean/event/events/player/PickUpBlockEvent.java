package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PickUpBlockEvent extends Event {
   @NotNull
   public static final PickUpBlockEvent INSTANCE = new PickUpBlockEvent();

   private PickUpBlockEvent() {
   }
}
