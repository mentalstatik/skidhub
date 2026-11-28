package com.nexonclient.gui;

import com.nexonclient.util.Colors;
import com.nexonclient.util.Guide;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;

public class GuideScreen extends NexonScreen {
   private final String title;
   private final Icons.Type icon;
   private final List<Guide.Step> steps;
   private final Screen parent;
   private int index;
   private long shownAt = -1L;

   public GuideScreen(String title, Icons.Type icon, List<Guide.Step> steps, Screen parent) {
      super(Text.literal(title + " guide"));
      this.title = title;
      this.icon = icon;
      this.steps = steps;
      this.parent = parent;
   }

   @Override
   protected void finishClose() {
      if (this.client != null) {
         this.client.setScreen(this.parent);
      }
   }

   @Override
   protected void renderScreen(DrawContext ctx, int mouseX, int mouseY) {
      long now = System.currentTimeMillis();
      if (this.shownAt < 0L) {
         this.shownAt = now;
      }

      float t = (float)(now - this.shownAt) / 1000.0F;
      float sw = this.width;
      float sh = this.height;
      int accent = Ui.ACCENT | 0xFF000000;
      float cw = Math.min(340.0F, sw - 24.0F);
      float ch = 214.0F;
      float x = (sw - cw) / 2.0F;
      float y = Math.max(10.0F, (sh - ch) / 2.0F);
      float in = Ui.easeOut(clamp(t / 0.35F));
      float cy = y + (1.0F - in) * 10.0F;
      this.withAlpha(
         in,
         () -> {
            Ui.round(ctx, x + 1.0F, cy + 4.0F, cw, ch, 14.0F, Colors.withAlpha(0, 0.4F));
            Ui.round(ctx, x, cy, cw, ch, 14.0F, Ui.PANEL_BG);
            Ui.outline(ctx, x, cy, cw, ch, 14.0F, Ui.PANEL_BORDER);
            Ui.round(ctx, x + cw * 0.2F, cy, cw * 0.6F, 1.0F, 0.5F, Colors.withAlpha(accent, 0.5F));
            Gfx.circle(ctx, x + 22.0F, cy + 22.0F, 11.0F, Colors.withAlpha(accent, 0.16F));
            Icons.draw(ctx, this.icon, x + 16.0F, cy + 16.0F, 12.0F, accent);
            Ui.text(ctx, Ui.bold(this.title), x + 40.0F, cy + 13.0F, 1.05F, -1);
            Ui.text(ctx, Ui.t("Quick start  ·  step " + (this.index + 1) + " of " + this.steps.size()), x + 40.0F, cy + 25.0F, 0.68F, -6644573);
            float cxb = x + cw - 22.0F;
            float cyb = cy + 21.0F;
            boolean closeHover = Ui.inside(mouseX, mouseY, cxb - 9.0F, cyb - 9.0F, 18.0F, 18.0F);
            float chv = this.anim("close", closeHover ? 1.0F : 0.0F, 16.0F);
            Gfx.circle(ctx, cxb, cyb, 8.0F, Colors.withAlpha(16777215, 0.05F + 0.08F * chv));
            Icons.draw(ctx, Icons.Type.CLOSE, cxb - 4.0F, cyb - 4.0F, 8.0F, Ui.lerp(-6644573, -1, chv));
            this.hit(cxb - 9.0F, cyb - 9.0F, 18.0F, 18.0F, (b, mx, my) -> this.close());
            float px = x + 18.0F;
            float pw = cw - 36.0F;
            float gap = 4.0F;
            float seg = (pw - gap * (this.steps.size() - 1)) / this.steps.size();
            float shown = this.anim("index", this.index, 12.0F);

            for (int i = 0; i < this.steps.size(); i++) {
               float sx = px + i * (seg + gap);
               Ui.round(ctx, sx, cy + 42.0F, seg, 3.0F, 1.5F, Colors.withAlpha(16777215, 0.08F));
               float fill = clamp(shown - i + 1.0F);
               if (fill > 0.0F) {
                  Ui.round(ctx, sx, cy + 42.0F, seg * fill, 3.0F, 1.5F, accent);
               }
            }

            float slide = (this.index - shown) * 26.0F;
            float fade = 1.0F - Math.min(1.0F, Math.abs(this.index - shown));
            Guide.Step step = this.steps.get(this.index);
            float vx = x + 18.0F;
            float vy = cy + 56.0F;
            float vw = 112.0F;
            float vh = 108.0F;
            this.withAlpha(fade, () -> {
               Ui.round(ctx, vx + slide, vy, vw, vh, 10.0F, Colors.withAlpha(0, 0.32F));
               Ui.outline(ctx, vx + slide, vy, vw, vh, 10.0F, Colors.withAlpha(16777215, 0.06F));
               GuideArt.draw(ctx, step, vx + slide, vy, vw, vh, t, accent);
               float txx = vx + vw + 14.0F + slide;
               float tw = x + cw - 18.0F - (vx + vw + 14.0F);
               Gfx.circle(ctx, txx + 7.0F, vy + 8.0F, 7.0F, accent);
               Text num = Ui.bold(String.valueOf(this.index + 1));
               Ui.text(ctx, num, txx + 7.0F - Ui.width(num) * 0.75F / 2.0F, vy + 5.0F, 0.75F, -15724268);
               Ui.text(ctx, Ui.bold(step.title()), txx + 19.0F, vy + 3.5F, 0.95F, -1);
               float ly = vy + 21.0F;

               for (String line : wrap(step.body(), tw, 0.78F)) {
                  Ui.text(ctx, Ui.t(line), txx, ly, 0.78F, -6644573);
                  ly += 10.0F;
               }

               float kx = txx;
               ly += 4.0F;

               for (int ix = 0; ix < step.keys().length; ix++) {
                  String k = step.keys()[ix];
                  float press = (float)Math.max(0.0, Math.sin(t * 3.2 - ix * 0.9));
                  float kw = Math.max(18.0F, Ui.width(k) * 0.8F + 12.0F);
                  keycap(ctx, kx, ly + press * 1.5F, kw, 17.0F, k, press, accent);
                  kx += kw + 6.0F;
               }
            });
            float bh = 22.0F;
            float by = cy + ch - bh - 14.0F;
            float bw = 92.0F;
            boolean first = this.index == 0;
            boolean last = this.index == this.steps.size() - 1;
            float nx = x + cw - 18.0F - bw;
            boolean nextHover = Ui.inside(mouseX, mouseY, nx, by, bw, bh);
            Ui.labelButton(
               ctx,
               nx,
               by,
               bw,
               bh,
               last ? Icons.Type.CHECK : Icons.Type.PLAY,
               last ? "Got it" : "Next",
               this.anim("next", nextHover ? 1.0F : 0.0F, 16.0F),
               true
            );
            this.hit(nx, by, bw, bh, (b, mx, my) -> this.next());
            if (!first) {
               float bx = nx - bw - 8.0F;
               boolean backHover = Ui.inside(mouseX, mouseY, bx, by, bw, bh);
               Ui.labelButton(ctx, bx, by, bw, bh, Icons.Type.SKIP_PREV, "Back", this.anim("back", backHover ? 1.0F : 0.0F, 16.0F), false);
               this.hit(bx, by, bw, bh, (b, mx, my) -> this.back());
            }

            Ui.text(ctx, Ui.t("← → to move  ·  Esc to close"), x + 18.0F, by + 7.0F, 0.66F, -10131602);
         }
      );
   }

   private static void keycap(DrawContext ctx, float x, float y, float w, float h, String key, float press, int accent) {
      Ui.round(ctx, x, y + 2.0F - press * 1.5F, w, h, 4.0F, Colors.withAlpha(0, 0.5F));
      Ui.round(ctx, x, y, w, h - 2.0F, 4.0F, Ui.lerp(-14013131, Colors.withAlpha(accent, 0.95F), press * 0.85F));
      Ui.outline(ctx, x, y, w, h - 2.0F, 4.0F, Colors.withAlpha(16777215, 0.14F));
      Text label = Ui.bold(key);
      Ui.text(ctx, label, x + (w - Ui.width(label) * 0.8F) / 2.0F, y + 4.0F, 0.8F, Ui.lerp(-1, -15724268, press * 0.85F));
   }

   private void next() {
      if (this.index < this.steps.size() - 1) {
         this.index++;
         UiSounds.toggle(true);
      } else {
         this.close();
      }
   }

   private void back() {
      if (this.index > 0) {
         this.index--;
         UiSounds.toggle(false);
      }
   }

   private static List<String> wrap(String text, float width, float scale) {
      List<String> out = new ArrayList<>();
      StringBuilder line = new StringBuilder();

      for (String word : text.split(" ")) {
         String tryLine = line.length() == 0 ? word : line + " " + word;
         if (Ui.width(tryLine) * scale > width && line.length() > 0) {
            out.add(line.toString());
            line = new StringBuilder(word);
         } else {
            line = new StringBuilder(tryLine);
         }
      }

      if (line.length() > 0) {
         out.add(line.toString());
      }

      return out;
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      this.dispatchClick(click.x(), click.y(), click.button());
      return true;
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      int key = input.key();
      if (key == 256) {
         this.close();
      } else if (key == 262 || key == 257 || key == 335 || key == 32) {
         this.next();
      } else if (key == 263) {
         this.back();
      }

      return true;
   }

   private static float clamp(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }
}
