package su.catlean.event.events.render;

import com.mojang.blaze3d.vertex.PoseStack;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class EntitiesRenderEvent extends Event {
   @NotNull
   public static final EntitiesRenderEvent INSTANCE = new EntitiesRenderEvent();
   private static PoseStack stack;

   private EntitiesRenderEvent() {
   }

   @NotNull
   public final PoseStack getStack() {
      if (stack != null) {
         return stack;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("stack");
         return null;
      }
   }

   public final boolean call(@NotNull PoseStack var1) {
      Intrinsics.checkNotNullParameter(var1, "stack");
      this.setCancelled(false);
      stack = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
