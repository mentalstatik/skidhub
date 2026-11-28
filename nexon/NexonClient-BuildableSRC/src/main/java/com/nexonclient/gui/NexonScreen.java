package com.nexonclient.gui;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.util.Colors;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.LinearGradientPaint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public abstract class NexonScreen extends Screen {
   private static final long RIPPLE_MS = 520L;
   private final List<NexonScreen.Hit> hits = new ArrayList<>();
   private final List<NexonScreen.Ripple> ripples = new ArrayList<>();
   private final Map<Object, float[]> anims = new HashMap<>();
   private long lastFrameNanos = -1L;
   private float open;
   private boolean closing;
   protected float dt;
   private int lastMouseX = Integer.MIN_VALUE;
   private int lastMouseY;
   private String lastHover;
   private static final int[] PRESETS = new int[]{-45747, -24765, -9923, -7610290, -13707917, -13903399, -12743681, -6591489, -36904, -1};
   private ColorSetting picker;
   private float pickerAnchorX;
   private float pickerAnchorY;
   private boolean pickerCustom;
   private float pickH;
   private float pickS;
   private float pickV;
   private float pickA;
   private BiConsumer<Double, Double> dragXY;

   protected NexonScreen(Text title) {
      super(title);
   }

   protected abstract void renderScreen(DrawContext var1, int var2, int var3);

   protected void finishClose() {
      super.close();
   }

   @Override
   protected void init() {
      super.init();
      if (!this.closing) {
         if (this.open <= 0.0F) {
            UiSounds.open();
         }

         this.open = 0.0F;
      }
   }

   @Override
   public final void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      long now = System.nanoTime();
      this.dt = this.lastFrameNanos < 0L ? 0.0F : Math.min(0.1F, (float)(now - this.lastFrameNanos) / 1.0E9F);
      this.lastFrameNanos = now;
      UiSettings.tick(this.dt);
      Gfx.beginFrame();
      if (!UiSettings.animations) {
         this.dt = 1.0F;
      }

      this.hits.clear();
      this.open = Ui.approach(this.open, this.closing ? 0.0F : 1.0F, this.dt, this.closing ? 18.0F : 12.0F);
      if (this.closing && this.open < 0.04F) {
         this.closing = false;
         this.finishClose();
      } else {
         float e = this.open;
         float scale = 0.95F + 0.05F * e;
         float ui = this.uiScale();
         int realW = this.width;
         int realH = this.height;
         int vw = Math.round(realW / ui);
         int vh = Math.round(realH / ui);
         int mx = (int)Math.floor(mouseX / ui);
         int my = (int)Math.floor(mouseY / ui);
         Matrix3x2fStack m = context.getMatrices();
         m.pushMatrix();
         m.scale(ui, ui);
         m.translate(vw / 2.0F, vh / 2.0F + (1.0F - e) * 8.0F);
         m.scale(scale, scale);
         m.translate(-vw / 2.0F, -vh / 2.0F);
         Gfx.alpha = e;
         Gfx.uiScale = ui;
         this.width = vw;
         this.height = vh;

         try {
            this.renderScreen(context, mx, my);
            this.renderColorPicker(context, mx, my);
            this.renderRipples(context);
            this.hoverSound(mx, my);
         } finally {
            this.width = realW;
            this.height = realH;
            Gfx.alpha = 1.0F;
            Gfx.uiScale = 1.0F;
            m.popMatrix();
         }
      }
   }

   protected boolean interactive() {
      return !this.closing && this.open > 0.85F;
   }

   @Override
   public void close() {
      if (!this.closing) {
         this.closing = true;
         UiSounds.close();
      }
   }

   protected float anim(Object key, float target, float speed) {
      float[] v = this.anims.computeIfAbsent(key, k -> new float[]{target});
      v[0] = Ui.approach(v[0], target, this.dt, speed);
      return v[0];
   }

   protected float anim(Object key, float initial, float target, float speed) {
      float[] v = this.anims.computeIfAbsent(key, k -> new float[]{initial});
      v[0] = Ui.approach(v[0], target, this.dt, speed);
      return v[0];
   }

   protected void resetAnim(Object key, float value) {
      this.anims.put(key, new float[]{value});
   }

   protected void withAlpha(float alpha, Runnable draw) {
      float before = Gfx.alpha;
      Gfx.alpha = before * Math.max(0.0F, Math.min(1.0F, alpha));

      try {
         draw.run();
      } finally {
         Gfx.alpha = before;
      }
   }

   protected void hit(float x, float y, float w, float h, NexonScreen.Action action) {
      this.hits.add(new NexonScreen.Hit(new NexonScreen.Area(x, y, w, h), null, action, true));
   }

   protected void hit(NexonScreen.Area clip, float x, float y, float w, float h, NexonScreen.Action action) {
      this.hits.add(new NexonScreen.Hit(new NexonScreen.Area(x, y, w, h), clip, action, true));
   }

   protected void quietHit(NexonScreen.Area clip, float x, float y, float w, float h, NexonScreen.Action action) {
      this.hits.add(new NexonScreen.Hit(new NexonScreen.Area(x, y, w, h), clip, action, false));
   }

   protected float uiScale() {
      return 1.0F;
   }

   protected double ux(double raw) {
      return raw / this.uiScale();
   }

   protected boolean dispatchClick(double rawX, double rawY, int button) {
      if (!this.interactive()) {
         return false;
      } else {
         double mx = this.ux(rawX);
         double my = this.ux(rawY);

         for (int i = this.hits.size() - 1; i >= 0; i--) {
            NexonScreen.Hit hit = this.hits.get(i);
            if ((hit.clip() == null || hit.clip().contains(mx, my)) && hit.area().contains(mx, my)) {
               hit.action().run(button, mx, my);
               if (hit.ripple()) {
                  UiSounds.click();
               }

               return true;
            }
         }

         return false;
      }
   }

   private void hoverSound(int mouseX, int mouseY) {
      boolean moved = mouseX != this.lastMouseX || mouseY != this.lastMouseY;
      boolean first = this.lastMouseX == Integer.MIN_VALUE;
      this.lastMouseX = mouseX;
      this.lastMouseY = mouseY;
      if (moved && this.interactive()) {
         String key = null;

         for (int i = this.hits.size() - 1; i >= 0; i--) {
            NexonScreen.Hit hit = this.hits.get(i);
            if (hit.ripple() && (hit.clip() == null || hit.clip().contains(mouseX, mouseY)) && hit.area().contains(mouseX, mouseY)) {
               key = Math.round(hit.area().x()) + ":" + Math.round(hit.area().y()) + ":" + Math.round(hit.area().w());
               break;
            }
         }

         if (key != null && !key.equals(this.lastHover) && !first) {
            UiSounds.hover();
         }

         this.lastHover = key;
      }
   }

   private void renderRipples(DrawContext ctx) {
      long now = System.currentTimeMillis();
      Iterator<NexonScreen.Ripple> it = this.ripples.iterator();

      while (it.hasNext()) {
         NexonScreen.Ripple r = it.next();
         float t = (float)(now - r.start()) / 520.0F;
         if (t >= 1.0F) {
            it.remove();
         } else {
            NexonScreen.Area c = r.clip();
            if (!(c.w() <= 0.0F) && !(c.h() <= 0.0F)) {
               int alpha = Math.round(44.0F * (1.0F - t) * (1.0F - t));
               ctx.enableScissor((int)Math.floor(c.x()), (int)Math.floor(c.y()), (int)Math.ceil(c.x() + c.w()), (int)Math.ceil(c.y() + c.h()));
               Gfx.circle(ctx, r.x(), r.y(), Math.max(1.0F, r.radius() * Ui.easeOut(t)), alpha << 24 | 16777215);
               ctx.disableScissor();
            }
         }
      }
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      if (this.client != null && this.client.world != null) {
         int dim = Math.round((Ui.SCREEN_DIM >>> 24 & 0xFF) * this.open);
         context.fill(0, 0, this.width, this.height, dim << 24);
      } else {
         super.renderBackground(context, mouseX, mouseY, deltaTicks);
      }
   }

   protected void openColorPicker(ColorSetting setting, float x, float y) {
      if (this.picker == setting) {
         this.picker = null;
      } else {
         this.picker = setting;
         this.pickerAnchorX = x;
         this.pickerAnchorY = y;
         int c = setting.get();
         float[] hsv = Color.RGBtoHSB(c >> 16 & 0xFF, c >> 8 & 0xFF, c & 0xFF, null);
         this.pickH = hsv[0];
         this.pickS = hsv[1];
         this.pickV = hsv[2];
         this.pickA = (c >>> 24 & 0xFF) / 255.0F;
         if (this.pickA <= 0.0F) {
            this.pickA = 1.0F;
         }

         this.pickerCustom = false;
         this.resetAnim("picker", 0.0F);
      }
   }

   protected boolean colorPickerOpen() {
      return this.picker != null;
   }

   private void applyPicked() {
      int rgb = Color.HSBtoRGB(this.pickH, this.pickS, this.pickV) & 16777215;
      this.picker.set(Math.round(this.pickA * 255.0F) << 24 | rgb);
   }

   private void renderColorPicker(DrawContext ctx, int mouseX, int mouseY) {
      if (this.picker != null) {
         ColorSetting cs = this.picker;
         float in = Ui.easeOut(this.anim("picker", 1.0F, 14.0F));
         float w = 154.0F;
         float custom = this.anim("pickerCustom", this.pickerCustom ? 1.0F : 0.0F, 14.0F);
         float h = 58.0F + 112.0F * custom;
         float x = Math.max(6.0F, Math.min(this.width - w - 6.0F, this.pickerAnchorX - w / 2.0F));
         float y = this.pickerAnchorY + 8.0F;
         if (y + h > this.height - 6) {
            y = Math.max(6.0F, this.pickerAnchorY - h - 8.0F);
         }

         float px = x;
         float py = y;
         this.quietHit(null, 0.0F, 0.0F, this.width, this.height, (b, mx, my) -> this.picker = null);
         this.withAlpha(in, () -> {
            Ui.round(ctx, x, py + (1.0F - in) * 4.0F, w, h, 9.0F, Colors.withAlpha(Ui.PANEL_BASE, 0.97F));
            Ui.outline(ctx, x, py + (1.0F - in) * 4.0F, w, h, 9.0F, 1090519039);
         });
         float top = py + (1.0F - in) * 4.0F;
         this.quietHit(null, x, top, w, h, (b, mx, my) -> {});
         Ui.text(ctx, Ui.bold("Colour"), x + 9.0F, top + 8.0F, -1447444);
         String hex = String.format("#%06X", cs.get() & 16777215);
         Text hexT = Ui.t(hex);
         Ui.text(ctx, hexT, x + w - 9.0F - Ui.width(hexT, 0.8F), top + 9.0F, 0.8F, -6644573);
         float sw = 11.0F;
         float gap = (w - 18.0F - sw * PRESETS.length) / (PRESETS.length - 1);

         for (int i = 0; i < PRESETS.length; i++) {
            int pc = PRESETS[i];
            float sx = px + 9.0F + i * (sw + gap);
            float sy = top + 23.0F;
            boolean hover = Ui.inside(mouseX, mouseY, sx - 1.0F, sy - 1.0F, sw + 2.0F, sw + 2.0F);
            boolean selected = (cs.get() & 16777215) == (pc & 16777215);
            float g = this.anim("preset:" + i, hover ? 1.0F : 0.0F, 18.0F);
            Gfx.circle(ctx, sx + sw / 2.0F, sy + sw / 2.0F, sw / 2.0F + g, pc);
            if (selected) {
               Ui.outline(ctx, sx - 2.0F, sy - 2.0F, sw + 4.0F, sw + 4.0F, (sw + 4.0F) / 2.0F, -520093697);
            }

            this.quietHit(null, sx - 1.0F, sy - 1.0F, sw + 2.0F, sw + 2.0F, (b, mx, my) -> {
               float[] hsv = Color.RGBtoHSB(pc >> 16 & 0xFF, pc >> 8 & 0xFF, pc & 0xFF, null);
               this.pickH = hsv[0];
               this.pickS = hsv[1];
               this.pickV = hsv[2];
               this.applyPicked();
               NexonClient.moduleManager.save();
               UiSounds.click();
            });
         }

         float by = top + 39.0F;
         boolean bHover = Ui.inside(mouseX, mouseY, px + 9.0F, by, w - 18.0F, 13.0F);
         float bh = this.anim("customBtn", bHover ? 1.0F : 0.0F, 16.0F);
         Ui.button(ctx, px + 9.0F, by, w - 18.0F, 13.0F, 4.0F, bh, custom);
         Text label = Ui.bold(this.pickerCustom ? "Custom  -" : "Custom  +");
         Ui.text(ctx, label, px + (w - Ui.width(label, 0.8F)) / 2.0F, by + 3.5F, 0.8F, -1447444);
         this.quietHit(null, px + 9.0F, by, w - 18.0F, 13.0F, (b, mx, my) -> this.pickerCustom = !this.pickerCustom);
         if (!(custom < 0.02F)) {
            float cx = px + 9.0F;
            float cw = w - 18.0F;
            float cy = by + 19.0F;
            float alpha = Math.max(0.0F, (custom - 0.3F) / 0.7F);
            ctx.enableScissor((int)px, (int)top, (int)(px + w), (int)(top + h));
            this.withAlpha(
               alpha,
               () -> {
                  int hueKey = Math.round(this.pickH * 180.0F);
                  float hue = hueKey / 180.0F;
                  Gfx.image(ctx, "picker_sv_" + hueKey, cx, cy, cw, 66.0F, -1, (g, iw, ih) -> {
                     g.setPaint(new GradientPaint(0.0F, 0.0F, Color.WHITE, iw, 0.0F, Color.getHSBColor(hue, 1.0F, 1.0F)));
                     g.fillRect(0, 0, iw, ih);
                     g.setPaint(new GradientPaint(0.0F, 0.0F, new Color(0, 0, 0, 0), 0.0F, ih, Color.BLACK));
                     g.fillRect(0, 0, iw, ih);
                  });
                  Ui.outline(ctx, cx, cy, cw, 66.0F, 2.0F, 822083583);
                  float kx = cx + this.pickS * cw;
                  float ky = cy + (1.0F - this.pickV) * 66.0F;
                  Gfx.circle(ctx, kx, ky, 4.0F, -1);
                  Gfx.circle(ctx, kx, ky, 2.8F, 0xFF000000 | Color.HSBtoRGB(this.pickH, this.pickS, this.pickV) & 16777215);
                  float hyx = cy + 72.0F;
                  Gfx.image(ctx, "picker_hue", cx, hyx, cw, 7.0F, -1, (g, iw, ih) -> {
                     float[] f = new float[]{0.0F, 0.16666667F, 0.33333334F, 0.5F, 0.6666667F, 0.8333333F, 1.0F};
                     Color[] c = new Color[7];

                     for (int ix = 0; ix < 7; ix++) {
                        c[ix] = Color.getHSBColor(f[ix], 1.0F, 1.0F);
                     }

                     g.setPaint(new LinearGradientPaint(0.0F, 0.0F, iw, 0.0F, f, c));
                     g.fillRoundRect(0, 0, iw, ih, ih, ih);
                  });
                  Gfx.circle(ctx, cx + this.pickH * cw, hyx + 3.5F, 4.0F, -1);
                  float ayx = hyx + 13.0F;
                  int rgb = Color.HSBtoRGB(this.pickH, this.pickS, this.pickV) & 16777215;
                  Ui.round(ctx, cx, ayx, cw, 7.0F, 3.5F, -14013391);
                  int steps = 12;

                  for (int i = 0; i < steps; i++) {
                     float t0 = (float)i / steps;
                     Ui.round(
                        ctx,
                        cx + cw * t0,
                        ayx,
                        cw / steps + 0.5F,
                        7.0F,
                        i != 0 && i != steps - 1 ? 0.0F : 3.5F,
                        Math.round(255.0F * (t0 + 0.5F / steps)) << 24 | rgb
                     );
                  }

                  Gfx.circle(ctx, cx + this.pickA * cw, ayx + 3.5F, 4.0F, -1);
               }
            );
            ctx.disableScissor();
            if (custom > 0.95F) {
               float hy = cy + 72.0F;
               float ay = hy + 13.0F;
               this.quietHit(null, cx - 2.0F, cy - 2.0F, cw + 4.0F, 70.0F, (b, mx, my) -> this.startDrag((dx, dy) -> {
                  this.pickS = clamp01((float)((dx - cx) / cw));
                  this.pickV = 1.0F - clamp01((float)((dy - cy) / 66.0));
                  this.applyPicked();
               }, mx, my));
               this.quietHit(null, cx - 2.0F, hy - 3.0F, cw + 4.0F, 13.0F, (b, mx, my) -> this.startDrag((dx, dy) -> {
                  this.pickH = Math.min(0.999F, clamp01((float)((dx - cx) / cw)));
                  this.applyPicked();
               }, mx, my));
               this.quietHit(null, cx - 2.0F, ay - 3.0F, cw + 4.0F, 13.0F, (b, mx, my) -> this.startDrag((dx, dy) -> {
                  this.pickA = clamp01((float)((dx - cx) / cw));
                  this.applyPicked();
               }, mx, my));
            }
         }
      }
   }

   private void startDrag(BiConsumer<Double, Double> drag, double mx, double my) {
      this.dragXY = drag;
      drag.accept(mx, my);
   }

   private static float clamp01(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }

   @Override
   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      if (this.dragXY != null) {
         this.dragXY.accept(this.ux(click.x()), this.ux(click.y()));
         return true;
      } else {
         return super.mouseDragged(click, offsetX, offsetY);
      }
   }

   @Override
   public boolean mouseReleased(Click click) {
      if (this.dragXY != null) {
         this.dragXY = null;
         NexonClient.moduleManager.save();
         return true;
      } else {
         return super.mouseReleased(click);
      }
   }

   protected interface Action {
      void run(int var1, double var2, double var4);
   }

   protected record Area(float x, float y, float w, float h) {
      public boolean contains(double mx, double my) {
         return Ui.inside(mx, my, this.x, this.y, this.w, this.h);
      }

      NexonScreen.Area intersect(NexonScreen.Area o) {
         float x1 = Math.max(this.x, o.x);
         float y1 = Math.max(this.y, o.y);
         float x2 = Math.min(this.x + this.w, o.x + o.w);
         float y2 = Math.min(this.y + this.h, o.y + o.h);
         return new NexonScreen.Area(x1, y1, Math.max(0.0F, x2 - x1), Math.max(0.0F, y2 - y1));
      }
   }

   private record Hit(NexonScreen.Area area, NexonScreen.Area clip, NexonScreen.Action action, boolean ripple) {
   }

   private record Ripple(float x, float y, NexonScreen.Area clip, long start, float radius) {
   }
}
