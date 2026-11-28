package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class CrosshairRenderEvent extends Event {
   @NotNull
   public static final CrosshairRenderEvent INSTANCE = new CrosshairRenderEvent();

   private CrosshairRenderEvent() {
   }
}
