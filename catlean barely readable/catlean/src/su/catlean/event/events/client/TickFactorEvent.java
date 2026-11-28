package su.catlean.event.events.client;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class TickFactorEvent extends Event {
   @NotNull
   public static final TickFactorEvent INSTANCE = new TickFactorEvent();
   private static float factor = 1.0F;

   private TickFactorEvent() {
   }

   public final float getFactor() {
      return factor;
   }

   public final void setFactor(float var1) {
      factor = var1;
   }

   @Override
   public boolean call() {
      factor = 1.0F;
      return super.call();
   }
}
