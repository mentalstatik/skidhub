package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class ItemUseEvent extends Event {
   @NotNull
   public static final ItemUseEvent INSTANCE = new ItemUseEvent();

   private ItemUseEvent() {
   }
}
