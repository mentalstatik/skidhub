package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class ShowFloatingItemEvent extends Event {
   @NotNull
   public static final ShowFloatingItemEvent INSTANCE = new ShowFloatingItemEvent();
   public static ItemStack item;

   private ShowFloatingItemEvent() {
   }

   @NotNull
   public final ItemStack getItem() {
      if (item != null) {
         return item;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("item");
         return null;
      }
   }

   public final void setItem(@NotNull ItemStack var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      item = var1;
   }

   public final boolean call(@NotNull ItemStack var1) {
      Intrinsics.checkNotNullParameter(var1, "item");
      this.setCancelled(false);
      this.setItem(var1);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
