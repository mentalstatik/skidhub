package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class RenderNameTagEvent extends Event {
   @NotNull
   public static final RenderNameTagEvent INSTANCE = new RenderNameTagEvent();
   public static EntityRenderState state;

   private RenderNameTagEvent() {
   }

   @NotNull
   public final EntityRenderState getState() {
      if (state != null) {
         return state;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("state");
         return null;
      }
   }

   public final void setState(@NotNull EntityRenderState var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      state = var1;
   }

   public final boolean call(@NotNull EntityRenderState var1) {
      Intrinsics.checkNotNullParameter(var1, "state");
      this.setState(var1);
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
