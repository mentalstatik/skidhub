package su.catlean.event.events.player;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class UpdateSelectedSlotEvent extends Event {
   @NotNull
   public static final UpdateSelectedSlotEvent INSTANCE = new UpdateSelectedSlotEvent();
   private static int slot;

   private UpdateSelectedSlotEvent() {
   }

   public final int getSlot() {
      return slot;
   }

   public final void setSlot(int var1) {
      slot = var1;
   }
}
