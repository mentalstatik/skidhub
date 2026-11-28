package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class RenderFireOverlayEvent extends Event {
   @NotNull
   public static final RenderFireOverlayEvent INSTANCE = new RenderFireOverlayEvent();

   private RenderFireOverlayEvent() {
   }
}
