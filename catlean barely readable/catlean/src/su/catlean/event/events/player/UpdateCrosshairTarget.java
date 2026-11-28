package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class UpdateCrosshairTarget extends Event {
   @NotNull
   public static final UpdateCrosshairTarget INSTANCE = new UpdateCrosshairTarget();

   private UpdateCrosshairTarget() {
   }
}
