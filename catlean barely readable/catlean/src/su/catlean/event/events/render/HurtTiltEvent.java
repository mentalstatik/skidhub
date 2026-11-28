package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class HurtTiltEvent extends Event {
   @NotNull
   public static final HurtTiltEvent INSTANCE = new HurtTiltEvent();

   private HurtTiltEvent() {
   }
}
