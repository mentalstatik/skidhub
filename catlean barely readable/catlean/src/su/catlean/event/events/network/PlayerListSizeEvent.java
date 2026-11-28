package su.catlean.event.events.network;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PlayerListSizeEvent extends Event {
   @NotNull
   public static final PlayerListSizeEvent INSTANCE = new PlayerListSizeEvent();

   private PlayerListSizeEvent() {
   }
}
