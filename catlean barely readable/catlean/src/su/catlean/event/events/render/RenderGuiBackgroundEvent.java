package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class RenderGuiBackgroundEvent extends Event {
   @NotNull
   public static final RenderGuiBackgroundEvent INSTANCE = new RenderGuiBackgroundEvent();

   private RenderGuiBackgroundEvent() {
   }
}
