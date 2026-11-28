package com.nexonclient.schematic;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Ui;
import com.nexonclient.gui.UiSounds;
import com.nexonclient.modules.misc.SchematicBuilderModule;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;

public class SchematicSetupScreen extends Screen {
   private final SchematicBuilderModule module;
   private final Screen parent;
   private final List<SchematicSetupScreen.Button> buttons = new ArrayList<>();
   private final Map<String, Float> hover = new HashMap<>();
   private final long openedAt = System.currentTimeMillis();
   private List<String> files;
   private float listScroll;
   private float listScrollShown;
   private float listX;
   private float listY;
   private float listW;
   private float listH;
   private long lastFrame = System.nanoTime();
   private float dt;

   public SchematicSetupScreen(SchematicBuilderModule module, Screen parent) {
      super(Text.literal("Schematic setup"));
      this.module = module;
      this.parent = parent instanceof SchematicSetupScreen ? null : parent;
      this.files = SchematicBuilderModule.files();
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      context.fill(0, 0, this.width, this.height, -1945827572);
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      long now = System.nanoTime();
      this.dt = Math.min(0.1F, (float)(now - this.lastFrame) / 1.0E9F);
      this.lastFrame = now;
      this.buttons.clear();
      float sw = this.width;
      float sh = this.height;
      float w = Math.min(470.0F, sw - 16.0F);
      float h = Math.min(300.0F, sh - 16.0F);
      float open = Ui.easeOut(Math.min(1.0F, (float)(System.currentTimeMillis() - this.openedAt) / 220.0F));
      float x = (sw - w) / 2.0F;
      float y = (sh - h) / 2.0F + (1.0F - open) * 10.0F;
      Ui.panel(context, x, y, w, h, 10.0F);
      Icons.draw(context, Icons.Type.CUBE, x + 14.0F, y + 12.0F, 13.0F, Ui.ACCENT | 0xFF000000);
      Ui.text(context, Ui.bold("Schematic Builder"), x + 33.0F, y + 11.0F, 1.0F, -1447444);
      Ui.text(context, Ui.t("Pick a file, put it where you want it, then start."), x + 33.0F, y + 23.0F, 0.75F, -6644573);
      this.smallButton(context, "close", x + w - 26.0F, y + 10.0F, 16.0F, 16.0F, Icons.Type.CLOSE, mouseX, mouseY, this::close);
      Ui.hLine(context, x + 12.0F, x + w - 12.0F, y + 38.0F, Ui.DIVIDER);
      float colY = y + 46.0F;
      float footer = 40.0F;
      float leftW = (float)Math.floor((w - 36.0F) * 0.44F);
      float lx = x + 12.0F;
      float rx = lx + leftW + 12.0F;
      float rw = x + w - 12.0F - rx;
      float colH = h - (colY - y) - footer;
      this.renderFiles(context, lx, colY, leftW, colH, mouseX, mouseY);
      this.renderPlacement(context, rx, colY, rw, colH, mouseX, mouseY);
      float by = y + h - footer + 8.0F;
      Ui.hLine(context, x + 12.0F, x + w - 12.0F, by - 8.0F, Ui.DIVIDER);
      boolean ready = this.module.loadedInfo() != null;
      boolean building = this.module.isBuilding();
      this.labelButton(context, "back", lx, by, 90.0F, 24.0F, null, "Close", false, mouseX, mouseY, this::close);
      String main = !ready ? "Pick a schematic first" : (building ? "Pause building" : "Start building");
      this.labelButton(context, "start", rx, by, rw, 24.0F, building ? Icons.Type.PAUSE : Icons.Type.PLAY, main, ready, mouseX, mouseY, () -> {
         if (ready) {
            boolean start = !this.module.isBuilding();
            this.module.setBuildingFromScreen(start);
            if (start) {
               this.close(null);
            }
         }
      });
   }

   private void renderFiles(DrawContext ctx, float x, float y, float w, float h, int mouseX, int mouseY) {
      section(ctx, "1", "Schematic", x, y);
      this.listX = x;
      this.listY = y + 16.0F;
      this.listW = w;
      this.listH = h - 16.0F - 28.0F;
      Ui.round(ctx, this.listX, this.listY, this.listW, this.listH, 6.0F, Ui.FIELD_BG);
      float rowH = 18.0F;
      float maxScroll = Math.max(0.0F, this.files.size() * rowH - (this.listH - 4.0F));
      this.listScroll = Math.max(0.0F, Math.min(maxScroll, this.listScroll));
      this.listScrollShown = this.listScrollShown + (this.listScroll - this.listScrollShown) * Math.min(1.0F, this.dt * 14.0F);
      if (this.files.isEmpty()) {
         Ui.centered(ctx, Ui.t("No schematics yet"), this.listX + this.listW / 2.0F, this.listY + this.listH / 2.0F - 10.0F, 0.85F, -1447444);
         Ui.centered(ctx, Ui.t("Put .litematic or .schem files"), this.listX + this.listW / 2.0F, this.listY + this.listH / 2.0F + 2.0F, 0.7F, -6644573);
         Ui.centered(ctx, Ui.t("in the schematics folder."), this.listX + this.listW / 2.0F, this.listY + this.listH / 2.0F + 11.0F, 0.7F, -6644573);
      } else {
         ctx.enableScissor((int)this.listX, (int)this.listY + 2, (int)(this.listX + this.listW), (int)(this.listY + this.listH - 2.0F));
         String selected = this.module.selectedFile();

         for (int i = 0; i < this.files.size(); i++) {
            float ry = this.listY + 2.0F + i * rowH - this.listScrollShown;
            if (!(ry + rowH < this.listY) && !(ry > this.listY + this.listH)) {
               String name = this.files.get(i);
               boolean sel = name.equals(selected);
               boolean over = mouseX >= this.listX
                  && mouseX < this.listX + this.listW
                  && mouseY >= Math.max(ry, this.listY)
                  && mouseY < Math.min(ry + rowH, this.listY + this.listH);
               float hv = this.anim("file:" + name, over ? 1.0F : 0.0F);
               if (sel) {
                  Ui.round(ctx, this.listX + 3.0F, ry + 1.0F, this.listW - 6.0F, rowH - 2.0F, 4.0F, Ui.ACCENT & 16777215 | 1426063360);
               } else if (hv > 0.01F) {
                  Ui.round(ctx, this.listX + 3.0F, ry + 1.0F, this.listW - 6.0F, rowH - 2.0F, 4.0F, Ui.lerp(16777215, 419430399, hv));
               }

               Icons.draw(ctx, sel ? Icons.Type.CHECK : Icons.Type.CUBE, this.listX + 8.0F, ry + 5.0F, 8.0F, sel ? Ui.ACCENT | 0xFF000000 : -6644573);
               String shown = name.replaceAll("\\.(litematic|schem)$", "");
               Ui.text(
                  ctx,
                  Ui.fit(Ui.t(shown), shown, false, (int)(this.listW - 30.0F), 0.85F),
                  this.listX + 21.0F,
                  ry + 5.5F,
                  0.85F,
                  sel ? -1447444 : Ui.lerp(-6644573, -1447444, hv)
               );
               if (over) {
                  this.buttons
                     .add(
                        new SchematicSetupScreen.Button(
                           "file:" + name, this.listX, Math.max(ry, this.listY), this.listW, rowH, () -> this.module.selectFile(name)
                        )
                     );
               }
            }
         }

         ctx.disableScissor();
         if (maxScroll > 0.0F) {
            float thumbH = Math.max(14.0F, this.listH * (this.listH / (this.files.size() * rowH)));
            float thumbY = this.listY + (this.listH - thumbH) * (this.listScrollShown / maxScroll);
            Ui.round(ctx, this.listX + this.listW - 4.0F, thumbY + 2.0F, 2.0F, thumbH - 4.0F, 1.0F, 1728053247);
         }
      }

      float by = this.listY + this.listH + 6.0F;
      float half = (w - 6.0F) / 2.0F;
      this.labelButton(ctx, "folder", x, by, half, 20.0F, Icons.Type.FOLDER, "Open folder", false, mouseX, mouseY, SchematicSetupScreen::openFolder);
      this.labelButton(
         ctx, "refresh", x + half + 6.0F, by, half, 20.0F, null, "Refresh", false, mouseX, mouseY, () -> this.files = SchematicBuilderModule.files()
      );
   }

   private void renderPlacement(DrawContext ctx, float x, float y, float w, float h, int mouseX, int mouseY) {
      String[] info = this.module.loadedInfo();
      section(ctx, "2", "Place it", x, y);
      float cy = y + 16.0F;
      if (info == null) {
         Ui.text(ctx, Ui.t("No schematic loaded yet."), x, cy + 2.0F, 0.8F, -6644573);
         cy += 14.0F;
      } else {
         Ui.text(ctx, Ui.fit(Ui.bold(info[0]), info[0], true, (int)w, 0.9F), x, cy, 0.9F, -1447444);
         Ui.text(ctx, Ui.t(info[1] + "  |  " + info[2]), x, cy + 11.0F, 0.75F, -6644573);
         cy += 25.0F;
      }

      BlockPos a = this.module.anchor();
      String at = a == null ? "Not placed yet" : "At " + a.getX() + " " + a.getY() + " " + a.getZ();
      this.labelButton(ctx, "feet", x, cy, w, 20.0F, Icons.Type.MAP_PIN, "Place at my feet", false, mouseX, mouseY, this.module::placeAtFeet);
      Ui.text(ctx, Ui.t(at), x, cy + 24.0F, 0.72F, -10131602);
      cy += 36.0F;
      Ui.text(ctx, Ui.t("Turn"), x, cy + 5.0F, 0.8F, -6644573);
      float bw = 22.0F;
      float tx = x + w - bw * 2.0F - 56.0F;
      this.smallLabel(ctx, "rotL", tx, cy, bw, 16.0F, "<", mouseX, mouseY, this.module::rotateBack);
      Ui.centered(ctx, Ui.t(this.module.rotationDegrees() + "°"), tx + bw + 28.0F, cy + 4.5F, 0.85F, -1447444);
      this.smallLabel(ctx, "rotR", tx + bw + 56.0F, cy, bw, 16.0F, ">", mouseX, mouseY, this.module::rotateQuarter);
      cy += 21.0F;
      int[] off = this.module.offset();
      String[] axes = new String[]{"X", "Y", "Z"};
      float cell = (w - 8.0F) / 3.0F;

      for (int i = 0; i < 3; i++) {
         int axis = i;
         float ax = x + i * (cell + 4.0F);
         Ui.round(ctx, ax, cy, cell, 18.0F, 5.0F, Ui.FIELD_BG);
         this.smallLabel(ctx, "m" + i, ax + 1.0F, cy + 1.0F, 15.0F, 16.0F, "-", mouseX, mouseY, () -> this.nudge(axis, -1));
         Ui.centered(ctx, Ui.t(axes[i] + " " + (off[i] > 0 ? "+" : "") + off[i]), ax + cell / 2.0F, cy + 5.0F, 0.75F, -1447444);
         this.smallLabel(ctx, "p" + i, ax + cell - 16.0F, cy + 1.0F, 15.0F, 16.0F, "+", mouseX, mouseY, () -> this.nudge(axis, 1));
      }

      cy += 23.0F;
      this.labelButton(ctx, "preview", x, cy, w, 20.0F, Icons.Type.EYE, "3D preview", false, mouseX, mouseY, () -> {
         if (this.module.loadedInfo() != null) {
            this.module.openPreviewScreen();
         }
      });
      cy += 28.0F;
      section(ctx, "3", "Materials", x, cy);
      cy += 15.0F;
      if (info != null) {
         List<SchematicBuilderModule.Need> needs = this.module.needs();
         int done = this.module.placedCount();
         int total = this.module.targetCount();
         if (this.module.creativeMode()) {
            Ui.text(ctx, Ui.t("Creative: blocks are handed to you as needed."), x, cy, 0.75F, -10300533);
         } else {
            int shortBy = 0;

            for (SchematicBuilderModule.Need n : needs) {
               shortBy += Math.max(0, n.need() - n.have());
            }

            if (needs.isEmpty()) {
               Ui.text(ctx, Ui.t(done >= total ? "All placed." : "Counting..."), x, cy, 0.75F, -6644573);
            } else {
               Ui.text(
                  ctx,
                  Ui.t(shortBy == 0 ? "You have everything it needs." : "Short of " + shortBy + " blocks:"),
                  x,
                  cy,
                  0.75F,
                  shortBy == 0 ? -10300533 : -1743762
               );
               cy += 11.0F;
               int tempNeed = this.module.temporaryNeed();
               int tempHave = this.module.temporaryHave();
               if (tempNeed > 0) {
                  boolean enough = tempHave >= tempNeed;
                  String line = "+ " + tempNeed + " temporary blocks (dirt, cobble...)" + (enough ? "  ✓" : "  - you have " + tempHave);
                  Ui.text(ctx, Ui.t(line), x, cy, 0.7F, enough ? -10300533 : -19372);
                  cy += 11.0F;
               }

               float limit = y + h - 2.0F;
               float ix = x;

               for (SchematicBuilderModule.Need n : needs) {
                  if (n.have() < n.need()) {
                     if (cy + 16.0F > limit) {
                        break;
                     }

                     ctx.drawItem(new ItemStack(n.item(), 1), (int)ix, (int)cy);
                     String missing = "-" + (n.need() - n.have());
                     Ui.text(ctx, Ui.t(missing), ix + 17.0F, cy + 5.0F, 0.7F, -1743762);
                     ix += 17.0F + Ui.width(Ui.t(missing), 0.7F) + 8.0F;
                     if (ix + 40.0F > x + w) {
                        ix = x;
                        cy += 17.0F;
                     }
                  }
               }
            }
         }
      }
   }

   private void nudge(int axis, int by) {
      this.module.nudge(axis == 0 ? by : 0, axis == 1 ? by : 0, axis == 2 ? by : 0);
   }

   private static void section(DrawContext ctx, String number, String title, float x, float y) {
      Ui.round(ctx, x, y, 11.0F, 11.0F, 5.5F, Ui.ACCENT | 0xFF000000);
      Ui.centered(ctx, Ui.bold(number), x + 5.5F, y + 2.0F, 0.7F, -16052716);
      Ui.text(ctx, Ui.bold(title), x + 16.0F, y + 2.0F, 0.85F, -1447444);
   }

   private float anim(String key, float target) {
      float v = this.hover.getOrDefault(key, 0.0F);
      v += (target - v) * Math.min(1.0F, this.dt * 16.0F);
      this.hover.put(key, v);
      return v;
   }

   private boolean over(float x, float y, float w, float h, int mx, int my) {
      return mx >= x && my >= y && mx < x + w && my < y + h;
   }

   private void labelButton(
      DrawContext ctx, String id, float x, float y, float w, float h, Icons.Type icon, String label, boolean primary, int mx, int my, Runnable action
   ) {
      float hv = this.anim(id, this.over(x, y, w, h, mx, my) ? 1.0F : 0.0F);
      Ui.labelButton(ctx, x, y, w, h, icon, label, hv, primary);
      this.buttons.add(new SchematicSetupScreen.Button(id, x, y, w, h, action));
   }

   private void smallButton(DrawContext ctx, String id, float x, float y, float w, float h, Icons.Type icon, int mx, int my, Runnable action) {
      float hv = this.anim(id, this.over(x, y, w, h, mx, my) ? 1.0F : 0.0F);
      Ui.button(ctx, x, y, w, h, 4.0F, hv, 0.0F);
      Icons.draw(ctx, icon, x + (w - 8.0F) / 2.0F, y + (h - 8.0F) / 2.0F, 8.0F, Ui.lerp(-6644573, -1447444, hv));
      this.buttons.add(new SchematicSetupScreen.Button(id, x, y, w, h, action));
   }

   private void smallLabel(DrawContext ctx, String id, float x, float y, float w, float h, String label, int mx, int my, Runnable action) {
      float hv = this.anim(id, this.over(x, y, w, h, mx, my) ? 1.0F : 0.0F);
      Ui.button(ctx, x, y, w, h, 4.0F, hv, 0.0F);
      Ui.centered(ctx, Ui.bold(label), x + w / 2.0F, y + (h - 8.0F) / 2.0F, 1.0F, Ui.lerp(-6644573, -1447444, hv));
      this.buttons.add(new SchematicSetupScreen.Button(id, x, y, w, h, action));
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      if (click.button() != 0) {
         return false;
      } else {
         double mx = click.x();
         double my = click.y();

         for (int i = this.buttons.size() - 1; i >= 0; i--) {
            SchematicSetupScreen.Button b = this.buttons.get(i);
            if (b.inside(mx, my)) {
               UiSounds.click();
               b.action().run();
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (mouseX >= this.listX && mouseX < this.listX + this.listW && mouseY >= this.listY && mouseY < this.listY + this.listH) {
         this.listScroll -= (float)verticalAmount * 18.0F;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      int key = input.key();
      switch (key) {
         case 82:
            this.module.rotateQuarter();
            break;
         case 257:
         case 335:
            if (this.module.loadedInfo() != null && !this.module.isBuilding()) {
               this.module.setBuildingFromScreen(true);
               this.close(null);
            }
            break;
         case 262:
            this.module.nudge(1, 0, 0);
            break;
         case 263:
            this.module.nudge(-1, 0, 0);
            break;
         case 264:
            this.module.nudge(0, 0, 1);
            break;
         case 265:
            this.module.nudge(0, 0, -1);
            break;
         case 266:
            this.module.nudge(0, 1, 0);
            break;
         case 267:
            this.module.nudge(0, -1, 0);
            break;
         default:
            return super.keyPressed(input);
      }

      return true;
   }

   @Override
   public void close() {
      this.close(this.parent);
   }

   private void close(Screen to) {
      MinecraftClient.getInstance().setScreen(to);
   }

   private static void openFolder() {
      Path dir = SchematicBuilderModule.folder();

      try {
         Files.createDirectories(dir);
         String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
         String[] cmd = os.contains("win")
            ? new String[]{"explorer.exe", dir.toAbsolutePath().toString()}
            : (os.contains("mac") ? new String[]{"open", dir.toAbsolutePath().toString()} : new String[]{"xdg-open", dir.toAbsolutePath().toString()});
         new ProcessBuilder(cmd).start();
      } catch (Exception var3) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§b[Nexon] §fSchematics folder: " + dir.toAbsolutePath()), false);
         }
      }
   }

   private record Button(String id, float x, float y, float w, float h, Runnable action) {
      boolean inside(double mx, double my) {
         return mx >= this.x && my >= this.y && mx < this.x + this.w && my < this.y + this.h;
      }
   }
}
