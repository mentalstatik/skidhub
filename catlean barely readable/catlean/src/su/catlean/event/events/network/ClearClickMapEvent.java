package su.catlean.event.events.network;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class ClearClickMapEvent extends Event {
   @NotNull
   public static final ClearClickMapEvent INSTANCE = new ClearClickMapEvent();

   private ClearClickMapEvent() {
   }
}
