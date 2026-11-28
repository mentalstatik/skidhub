package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class Render2DEvent extends Event {
   @NotNull
   public static final Render2DEvent INSTANCE = new Render2DEvent();
   private static GuiGraphicsExtractor context;

   private Render2DEvent() {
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

   public final boolean call(@NotNull GuiGraphicsExtractor var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      this.setCancelled(false);
      context = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
