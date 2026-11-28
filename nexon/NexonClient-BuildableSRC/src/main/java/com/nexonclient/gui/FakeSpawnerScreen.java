package com.nexonclient.gui;

import com.nexonclient.modules.visuals.FakeSpawnerModule;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class FakeSpawnerScreen extends Screen {
   private static final Identifier TEXTURE = Identifier.of("minecraft", "textures/gui/container/generic_54.png");
   private static final int SLOT = 18;
   private static final int SLOT_X = 8;
   private static final int SLOT_Y = 18;
   private static final int BG_W = 176;
   private static final int TOP_H = 125;
   private static final int BOTTOM_H = 96;
   private static final int BG_H = 221;
   private static final int INVENTORY_V = 126;
   private static final int LABEL = -12566464;
   private final ItemStack[] shown = new ItemStack[]{new ItemStack(Items.GOLD_INGOT), new ItemStack(Items.SKELETON_SKULL), new ItemStack(Items.DROPPER)};
   private int left;
   private int top;

   public FakeSpawnerScreen() {
      super(Text.literal("Skeleton Spawners"));
   }

   @Override
   protected void init() {
      this.left = (this.width - 176) / 2;
      this.top = (this.height - 221) / 2;
   }

   private Text titleText() {
      FakeSpawnerModule m = FakeSpawnerModule.active();
      int count = m == null ? 1 : Math.max(1, m.count.getInt());
      return Text.literal(count + (count == 1 ? " Skeleton Spawner" : " Skeleton Spawners"));
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      super.render(context, mouseX, mouseY, deltaTicks);
      context.drawTexture(RenderPipelines.GUI_TEXTURED, TEXTURE, this.left, this.top, 0.0F, 0.0F, 176, 125, 256, 256);
      context.drawTexture(RenderPipelines.GUI_TEXTURED, TEXTURE, this.left, this.top + 125, 0.0F, 126.0F, 176, 96, 256, 256);
      context.drawText(this.textRenderer, this.titleText(), this.left + 8, this.top + 6, -12566464, false);
      int row = 5;
      int firstCol = (9 - this.shown.length) / 2;

      for (int i = 0; i < this.shown.length; i++) {
         context.drawItem(this.shown[i], this.left + 8 + (firstCol + i) * 18, this.top + 18 + row * 18);
      }
   }

   @Override
   public boolean shouldPause() {
      return false;
   }
}
