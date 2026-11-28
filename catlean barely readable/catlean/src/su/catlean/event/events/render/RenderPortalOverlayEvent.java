package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class RenderPortalOverlayEvent extends Event {
   @NotNull
   public static final RenderPortalOverlayEvent INSTANCE = new RenderPortalOverlayEvent();

   private RenderPortalOverlayEvent() {
   }
}
