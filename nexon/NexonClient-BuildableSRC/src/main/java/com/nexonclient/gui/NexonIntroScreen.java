package com.nexonclient.gui;

import com.nexonclient.util.Colors;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import java.awt.geom.Arc2D;
import java.awt.geom.Ellipse2D.Double;
import java.util.Random;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public class NexonIntroScreen extends Screen {
   private static final float LENGTH = 2.9F;
   private static final float FILLED = 2.15F;
   private static final float FADE = 2.5F;
   private static final int SPECKS = 46;
   private static final int BACKGROUND = -16250612;
   private final Screen next;
   private final float[] sx = new float[46];
   private final float[] sy = new float[46];
   private final float[] ss = new float[46];
   private final float[] sp = new float[46];
   private long start = -1L;
   private long lastNanos;
   private boolean done;

   public NexonIntroScreen(Screen next) {
      super(Text.literal("NexonClientCRACKEDBYM4"));
      this.next = next;
      Random r = new Random();

      for (int i = 0; i < 46; i++) {
         this.sx[i] = r.nextFloat();
         this.sy[i] = r.nextFloat();
         this.ss[i] = 0.4F + r.nextFloat() * 1.0F;
         this.sp[i] = r.nextFloat() * 6.28F;
      }
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      long now = System.nanoTime();
      if (this.client != null && this.client.getOverlay() != null) {
         context.fill(0, 0, this.width, this.height, -16250612);
         this.start = -1L;
         this.lastNanos = 0L;
      } else {
         if (this.start < 0L) {
            this.start = now;
         }

         float dt = this.lastNanos == 0L ? 0.016F : Math.min(0.1F, (float)(now - this.lastNanos) / 1.0E9F);
         this.lastNanos = now;
         UiSettings.tick(dt);
         Gfx.beginFrame();
         float t = (float)(now - this.start) / 1.0E9F;
         if (t >= 2.9F) {
            this.finish();
         } else {
            float w = this.width;
            float h = this.height;
            context.fill(0, 0, this.width, this.height, -16250612);
            float out = t > 2.5F ? 1.0F - clamp((t - 2.5F) / 0.4000001F) : 1.0F;
            float in = Ui.easeOut(clamp(t / 0.35F));
            int accent = Ui.ACCENT | 0xFF000000;
            float cx = w / 2.0F;
            float cy = h * 0.45F;
            float r = Math.max(22.0F, Math.min(34.0F, Math.min(w, h) * 0.075F));

            try {
               float breathe = 0.85F + 0.15F * (float)Math.sin(t * 2.4);
               float g = r * 7.0F;
               Gfx.alpha = out * in;
               Gfx.image(context, "intro_glow", cx - g / 2.0F, cy - g / 2.0F, g, g, Colors.withAlpha(accent, 0.16F * breathe), NexonIntroScreen::paintGlow);

               for (int i = 0; i < 46; i++) {
                  float y = (this.sy[i] - t * 0.014F * this.ss[i]) % 1.0F;
                  if (y < 0.0F) {
                     y++;
                  }

                  float tw = 0.35F + 0.65F * (0.5F + 0.5F * (float)Math.sin(t * 2.2F + this.sp[i]));
                  int a = Math.round(70.0F * tw * in);
                  Gfx.circle(context, this.sx[i] * w, y * h, this.ss[i] * 0.7F, a << 24 | 16777215);
               }

               float s = (r + 10.0F) * 2.0F;
               float fill = easeInOut(clamp((t - 0.2F) / 1.95F));
               int sweep = Math.min(360, Math.max(12, Math.round(fill * 90.0F) * 4));
               Gfx.image(
                  context,
                  "intro_track",
                  cx - s / 2.0F,
                  cy - s / 2.0F,
                  s,
                  s,
                  Colors.withAlpha(16777215, 0.08F),
                  (gr, pw, ph) -> paintArc(gr, pw, r, s, 360, false)
               );
               float spin = (float)(t * 320.0) * (1.0F - 0.5F * fill);
               Matrix3x2fStack m = context.getMatrices();
               m.pushMatrix();
               m.translate(cx, cy);
               m.rotate((float)Math.toRadians(spin));
               Gfx.image(context, "intro_arc_" + sweep, -s / 2.0F, -s / 2.0F, s, s, accent, (gr, pw, ph) -> paintArc(gr, pw, r, s, sweep, true));
               m.popMatrix();
               float k = clamp((t - 2.15F) / 0.45F);
               if (k > 0.0F && k < 1.0F) {
                  float grow = 1.0F + 0.45F * Ui.easeOut(k);
                  m.pushMatrix();
                  m.translate(cx, cy);
                  m.scale(grow, grow);
                  Gfx.image(
                     context,
                     "intro_track",
                     -s / 2.0F,
                     -s / 2.0F,
                     s,
                     s,
                     Colors.withAlpha(accent, 0.55F * (1.0F - k)),
                     (gr, pw, ph) -> paintArc(gr, pw, r, s, 360, false)
                  );
                  m.popMatrix();
               }

               float pop = 1.0F + 0.08F * (float)Math.sin(Math.PI * k);
               float logoIn = Ui.easeOut(clamp((t - 0.1F) / 0.5F));
               float logo = r * 1.25F * pop * (0.85F + 0.15F * logoIn);
               Gfx.alpha = out * logoIn;
               NexonLogo.draw(context, cx - logo / 2.0F, cy - logo / 2.0F, logo, Ui.ACCENT, 1.0F);
               float titleIn = Ui.easeOut(clamp((t - 0.25F) / 0.5F));
               float ty = cy + r + 24.0F;
               Gfx.alpha = out * titleIn;
               Ui.centered(context, Ui.bold("NexonClientCRACKEDBYM4"), cx, ty + (1.0F - titleIn) * 8.0F, 1.6F, -855050);
               float statusIn = Ui.easeOut(clamp((t - 0.45F) / 0.5F));
               Gfx.alpha = out * statusIn;
               float sy = ty + 22.0F;
               if (k > 0.0F) {
                  Text ready = Ui.bold("Ready");
                  float rw = Ui.width(ready, 0.8F) + 12.0F;
                  Icons.draw(context, Icons.Type.CHECK, cx - rw / 2.0F, sy - 1.0F, 8.0F, accent);
                  Ui.text(context, ready, cx - rw / 2.0F + 12.0F, sy, 0.8F, Colors.lighten(accent, 0.2F));
               } else {
                  String what = fill < 0.45F ? "Loading modules" : "Applying your theme";
                  Ui.centered(context, Ui.t(what + "  ·  " + Math.round(fill * 100.0F) + "%"), cx, sy, 0.8F, -9539464);
               }
            } finally {
               Gfx.alpha = 1.0F;
            }
         }
      }
   }

   static void paintGlow(Graphics2D g, int pw, int ph) {
      float r = Math.min(pw, ph) / 2.0F;
      g.setPaint(
         new RadialGradientPaint(
            pw / 2.0F,
            ph / 2.0F,
            r,
            new float[]{0.0F, 0.35F, 1.0F},
            new Color[]{new Color(255, 255, 255, 200), new Color(255, 255, 255, 70), new Color(255, 255, 255, 0)}
         )
      );
      g.fill(new Double(0.0, 0.0, pw, ph));
   }

   private static void paintArc(Graphics2D g, int pw, float r, float size, int sweep, boolean glow) {
      double k = (double)pw / size;
      double rr = r * k;
      double c = pw / 2.0;
      double stroke = 3.0 * k;
      Arc2D arc = new java.awt.geom.Arc2D.Double(c - rr, c - rr, rr * 2.0, rr * 2.0, 90.0, -sweep, 0);
      if (glow) {
         for (int i = 3; i >= 1; i--) {
            g.setColor(new Color(255, 255, 255, 14 + (3 - i) * 12));
            g.setStroke(new BasicStroke((float)(stroke + i * 2.6 * k), 1, 1));
            g.draw(arc);
         }
      }

      g.setColor(Color.WHITE);
      g.setStroke(new BasicStroke((float)stroke, 1, 1));
      g.draw(arc);
   }

   private static float clamp(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }

   private static float easeInOut(float t) {
      return t < 0.5F ? 4.0F * t * t * t : 1.0F - (float)Math.pow(-2.0F * t + 2.0F, 3.0) / 2.0F;
   }

   private void finish() {
      if (!this.done) {
         this.done = true;
         if (this.client != null) {
            this.client.setScreen(this.next);
         }
      }
   }

   private boolean skippable() {
      return this.start > 0L && System.nanoTime() - this.start > 500000000L;
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      if (this.skippable()) {
         this.finish();
      }

      return true;
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      if (this.skippable()) {
         this.finish();
      }

      return true;
   }

   @Override
   public boolean shouldCloseOnEsc() {
      return false;
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }
}
