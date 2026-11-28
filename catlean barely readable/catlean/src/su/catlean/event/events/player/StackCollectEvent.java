package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class StackCollectEvent extends Event {
   @NotNull
   public static final StackCollectEvent INSTANCE = new StackCollectEvent();
   @NotNull
   private static ItemStack itemStack;

   private StackCollectEvent() {
   }

   @NotNull
   public final ItemStack getItemStack() {
      return itemStack;
   }

   public final void setItemStack(@NotNull ItemStack var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      itemStack = var1;
   }

   static {
      ItemStack itemstack = Items.DIRT.getDefaultInstance();
      Intrinsics.checkNotNullExpressionValue(itemstack, "getDefaultInstance(...)");
      itemStack = itemstack;
   }
}
