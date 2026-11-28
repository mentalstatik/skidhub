package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class RenderVignetteOverlayEvent extends Event {
   @NotNull
   public static final RenderVignetteOverlayEvent INSTANCE = new RenderVignetteOverlayEvent();

   private RenderVignetteOverlayEvent() {
   }
}
