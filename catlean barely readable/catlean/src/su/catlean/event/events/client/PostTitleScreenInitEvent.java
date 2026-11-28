package su.catlean.event.events.client;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PostTitleScreenInitEvent extends Event {
   @NotNull
   public static final PostTitleScreenInitEvent INSTANCE = new PostTitleScreenInitEvent();

   private PostTitleScreenInitEvent() {
   }
}
