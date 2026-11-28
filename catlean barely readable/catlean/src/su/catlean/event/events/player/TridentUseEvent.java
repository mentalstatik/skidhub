package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class TridentUseEvent extends Event {
   @NotNull
   public static final TridentUseEvent INSTANCE = new TridentUseEvent();

   private TridentUseEvent() {
   }
}
