package su.catlean.event.events.client;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PostTickEvent extends Event {
   @NotNull
   public static final PostTickEvent INSTANCE = new PostTickEvent();

   private PostTickEvent() {
   }
}
