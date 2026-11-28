package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class HotBarRenderEventPost extends Event {
   @NotNull
   public static final HotBarRenderEventPost INSTANCE = new HotBarRenderEventPost();

   private HotBarRenderEventPost() {
   }
}
