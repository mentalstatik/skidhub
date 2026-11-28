package dev.larp.addon.toast;

import dev.larp.addon.modules.LarpChunkFinderV3;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.Toast.Visibility;
import net.minecraft.item.ItemStack;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ChunkFoundToastV3 implements Toast {
   private final Identifier BG;
   private long start;
   private Visibility vis;
   final LarpChunkFinderV3 this$0;

   public ChunkFoundToastV3(LarpChunkFinderV3 var1) {
      this.this$0 = var1;
      Identifier var11 = Identifier.ofVanilla("toast/system");
      this.BG = var11;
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
      int var40 = this.getWidth() - 1;
      int var54 = this.getHeight() - 1;
      context.fill(1, 1, var40, var54, -15453526);
      int var42 = this.getWidth();
      context.fill(0, 0, var42, 1, -12824356);
      int var31 = this.getHeight() - 1;
      int var45 = this.getWidth();
      int var57 = this.getHeight();
      context.fill(0, var31, var45, var57, -12824356);
      int var59 = this.getHeight();
      context.fill(0, 0, 1, var59, -12824356);
      int var23 = this.getWidth() - 1;
      int var48 = this.getWidth();
      int var61 = this.getHeight();
      context.fill(var23, 0, var48, var61, -12824356);
      ItemStack var26 = this.this$0.ᓚᘏᗢ️︌️();
      context.drawItem(var26, 8, 8);
      MutableText var38 = Text.literal("wow, chunk found!! (v3)");
      context.drawText(textRenderer, var38, 30, 12, -1, false);
   }
}
