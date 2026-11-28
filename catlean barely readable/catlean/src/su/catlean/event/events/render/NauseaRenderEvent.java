package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class NauseaRenderEvent extends Event {
   @NotNull
   public static final NauseaRenderEvent INSTANCE = new NauseaRenderEvent();

   private NauseaRenderEvent() {
   }
}
