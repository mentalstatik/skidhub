package dev.nova.client.module.spawner;

import java.util.Iterator;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class SpawnerStorageScreen extends GenericContainerScreen {
   private final SimpleInventory A;

   public SpawnerStorageScreen(GenericContainerScreenHandler var1, PlayerInventory var2, Text var3, SimpleInventory var4) {
      super(var1, var2, var3);
      this.A = var4;
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.renderBackground(var1, var2, var3, var4);
      super.render(var1, var2, var3, var4);
      this.drawMouseoverTooltip(var1, var2, var3);
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      Slot var3 = this.A(var1.x(), var1.y());
      if (var3 != null && FakeSkeletonSpawner.D().G(var3.getIndex())) {
         if (var3.getIndex() == 53) {
            this.close();
         }

         return true;
      } else {
         return super.mouseClicked(var1, var2);
      }
   }

   protected void onMouseClick(Slot var1, int var2, int var3, SlotActionType var4) {
      if (this.client != null && this.client.player != null && var2 >= 0) {
         if (var1 == null || !FakeSkeletonSpawner.D().G(var1.getIndex())) {
            ((GenericContainerScreenHandler)this.handler).onSlotClick(var2, var3, var4, this.client.player);
         }
      }
   }

   public void close() {
      SimpleInventory var1 = this.A;
      FakeSkeletonSpawner.D().A(var1);
      super.close();
   }

   private Slot A(double var1, double var3) {
      Iterator var5 = ((GenericContainerScreenHandler)this.handler).slots.iterator();

      while (true) {
         boolean var8 = var5.hasNext();
         if (!var8) {
            return null;
         }

         Object var9 = var5.next();
         int var10 = this.x;
         int var12 = ((Slot)var9).x;
         int var6 = var10 + var12;
         int var11 = this.y;
         int var13 = ((Slot)var9).y;
         int var7 = var11 + var13;
         if (var1 >= var6) {
            int var14 = var6 + 16;
            if (var1 < var14 && var3 >= var7) {
               int var15 = var7 + 16;
               if (var3 < var15) {
                  return (Slot)var9;
               }
            }
         }
      }
   }
}
