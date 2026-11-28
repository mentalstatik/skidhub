package com.nexonclient.gui;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.BlockListSetting;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class BlockListScreen extends ListEditorScreen {
   private static final int MAX_RESULTS = 60;
   private final BlockListSetting setting;
   private final List<Block> results = new ArrayList<>();

   public BlockListScreen(BlockListSetting setting, Screen parent) {
      super(Text.literal(setting.getName()), parent, true);
      this.setting = setting;
   }

   @Override
   protected String subtitle() {
      return this.setting.size() + " blocks, " + this.setting.enabledCount() + " on";
   }

   @Override
   protected String searchPlaceholder() {
      return "Search blocks to add...";
   }

   @Override
   protected String hint() {
      return this.search.isEmpty()
         ? "Click a row to toggle - click the colour to change it - Esc to go back"
         : "Click a result to add it - Esc to clear the search";
   }

   @Override
   protected void onSearchChanged() {
      super.onSearchChanged();
      this.results.clear();
      String q = this.search.getText().trim().toLowerCase(Locale.ROOT);
      if (!q.isEmpty()) {
         for (Identifier id : Registries.BLOCK.getIds()) {
            if (this.results.size() >= 60) {
               break;
            }

            Block block = Registries.BLOCK.get(id);
            if (id.getPath().contains(q.replace(' ', '_')) || block.getName().getString().toLowerCase(Locale.ROOT).contains(q)) {
               this.results.add(block);
            }
         }
      }
   }

   @Override
   protected float renderRows(DrawContext ctx, float x, float y, float w, int mouseX, int mouseY) {
      return this.search.isEmpty() ? this.renderAdded(ctx, x, y, w, mouseX, mouseY) : this.renderResults(ctx, x, y, w, mouseX, mouseY);
   }

   private float renderAdded(DrawContext ctx, float x, float y, float w, int mouseX, int mouseY) {
      List<BlockListSetting.Target> targets = new ArrayList<>(this.setting.targets());
      if (targets.isEmpty()) {
         Ui.centered(ctx, Ui.t("No blocks yet - search above to add some."), x + w / 2.0F, y + 12.0F, 0.9F, -6644573);
         return 30.0F;
      } else {
         float top = y;

         for (BlockListSetting.Target t : targets) {
            this.renderToggleRow(ctx, t, x, y, w, new ItemStack(t.block().asItem()), t.color, t.enabled, t.block().getName().getString(), 22.0F, mouseX, mouseY);
            float delX = x + w - 26.0F;
            float delY = y + 3.0F;
            boolean delHover = this.list.contains(mouseX, mouseY) && Ui.inside(mouseX, mouseY, delX, delY, 20.0F, 18.0F);
            float dh = this.anim("del:" + t.id(), delHover ? 1.0F : 0.0F, 16.0F);
            if (dh > 0.01F) {
               Ui.round(ctx, delX, delY, 20.0F, 18.0F, 5.0F, Math.round(64.0F * dh) << 24 | 15033454);
            }

            Icons.draw(ctx, Icons.Type.TRASH, delX + 5.0F, delY + 4.0F, 10.0F, Ui.lerp(-10131602, -1743762, dh));
            this.hit(this.list, delX, delY, 20.0F, 18.0F, (b, mx, my) -> {
               this.setting.targets().remove(t);
               NexonClient.moduleManager.save();
            });
            y += 28.0F;
         }

         return y - top - 4.0F;
      }
   }

   private float renderResults(DrawContext ctx, float x, float y, float w, int mouseX, int mouseY) {
      if (this.results.isEmpty()) {
         Ui.centered(ctx, Ui.t("No blocks match \"" + this.search.getText().trim() + "\""), x + w / 2.0F, y + 12.0F, 0.9F, -6644573);
         return 30.0F;
      } else {
         float top = y;

         for (Block block : this.results) {
            boolean added = this.setting.contains(block);
            boolean hover = this.list.contains(mouseX, mouseY) && Ui.inside(mouseX, mouseY, x, y, w, 24.0F);
            float rh = this.anim("result:" + block, hover && !added ? 1.0F : 0.0F, 14.0F);
            float ad = this.anim("added:" + block, added ? 1.0F : 0.0F, 12.0F);
            Ui.round(ctx, x, y, w, 24.0F, 7.0F, Ui.lerp(Ui.CARD_BG, Ui.CARD_BG_HOVER, rh));
            Ui.outline(ctx, x, y, w, 24.0F, 7.0F, Ui.lerp(Ui.CARD_BORDER, Ui.CARD_BORDER_HOVER, rh));
            ctx.drawItem(new ItemStack(block.asItem()), Math.round(x + 5.0F), Math.round(y + 4.0F));
            String name = block.getName().getString();
            Ui.text(ctx, Ui.fit(Ui.t(name), name, false, (int)(w - 90.0F), 1.0F), x + 26.0F, y + 8.0F, Ui.lerp(-1447444, -6644573, ad));
            float rx = x + w - 20.0F;
            float ry = y;
            if (ad > 0.01F) {
               Text label = Ui.bold("Added");
               float lw = Ui.width(label, 0.8F);
               this.withAlpha(ad, () -> Ui.text(ctx, label, x + w - 10.0F - lw, ry + 9.0F, 0.8F, -10131602));
            }

            if (ad < 0.99F) {
               this.withAlpha(1.0F - ad, () -> Icons.draw(ctx, Icons.Type.PLUS, rx, ry + 7.0F, 10.0F, 90.0F * ad + 90.0F * rh, Ui.lerp(-6644573, -1447444, rh)));
            }

            if (!added) {
               this.hit(this.list, x, y, w, 24.0F, (b, mx, my) -> {
                  this.setting.add(block, true, -16711736);
                  NexonClient.moduleManager.save();
               });
            }

            y += 28.0F;
         }

         return y - top - 4.0F;
      }
   }
}
