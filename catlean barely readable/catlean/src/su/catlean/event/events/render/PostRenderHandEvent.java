package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class PostRenderHandEvent extends Event {
   @NotNull
   public static final PostRenderHandEvent INSTANCE = new PostRenderHandEvent();

   private PostRenderHandEvent() {
   }
}
