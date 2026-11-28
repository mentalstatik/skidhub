package com.nexonclient.modules.visuals;

import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.NexonPaint;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import org.joml.Matrix4f;

public class TrailsModule extends Module {
   public final ModeSetting style = this.addSetting(new ModeSetting("Style", new String[]{"Chevrons", "Ground", "Ribbon", "Line"}, "Chevrons"));
   public final SliderSetting length = this.addSetting(new SliderSetting("Length", 0.3F, 5.0F, 1.6F, 0.1F, "s"));
   public final SliderSetting width = this.addSetting(new SliderSetting("Width", 0.3F, 2.5F, 1.0F, 0.05F, "x"));
   public final NexonPaint paint = new NexonPaint(this, -4602113, -9806593);
   public final SliderSetting opacity = this.addSetting(new SliderSetting("Opacity", 0.1F, 1.0F, 0.55F, 0.05F));
   public final BooleanSetting others = this.addSetting(new BooleanSetting("Other players too", false));
   private static TrailsModule instance;
   private static final Map<UUID, ArrayDeque<TrailsModule.Point>> TRAILS = new HashMap<>();

   public TrailsModule() {
      super("Trails", "VISUALS", "Leaves a soft trail of light behind you as you move.");
      instance = this;
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(TrailsModule::render);
   }

   @Override
   protected void onDisable() {
      TRAILS.clear();
   }

   private static double groundBelow(ClientWorld world, double x, double y, double z) {
      Mutable p = new Mutable();
      int startY = (int)Math.floor(y + 0.01);

      for (int by = startY; by >= startY - 4; by--) {
         p.set(Math.floor(x), (double)by, Math.floor(z));
         VoxelShape shape = world.getBlockState(p).getCollisionShape(world, p);
         if (!shape.isEmpty()) {
            double top = by + shape.getMax(Axis.Y);
            if (top <= y + 0.01) {
               return top;
            }
         }
      }

      return y;
   }

   private static void render(WorldRenderContext context) {
      TrailsModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && mc.world != null && mc.player != null) {
         long now = System.currentTimeMillis();
         long life = (long)(m.length.getFloat() * 1000.0F);
         float tick = mc.getRenderTickCounter().getTickProgress(true);
         List<PlayerEntity> tracked = new ArrayList<>();

         for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player || m.others.get() && !p.isInvisible()) {
               tracked.add(p);
            }
         }

         for (PlayerEntity px : tracked) {
            Vec3d pos = px.getLerpedPos(tick);
            ArrayDeque<TrailsModule.Point> trail = TRAILS.computeIfAbsent(px.getUuid(), k -> new ArrayDeque<>());
            TrailsModule.Point last = trail.peekLast();
            if (last == null || pos.squaredDistanceTo(last.x(), last.y(), last.z()) > 0.0036) {
               if (last != null && pos.squaredDistanceTo(last.x(), last.y(), last.z()) > 64.0) {
                  trail.clear();
               }

               trail.addLast(new TrailsModule.Point(pos.x, pos.y, pos.z, groundBelow(mc.world, pos.x, pos.y, pos.z), now));
            }
         }

         Iterator<Entry<UUID, ArrayDeque<TrailsModule.Point>>> it = TRAILS.entrySet().iterator();

         while (it.hasNext()) {
            ArrayDeque<TrailsModule.Point> trail = it.next().getValue();

            while (!trail.isEmpty() && now - trail.peekFirst().time() > life) {
               trail.pollFirst();
            }

            if (trail.isEmpty()) {
               it.remove();
            }
         }

         Matrix4f mat = Esp3D.matrix(context);
         VertexConsumer soft = Esp3D.soft(context);
         VertexConsumer glow = Esp3D.glow(context);
         float op = m.opacity.getFloat();
         double w = m.width.getFloat();
         String st = m.style.get();

         for (ArrayDeque<TrailsModule.Point> trail : TRAILS.values()) {
            if (trail.size() >= 2) {
               TrailsModule.Point[] pts = trail.toArray(new TrailsModule.Point[0]);
               int n = pts.length;

               for (int i = 0; i < n - 1; i++) {
                  TrailsModule.Point a = pts[i];
                  TrailsModule.Point b = pts[i + 1];
                  float fa = 1.0F - (float)(now - a.time()) / (float)life;
                  float fb = 1.0F - (float)(now - b.time()) / (float)life;
                  fa = Math.max(0.0F, fa);
                  fb = Math.max(0.0F, fb);
                  int ca = colorAt(m, (float)i / (n - 1), now);
                  int cb = colorAt(m, (float)(i + 1) / (n - 1), now);
                  float aa = op * fa * fa;
                  float ab = op * fb * fb;
                  double dx = b.x() - a.x();
                  double dz = b.z() - a.z();
                  double len = Math.sqrt(dx * dx + dz * dz);
                  switch (st) {
                     case "Chevrons": {
                        if (len < 1.0E-5) {
                           break;
                        }

                        double dxn = dx / len;
                        double dzn = dz / len;
                        double pxx = -dzn;
                        double pz = dxn;
                        float ya = (float)a.ground() + 0.02F;
                        float yb = (float)b.ground() + 0.02F;
                        double hwa = 0.14 * w * (0.25 + 0.75 * fa);
                        double hwb = 0.14 * w * (0.25 + 0.75 * fb);
                        quad(
                           soft,
                           mat,
                           a.x() - pxx * hwa,
                           ya,
                           a.z() - dxn * hwa,
                           b.x() - pxx * hwb,
                           yb,
                           b.z() - dxn * hwb,
                           b.x() + pxx * hwb,
                           yb,
                           b.z() + dxn * hwb,
                           a.x() + pxx * hwa,
                           ya,
                           a.z() + dxn * hwa,
                           alpha(ca, aa * 0.3F),
                           alpha(cb, ab * 0.3F),
                           alpha(cb, ab * 0.3F),
                           alpha(ca, aa * 0.3F)
                        );
                        if (a.time() / 140L == b.time() / 140L) {
                           break;
                        }

                        double sz = 0.3 * w * (0.4 + 0.6 * fb);
                        double th = 0.06 * w;
                        double tx = b.x() + dxn * sz * 0.5;
                        double tz = b.z() + dzn * sz * 0.5;

                        for (int sidex = -1; sidex <= 1; sidex += 2) {
                           double ex = b.x() - dxn * sz * 0.5 + pxx * sz * sidex;
                           double ez = b.z() - dzn * sz * 0.5 + pz * sz * sidex;
                           double ax = ex - tx;
                           double az = ez - tz;
                           double al = Math.sqrt(ax * ax + az * az);
                           double qx = -az / al * th;
                           double qz = ax / al * th;
                           int c = alpha(cb, Math.min(1.0F, ab * 1.6F));
                           quad(
                              glow,
                              mat,
                              tx - qx,
                              yb + 0.004F,
                              tz - qz,
                              ex - qx,
                              yb + 0.004F,
                              ez - qz,
                              ex + qx,
                              yb + 0.004F,
                              ez + qz,
                              tx + qx,
                              yb + 0.004F,
                              tz + qz,
                              c,
                              c,
                              c,
                              c
                           );
                        }
                        break;
                     }
                     case "Ribbon": {
                        float ya = (float)a.y();
                        float yb = (float)b.y();
                        float ha = (float)(1.6 * (0.35 + 0.65 * fa) * Math.min(1.25, w));
                        float hb = (float)(1.6 * (0.35 + 0.65 * fb) * Math.min(1.25, w));
                        quad(
                           soft,
                           mat,
                           a.x(),
                           ya + 0.1F,
                           a.z(),
                           b.x(),
                           yb + 0.1F,
                           b.z(),
                           b.x(),
                           yb + 0.1F + hb,
                           b.z(),
                           a.x(),
                           ya + 0.1F + ha,
                           a.z(),
                           alpha(ca, aa),
                           alpha(cb, ab),
                           cb & 16777215,
                           ca & 16777215
                        );
                        quad(
                           glow,
                           mat,
                           a.x(),
                           ya + 0.1F,
                           a.z(),
                           b.x(),
                           yb + 0.1F,
                           b.z(),
                           b.x(),
                           yb + 0.14F,
                           b.z(),
                           a.x(),
                           ya + 0.14F,
                           a.z(),
                           alpha(ca, aa * 0.8F),
                           alpha(cb, ab * 0.8F),
                           alpha(cb, ab * 0.8F),
                           alpha(ca, aa * 0.8F)
                        );
                        break;
                     }
                     case "Line": {
                        float ya = (float)a.y() + 0.9F;
                        float yb = (float)b.y() + 0.9F;
                        Vec3d cam = mc.gameRenderer.getCamera().getCameraPos();
                        Vec3d dir = new Vec3d(b.x() - a.x(), yb - ya, b.z() - a.z());
                        Vec3d view = new Vec3d(a.x() - cam.x, ya - cam.y, a.z() - cam.z);
                        Vec3d side = dir.crossProduct(view);
                        if (!(side.lengthSquared() < 1.0E-9)) {
                           side = side.normalize();
                           double hw = 0.06 * w;
                           double hwa = hw * (0.3 + 0.7 * fa);
                           double hwb = hw * (0.3 + 0.7 * fb);
                           quad(
                              glow,
                              mat,
                              a.x() - side.x * hwa,
                              ya - side.y * hwa,
                              a.z() - side.z * hwa,
                              b.x() - side.x * hwb,
                              yb - side.y * hwb,
                              b.z() - side.z * hwb,
                              b.x() + side.x * hwb,
                              yb + side.y * hwb,
                              b.z() + side.z * hwb,
                              a.x() + side.x * hwa,
                              ya + side.y * hwa,
                              a.z() + side.z * hwa,
                              alpha(ca, aa),
                              alpha(cb, ab),
                              alpha(cb, ab),
                              alpha(ca, aa)
                           );
                        }
                        break;
                     }
                     default:
                        if (!(len < 1.0E-5)) {
                           double pxx = -dz / len;
                           double pz = dx / len;
                           double hwa = 0.32 * w * (0.25 + 0.75 * fa);
                           double hwb = 0.32 * w * (0.25 + 0.75 * fb);
                           float yax = (float)a.ground() + 0.02F;
                           float ybx = (float)b.ground() + 0.02F;
                           quad(
                              soft,
                              mat,
                              a.x(),
                              yax,
                              a.z(),
                              b.x(),
                              ybx,
                              b.z(),
                              b.x() + pxx * hwb,
                              ybx,
                              b.z() + pz * hwb,
                              a.x() + pxx * hwa,
                              yax,
                              a.z() + pz * hwa,
                              alpha(ca, aa),
                              alpha(cb, ab),
                              cb & 16777215,
                              ca & 16777215
                           );
                           quad(
                              soft,
                              mat,
                              a.x(),
                              yax,
                              a.z(),
                              b.x(),
                              ybx,
                              b.z(),
                              b.x() - pxx * hwb,
                              ybx,
                              b.z() - pz * hwb,
                              a.x() - pxx * hwa,
                              yax,
                              a.z() - pz * hwa,
                              alpha(ca, aa),
                              alpha(cb, ab),
                              cb & 16777215,
                              ca & 16777215
                           );
                           double cw = 0.035 * w;
                           quad(
                              glow,
                              mat,
                              a.x() - pxx * cw,
                              yax + 0.003F,
                              a.z() - pz * cw,
                              b.x() - pxx * cw,
                              ybx + 0.003F,
                              b.z() - pz * cw,
                              b.x() + pxx * cw,
                              ybx + 0.003F,
                              b.z() + pz * cw,
                              a.x() + pxx * cw,
                              yax + 0.003F,
                              a.z() + pz * cw,
                              alpha(ca, aa * 0.9F),
                              alpha(cb, ab * 0.9F),
                              alpha(cb, ab * 0.9F),
                              alpha(ca, aa * 0.9F)
                           );
                        }
                  }
               }
            }
         }
      } else {
         if (!TRAILS.isEmpty()) {
            TRAILS.clear();
         }
      }
   }

   private static int colorAt(TrailsModule m, float along, long now) {
      return Ui.lerp(m.paint.at(along * 0.6), -1, along * 0.3F) & 16777215;
   }

   private static void quad(
      VertexConsumer b,
      Matrix4f m,
      double x1,
      double y1,
      double z1,
      double x2,
      double y2,
      double z2,
      double x3,
      double y3,
      double z3,
      double x4,
      double y4,
      double z4,
      int c1,
      int c2,
      int c3,
      int c4
   ) {
      b.vertex(m, (float)x1, (float)y1, (float)z1).color(c1);
      b.vertex(m, (float)x2, (float)y2, (float)z2).color(c2);
      b.vertex(m, (float)x3, (float)y3, (float)z3).color(c3);
      b.vertex(m, (float)x4, (float)y4, (float)z4).color(c4);
   }

   private static int alpha(int rgb, float a) {
      return Math.max(0, Math.min(255, Math.round(a * 255.0F))) << 24 | rgb & 16777215;
   }

   private record Point(double x, double y, double z, double ground, long time) {
   }
}
