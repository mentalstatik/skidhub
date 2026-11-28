package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PostInteractItemEvent extends Event {
   @NotNull
   public static final PostInteractItemEvent INSTANCE = new PostInteractItemEvent();

   private PostInteractItemEvent() {
   }
}
