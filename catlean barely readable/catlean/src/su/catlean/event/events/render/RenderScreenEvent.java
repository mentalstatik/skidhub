package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class RenderScreenEvent extends Event {
   @NotNull
   public static final RenderScreenEvent INSTANCE = new RenderScreenEvent();
   private static GuiGraphicsExtractor context;
   private static int mouseX;
   private static int mouseY;
   private static float delta;

   private RenderScreenEvent() {
   }

   @NotNull
   public final GuiGraphicsExtractor getContext() {
      if (context != null) {
         return context;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("context");
         return null;
      }
   }

   public final int getMouseX() {
      return mouseX;
   }

   public final int getMouseY() {
      return mouseY;
   }

   public final float getDelta() {
      return delta;
   }

   public final boolean call(@NotNull GuiGraphicsExtractor var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      return this.call(var1, 0, 0, 0.0F);
   }

   public final boolean call(@NotNull GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this.setCancelled(false);
      context = var1;
      mouseX = var2;
      mouseY = var3;
      delta = var4;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
