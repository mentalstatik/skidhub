package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PostPlayerUpdateEvent extends Event {
   @NotNull
   public static final PostPlayerUpdateEvent INSTANCE = new PostPlayerUpdateEvent();

   private PostPlayerUpdateEvent() {
   }
}
