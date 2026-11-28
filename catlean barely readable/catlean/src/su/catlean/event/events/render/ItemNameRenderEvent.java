package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class ItemNameRenderEvent extends Event {
   @NotNull
   public static final ItemNameRenderEvent INSTANCE = new ItemNameRenderEvent();

   private ItemNameRenderEvent() {
   }
}
