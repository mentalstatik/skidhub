package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class UsingItemEvent extends Event {
   @NotNull
   public static final UsingItemEvent INSTANCE = new UsingItemEvent();

   private UsingItemEvent() {
   }
}
