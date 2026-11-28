package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class ReachStateEvent extends Event {
   @NotNull
   public static final ReachStateEvent INSTANCE = new ReachStateEvent();
   private static float blockRange;
   private static float entityRange;

   private ReachStateEvent() {
   }

   public final float getBlockRange() {
      return blockRange;
   }

   public final void setBlockRange(float var1) {
      blockRange = var1;
   }

   public final float getEntityRange() {
      return entityRange;
   }

   public final void setEntityRange(float var1) {
      entityRange = var1;
   }
}
