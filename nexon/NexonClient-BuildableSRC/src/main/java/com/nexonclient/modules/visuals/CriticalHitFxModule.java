package com.nexonclient.modules.visuals;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Fx;
import com.nexonclient.render.Glow;
import com.nexonclient.render.NexonPaint;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class CriticalHitFxModule extends Module {
   public final ModeSetting style = this.addSetting(new ModeSetting("Style", new String[]{"Burst", "Nova", "Shatter"}, "Burst"));
   public final NexonPaint paint = new NexonPaint(this, -16051, -38339);
   public final SliderSetting amount = this.addSetting(new SliderSetting("Particles", 4.0F, 60.0F, 20.0F, 1.0F));
   public final SliderSetting size = this.addSetting(new SliderSetting("Size", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
   public final SliderSetting speed = this.addSetting(new SliderSetting("Speed", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
   public final SliderSetting intensity = this.addSetting(new SliderSetting("Intensity", 0.1F, 1.0F, 0.9F, 0.05F));
   public final SliderSetting lifetime = this.addSetting(new SliderSetting("Lifetime", 0.3F, 2.0F, 0.8F, 0.05F, "s"));
   public final BooleanSetting ring = this.addSetting(new BooleanSetting("Shock ring", true));
   public final BooleanSetting others = this.addSetting(new BooleanSetting("Other players' crits", "Also show crits that other players land.", false));
   private static final int CRIT = 4;
   private static final int MAX_PARTICLES = 700;
   private static CriticalHitFxModule instance;
   private final List<Fx.Mote> sparks = new ArrayList<>();
   private final List<CriticalHitFxModule.Flash> flashes = new ArrayList<>();
   private final Random random = new Random();
   private final Fx.Clock clock = new Fx.Clock();
   private final Fx.WorldWatch watch = new Fx.WorldWatch();
   private int lastTarget = -1;
   private long lastAttack;

   public CriticalHitFxModule() {
      super("Critical Hit FX", "VISUALS", "A burst of glowing particles and light when you land a critical hit.");
      instance = this;
      WorldRenderEvents.AFTER_ENTITIES.register(CriticalHitFxModule::render);
   }

   @Override
   protected void onDisable() {
      this.sparks.clear();
      this.flashes.clear();
      this.clock.reset();
   }

   public static void noteAttack(Entity target) {
      CriticalHitFxModule m = instance;
      if (m != null && target != null) {
         m.lastTarget = target.getId();
         m.lastAttack = System.currentTimeMillis();
      }
   }

   public static void onAnimation(int entityId, int animation) {
      CriticalHitFxModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && animation == 4 && mc.world != null) {
         boolean mine = entityId == m.lastTarget && System.currentTimeMillis() - m.lastAttack < 1500L;
         if (mine || m.others.get()) {
            Entity e = mc.world.getEntityById(entityId);
            if (e != null) {
               Vec3d p = e.getEntityPos();
               m.spawn(p.x, p.y + e.getHeight() * 0.6, p.z, Math.max(0.6, (double)e.getWidth()));
            }
         }
      }
   }

   private void spawn(double x, double y, double z, double reach) {
      float sp = this.speed.getFloat();
      float sz = this.size.getFloat();
      float life = this.lifetime.getFloat();
      int n = this.amount.getInt();
      String st = this.style.get();
      if (this.ring.get() || st.equals("Nova")) {
         this.flashes.add(new CriticalHitFxModule.Flash(x, y, z, reach, System.currentTimeMillis(), Math.min(0.6F, life * 0.6F), this.paint.at(0.0)));
      }

      for (int i = 0; i < n && this.sparks.size() < 700; i++) {
         double u = this.random.nextDouble() * 2.0 - 1.0;
         double a = this.random.nextDouble() * Math.PI * 2.0;
         double s = Math.sqrt(1.0 - u * u);
         double dx = s * Math.cos(a);
         double dy = u * 0.7 + 0.25;
         double dz = s * Math.sin(a);
         int color = this.paint.at(this.random.nextDouble());
         Fx.Mote p;
         switch (st) {
            case "Nova": {
               double v = (2.6 + this.random.nextDouble() * 1.4) * sp;
               p = new Fx.Mote(x, y, z, dx * v, dy * v * 0.4, dz * v, life * (0.5F + this.random.nextFloat() * 0.3F), 0.05F * sz, color);
               p.drag = 0.02F;
               break;
            }
            case "Shatter": {
               double v = (2.0 + this.random.nextDouble() * 2.5) * sp;
               p = new Fx.Mote(x, y, z, dx * v, dy * v + 1.5 * sp, dz * v, life * (0.7F + this.random.nextFloat() * 0.6F), 0.035F * sz, color);
               p.gravity = 9.0F;
               p.drag = 0.4F;
               break;
            }
            default: {
               double v = (1.2 + this.random.nextDouble() * 2.2) * sp;
               p = new Fx.Mote(
                  x, y, z, dx * v, dy * v, dz * v, life * (0.6F + this.random.nextFloat() * 0.6F), (0.03F + this.random.nextFloat() * 0.04F) * sz, color
               );
               p.drag = 0.05F;
               p.gravity = 1.2F;
            }
         }

         p.spin = this.random.nextFloat() * 6.28F;
         this.sparks.add(p);
      }
   }

   private static void render(WorldRenderContext context) {
      CriticalHitFxModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && mc.world != null && context.matrices() != null) {
         if (m.watch.changed()) {
            m.sparks.clear();
            m.flashes.clear();
         }

         float dt = m.clock.tick();
         Fx.step(m.sparks, dt);
         long now = System.currentTimeMillis();
         m.flashes.removeIf(f -> (float)(now - f.start()) > f.life() * 1000.0F);
         if (!m.sparks.isEmpty() || !m.flashes.isEmpty()) {
            Matrix4f mat = Esp3D.matrix(context);
            VertexConsumer glow = Esp3D.glow(context);
            Vector3f[] axes = Glow.billboardAxes();
            float a = m.intensity.getFloat();
            String st = m.style.get();

            for (CriticalHitFxModule.Flash f : m.flashes) {
               float p = Fx.clamp01((float)(now - f.start()) / (f.life() * 1000.0F));
               float fade = (1.0F - p) * (1.0F - p);
               double ease = 1.0 - Math.pow(1.0 - p, 3.0);
               Glow.ring(glow, mat, f.x(), f.y(), f.z(), f.reach() * (0.2 + 1.1 * ease), 0.06 * m.size.getFloat(), NexonPaint.alpha(f.color(), a * fade), axes);
               if (p < 0.35F) {
                  Fx.dot(glow, mat, f.x(), f.y(), f.z(), 0.22 * m.size.getFloat() * (1.0 - p), 16777215, a * (1.0F - p / 0.35F), axes);
               }

               if (st.equals("Nova") && p < 0.6F) {
                  for (int i = 0; i < 10; i++) {
                     double ang = (Math.PI * 2) * i / 10.0;
                     Vector3f r = axes[0];
                     Vector3f u = axes[1];
                     double ca = Math.cos(ang);
                     double sa = Math.sin(ang);
                     double len = f.reach() * (0.3 + 0.9 * ease);
                     double ex = f.x() + (r.x * ca + u.x * sa) * len;
                     double ey = f.y() + (r.y * ca + u.y * sa) * len;
                     double ez = f.z() + (r.z * ca + u.z * sa) * len;
                     Glow.streak(
                        glow, mat, f.x(), f.y(), f.z(), ex, ey, ez, 0.025 * m.size.getFloat(), NexonPaint.alpha(f.color(), a * (1.0F - p / 0.6F)), axes
                     );
                  }
               }
            }

            for (Fx.Mote px : m.sparks) {
               float fa = px.fade() * a;
               if (st.equals("Shatter")) {
                  double k = 0.045;
                  Glow.streak(glow, mat, px.x - px.vx * k, px.y - px.vy * k, px.z - px.vz * k, px.x, px.y, px.z, px.size, NexonPaint.alpha(px.color, fa), axes);
               } else if (px.seed < 0.3F) {
                  Fx.star(glow, mat, px.x, px.y, px.z, px.size * 2.2, px.spin + px.age * 4.0, px.color, fa, axes);
               } else {
                  Fx.dot(glow, mat, px.x, px.y, px.z, px.size, px.color, fa, axes);
               }
            }
         }
      }
   }

   private record Flash(double x, double y, double z, double reach, long start, float life, int color) {
   }
}
