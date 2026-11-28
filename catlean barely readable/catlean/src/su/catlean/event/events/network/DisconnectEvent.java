package su.catlean.event.events.network;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class DisconnectEvent extends Event {
   @NotNull
   public static final DisconnectEvent INSTANCE = new DisconnectEvent();

   private DisconnectEvent() {
   }
}
