package su.catlean.event.events.network;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PlayerTickMoveEvent extends Event {
   @NotNull
   public static final PlayerTickMoveEvent INSTANCE = new PlayerTickMoveEvent();

   private PlayerTickMoveEvent() {
   }
}
