package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class LookRenderEvent extends Event {
   @NotNull
   public static final LookRenderEvent INSTANCE = new LookRenderEvent();
   private static float yaw;
   private static float pitch;
   private static float bodyYaw;

   private LookRenderEvent() {
   }

   public final float getYaw() {
      return yaw;
   }

   public final void setYaw(float var1) {
      yaw = var1;
   }

   public final float getPitch() {
      return pitch;
   }

   public final void setPitch(float var1) {
      pitch = var1;
   }

   public final float getBodyYaw() {
      return bodyYaw;
   }

   public final void setBodyYaw(float var1) {
      bodyYaw = var1;
   }

   public final boolean call(float var1, float var2, float var3) {
      this.setCancelled(false);
      yaw = var1;
      pitch = var2;
      bodyYaw = var3;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
