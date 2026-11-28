package com.nexonclient.modules.visuals;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Fx;
import com.nexonclient.render.Glow;
import com.nexonclient.render.NexonPaint;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Arm;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class SwingTrailsModule extends Module {
   public final ModeSetting style = this.addSetting(new ModeSetting("Style", new String[]{"Blade", "Ribbon", "Sparks"}, "Blade"));
   public final NexonPaint paint = new NexonPaint(this, -1, -7350017);
   public final SliderSetting length = this.addSetting(new SliderSetting("Trail length", 0.1F, 1.0F, 0.3F, 0.05F, "s"));
   public final SliderSetting width = this.addSetting(new SliderSetting("Width", 0.3F, 2.5F, 1.0F, 0.05F, "x"));
   public final SliderSetting density = this.addSetting(new SliderSetting("Spark density", 0.0F, 3.0F, 1.0F, 0.05F, "x"));
   public final SliderSetting intensity = this.addSetting(new SliderSetting("Intensity", 0.1F, 1.0F, 0.8F, 0.05F));
   public final BooleanSetting others = this.addSetting(new BooleanSetting("Other players too", false));
   private static final int MAX_SPARKS = 300;
   private static SwingTrailsModule instance;
   private final Map<Integer, ArrayDeque<double[]>> trails = new HashMap<>();
   private final List<Fx.Mote> sparks = new ArrayList<>();
   private final Random random = new Random();
   private final Fx.Clock clock = new Fx.Clock();
   private final Fx.WorldWatch watch = new Fx.WorldWatch();
   private float sparkDebt;

   public SwingTrailsModule() {
      super("Swing Trails", "VISUALS", "Smooth glowing trails that follow your held item when you swing.");
      instance = this;
      this.density.visibleWhen(() -> this.style.is("Sparks"));
      WorldRenderEvents.AFTER_ENTITIES.register(SwingTrailsModule::render);
   }

   @Override
   protected void onDisable() {
      this.trails.clear();
      this.sparks.clear();
      this.clock.reset();
   }

   private static void render(WorldRenderContext context) {
      SwingTrailsModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && mc.world != null && mc.player != null && context.matrices() != null) {
         if (m.watch.changed()) {
            m.onDisable();
         }

         float dt = m.clock.tick();
         float tick = mc.getRenderTickCounter().getTickProgress(true);
         long now = System.currentTimeMillis();

         for (PlayerEntity p : mc.world.getPlayers()) {
            boolean self = p == mc.player;
            if (self || m.others.get() && !p.isInvisible()) {
               float swing = p.getHandSwingProgress(tick);
               if (!(swing <= 0.0F) && !(swing >= 1.0F)) {
                  double[] edge = self && Fx.firstPerson() ? m.firstPersonEdge(p, swing) : m.bodyEdge(p, swing, tick);
                  ArrayDeque<double[]> trail = m.trails.computeIfAbsent(p.getId(), k -> new ArrayDeque<>());
                  double[] last = trail.peekLast();
                  if (last == null || sq(edge[3] - last[3]) + sq(edge[4] - last[4]) + sq(edge[5] - last[5]) > 4.0E-4) {
                     trail.addLast(new double[]{edge[0], edge[1], edge[2], edge[3], edge[4], edge[5], now});
                  }

                  if (m.style.is("Sparks")) {
                     m.shed(edge, dt);
                  }
               }
            }
         }

         long life = (long)(m.length.getFloat() * 1000.0F);
         Iterator<ArrayDeque<double[]>> it = m.trails.values().iterator();

         while (it.hasNext()) {
            ArrayDeque<double[]> t = it.next();

            while (!t.isEmpty() && now - (long)((double[])t.peekFirst())[6] > life) {
               t.pollFirst();
            }

            if (t.isEmpty()) {
               it.remove();
            }
         }

         Fx.step(m.sparks, dt);
         if (!m.trails.isEmpty() || !m.sparks.isEmpty()) {
            m.draw(context, now, life);
         }
      }
   }

   private double[] firstPersonEdge(PlayerEntity p, float swing) {
      Vector3f[] f = Fx.cameraFrame();
      Vec3d cam = Fx.camera();
      float side = p.getMainArm() == Arm.LEFT ? -1.0F : 1.0F;
      float s = MathHelper.sin(swing * (float) Math.PI);
      double fw = 0.5 + 0.25 * s;
      double rt = (0.42 - 0.62 * swing) * side;
      double up = -0.05 + 0.22 * s - 0.32 * swing;
      double bfw = 0.38;
      double brt = (0.34 - 0.3 * swing) * side;
      double bup = -0.34 - 0.08 * swing;
      double[] tip = at(cam, f, fw, rt, up);
      double[] base = at(cam, f, bfw, brt, bup);
      return this.lengthen(base, tip);
   }

   private double[] bodyEdge(PlayerEntity p, float swing, float tick) {
      float yaw = MathHelper.lerp(tick, p.lastBodyYaw, p.bodyYaw);
      Vector3f[] f = Fx.bodyFrame(yaw);
      Vec3d pos = p.getLerpedPos(tick);
      float side = p.getMainArm() == Arm.LEFT ? -1.0F : 1.0F;
      double scale = p.getHeight() / 1.8;
      Vec3d shoulder = new Vec3d(pos.x + f[1].x * 0.36 * side * scale, pos.y + 1.38 * scale, pos.z + f[1].z * 0.36 * side * scale);
      double ang = MathHelper.lerp((double)swing, 1.15, -0.55);
      double sideways = (0.15 - 0.45 * swing) * side;
      double[] dir = new double[]{f[0].x * Math.cos(ang), Math.sin(ang), f[0].z * Math.cos(ang)};
      double[] base = new double[]{
         shoulder.x + dir[0] * 0.55 * scale + f[1].x * sideways * 0.5,
         shoulder.y + dir[1] * 0.55 * scale,
         shoulder.z + dir[2] * 0.55 * scale + f[1].z * sideways * 0.5
      };
      double[] tip = new double[]{
         shoulder.x + dir[0] * 1.25 * scale + f[1].x * sideways, shoulder.y + dir[1] * 1.25 * scale, shoulder.z + dir[2] * 1.25 * scale + f[1].z * sideways
      };
      return new double[]{base[0], base[1], base[2], tip[0], tip[1], tip[2]};
   }

   private static double[] at(Vec3d o, Vector3f[] f, double fw, double rt, double up) {
      return new double[]{
         o.x + f[0].x * fw + f[1].x * rt + f[2].x * up, o.y + f[0].y * fw + f[1].y * rt + f[2].y * up, o.z + f[0].z * fw + f[1].z * rt + f[2].z * up
      };
   }

   private double[] lengthen(double[] base, double[] tip) {
      double k = Math.min(1.0, 0.45 * this.width.getFloat());
      return new double[]{tip[0] + (base[0] - tip[0]) * k, tip[1] + (base[1] - tip[1]) * k, tip[2] + (base[2] - tip[2]) * k, tip[0], tip[1], tip[2]};
   }

   private void shed(double[] edge, float dt) {
      this.sparkDebt = this.sparkDebt + dt * 60.0F * this.density.getFloat();

      while (this.sparkDebt >= 1.0F && this.sparks.size() < 300) {
         this.sparkDebt--;
         Fx.Mote p = new Fx.Mote(
            edge[3],
            edge[4],
            edge[5],
            (this.random.nextDouble() - 0.5) * 1.4,
            this.random.nextDouble() * 0.9,
            (this.random.nextDouble() - 0.5) * 1.4,
            0.25F + this.random.nextFloat() * 0.35F,
            0.012F + this.random.nextFloat() * 0.014F,
            this.paint.at(this.random.nextDouble())
         );
         p.gravity = 3.5F;
         p.drag = 0.2F;
         this.sparks.add(p);
      }

      if (this.sparkDebt > 1.0F) {
         this.sparkDebt = 1.0F;
      }
   }

   private void draw(WorldRenderContext context, long now, long life) {
      Matrix4f mat = Esp3D.matrix(context);
      VertexConsumer glow = Esp3D.glow(context);
      VertexConsumer soft = Esp3D.soft(context);
      Vector3f[] axes = Glow.billboardAxes();
      float a = this.intensity.getFloat();
      String st = this.style.get();

      for (ArrayDeque<double[]> trail : this.trails.values()) {
         int n = trail.size();
         if (n >= 2) {
            double[][] pts = trail.toArray(new double[0][]);

            for (int i = 0; i < n - 1; i++) {
               double[] p = pts[i];
               double[] q = pts[i + 1];
               float fp = Fx.clamp01(1.0F - (float)(now - (long)p[6]) / (float)life);
               float fq = Fx.clamp01(1.0F - (float)(now - (long)q[6]) / (float)life);
               int cp = this.paint.at((double)i / n);
               int cq = this.paint.at((double)(i + 1) / n);
               if (st.equals("Blade")) {
                  quad(
                     soft,
                     mat,
                     p[0],
                     p[1],
                     p[2],
                     p[3],
                     p[4],
                     p[5],
                     q[3],
                     q[4],
                     q[5],
                     q[0],
                     q[1],
                     q[2],
                     cp & 16777215,
                     NexonPaint.alpha(cp, a * fp * 0.55F),
                     NexonPaint.alpha(cq, a * fq * 0.55F),
                     cq & 16777215
                  );
               }

               double hw = 0.022 * this.width.getFloat() * (0.3 + 0.7 * Math.max(fp, fq));
               Glow.streak(glow, mat, p[3], p[4], p[5], q[3], q[4], q[5], hw, NexonPaint.alpha(cq, a * (fp + fq) * 0.5F), axes);
            }
         }
      }

      for (Fx.Mote p : this.sparks) {
         Fx.dot(glow, mat, p.x, p.y, p.z, p.size, p.color, p.fade() * a, axes);
      }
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

   private static double sq(double v) {
      return v * v;
   }
}
