package dev.larp.addon.toast;

import dev.larp.addon.modules.LarpChunkfinderV2;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.Toast.Visibility;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ChunkFoundToastV2 implements Toast {
   private static final Identifier BG = Identifier.ofVanilla("toast/system");
   private long start = -1L;
   private Visibility vis = Visibility.SHOW;

   public ChunkFoundToastV2() {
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
      int var38 = this.getWidth() - 1;
      int var52 = this.getHeight() - 1;
      context.fill(1, 1, var38, var52, -15453526);
      int var40 = this.getWidth();
      context.fill(0, 0, var40, 1, -12824356);
      int var29 = this.getHeight() - 1;
      int var43 = this.getWidth();
      int var55 = this.getHeight();
      context.fill(0, var29, var43, var55, -12824356);
      int var57 = this.getHeight();
      context.fill(0, 0, 1, var57, -12824356);
      int var23 = this.getWidth() - 1;
      int var46 = this.getWidth();
      int var59 = this.getHeight();
      context.fill(var23, 0, var46, var59, -12824356);
      context.drawItem(LarpChunkfinderV2.HEAD, 8, 8);
      MutableText var36 = Text.literal("wow, chunk found!! (v2)");
      context.drawText(textRenderer, var36, 30, 12, -1, false);
   }
}
