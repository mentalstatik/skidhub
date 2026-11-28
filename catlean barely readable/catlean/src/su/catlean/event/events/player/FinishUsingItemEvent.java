package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class FinishUsingItemEvent extends Event {
   @NotNull
   public static final FinishUsingItemEvent INSTANCE = new FinishUsingItemEvent();
   @Nullable
   private static ItemStack item;

   private FinishUsingItemEvent() {
   }

   @Nullable
   public final ItemStack getItem() {
      return item;
   }

   public final void setItem(@Nullable ItemStack var1) {
      item = var1;
   }

   public final boolean call(@NotNull ItemStack var1) {
      Intrinsics.checkNotNullParameter(var1, "item");
      this.setCancelled(false);
      item = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
