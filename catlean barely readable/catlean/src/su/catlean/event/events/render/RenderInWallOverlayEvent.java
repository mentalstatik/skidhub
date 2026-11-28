package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class RenderInWallOverlayEvent extends Event {
   @NotNull
   public static final RenderInWallOverlayEvent INSTANCE = new RenderInWallOverlayEvent();

   private RenderInWallOverlayEvent() {
   }
}
