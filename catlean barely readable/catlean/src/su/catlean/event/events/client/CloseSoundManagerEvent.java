package su.catlean.event.events.client;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class CloseSoundManagerEvent extends Event {
   @NotNull
   public static final CloseSoundManagerEvent INSTANCE = new CloseSoundManagerEvent();

   private CloseSoundManagerEvent() {
   }
}
