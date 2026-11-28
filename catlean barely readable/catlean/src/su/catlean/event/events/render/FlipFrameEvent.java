package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class FlipFrameEvent extends Event {
   @NotNull
   public static final FlipFrameEvent INSTANCE = new FlipFrameEvent();

   private FlipFrameEvent() {
   }
}
