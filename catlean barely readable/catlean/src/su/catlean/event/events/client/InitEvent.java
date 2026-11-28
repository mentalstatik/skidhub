package su.catlean.event.events.client;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class InitEvent extends Event {
   @NotNull
   public static final InitEvent INSTANCE = new InitEvent();

   private InitEvent() {
   }
}
