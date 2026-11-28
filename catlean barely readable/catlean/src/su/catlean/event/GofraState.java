package su.catlean.event;

import org.jetbrains.annotations.NotNull;

public final class GofraState {
   @NotNull
   public static final GofraState INSTANCE = new GofraState();
   private static boolean modifyBuffer;
   private static boolean modifyCollisions;
   private static boolean shouldRender;
   private static boolean stopSwapBuffers;
   private static boolean xray;

   private GofraState() {
   }

   public final boolean getModifyBuffer() {
      return modifyBuffer;
   }

   public final void setModifyBuffer(boolean var1) {
      modifyBuffer = var1;
   }

   public final boolean getModifyCollisions() {
      return modifyCollisions;
   }

   public final void setModifyCollisions(boolean var1) {
      modifyCollisions = var1;
   }

   public final boolean getShouldRender() {
      return shouldRender;
   }

   public final void setShouldRender(boolean var1) {
      shouldRender = var1;
   }

   public final boolean getStopSwapBuffers() {
      return stopSwapBuffers;
   }

   public final void setStopSwapBuffers(boolean var1) {
      stopSwapBuffers = var1;
   }

   public final boolean getXray() {
      return xray;
   }

   public final void setXray(boolean var1) {
      xray = var1;
   }
}
