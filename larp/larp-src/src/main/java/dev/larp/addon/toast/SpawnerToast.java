package dev.larp.addon.toast;

import dev.larp.addon.util.Choice;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.toast.Toast;
import net.minecraft.client.toast.ToastManager;
import net.minecraft.client.toast.Toast.Visibility;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class SpawnerToast implements Toast {
   private final Text message;
   private final ItemStack icon;
   private long start = -1L;
   private Visibility visibility = Visibility.SHOW;

   public SpawnerToast(Choice var1) {
      MutableText var15 = Text.literal(var1.label() + " spawner found");
      this.message = var15;
      ItemStack var19 = iconFor(var1.id()).getDefaultStack();
      this.icon = var19;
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
      int var38 = this.getWidth() - 1;
      int var51 = this.getHeight() - 1;
      context.fill(1, 1, var38, var51, -12845056);
      int var40 = this.getWidth();
      context.fill(0, 0, var40, 1, -65536);
      int var30 = this.getHeight() - 1;
      int var43 = this.getWidth();
      int var54 = this.getHeight();
      context.fill(0, var30, var43, var54, -65536);
      int var56 = this.getHeight();
      context.fill(0, 0, 1, var56, -65536);
      int var23 = this.getWidth() - 1;
      int var46 = this.getWidth();
      int var58 = this.getHeight();
      context.fill(var23, 0, var46, var58, -65536);
      context.drawItem(this.icon, 8, 8);
      context.drawText(textRenderer, this.message, 30, 12, -1, false);
   }

   private static Item iconFor(String var0) {
      if (var0.contains("skeleton")) {
         return Items.BONE;
      } else {
         return var0.equals("iron_golem") ? Items.IRON_INGOT : Items.BARRIER;
      }
   }
}
