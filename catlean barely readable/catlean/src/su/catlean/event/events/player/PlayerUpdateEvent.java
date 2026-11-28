package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PlayerUpdateEvent extends Event {
   @NotNull
   public static final PlayerUpdateEvent INSTANCE = new PlayerUpdateEvent();

   private PlayerUpdateEvent() {
   }
}
