package com.nexonclient.modules.misc;

import com.nexonclient.gui.Gfx;
import com.nexonclient.gui.HudStyle;
import com.nexonclient.gui.HudText;
import com.nexonclient.gui.HudWidget;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Colors;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D.Double;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.text.MutableText;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;

public class RadarModule extends Module implements HudWidget {
   private static final AtomicBoolean HUD_REGISTERED = new AtomicBoolean(false);
   private static final int SUS = -4952833;
   private static RadarModule instance;
   private final SliderSetting scale = this.addSetting(new SliderSetting("Scale", 0.6F, 2.0F, 1.0F, 0.05F));
   private final SliderSetting xPercent = this.addSetting(new SliderSetting("X Position", 0.0F, 100.0F, 98.0F, 0.5F));
   private final SliderSetting yPercent = this.addSetting(new SliderSetting("Y Position", 0.0F, 100.0F, 30.0F, 0.5F));
   private final SliderSetting range = this.addSetting(new SliderSetting("Range", 16.0F, 256.0F, 64.0F, 4.0F, " blocks"));
   private final SliderSetting opacity = this.addSetting(new SliderSetting("Background opacity", 0.1F, 1.0F, 0.6F, 0.05F));
   private final BooleanSetting names = this.addSetting(new BooleanSetting("Player names", false));
   private final BooleanSetting hostiles = this.addSetting(new BooleanSetting("Hostile mobs", false));
   private final BooleanSetting edgePlayers = this.addSetting(new BooleanSetting("Far players on edge", true));
   private final BooleanSetting susChunks = this.addSetting(new BooleanSetting("Sus chunks", true));
   private final SliderSetting susRange = this.addSetting(new SliderSetting("Sus chunk max distance", 100.0F, 5000.0F, 1500.0F, 50.0F, " blocks"));
   private final SliderSetting susGlow = this.addSetting(new SliderSetting("Sus chunk glow", 0.0F, 100.0F, 75.0F, 5.0F, "%"));
   private final float[] bounds = new float[4];

   public RadarModule() {
      super("Radar", "VISUALS", "Round radar that shows nearby players with their heads, and sus chunk bases.");
      this.susRange.visibleWhen(this.susChunks::get);
      this.susGlow.visibleWhen(this.susChunks::get);
      instance = this;
   }

   public static void init() {
      if (instance != null && HUD_REGISTERED.compareAndSet(false, true)) {
         HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("nexonclient", "radar_hud"), instance::render);
      }
   }

   private void render(DrawContext ctx, RenderTickCounter tickCounter) {
      if (this.isEnabled()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null && mc.world != null && !mc.options.hudHidden) {
            HudStyle.frame();
            float tick = tickCounter.getTickProgress(true);
            float s = this.scale.getFloat();
            float d = 96.0F * s;
            float r = d / 2.0F;
            float sw = ctx.getScaledWindowWidth();
            float sh = ctx.getScaledWindowHeight();
            float x = HudStyle.clamp(sw * this.xPercent.getFloat() / 100.0F - (this.xPercent.getFloat() > 50.0F ? d : 0.0F), d, sw);
            float y = HudStyle.clamp(sh * this.yPercent.getFloat() / 100.0F, d, sh);
            float cx = x + r;
            float cy = y + r;
            this.bounds[0] = x;
            this.bounds[1] = y;
            this.bounds[2] = d;
            this.bounds[3] = d;
            Gfx.circle(ctx, cx, cy, r, HudStyle.panelColor(this.opacity.getFloat()));
            Gfx.image(ctx, "radar_rings", x, y, d, d, -1, (g, w, h) -> {
               float px = w / d;
               g.setColor(new Color(255, 255, 255, 46));
               g.setStroke(new BasicStroke(Math.max(1.0F, px)));
               g.draw(new Double(w / 6.0, h / 6.0, w * 2 / 3.0, h * 2 / 3.0));
               g.draw(new Double(w / 3.0, h / 3.0, w / 3.0, h / 3.0));
               g.setColor(new Color(255, 255, 255, 30));
               g.draw(new java.awt.geom.Line2D.Double(w / 2.0, 3.0F * px, w / 2.0, h - 3.0F * px));
               g.draw(new java.awt.geom.Line2D.Double(3.0F * px, h / 2.0, w - 3.0F * px, h / 2.0));
               g.setColor(new Color(255, 255, 255, 70));
               g.setStroke(new BasicStroke(Math.max(1.0F, 1.2F * px)));
               g.draw(new Double(0.6 * px, 0.6 * px, w - 1.2 * px, h - 1.2 * px));
            });
            float yaw = (float)Math.toRadians(mc.player.getYaw(tick));
            double fx = -Math.sin(yaw);
            double fz = Math.cos(yaw);
            double rx = -Math.cos(yaw);
            double rz = -Math.sin(yaw);
            Vec3d me = mc.player.getLerpedPos(tick);
            double scaleToPx = (r - 6.0F * s) / this.range.getFloat();
            if (this.susChunks.get()) {
               this.drawSusChunks(ctx, me, fx, fz, rx, rz, cx, cy, r, s, scaleToPx);
            }

            letter(ctx, "N", 0.0, -1.0, fx, fz, rx, rz, cx, cy, r - 8.0F * s, s, HudStyle.accent());
            letter(ctx, "E", 1.0, 0.0, fx, fz, rx, rz, cx, cy, r - 8.0F * s, s, -6644573);
            letter(ctx, "S", 0.0, 1.0, fx, fz, rx, rz, cx, cy, r - 8.0F * s, s, -6644573);
            letter(ctx, "W", -1.0, 0.0, fx, fz, rx, rz, cx, cy, r - 8.0F * s, s, -6644573);
            if (this.hostiles.get()) {
               for (Entity e : mc.world.getEntities()) {
                  if (e instanceof HostileEntity && e.isAlive()) {
                     Vec3d p = e.getLerpedPos(tick);
                     double dx = p.x - me.x;
                     double dz = p.z - me.z;
                     double sx = (dx * rx + dz * rz) * scaleToPx;
                     double sy = -(dx * fx + dz * fz) * scaleToPx;
                     if (!(sx * sx + sy * sy > (r - 4.0F * s) * (r - 4.0F * s))) {
                        Gfx.circle(ctx, (float)(cx + sx), (float)(cy + sy), 1.8F * s, -520136102);
                     }
                  }
               }
            }

            float head = Math.max(6, Math.round(9.0F * s));

            for (AbstractClientPlayerEntity other : mc.world.getPlayers()) {
               if (other != mc.player && !other.isSpectator()) {
                  Vec3d p = other.getLerpedPos(tick);
                  double dx = p.x - me.x;
                  double dz = p.z - me.z;
                  double sx = (dx * rx + dz * rz) * scaleToPx;
                  double sy = -(dx * fx + dz * fz) * scaleToPx;
                  double dist = Math.sqrt(sx * sx + sy * sy);
                  double max = r - head / 2.0F - 3.0F * s;
                  boolean outside = dist > max;
                  if (outside) {
                     if (!this.edgePlayers.get()) {
                        continue;
                     }

                     sx *= max / dist;
                     sy *= max / dist;
                  }

                  float hx = (float)(cx + sx);
                  float hy = (float)(cy + sy);
                  float prev = Gfx.alpha;
                  Gfx.alpha = prev * (outside ? 0.55F : 1.0F);
                  Ui.round(ctx, hx - head / 2.0F - 1.0F, hy - head / 2.0F - 1.0F, head + 2.0F, head + 2.0F, 2.5F, Colors.withAlpha(HudStyle.accent(), 0.9F));
                  Gfx.alpha = prev;
                  PlayerSkinDrawer.draw(ctx, other.getSkin(), Math.round(hx - head / 2.0F), Math.round(hy - head / 2.0F), (int)head);
                  if (this.names.get() && !outside) {
                     MutableText name = HudText.t(other.getName().getString());
                     float ns = HudText.s(0.55F * s);
                     Ui.text(ctx, name, hx - Ui.width(name) * ns / 2.0F, hy + head / 2.0F + 1.5F, ns, -1447444);
                  }
               }
            }

            float arrow = 9.0F * s;
            Icons.draw(ctx, Icons.Type.CHEVRON_UP, cx - arrow / 2.0F, cy - arrow / 2.0F - HudText.s(0.5F * s), arrow, -1);
         }
      }
   }

   private void drawSusChunks(DrawContext ctx, Vec3d me, double fx, double fz, double rx, double rz, float cx, float cy, float r, float s, double scaleToPx) {
      double maxDist = this.susRange.getFloat();
      long now = System.currentTimeMillis();
      float breathe = 0.5F + 0.5F * (float)Math.sin(now / 520.0);
      int sus = SusChunkFinderModuleWrapper.radarColor();
      float glow = this.susGlow.getFloat() / 100.0F;
      float gridRot = (float)Math.atan2(-fx, rx);
      List<float[]> onRadar = new ArrayList<>();

      for (double[] m : SusChunkFinderModuleWrapper.radarMarkers()) {
         double wx = Math.floor(m[0] / 16.0) * 16.0 + 8.0;
         double wz = Math.floor(m[1] / 16.0) * 16.0 + 8.0;
         double dx = wx - me.x;
         double dz = wz - me.z;
         double blocks = Math.sqrt(dx * dx + dz * dz);
         if (!(blocks > maxDist)) {
            double sx = (dx * rx + dz * rz) * scaleToPx;
            double sy = -(dx * fx + dz * fz) * scaleToPx;
            double dist = Math.sqrt(sx * sx + sy * sy);
            float half = (float)Math.max((double)(4.0F * s), Math.min((double)(8.0F * s), 8.0 * scaleToPx));
            if (dist <= r - half * 1.45F - 1.5F * s) {
               onRadar.add(new float[]{(float)(cx + sx), (float)(cy + sy), half, (float)(r - 1.2F * s - dist), (float)((wx * 7.0 + wz * 13.0) % 2600.0)});
            } else {
               double ux = dist < 1.0E-6 ? 0.0 : sx / dist;
               double uy = dist < 1.0E-6 ? -1.0 : sy / dist;
               float ex = (float)(cx + ux * (r - 4.5F * s));
               float ey = (float)(cy + uy * (r - 4.5F * s));
               float size = 7.0F * s;
               float dirRot = (float)Math.atan2(uy, ux) + (float) (Math.PI / 2);
               if (glow > 0.0F) {
                  float near = 1.0F - (float)Math.max(0.0, Math.min(1.0, (blocks - this.range.getFloat()) / Math.max(1.0, maxDist - this.range.getFloat())));
                  stamp(
                     ctx,
                     "radar_sus_rim",
                     cx,
                     cy,
                     48.0F,
                     r,
                     dirRot,
                     Colors.withAlpha(sus, glow * (0.4F + 0.3F * breathe) * (0.45F + 0.55F * near)),
                     RadarModule::paintRim
                  );
                  stamp(ctx, "radar_sus_halo", ex, ey, 12.0F, 4.0F * s, 0.0F, Colors.withAlpha(sus, glow * 0.75F), RadarModule::paintHalo);
               }

               Matrix3x2fStack ms = ctx.getMatrices();
               ms.pushMatrix();
               ms.translate(ex, ey);
               ms.rotate(dirRot);
               Icons.draw(ctx, Icons.Type.CHEVRON_UP, -size / 2.0F, -size / 2.0F, size, Colors.lighten(sus, 0.2F));
               ms.popMatrix();
               String label = blocks >= 1000.0 ? String.format("%.1fk", blocks / 1000.0) : Math.round(blocks) + "m";
               MutableText t = HudText.t(label);
               float ts = HudText.s(0.5F * s);
               float lx = (float)(cx + ux * (r - 12.5F * s));
               float ly = (float)(cy + uy * (r - 12.5F * s));
               Ui.text(ctx, t, lx - Ui.width(t) * ts / 2.0F, ly - 3.0F * ts, ts, Colors.withAlpha(sus, 0.95F));
            }
         }
      }

      if (glow > 0.0F) {
         for (float[] q : onRadar) {
            float half = q[2];
            float room = q[3];
            float wide = Math.min(half / 0.42F * 1.65F, room / 0.88F);
            stamp(
               ctx, "radar_sus_sqglow", q[0], q[1], 16.0F, wide, gridRot, Colors.withAlpha(sus, glow * (0.36F + 0.16F * breathe)), RadarModule::paintSquareGlow
            );
            float tight = Math.min(half / 0.42F, room / 0.88F);
            stamp(
               ctx,
               "radar_sus_sqglow",
               q[0],
               q[1],
               16.0F,
               tight,
               gridRot,
               Colors.withAlpha(Colors.lighten(sus, 0.1F), glow * (0.5F + 0.25F * breathe)),
               RadarModule::paintSquareGlow
            );
            float phase = (float)((now + (long)q[4]) % 2600L) / 2600.0F;
            float pr = Math.min(half / 0.62F * (1.0F + 0.85F * Ui.easeOut(phase)), room / 0.9F);
            stamp(
               ctx,
               "radar_sus_sqping",
               q[0],
               q[1],
               16.0F,
               pr,
               gridRot,
               Colors.withAlpha(Colors.lighten(sus, 0.25F), glow * 0.7F * (1.0F - phase) * (1.0F - phase)),
               RadarModule::paintSquarePing
            );
         }
      }

      for (float[] q : onRadar) {
         float half = q[2];
         stamp(ctx, "radar_sus_sq", q[0], q[1], 16.0F, half / 0.62F, gridRot, Colors.withAlpha(Colors.lighten(sus, 0.12F), 0.95F), RadarModule::paintSquare);
         stamp(ctx, "radar_sus_sqcore", q[0], q[1], 16.0F, half * 0.32F / 0.7F, gridRot, Colors.lighten(sus, 0.55F), RadarModule::paintSquareCore);
      }
   }

   private static void stamp(DrawContext ctx, String key, float x, float y, float baseR, float r, float rot, int color, Gfx.Painter p) {
      if (!(r <= 0.05F) && color >>> 24 != 0) {
         Matrix3x2fStack ms = ctx.getMatrices();
         ms.pushMatrix();
         ms.translate(x, y);
         if (rot != 0.0F) {
            ms.rotate(rot);
         }

         ms.scale(r / baseR, r / baseR);
         Gfx.image(ctx, key, -baseR, -baseR, baseR * 2.0F, baseR * 2.0F, color, p);
         ms.popMatrix();
      }
   }

   private static void field(Graphics2D g, int w, int h, RadarModule.Field f) {
      BufferedImage img = new BufferedImage(w, h, 2);

      for (int y = 0; y < h; y++) {
         for (int x = 0; x < w; x++) {
            double nx = (x + 0.5) / w * 2.0 - 1.0;
            double ny = (y + 0.5) / h * 2.0 - 1.0;
            double d = Math.sqrt(nx * nx + ny * ny);
            double edge = d >= 1.0 ? 0.0 : (d <= 0.96 ? 1.0 : (1.0 - d) / 0.04);
            double a = Math.max(0.0, Math.min(1.0, f.alpha(nx, ny) * edge));
            img.setRGB(x, y, (int)Math.round(a * 255.0) << 24 | 16777215);
         }
      }

      g.drawImage(img, 0, 0, null);
   }

   private static void paintHalo(Graphics2D g, int w, int h) {
      field(g, w, h, (nx, ny) -> Math.exp(-4.5 * (nx * nx + ny * ny)));
   }

   private static void paintRing(Graphics2D g, int w, int h) {
      field(g, w, h, (nx, ny) -> {
         double d = Math.sqrt(nx * nx + ny * ny);
         return Math.exp(-Math.pow((d - 0.72) / 0.07, 2.0)) + 0.35 * Math.exp(-Math.pow((d - 0.72) / 0.2, 2.0));
      });
   }

   private static void paintPing(Graphics2D g, int w, int h) {
      field(g, w, h, (nx, ny) -> Math.exp(-Math.pow((Math.sqrt(nx * nx + ny * ny) - 0.85) / 0.07, 2.0)));
   }

   private static void paintRim(Graphics2D g, int w, int h) {
      field(g, w, h, (nx, ny) -> {
         double d = Math.sqrt(nx * nx + ny * ny);
         double theta = Math.atan2(nx, -ny);
         return Math.exp(-Math.pow((0.93 - d) / 0.1, 2.0)) * Math.exp(-Math.pow(theta / 0.45, 2.0));
      });
   }

   private static double roundedSquare(double nx, double ny, double b, double rc) {
      double qx = Math.abs(nx) - b + rc;
      double qy = Math.abs(ny) - b + rc;
      double ox = Math.max(qx, 0.0);
      double oy = Math.max(qy, 0.0);
      return Math.sqrt(ox * ox + oy * oy) + Math.min(Math.max(qx, qy), 0.0) - rc;
   }

   private static double smooth(double e0, double e1, double x) {
      double t = Math.max(0.0, Math.min(1.0, (x - e0) / (e1 - e0)));
      return t * t * (3.0 - 2.0 * t);
   }

   private static void paintSquareGlow(Graphics2D g, int w, int h) {
      field(g, w, h, (nx, ny) -> {
         double d = roundedSquare(nx, ny, 0.42, 0.14);
         return d <= 0.0 ? 0.72 : 0.5 * Math.exp(-Math.pow(d / 0.12, 2.0)) + 0.22 * Math.exp(-Math.pow(d / 0.3, 2.0));
      });
   }

   private static void paintSquare(Graphics2D g, int w, int h) {
      field(g, w, h, (nx, ny) -> {
         double d = roundedSquare(nx, ny, 0.62, 0.2);
         double inside = 1.0 - smooth(-0.015, 0.012, d);
         double edge = smooth(-0.11, -0.075, d) * inside;
         double shine = 0.12 * inside * Math.max(0.0, -ny);
         return Math.max(0.3 * inside + shine, edge);
      });
   }

   private static void paintSquarePing(Graphics2D g, int w, int h) {
      field(g, w, h, (nx, ny) -> Math.exp(-Math.pow((roundedSquare(nx, ny, 0.62, 0.22) + 0.03) / 0.045, 2.0)));
   }

   private static void paintSquareCore(Graphics2D g, int w, int h) {
      field(g, w, h, (nx, ny) -> 1.0 - smooth(-0.04, 0.02, roundedSquare(nx, ny, 0.7, 0.3)));
   }

   private static void letter(
      DrawContext ctx, String l, double wx, double wz, double fx, double fz, double rx, double rz, float cx, float cy, float dist, float s, int color
   ) {
      double sx = wx * rx + wz * rz;
      double sy = -(wx * fx + wz * fz);
      MutableText t = HudText.bold(l);
      float ts = HudText.s(0.75F * s);
      Ui.text(ctx, t, (float)(cx + sx * dist) - Ui.width(t) * ts / 2.0F, (float)(cy + sy * dist) - 3.5F * ts, ts, color);
   }

   @Override
   public float[] widgetBounds() {
      return this.bounds;
   }

   @Override
   public boolean widgetVisible() {
      return this.isEnabled() && this.bounds[2] > 0.0F;
   }

   @Override
   public void widgetScale(float amount) {
      this.scale.setValue(Math.round((this.scale.getFloat() + amount) * 100.0F) / 100.0F);
   }

   @Override
   public String widgetName() {
      return "Radar";
   }

   @Override
   public void widgetMoveTo(float x, float y, float sw, float sh) {
      float d = this.bounds[2];
      float px = (x + d) / sw * 100.0F;
      if (px <= 50.0F) {
         px = x / sw * 100.0F;
      }

      this.xPercent.setValue(Math.max(0.0F, Math.min(100.0F, px)));
      this.yPercent.setValue(Math.max(0.0F, Math.min(100.0F, y / sh * 100.0F)));
   }

   private interface Field {
      double alpha(double var1, double var3);
   }
}
