package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.InteractionHand;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class PreInteractItemEvent extends Event {
   @NotNull
   public static final PreInteractItemEvent INSTANCE = new PreInteractItemEvent();
   @NotNull
   private static InteractionHand hand = InteractionHand.MAIN_HAND;

   private PreInteractItemEvent() {
   }

   @NotNull
   public final InteractionHand getHand() {
      return hand;
   }

   public final void setHand(@NotNull InteractionHand var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      hand = var1;
   }

   public final boolean call(@NotNull InteractionHand var1) {
      Intrinsics.checkNotNullParameter(var1, "hand");
      hand = var1;
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
