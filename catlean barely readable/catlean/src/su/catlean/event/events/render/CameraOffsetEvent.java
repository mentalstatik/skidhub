package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class CameraOffsetEvent extends Event {
   @NotNull
   public static final CameraOffsetEvent INSTANCE = new CameraOffsetEvent();
   private static float offset;

   private CameraOffsetEvent() {
   }

   public final float getOffset() {
      return offset;
   }

   public final void setOffset(float var1) {
      offset = var1;
   }
}
