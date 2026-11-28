package su.catlean.event.events.world;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class UpdateBlockBreakingProgressEvent extends Event {
   @NotNull
   public static final UpdateBlockBreakingProgressEvent INSTANCE = new UpdateBlockBreakingProgressEvent();

   private UpdateBlockBreakingProgressEvent() {
   }
}
