package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class RenderUnderwaterOverlayEvent extends Event {
   @NotNull
   public static final RenderUnderwaterOverlayEvent INSTANCE = new RenderUnderwaterOverlayEvent();

   private RenderUnderwaterOverlayEvent() {
   }
}
