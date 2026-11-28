package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class AppendShulkerTooltipEvent extends Event {
   @NotNull
   public static final AppendShulkerTooltipEvent INSTANCE = new AppendShulkerTooltipEvent();

   private AppendShulkerTooltipEvent() {
   }
}
