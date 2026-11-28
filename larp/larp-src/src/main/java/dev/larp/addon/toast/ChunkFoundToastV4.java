package dev.larp.addon.toast;

import dev.larp.addon.modules.LarpChunkfinderV4;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.Toast.Visibility;
import net.minecraft.item.ItemStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class ChunkFoundToastV4 implements Toast {
   private long start;
   private Visibility vis;
   final LarpChunkfinderV4 this$0;

   public ChunkFoundToastV4(LarpChunkfinderV4 var1) {
      this.this$0 = var1;
      this.start = -1L;
      this.vis = Visibility.SHOW;
   }

   @Override
   public void update(ToastManager manager, long time) {
      if (this.start == -1L) {
         this.start = time;
      }

      long var21 = this.start;
      if (time - var21 >= 3000L) {
         this.vis = Visibility.HIDE;
      }
   }

   @Override
   public Visibility getVisibility() {
      return this.vis;
   }

   @Override
   public void draw(DrawContext context, TextRenderer textRenderer, long startTime) {
      int var39 = this.getWidth() - 1;
      int var52 = this.getHeight() - 1;
      context.fill(1, 1, var39, var52, -15453526);
      int var41 = this.getWidth();
      context.fill(0, 0, var41, 1, -12824356);
      int var31 = this.getHeight() - 1;
      int var44 = this.getWidth();
      int var55 = this.getHeight();
      context.fill(0, var31, var44, var55, -12824356);
      int var57 = this.getHeight();
      context.fill(0, 0, 1, var57, -12824356);
      int var23 = this.getWidth() - 1;
      int var47 = this.getWidth();
      int var59 = this.getHeight();
      context.fill(var23, 0, var47, var59, -12824356);
      ItemStack var26 = this.this$0.ᓚᘏᗢ︍︃︋();
      context.drawItem(var26, 8, 8);
      MutableText var37 = Text.literal("wow, chunk found!! (v4)");
      context.drawText(textRenderer, var37, 30, 12, -1, false);
   }
}
