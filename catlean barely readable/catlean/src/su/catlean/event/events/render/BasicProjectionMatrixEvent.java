package su.catlean.event.events.render;

import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class BasicProjectionMatrixEvent extends Event {
   @NotNull
   public static final BasicProjectionMatrixEvent INSTANCE = new BasicProjectionMatrixEvent();
   private static float ratio = 1.0F;
   private static float zoom = 1.0F;
   private static float zoomX = 1.0F;
   private static float zoomY = 1.0F;
   private static float fov = 1.0F;

   private BasicProjectionMatrixEvent() {
   }

   public final float getRatio() {
      return ratio;
   }

   public final void setRatio(float var1) {
      ratio = var1;
   }

   public final float getZoom() {
      return zoom;
   }

   public final void setZoom(float var1) {
      zoom = var1;
   }

   public final float getZoomX() {
      return zoomX;
   }

   public final void setZoomX(float var1) {
      zoomX = var1;
   }

   public final float getZoomY() {
      return zoomY;
   }

   public final void setZoomY(float var1) {
      zoomY = var1;
   }

   public final float getFov() {
      return fov;
   }

   public final void setFov(float var1) {
      fov = var1;
   }
}
