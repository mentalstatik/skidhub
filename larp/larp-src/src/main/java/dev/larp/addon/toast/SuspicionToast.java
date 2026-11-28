package dev.larp.addon.toast;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.Toast.Visibility;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class SuspicionToast implements Toast {
   private final boolean high;
   private final Text title;
   private final Text subtitle;
   private long start = -1L;
   private Visibility visibility = Visibility.SHOW;

   public SuspicionToast(boolean var1) {
      this.high = var1;
      MutableText var13 = Text.literal(ToastStyle.toastTitle());
      this.title = var13;
      MutableText var16 = Text.literal(ToastStyle.toastSubtitle(var1));
      this.subtitle = var16;
   }

   @Override
   public void update(ToastManager manager, long time) {
      if (this.start == -1L) {
         this.start = time;
      }

      long var21 = this.start;
      if (time - var21 >= 3000L) {
         this.visibility = Visibility.HIDE;
      }
   }

   @Override
   public Visibility getVisibility() {
      return this.visibility;
   }

   @Override
   public void draw(DrawContext context, TextRenderer textRenderer, long startTime) {
      int var25 = this.getWidth();
      int var31 = this.getHeight();
      context.fill(0, 0, var25, var31, -5336732);
      int var28 = this.getWidth() - 1;
      int var35 = this.getHeight() - 1;
      context.fill(1, 1, var28, var35, -11451602);
      Text var22 = this.title;
      byte var38;
      if (this.high) {
         var38 = 7;
      } else {
         var38 = 12;
      }

      context.drawText(textRenderer, var22, 8, var38, -1, false);
      if (this.high) {
         context.drawText(textRenderer, this.subtitle, 8, 18, -1358276, false);
      }
   }
}
