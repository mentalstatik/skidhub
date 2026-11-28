package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.culling.Frustum;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class FrustrumEvent extends Event {
   @NotNull
   public static final FrustrumEvent INSTANCE = new FrustrumEvent();
   public static Frustum frustrum;

   private FrustrumEvent() {
   }

   @NotNull
   public final Frustum getFrustrum() {
      if (frustrum != null) {
         return frustrum;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("frustrum");
         return null;
      }
   }

   public final void setFrustrum(@NotNull Frustum var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      frustrum = var1;
   }
}
