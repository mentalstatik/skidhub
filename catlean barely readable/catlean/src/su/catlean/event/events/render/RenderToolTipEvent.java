package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;

public final class RenderToolTipEvent extends Event {
   @NotNull
   public static final RenderToolTipEvent INSTANCE = new RenderToolTipEvent();
   @Nullable
   private static ItemStack stack;
   @Nullable
   private static GuiGraphicsExtractor context;
   private static int mouseX;
   private static int mouseY;

   private RenderToolTipEvent() {
   }

   @Nullable
   public final ItemStack getStack() {
      return stack;
   }

   public final void setStack(@Nullable ItemStack var1) {
      stack = var1;
   }

   @Nullable
   public final GuiGraphicsExtractor getContext() {
      return context;
   }

   public final void setContext(@Nullable GuiGraphicsExtractor var1) {
      context = var1;
   }

   public final int getMouseX() {
      return mouseX;
   }

   public final void setMouseX(int var1) {
      mouseX = var1;
   }

   public final int getMouseY() {
      return mouseY;
   }

   public final void setMouseY(int var1) {
      mouseY = var1;
   }

   public final void call(@NotNull ItemStack var1, @NotNull GuiGraphicsExtractor var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "stack");
      Intrinsics.checkNotNullParameter(var2, "context");
      stack = var1;
      context = var2;
      mouseX = var3;
      mouseY = var4;
      this.call();
   }
}
