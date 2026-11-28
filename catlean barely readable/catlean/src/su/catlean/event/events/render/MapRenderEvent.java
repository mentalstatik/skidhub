package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class MapRenderEvent extends Event {
   @NotNull
   public static final MapRenderEvent INSTANCE = new MapRenderEvent();

   private MapRenderEvent() {
   }
}
