package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class InsertStackEvent extends Event {
   @NotNull
   public static final InsertStackEvent INSTANCE = new InsertStackEvent();
   @NotNull
   private static ItemStack stack;

   private InsertStackEvent() {
   }

   @NotNull
   public final ItemStack getStack() {
      return stack;
   }

   public final void setStack(@NotNull ItemStack var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      stack = var1;
   }

   static {
      ItemStack itemstack = ItemStack.EMPTY;
      Intrinsics.checkNotNullExpressionValue(ItemStack.EMPTY, "EMPTY");
      stack = itemstack;
   }
}
