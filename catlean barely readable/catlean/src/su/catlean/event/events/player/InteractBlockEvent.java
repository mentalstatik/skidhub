package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class InteractBlockEvent extends Event {
   @NotNull
   public static final InteractBlockEvent INSTANCE = new InteractBlockEvent();
   public static InteractionHand hand;
   public static BlockHitResult hitResult;

   private InteractBlockEvent() {
   }

   @NotNull
   public final InteractionHand getHand() {
      if (hand != null) {
         return hand;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("hand");
         return null;
      }
   }

   public final void setHand(@NotNull InteractionHand var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      hand = var1;
   }

   @NotNull
   public final BlockHitResult getHitResult() {
      if (hitResult != null) {
         return hitResult;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("hitResult");
         return null;
      }
   }

   public final void setHitResult(@NotNull BlockHitResult var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      hitResult = var1;
   }

   public final boolean call(@NotNull InteractionHand var1, @NotNull BlockHitResult var2) {
      Intrinsics.checkNotNullParameter(var1, "hand");
      Intrinsics.checkNotNullParameter(var2, "hitResult");
      this.setHand(var1);
      this.setHitResult(var2);
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
