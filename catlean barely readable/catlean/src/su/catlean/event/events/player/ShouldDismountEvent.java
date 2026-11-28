package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class ShouldDismountEvent extends Event {
   @NotNull
   public static final ShouldDismountEvent INSTANCE = new ShouldDismountEvent();

   private ShouldDismountEvent() {
   }
}
