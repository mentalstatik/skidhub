package su.catlean.event.events.render;

import com.mojang.blaze3d.vertex.PoseStack;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class HandModifyEvent extends Event {
   @NotNull
   public static final HandModifyEvent INSTANCE = new HandModifyEvent();
   @NotNull
   private static InteractionHand hand = InteractionHand.MAIN_HAND;
   @NotNull
   private static PoseStack stack = new PoseStack();
   @NotNull
   private static ItemStack item;
   private static boolean eating;

   private HandModifyEvent() {
   }

   @NotNull
   public final InteractionHand getHand() {
      return hand;
   }

   public final void setHand(@NotNull InteractionHand var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      hand = var1;
   }

   @NotNull
   public final PoseStack getStack() {
      return stack;
   }

   public final void setStack(@NotNull PoseStack var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      stack = var1;
   }

   @NotNull
   public final ItemStack getItem() {
      return item;
   }

   public final void setItem(@NotNull ItemStack var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      item = var1;
   }

   public final boolean getEating() {
      return eating;
   }

   public final void setEating(boolean var1) {
      eating = var1;
   }

   public final boolean call(@NotNull InteractionHand var1, @NotNull PoseStack var2, @NotNull ItemStack var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "hand");
      Intrinsics.checkNotNullParameter(var2, "stack");
      Intrinsics.checkNotNullParameter(var3, "item");
      this.setCancelled(false);
      stack = var2;
      hand = var1;
      item = var3;
      eating = var4;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }

   static {
      ItemStack itemstack = Items.AIR.getDefaultInstance();
      Intrinsics.checkNotNullExpressionValue(itemstack, "getDefaultInstance(...)");
      item = itemstack;
   }
}
