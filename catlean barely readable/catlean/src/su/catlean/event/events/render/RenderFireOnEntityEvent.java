package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class RenderFireOnEntityEvent extends Event {
   @NotNull
   public static final RenderFireOnEntityEvent INSTANCE = new RenderFireOnEntityEvent();

   private RenderFireOnEntityEvent() {
   }
}
