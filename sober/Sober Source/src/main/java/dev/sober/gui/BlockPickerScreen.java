package dev.sober.gui;

import dev.sober.SoberClient;
import dev.sober.setting.BlockListSetting;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.minecraft.block.Block;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public class BlockPickerScreen extends Screen {
   private static final int CELL = 22;
   private static final int PAD = 12;
   private static final int HEADER = 54;
   private static final int FOOTER = 54;
   private static final int SWATCH = 14;
   private static final int[] PALETTE = new int[]{
      15022416, 16747069, 16765514, 10215773, 4183707, 4186342, 5219327, 5793266, 10975743, 16740277, 16053496, 10133678, 11565642, 3158845
   };
   private static List<Block> allBlocks;
   private final Screen parent;
   private final BlockListSetting setting;
   private final List<Block> shown = new ArrayList<>();
   private String search = "";
   private boolean onlySelected;
   private Block focused;
   private float scroll;
   private float shownScroll;
   private long opened = System.nanoTime();
   private long lastFrame = this.opened;
   private int px;
   private int py;
   private int pw;
   private int ph;
   private int columns;
   private int rows;

   public BlockPickerScreen(Screen parent, BlockListSetting setting) {
      super(Text.literal("Select blocks"));
      this.parent = parent;
      this.setting = setting;
      if (allBlocks == null) {
         allBlocks = new ArrayList<>();

         for (Block block : Registries.BLOCK) {
            if (block.asItem() != Items.AIR) {
               allBlocks.add(block);
            }
         }

         allBlocks.sort(Comparator.comparing(b -> b.getName().getString()));
      }

      this.filter();
   }

   public boolean shouldPause() {
      return false;
   }

   private void filter() {
      this.shown.clear();
      String query = this.search.toLowerCase(Locale.ROOT);

      for (Block block : allBlocks) {
         if (!this.onlySelected || this.setting.contains(block)) {
            if (!query.isEmpty()) {
               String name = block.getName().getString().toLowerCase(Locale.ROOT);
               String id = Registries.BLOCK.getId(block).getPath();
               if (!name.contains(query) && !id.contains(query.replace(' ', '_'))) {
                  continue;
               }
            }

            this.shown.add(block);
         }
      }

      this.scroll = Math.min(this.scroll, this.maxScroll());
   }

   private void layout() {
      this.pw = Math.min(this.width - 40, 376);
      this.ph = Math.min(this.height - 30, 420);
      this.px = (this.width - this.pw) / 2;
      this.py = (this.height - this.ph) / 2;
      this.columns = Math.max(1, (this.pw - 24) / 22);
      this.rows = Math.max(1, (this.ph - 54 - 54) / 22);
   }

   private float maxScroll() {
      int totalRows = (this.shown.size() + Math.max(1, this.columns) - 1) / Math.max(1, this.columns);
      return Math.max(0, (totalRows - this.rows) * 22);
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      context.fillGradient(0, 0, this.width, this.height, 1342177280, -1879048192);
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      this.layout();
      long now = System.nanoTime();
      float delta = Math.min(0.1F, (float)(now - this.lastFrame) / 1.0E9F);
      this.lastFrame = now;
      float t = Math.min(1.0F, (float)(now - this.opened) / 2.6E8F);
      float ease = 1.0F - (1.0F - t) * (1.0F - t) * (1.0F - t) * (1.0F - t);
      this.shownScroll = MenuKit.approach(this.shownScroll, this.scroll, 16.0F, delta);
      int accent = Theme.accent();
      Matrix3x2fStack matrices = context.getMatrices();
      matrices.pushMatrix();
      float s = 0.96F + 0.04F * ease;
      matrices.translate(this.width / 2.0F, this.height / 2.0F + (1.0F - ease) * 6.0F);
      matrices.scale(s, s);
      matrices.translate(-this.width / 2.0F, -this.height / 2.0F);
      int fade = Math.round(255.0F * ease);

      for (int i = 0; i < 4; i++) {
         int spread = 7 - i * 2;
         Smooth.rect(
            context,
            this.px - spread,
            this.py - spread + 3,
            this.pw + spread * 2,
            this.ph + spread * 2,
            12 + spread,
            new int[]{12, 20, 30, 42}[i] * fade / 255 << 24
         );
      }

      Smooth.rect(context, this.px, this.py, this.pw, this.ph, 12, withAlpha(Theme.panelSolid(242), fade));
      Smooth.outline(context, this.px, this.py, this.pw, this.ph, 12, withAlpha(352321535, fade));
      context.drawText(this.textRenderer, Theme.bold(Theme.label(this.setting.name)), this.px + 12, this.py + 10, withAlpha(Theme.text(), fade), false);
      String count = this.setting.get().size() + " selected";
      context.drawText(
         this.textRenderer,
         Theme.text(Theme.label(count)),
         this.px + this.pw - 12 - this.textRenderer.getWidth(Theme.text(Theme.label(count))),
         this.py + 10,
         withAlpha(lerp(-6383190, accent, 0.6F), fade),
         false
      );
      int sx = this.px + 12;
      int sy = this.py + 26;
      int sw = this.pw - 24 - 74;
      int sh = 18;
      Smooth.rect(context, sx, sy, sw, sh, 9, withAlpha(452984831, fade));
      Smooth.outline(context, sx, sy, sw, sh, 9, withAlpha(this.search.isEmpty() ? 318767103 : accent & 16777215 | -1610612736, fade));
      Text searchText = (Text)(this.search.isEmpty() ? Theme.text(Theme.label("Search blocks...")) : Text.literal(this.search).setStyle(Theme.style()));
      context.drawText(this.textRenderer, searchText, sx + 9, sy + 5, withAlpha(this.search.isEmpty() ? -8618872 : Theme.text(), fade), false);
      if (!this.search.isEmpty() && System.currentTimeMillis() / 530L % 2L == 0L) {
         int cx = sx + 10 + this.textRenderer.getWidth(searchText);
         context.fill(cx, sy + 4, cx + 1, sy + 13, withAlpha(Theme.text(), fade));
      }

      int fx = sx + sw + 6;
      int fw = 68;
      boolean filterHover = mouseX >= fx && mouseX < fx + fw && mouseY >= sy && mouseY < sy + sh;
      Smooth.rect(context, fx, sy, fw, sh, 9, withAlpha(this.onlySelected ? accent & 16777215 | 1342177280 : (filterHover ? 620756991 : 452984831), fade));
      Text filterText = Theme.text(Theme.label("Selected"));
      context.drawText(
         this.textRenderer,
         filterText,
         fx + (fw - this.textRenderer.getWidth(filterText)) / 2,
         sy + 5,
         withAlpha(this.onlySelected ? -1 : -4934466, fade),
         false
      );
      int gx = this.px + 12 + (this.pw - 24 - this.columns * 22) / 2;
      int gy = this.py + 54;
      int gh = this.rows * 22;
      context.enableScissor(this.px + 2, gy - 2, this.px + this.pw - 2, gy + gh + 2);
      Block hovered = null;
      int first = Math.max(0, (int)(this.shownScroll / 22.0F) * this.columns);

      for (int i = first; i < this.shown.size(); i++) {
         int col = i % this.columns;
         int row = i / this.columns;
         int cx = gx + col * 22;
         int cy = gy + row * 22 - Math.round(this.shownScroll);
         if (cy > gy + gh) {
            break;
         }

         Block block = this.shown.get(i);
         boolean selected = this.setting.contains(block);
         boolean hover = mouseX >= cx && mouseX < cx + 22 && mouseY >= cy && mouseY < cy + 22 && mouseY >= gy && mouseY < gy + gh;
         if (hover) {
            hovered = block;
         }

         if (selected) {
            Smooth.rect(context, cx + 1, cy + 1, 20, 20, 6, withAlpha(accent & 16777215 | 1426063360, fade));
            Smooth.outline(context, cx + 1, cy + 1, 20, 20, 6, withAlpha(accent & 16777215 | -1073741824, fade));
         } else if (hover) {
            Smooth.rect(context, cx + 1, cy + 1, 20, 20, 6, withAlpha(486539263, fade));
         }

         if (fade > 150) {
            context.drawItem(new ItemStack(block.asItem()), cx + 3, cy + 3);
         }

         Integer custom = this.setting.color(block);
         if (selected && custom != null) {
            Smooth.rect(context, cx + 22 - 8, cy + 22 - 8, 6, 6, 3, withAlpha(0xFF000000 | custom, fade));
            Smooth.outline(context, cx + 22 - 8, cy + 22 - 8, 6, 6, 3, withAlpha(-1056964609, fade));
         }

         if (block == this.focused) {
            Smooth.outline(context, cx, cy, 22, 22, 7, withAlpha(-1, fade));
         }
      }

      context.disableScissor();
      if (this.shown.isEmpty()) {
         Text empty = Theme.text(Theme.label(this.onlySelected ? "No blocks selected" : "Nothing found"));
         context.drawText(
            this.textRenderer, empty, this.px + (this.pw - this.textRenderer.getWidth(empty)) / 2, gy + gh / 2 - 4, withAlpha(-8618872, fade), false
         );
      }

      float max = this.maxScroll();
      if (max > 0.0F) {
         int trackH = gh;
         int thumbH = Math.max(18, Math.round(trackH * (gh / (gh + max))));
         int thumbY = gy + Math.round((trackH - thumbH) * (this.shownScroll / max));
         Smooth.rect(context, this.px + this.pw - 7, thumbY, 3, thumbH, 1, withAlpha(1090519039, fade));
      }

      int ry = this.py + this.ph - 54 + 4;
      if (this.focused != null && this.setting.contains(this.focused)) {
         String name = this.focused.getName().getString();
         int room = this.paletteX(-1) - this.px - 12 - 6;

         while (name.length() > 1 && this.textRenderer.getWidth(Theme.text(name)) > room) {
            name = name.substring(0, name.length() - 2) + "…";
         }

         context.drawText(this.textRenderer, Theme.text(name), this.px + 12, ry + 4, withAlpha(Theme.text(), fade), false);
         Integer current = this.setting.color(this.focused);
         int ax = this.paletteX(-1);
         int aw = 30;
         boolean autoHover = mouseX >= ax && mouseX < ax + aw && mouseY >= ry && mouseY < ry + 14 + 2;
         Smooth.rect(context, ax, ry, aw, 16, 7, withAlpha(current == null ? accent & 16777215 | 1879048192 : (autoHover ? 822083583 : 452984831), fade));
         Text auto = Theme.text(Theme.label("Auto"));
         context.drawText(this.textRenderer, auto, ax + (aw - this.textRenderer.getWidth(auto)) / 2, ry + 4, withAlpha(-1, fade), false);

         for (int i = 0; i < PALETTE.length; i++) {
            int sx2 = this.paletteX(i);
            boolean active = current != null && current == PALETTE[i];
            boolean hover = mouseX >= sx2 && mouseX < sx2 + 14 && mouseY >= ry + 1 && mouseY < ry + 1 + 14;
            Smooth.rect(context, sx2, ry + 1, 14, 14, 7, withAlpha(0xFF000000 | PALETTE[i], fade));
            if (active || hover) {
               Smooth.outline(context, sx2 - 2, ry - 1, 18, 18, 9, withAlpha(active ? -1 : -1862270977, fade));
            }
         }
      } else {
         Text hint = Theme.text(Theme.label("Right click a block to give it its own color"));
         context.drawText(this.textRenderer, hint, this.px + 12, ry + 4, withAlpha(-8618872, fade), false);
      }

      int fy = this.py + this.ph - 24;
      Text info = hovered != null ? Theme.text(hovered.getName().getString()) : Theme.text(Theme.label("Click to select"));
      context.drawText(this.textRenderer, info, this.px + 12, fy + 5, withAlpha(hovered != null ? Theme.text() : -8618872, fade), false);
      int dw = 54;
      int dx = this.px + this.pw - 12 - dw;
      boolean doneHover = mouseX >= dx && mouseX < dx + dw && mouseY >= fy && mouseY < fy + 18;
      Smooth.rect(context, dx, fy, dw, 18, 9, withAlpha(accent & 16777215 | (doneHover ? -805306368 : -1879048192), fade));
      Text done = Theme.bold(Theme.label("Done"));
      context.drawText(this.textRenderer, done, dx + (dw - this.textRenderer.getWidth(done)) / 2, fy + 5, withAlpha(-1, fade), false);
      int cw = 50;
      int cx2 = dx - cw - 6;
      boolean clearHover = mouseX >= cx2 && mouseX < cx2 + cw && mouseY >= fy && mouseY < fy + 18;
      Smooth.rect(context, cx2, fy, cw, 18, 9, withAlpha(clearHover ? 822083583 : 452984831, fade));
      Text clear = Theme.text(Theme.label("Clear"));
      context.drawText(this.textRenderer, clear, cx2 + (cw - this.textRenderer.getWidth(clear)) / 2, fy + 5, withAlpha(-1775634, fade), false);
      matrices.popMatrix();
   }

   private int paletteX(int index) {
      int end = this.px + this.pw - 12;
      int start = end - PALETTE.length * 18 - 34;
      return index < 0 ? start : start + 34 + index * 18;
   }

   private static int withAlpha(int color, int alpha) {
      int a = (color >>> 24) * Math.max(0, Math.min(255, alpha)) / 255;
      return a << 24 | color & 16777215;
   }

   private static int lerp(int a, int b, float t) {
      int ar = a >> 16 & 0xFF;
      int ag = a >> 8 & 0xFF;
      int ab = a & 0xFF;
      int br = b >> 16 & 0xFF;
      int bg = b >> 8 & 0xFF;
      int bb = b & 0xFF;
      return 0xFF000000 | (int)(ar + (br - ar) * t) << 16 | (int)(ag + (bg - ag) * t) << 8 | (int)(ab + (bb - ab) * t);
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      this.layout();
      double mx = click.x();
      double my = click.y();
      int sy = this.py + 26;
      int sw = this.pw - 24 - 74;
      int fx = this.px + 12 + sw + 6;
      if (mx >= fx && mx < fx + 68 && my >= sy && my < sy + 18) {
         this.onlySelected = !this.onlySelected;
         this.scroll = 0.0F;
         this.filter();
         UiSounds.click();
         return true;
      }

      int fy = this.py + this.ph - 24;
      int dx = this.px + this.pw - 12 - 54;
      int cx = dx - 56;
      if (mx >= dx && mx < dx + 54 && my >= fy && my < fy + 18) {
         this.close();
         return true;
      }

      if (mx >= cx && mx < cx + 50 && my >= fy && my < fy + 18) {
         this.setting.clear();
         this.focused = null;
         this.filter();
         UiSounds.click();
         return true;
      }

      int ry = this.py + this.ph - 54 + 4;
      if (this.focused != null && this.setting.contains(this.focused) && my >= ry - 1 && my < ry + 14 + 3) {
         int ax = this.paletteX(-1);
         if (mx >= ax && mx < ax + 30) {
            this.setting.setColor(this.focused, null);
            UiSounds.click();
            return true;
         }

         for (int i = 0; i < PALETTE.length; i++) {
            int sx2 = this.paletteX(i);
            if (mx >= sx2 - 1 && mx < sx2 + 14 + 1) {
               this.setting.setColor(this.focused, PALETTE[i]);
               UiSounds.click();
               return true;
            }
         }
      }

      int gx = this.px + 12 + (this.pw - 24 - this.columns * 22) / 2;
      int gy = this.py + 54;
      int gh = this.rows * 22;
      if (my >= gy && my < gy + gh && mx >= gx && mx < gx + this.columns * 22) {
         int col = (int)((mx - gx) / 22.0);
         int row = (int)((my - gy + this.shownScroll) / 22.0);
         int index = row * this.columns + col;
         if (index >= 0 && index < this.shown.size()) {
            Block block = this.shown.get(index);
            if (click.button() == 1) {
               if (!this.setting.contains(block)) {
                  this.setting.toggle(block);
               }

               this.focused = block;
               UiSounds.click();
            } else {
               this.setting.toggle(block);
               this.focused = this.setting.contains(block) ? block : null;
               UiSounds.toggle(this.setting.contains(block));
               if (this.onlySelected) {
                  this.filter();
               }
            }
         }

         return true;
      } else {
         if (!(mx < this.px) && !(mx > this.px + this.pw) && !(my < this.py) && !(my > this.py + this.ph)) {
            return super.mouseClicked(click, doubled);
         }

         this.close();
         return true;
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      this.scroll = Math.max(0.0F, Math.min(this.maxScroll(), this.scroll - (float)verticalAmount * 22.0F * 2.0F));
      return true;
   }

   public boolean keyPressed(KeyInput input) {
      int key = input.key();
      if (key == 256) {
         if (!this.search.isEmpty()) {
            this.search = "";
            this.filter();
         } else {
            this.close();
         }

         return true;
      } else if (key == 259 && !this.search.isEmpty()) {
         this.search = this.search.substring(0, this.search.length() - 1);
         this.scroll = 0.0F;
         this.filter();
         return true;
      } else {
         return super.keyPressed(input);
      }
   }

   public boolean charTyped(CharInput input) {
      if (input.isValidChar() && this.search.length() < 32) {
         this.search = this.search + input.asString();
         this.scroll = 0.0F;
         this.filter();
         return true;
      } else {
         return true;
      }
   }

   public void close() {
      SoberClient.CONFIG.save();
      this.client.setScreen(this.parent);
   }
}
