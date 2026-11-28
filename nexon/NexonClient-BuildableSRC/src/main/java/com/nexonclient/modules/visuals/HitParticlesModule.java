package com.nexonclient.modules.visuals;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Glow;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.function.IntUnaryOperator;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class HitParticlesModule extends Module {
   private static final String[] PROFILES = new String[]{"Sparks", "Stardust", "Shockwave", "Orbit", "Vortex"};
   public final ModeSetting profile;
   public final BooleanSetting hideVanilla;
   public final BooleanSetting rainbow;
   public final SliderSetting lifetime;
   private final ColorSetting[] colors = new ColorSetting[5];
   private final SliderSetting[] amounts = new SliderSetting[5];
   private final SliderSetting[] sizes = new SliderSetting[5];
   private final SliderSetting[] speeds = new SliderSetting[5];
   private static final int[] DEFAULT_COLORS = new int[]{-26052, -4616961, -10036737, -41846, -8585294};
   private static final float[] DEFAULT_AMOUNTS = new float[]{18.0F, 14.0F, 8.0F, 12.0F, 16.0F};
   private static HitParticlesModule instance;
   private static final List<HitParticlesModule.P> PARTICLES = new ArrayList<>();
   private static long lastHitMs;
   private static long lastNanos;
   private final Random random = new Random();
   private static final Random SHARED_RANDOM = new Random();

   public HitParticlesModule() {
      super("Hit Particles", "VISUALS", "Glowing particles when you hit something. Pick one of 5 profiles.");
      this.profile = this.addSetting(new ModeSetting("Profile", PROFILES, "Sparks"));

      for (int i = 0; i < PROFILES.length; i++) {
         String name = PROFILES[i];
         this.colors[i] = this.addSetting(new ColorSetting(name + " color", DEFAULT_COLORS[i]));
         this.amounts[i] = this.addSetting(new SliderSetting(name + " amount", 2.0F, 60.0F, DEFAULT_AMOUNTS[i], 1.0F));
         this.sizes[i] = this.addSetting(new SliderSetting(name + " size", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
         this.speeds[i] = this.addSetting(new SliderSetting(name + " speed", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
         this.colors[i].visibleWhen(() -> this.profile.is(name));
         this.amounts[i].visibleWhen(() -> this.profile.is(name));
         this.sizes[i].visibleWhen(() -> this.profile.is(name));
         this.speeds[i].visibleWhen(() -> this.profile.is(name));
      }

      this.lifetime = this.addSetting(new SliderSetting("Lifetime", 0.4F, 3.0F, 1.0F, 0.05F, "x"));
      this.rainbow = this.addSetting(new BooleanSetting("Rainbow", false));
      this.hideVanilla = this.addSetting(new BooleanSetting("Hide vanilla hit particles", true));
      instance = this;
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(HitParticlesModule::render);
   }

   public static boolean hidingVanilla() {
      return instance != null && instance.isEnabled() && instance.hideVanilla.get() && System.currentTimeMillis() - lastHitMs < 400L;
   }

   public void onHit(Entity entity) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null && entity != null) {
         lastHitMs = System.currentTimeMillis();
         int idx = Math.max(0, Arrays.asList(PROFILES).indexOf(this.profile.get()));
         int count = this.amounts[idx].getInt();
         burst(
            idx,
            entity.getX(),
            entity.getY() + entity.getHeight() * 0.55,
            entity.getZ(),
            entity.getY(),
            Math.max(0.3, entity.getWidth() * 0.6),
            count,
            this.sizes[idx].getFloat(),
            this.speeds[idx].getFloat(),
            this.lifetime.getFloat(),
            i -> this.colorFor(idx, i, count)
         );
      }
   }

   public static String[] profiles() {
      return (String[])PROFILES.clone();
   }

   public static void burst(
      int idx, double x, double y, double z, double footY, double w, int count, float size, float speed, float lifeMul, IntUnaryOperator colorOf
   ) {
      Random random = SHARED_RANDOM;

      for (int i = 0; i < count; i++) {
         HitParticlesModule.P p = new HitParticlesModule.P();
         p.kind = idx;
         p.color = colorOf.applyAsInt(i);
         p.size = size;
         switch (idx) {
            case 0: {
               double yaw = random.nextDouble() * Math.PI * 2.0;
               double pitch = random.nextDouble() * 1.1 - 0.2;
               double v = (3.5 + random.nextDouble() * 4.5) * speed;
               p.x = x;
               p.y = y;
               p.z = z;
               p.vx = Math.cos(yaw) * Math.cos(pitch) * v;
               p.vy = Math.sin(pitch) * v + 1.5 * speed;
               p.vz = Math.sin(yaw) * Math.cos(pitch) * v;
               p.life = (0.45F + random.nextFloat() * 0.45F) * lifeMul;
               break;
            }
            case 1: {
               double yaw = random.nextDouble() * Math.PI * 2.0;
               double v = (0.6 + random.nextDouble() * 1.2) * speed;
               p.x = x + (random.nextDouble() - 0.5) * w;
               p.y = y + (random.nextDouble() - 0.5) * 0.8;
               p.z = z + (random.nextDouble() - 0.5) * w;
               p.vx = Math.cos(yaw) * v;
               p.vy = (0.2 + random.nextDouble() * 0.9) * speed;
               p.vz = Math.sin(yaw) * v;
               p.spin = random.nextFloat() * 6.28F;
               p.spinVel = (random.nextFloat() - 0.5F) * 4.0F;
               p.life = (0.9F + random.nextFloat() * 0.7F) * lifeMul;
               break;
            }
            case 2:
               p.x = x;
               p.y = y;
               p.z = z;
               if (i == 0) {
                  p.angle = -1.0;
                  p.life = 0.5F * lifeMul;
               } else {
                  double yawx = random.nextDouble() * Math.PI * 2.0;
                  double vx = (1.5 + random.nextDouble() * 2.0) * speed;
                  p.vx = Math.cos(yawx) * vx;
                  p.vy = (random.nextDouble() - 0.3) * 2.0 * speed;
                  p.vz = Math.sin(yawx) * vx;
                  p.life = (0.4F + random.nextFloat() * 0.4F) * lifeMul;
               }
               break;
            case 3: {
               double a = (Math.PI * 2) * i / count + random.nextDouble() * 0.2;
               double v = (2.8 + random.nextDouble()) * speed;
               p.x = x + Math.cos(a) * w * 0.5;
               p.y = y + (random.nextDouble() - 0.5) * 0.3;
               p.z = z + Math.sin(a) * w * 0.5;
               p.vx = Math.cos(a) * v;
               p.vy = 0.4 * speed;
               p.vz = Math.sin(a) * v;
               p.life = (0.6F + random.nextFloat() * 0.3F) * lifeMul;
               break;
            }
            default:
               p.cx = x;
               p.cy = footY + 0.1;
               p.cz = z;
               p.angle = (Math.PI * 2) * i / count;
               p.radius = w * 0.7 + random.nextDouble() * 0.2;
               p.angVel = (5.0 + random.nextDouble() * 2.0) * speed;
               p.rise = (1.4 + random.nextDouble() * 0.6) * speed;
               p.life = (0.8F + random.nextFloat() * 0.4F) * lifeMul;
               p.x = p.cx + Math.cos(p.angle) * p.radius;
               p.y = p.cy;
               p.z = p.cz + Math.sin(p.angle) * p.radius;
         }

         p.px = p.x;
         p.py = p.y;
         p.pz = p.z;
         PARTICLES.add(p);
      }

      while (PARTICLES.size() > 1200) {
         PARTICLES.remove(0);
      }
   }

   private int colorFor(int idx, int i, int count) {
      if (this.rainbow.get()) {
         float hue = (float)(System.currentTimeMillis() % 3000L) / 3000.0F + (float)i / Math.max(1, count) * 0.35F;
         return 0xFF000000 | Color.HSBtoRGB(hue, 0.75F, 1.0F) & 16777215;
      } else {
         int c = this.colors[idx].get();
         float k = 0.85F + this.random.nextFloat() * 0.3F;
         int r = Math.min(255, (int)((c >> 16 & 0xFF) * k));
         int g = Math.min(255, (int)((c >> 8 & 0xFF) * k));
         int b = Math.min(255, (int)((c & 0xFF) * k));
         return 0xFF000000 | r << 16 | g << 8 | b;
      }
   }

   private static void render(WorldRenderContext context) {
      long now = System.nanoTime();
      float dt = lastNanos == 0L ? 0.016F : Math.min(0.05F, (float)(now - lastNanos) / 1.0E9F);
      lastNanos = now;
      if (!PARTICLES.isEmpty()) {
         if (MinecraftClient.getInstance().world == null) {
            PARTICLES.clear();
         } else {
            Matrix4f m = Esp3D.matrix(context);
            VertexConsumer b = Esp3D.glow(context);
            Vector3f[] axes = Glow.billboardAxes();
            Iterator<HitParticlesModule.P> it = PARTICLES.iterator();

            while (it.hasNext()) {
               HitParticlesModule.P p = it.next();
               p.age += dt;
               if (p.age >= p.life) {
                  it.remove();
               } else {
                  float t = p.age / p.life;
                  p.px = p.x;
                  p.py = p.y;
                  p.pz = p.z;
                  switch (p.kind) {
                     case 0: {
                        p.vy -= 14.0F * dt;
                        double drag = Math.exp(-2.2 * dt);
                        p.vx *= drag;
                        p.vz *= drag;
                        p.x = p.x + p.vx * dt;
                        p.y = p.y + p.vy * dt;
                        p.z = p.z + p.vz * dt;
                        float fade = 1.0F - t * t;
                        double len = 0.045;
                        Glow.streak(b, m, p.x - p.vx * len, p.y - p.vy * len, p.z - p.vz * len, p.x, p.y, p.z, 0.035 * p.size, withAlpha(p.color, fade), axes);
                        Glow.orb(b, m, p.x, p.y, p.z, 0.07 * p.size, withAlpha(p.color, fade * 0.9F), axes);
                        break;
                     }
                     case 1: {
                        double drag = Math.exp(-1.6 * dt);
                        p.vx *= drag;
                        p.vy *= drag;
                        p.vz *= drag;
                        p.x = p.x + p.vx * dt;
                        p.y = p.y + p.vy * dt;
                        p.z = p.z + p.vz * dt;
                        p.spin = p.spin + p.spinVel * dt;
                        float twinkle = 0.65F + 0.35F * (float)Math.sin(p.age * 18.0F + p.spin * 3.0F);
                        float fade = (t < 0.15F ? t / 0.15F : 1.0F) * (1.0F - t);
                        Glow.star(b, m, p.x, p.y, p.z, 0.16 * p.size * (0.7 + 0.3 * twinkle), p.spin, withAlpha(p.color, fade * twinkle), axes);
                        break;
                     }
                     case 2:
                        if (p.angle < 0.0) {
                           float e = 1.0F - (1.0F - t) * (1.0F - t);
                           Glow.ring(b, m, p.x, p.y, p.z, (0.15 + 1.25 * e) * p.size, 0.09 * p.size, withAlpha(p.color, 1.0F - t), axes);
                           Glow.orb(b, m, p.x, p.y, p.z, 0.45 * p.size * (1.0F - t), withAlpha(p.color, 0.6F * (1.0F - t)), axes);
                        } else {
                           double dragx = Math.exp(-3.0F * dt);
                           p.vx *= dragx;
                           p.vy *= dragx;
                           p.vz *= dragx;
                           p.x = p.x + p.vx * dt;
                           p.y = p.y + p.vy * dt;
                           p.z = p.z + p.vz * dt;
                           Glow.orb(b, m, p.x, p.y, p.z, 0.06 * p.size, withAlpha(p.color, 1.0F - t), axes);
                        }
                        break;
                     case 3: {
                        double drag = Math.exp(-3.5 * dt);
                        p.vx *= drag;
                        p.vy *= drag;
                        p.vz *= drag;
                        p.x = p.x + p.vx * dt;
                        p.y = p.y + p.vy * dt;
                        p.z = p.z + p.vz * dt;
                        float fade = 1.0F - t;
                        double tl = 0.08;
                        Glow.streak(
                           b, m, p.x - p.vx * tl, p.y - p.vy * tl, p.z - p.vz * tl, p.x, p.y, p.z, 0.05 * p.size, withAlpha(p.color, fade * 0.7F), axes
                        );
                        Glow.orb(b, m, p.x, p.y, p.z, 0.1 * p.size, withAlpha(p.color, fade), axes);
                        break;
                     }
                     default: {
                        p.angle = p.angle + p.angVel * dt;
                        double r = p.radius * (1.0 + 0.5 * t);
                        p.x = p.cx + Math.cos(p.angle) * r;
                        p.z = p.cz + Math.sin(p.angle) * r;
                        p.y = p.cy + p.rise * p.age;
                        float fade = (t < 0.1F ? t / 0.1F : 1.0F) * (1.0F - t);
                        Glow.streak(b, m, p.px, p.py, p.pz, p.x, p.y, p.z, 0.04 * p.size, withAlpha(p.color, fade * 0.7F), axes);
                        Glow.orb(b, m, p.x, p.y, p.z, 0.08 * p.size, withAlpha(p.color, fade), axes);
                     }
                  }
               }
            }
         }
      }
   }

   private static int withAlpha(int color, float a) {
      int na = Math.max(0, Math.min(255, Math.round(255.0F * a)));
      return na << 24 | color & 16777215;
   }

   private static final class P {
      int kind;
      double x;
      double y;
      double z;
      double vx;
      double vy;
      double vz;
      double px;
      double py;
      double pz;
      double cx;
      double cy;
      double cz;
      double angle;
      double radius;
      double angVel;
      double rise;
      float age;
      float life;
      float size;
      float spin;
      float spinVel;
      int color;
   }
}
