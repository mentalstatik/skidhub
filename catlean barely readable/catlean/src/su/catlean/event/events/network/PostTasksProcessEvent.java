package su.catlean.event.events.network;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PostTasksProcessEvent extends Event {
   @NotNull
   public static final PostTasksProcessEvent INSTANCE = new PostTasksProcessEvent();

   private PostTasksProcessEvent() {
   }
}
