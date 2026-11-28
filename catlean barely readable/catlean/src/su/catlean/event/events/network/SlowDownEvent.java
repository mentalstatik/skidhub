package su.catlean.event.events.network;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class SlowDownEvent extends Event {
   @NotNull
   public static final SlowDownEvent INSTANCE = new SlowDownEvent();

   private SlowDownEvent() {
   }
}
