package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class SwingDurationEvent extends Event {
   @NotNull
   public static final SwingDurationEvent INSTANCE = new SwingDurationEvent();
   private static int value = 12;

   private SwingDurationEvent() {
   }

   public final int getValue() {
      return value;
   }

   public final void setValue(int var1) {
      value = var1;
   }
}
