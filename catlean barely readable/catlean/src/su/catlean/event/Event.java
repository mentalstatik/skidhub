package su.catlean.event;

import su.catlean.event.bus.Gofra;

public abstract class Event {
   private boolean cancelled;

   public Event() {
   }

   public final boolean getCancelled() {
      return this.cancelled;
   }

   public final void setCancelled(boolean var1) {
      this.cancelled = var1;
   }

   public final void cancel() {
      this.cancelled = true;
   }

   public boolean call() {
      this.cancelled = false;
      Gofra.INSTANCE.drain(this);
      return this.cancelled;
   }
}
