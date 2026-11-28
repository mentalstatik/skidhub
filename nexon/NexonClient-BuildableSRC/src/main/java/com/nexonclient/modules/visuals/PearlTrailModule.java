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
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class PearlTrailModule extends Module {
   public final ModeSetting style = this.addSetting(new ModeSetting("Style", new String[]{"Ribbon", "Comet", "Sparkles", "Helix"}, "Comet"));
   public final NexonPaint paint = new NexonPaint(this, -10485804, -4952833);
   public final SliderSetting length = this.addSetting(new SliderSetting("Trail length", 0.2F, 4.0F, 1.2F, 0.1F, "s"));
   public final SliderSetting width = this.addSetting(new SliderSetting("Width", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
   public final SliderSetting density = this.addSetting(
      new SliderSetting("Particle density", "How many sparks and twinkles it leaves.", 0.0F, 3.0F, 1.0F, 0.05F, "x")
   );
   public final SliderSetting intensity = this.addSetting(new SliderSetting("Intensity", 0.1F, 1.0F, 0.85F, 0.05F));
   public final BooleanSetting others = this.addSetting(new BooleanSetting("Other players' pearls", true));
   private static final int MAX_POINTS = 400;
   private static final int MAX_SPARKS = 500;
   private static PearlTrailModule instance;
   private final Map<Integer, PearlTrailModule.Trail> trails = new HashMap<>();
   private final List<EnderPearlEntity> flying = new ArrayList<>();
   private final List<Fx.Mote> sparks = new ArrayList<>();
   private final Random random = new Random();
   private final Fx.Clock clock = new Fx.Clock();
   private final Fx.WorldWatch watch = new Fx.WorldWatch();

   public PearlTrailModule() {
      super("Pearl Trail", "VISUALS", "Trails of light behind thrown ender pearls, in several styles.");
      instance = this;
      ClientTickEvents.END_CLIENT_TICK.register(mc -> {
         if (instance != null) {
            instance.findPearls(mc);
         }
      });
      WorldRenderEvents.AFTER_ENTITIES.register(PearlTrailModule::render);
   }

   @Override
   protected void onDisable() {
      this.trails.clear();
      this.flying.clear();
      this.sparks.clear();
      this.clock.reset();
   }

   private void findPearls(MinecraftClient mc) {
      this.flying.clear();
      if (this.isEnabled() && mc.world != null && mc.player != null) {
         for (Entity e : mc.world.getEntities()) {
            if (e instanceof EnderPearlEntity pearl && !pearl.isRemoved() && (this.others.get() || pearl.getOwner() == mc.player)) {
               this.flying.add(pearl);
            }
         }
      }
   }

   private static void render(WorldRenderContext context) {
      PearlTrailModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && mc.world != null && context.matrices() != null) {
         if (m.watch.changed()) {
            m.onDisable();
         }

         float dt = m.clock.tick();
         m.record(mc.getRenderTickCounter().getTickProgress(true), dt);
         Fx.step(m.sparks, dt);
         if (!m.trails.isEmpty() || !m.sparks.isEmpty()) {
            Matrix4f mat = Esp3D.matrix(context);
            VertexConsumer glow = Esp3D.glow(context);
            VertexConsumer soft = Esp3D.soft(context);
            Vector3f[] axes = Glow.billboardAxes();
            long now = System.currentTimeMillis();

            for (PearlTrailModule.Trail t : m.trails.values()) {
               m.drawTrail(t, glow, soft, mat, axes, now);
            }

            float a = m.intensity.getFloat();

            for (Fx.Mote p : m.sparks) {
               if (p.seed < 0.5F) {
                  Fx.star(glow, mat, p.x, p.y, p.z, p.size * 2.0, p.spin + p.age * 3.0, p.color, p.fade() * a, axes);
               } else {
                  Fx.dot(glow, mat, p.x, p.y, p.z, p.size, p.color, p.fade() * a, axes);
               }
            }
         }
      }
   }

   private void record(float tick, float dt) {
      long now = System.currentTimeMillis();
      long life = (long)(this.length.getFloat() * 1000.0F);

      for (PearlTrailModule.Trail t : this.trails.values()) {
         t.landed = true;
      }

      for (EnderPearlEntity pearl : this.flying) {
         if (!pearl.isRemoved()) {
            PearlTrailModule.Trail t = this.trails.computeIfAbsent(pearl.getId(), k -> new PearlTrailModule.Trail());
            t.landed = false;
            Vec3d pos = pearl.getLerpedPos(tick);
            double[] last = t.points.peekLast();
            double step = last == null ? 0.0 : Math.sqrt(sq(pos.x - last[0]) + sq(pos.y - last[1]) + sq(pos.z - last[2]));
            if (last == null || step > 0.03) {
               t.travelled += step;
               t.points.addLast(new double[]{pos.x, pos.y, pos.z, now, t.travelled});
               if (t.points.size() > 400) {
                  t.points.pollFirst();
               }
            }

            this.shed(t, pos, dt);
         }
      }

      Iterator<PearlTrailModule.Trail> it = this.trails.values().iterator();

      while (it.hasNext()) {
         PearlTrailModule.Trail t = it.next();

         while (!t.points.isEmpty() && now - (long)((double[])t.points.peekFirst())[3] > life) {
            t.points.pollFirst();
         }

         if (t.points.isEmpty() && t.landed) {
            it.remove();
         }
      }
   }

   private void shed(PearlTrailModule.Trail t, Vec3d pos, float dt) {
      String st = this.style.get();
      if (st.equals("Comet") || st.equals("Sparkles")) {
         t.sparkDebt = t.sparkDebt + dt * (st.equals("Comet") ? 40.0F : 18.0F) * this.density.getFloat();
         float w = this.width.getFloat();

         while (t.sparkDebt >= 1.0F && this.sparks.size() < 500) {
            t.sparkDebt--;
            double j = st.equals("Comet") ? 0.6 : 0.15;
            Fx.Mote p = new Fx.Mote(
               pos.x + (this.random.nextDouble() - 0.5) * 0.12,
               pos.y + (this.random.nextDouble() - 0.5) * 0.12,
               pos.z + (this.random.nextDouble() - 0.5) * 0.12,
               (this.random.nextDouble() - 0.5) * j,
               (this.random.nextDouble() - 0.5) * j,
               (this.random.nextDouble() - 0.5) * j,
               this.length.getFloat() * (0.5F + this.random.nextFloat() * 0.5F),
               (0.02F + this.random.nextFloat() * 0.025F) * w,
               this.paint.at(this.random.nextDouble())
            );
            p.drag = 0.3F;
            p.spin = this.random.nextFloat() * 6.28F;
            this.sparks.add(p);
         }

         if (t.sparkDebt > 1.0F) {
            t.sparkDebt = 1.0F;
         }
      }
   }

   private void drawTrail(PearlTrailModule.Trail t, VertexConsumer glow, VertexConsumer soft, Matrix4f mat, Vector3f[] axes, long now) {
      int n = t.points.size();
      if (n >= 2) {
         double[][] pts = t.points.toArray(new double[0][]);
         float life = this.length.getFloat() * 1000.0F;
         float a = this.intensity.getFloat();
         double w = this.width.getFloat();
         String st = this.style.get();

         for (int i = 0; i < n - 1; i++) {
            double[] p = pts[i];
            double[] q = pts[i + 1];
            float fp = Fx.clamp01(1.0F - (float)(now - p[3]) / life);
            float fq = Fx.clamp01(1.0F - (float)(now - q[3]) / life);
            float f = (fp + fq) * 0.5F;
            int c = this.paint.at((double)i / n);
            switch (st) {
               case "Helix":
                  for (int strand = 0; strand < 2; strand++) {
                     double[] hp = helix(pts, i, strand, w);
                     double[] hq = helix(pts, i + 1, strand, w);
                     int cs = this.paint.at(strand * 0.5 + (double)i / n * 0.5);
                     Glow.streak(glow, mat, hp[0], hp[1], hp[2], hq[0], hq[1], hq[2], 0.03 * w * (0.4 + 0.6 * f), NexonPaint.alpha(cs, a * f), axes);
                  }

                  Glow.streak(glow, mat, p[0], p[1], p[2], q[0], q[1], q[2], 0.012 * w, NexonPaint.alpha(c, a * f * 0.5F), axes);
                  break;
               case "Sparkles":
                  Glow.streak(glow, mat, p[0], p[1], p[2], q[0], q[1], q[2], 0.012 * w * (0.3 + 0.7 * f), NexonPaint.alpha(c, a * f * 0.7F), axes);
                  break;
               default:
                  double wide = (st.equals("Comet") ? 0.13 : 0.09) * w * (0.15 + 0.85 * f);
                  Glow.streak(soft, mat, p[0], p[1], p[2], q[0], q[1], q[2], wide, NexonPaint.alpha(c, a * f * 0.35F), axes);
                  Glow.streak(glow, mat, p[0], p[1], p[2], q[0], q[1], q[2], wide * 0.35, NexonPaint.alpha(c, a * f), axes);
            }
         }

         if (!t.landed && (st.equals("Comet") || st.equals("Ribbon"))) {
            double[] head = pts[n - 1];
            double pulse = 1.0 + 0.15 * Math.sin(now / 90.0);
            Fx.dot(glow, mat, head[0], head[1], head[2], (st.equals("Comet") ? 0.12 : 0.07) * w * pulse, this.paint.at(1.0), a, axes);
            Glow.orb(glow, mat, head[0], head[1], head[2], 0.04 * w, NexonPaint.alpha(16777215, a), axes);
         }
      }
   }

   private static double[] helix(double[][] pts, int i, int strand, double w) {
      double[] p = pts[i];
      double[] q = pts[Math.min(pts.length - 1, i + 1)];
      double[] o = pts[Math.max(0, i - 1)];
      double dx = q[0] - o[0];
      double dy = q[1] - o[1];
      double dz = q[2] - o[2];
      double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
      if (len < 1.0E-6) {
         return p;
      } else {
         dx /= len;
         dy /= len;
         dz /= len;
         double sx = -dz;
         double sz = dx;
         double sl = Math.sqrt(sx * sx + dx * dx);
         if (sl < 1.0E-6) {
            sx = 1.0;
            sz = 0.0;
            sl = 1.0;
         }

         sx /= sl;
         sz /= sl;
         double ux = dy * sz;
         double uy = dz * sx - dx * sz;
         double uz = -dy * sx;
         double ang = p[4] * 5.0 + strand * Math.PI;
         double r = 0.12 * w;
         double c = Math.cos(ang) * r;
         double s = Math.sin(ang) * r;
         return new double[]{p[0] + sx * c + ux * s, p[1] + uy * s, p[2] + sz * c + uz * s};
      }
   }

   private static double sq(double v) {
      return v * v;
   }

   private static final class Trail {
      final ArrayDeque<double[]> points = new ArrayDeque<>();
      boolean landed;
      double travelled;
      float sparkDebt;
   }
}
