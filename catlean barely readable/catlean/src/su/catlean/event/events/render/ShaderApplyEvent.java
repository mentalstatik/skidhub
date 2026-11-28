package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class ShaderApplyEvent extends Event {
   @NotNull
   public static final ShaderApplyEvent INSTANCE = new ShaderApplyEvent();

   private ShaderApplyEvent() {
   }
}
