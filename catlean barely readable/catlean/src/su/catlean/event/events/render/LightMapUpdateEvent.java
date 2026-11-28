package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class LightMapUpdateEvent extends Event {
   @NotNull
   public static final LightMapUpdateEvent INSTANCE = new LightMapUpdateEvent();

   private LightMapUpdateEvent() {
   }
}
