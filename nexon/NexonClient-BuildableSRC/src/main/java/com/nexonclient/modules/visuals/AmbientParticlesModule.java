package com.nexonclient.modules.visuals;

import com.nexonclient.gui.Ui;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Glow;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class AmbientParticlesModule extends Module {
   public final ModeSetting style = this.addSetting(new ModeSetting("Style", new String[]{"Mixed", "Stars", "Dots"}, "Mixed"));
   public final SliderSetting amount = this.addSetting(new SliderSetting("Amount", 10.0F, 400.0F, 120.0F, 5.0F));
   public final SliderSetting range = this.addSetting(new SliderSetting("Range", 6.0F, 64.0F, 28.0F, 1.0F, " blocks"));
   public final SliderSetting size = this.addSetting(new SliderSetting("Size", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
   public final ModeSetting colorMode;
   public final ColorSetting color;
   public final ModeSetting where = this.addSetting(new ModeSetting("Where", new String[]{"Sky", "All around"}, "Sky"));
   private static AmbientParticlesModule instance;
   private static final List<AmbientParticlesModule.P> PARTICLES = new ArrayList<>();
   private static long lastNanos;
   private static final Random RANDOM = new Random();

   public AmbientParticlesModule() {
      super("Ambient Particles", "VISUALS", "Small glowing particles floating in the sky around you.");
      this.colorMode = this.addSetting(new ModeSetting("Colors", new String[]{"White", "Theme", "Custom", "Rainbow"}, "White"));
      this.color = this.addSetting(new ColorSetting("Color", -4204289));
      this.color.visibleWhen(() -> this.colorMode.is("Custom"));
      instance = this;
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(AmbientParticlesModule::render);
   }

   @Override
   protected void onDisable() {
      PARTICLES.clear();
   }

   private void respawn(AmbientParticlesModule.P p, Vec3d around, boolean anywhereInLife) {
      double r = this.range.getFloat();
      double a = RANDOM.nextDouble() * Math.PI * 2.0;
      double d = Math.sqrt(RANDOM.nextDouble()) * r;
      p.x = around.x + Math.cos(a) * d;
      p.z = around.z + Math.sin(a) * d;
      p.y = this.where.is("Sky") ? around.y + 3.0 + RANDOM.nextDouble() * r * 0.7 : around.y - r * 0.3 + RANDOM.nextDouble() * r * 0.8;
      p.vx = (RANDOM.nextDouble() - 0.5) * 0.25;
      p.vy = (RANDOM.nextDouble() - 0.3) * 0.12;
      p.vz = (RANDOM.nextDouble() - 0.5) * 0.25;
      p.life = 4.0F + RANDOM.nextFloat() * 6.0F;
      p.age = anywhereInLife ? RANDOM.nextFloat() * p.life : 0.0F;
      p.size = 0.6F + RANDOM.nextFloat() * 0.8F;
      p.spin = RANDOM.nextFloat() * 6.28F;
      p.phase = RANDOM.nextFloat() * 6.28F;
      p.star = this.style.is("Stars") || this.style.is("Mixed") && RANDOM.nextFloat() < 0.35F;
      p.hue = RANDOM.nextFloat();
   }

   private static void render(WorldRenderContext context) {
      AmbientParticlesModule m = instance;
      long now = System.nanoTime();
      float dt = lastNanos == 0L ? 0.016F : Math.min(0.05F, (float)(now - lastNanos) / 1.0E9F);
      lastNanos = now;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && mc.world != null && mc.player != null) {
         Vec3d center = mc.gameRenderer.getCamera().getCameraPos();
         int want = m.amount.getInt();

         while (PARTICLES.size() < want) {
            AmbientParticlesModule.P p = new AmbientParticlesModule.P();
            m.respawn(p, center, true);
            PARTICLES.add(p);
         }

         while (PARTICLES.size() > want) {
            PARTICLES.remove(PARTICLES.size() - 1);
         }

         Matrix4f mat = Esp3D.matrix(context);
         VertexConsumer glow = Esp3D.glow(context);
         Vector3f[] axes = Glow.billboardAxes();
         double r = m.range.getFloat();
         float sz = m.size.getFloat();
         float time = (float)(System.currentTimeMillis() % 1000000L) / 1000.0F;
         int base = m.colorMode.is("Theme") ? Ui.ACCENT : (m.colorMode.is("Custom") ? m.color.get() : -1);

         for (AmbientParticlesModule.P p : PARTICLES) {
            p.age += dt;
            double dx = p.x - center.x;
            double dz = p.z - center.z;
            if (!(p.age >= p.life) && !(dx * dx + dz * dz > r * r * 1.3)) {
               p.x = p.x + p.vx * dt;
               p.y = p.y + (p.vy * dt + Math.sin(time * 0.8 + p.phase) * 0.06 * dt);
               p.z = p.z + p.vz * dt;
               float t = p.age / p.life;
               float fade = Math.min(1.0F, Math.min(t / 0.2F, (1.0F - t) / 0.25F));
               float twinkle = 0.6F + 0.4F * (float)Math.sin(time * 3.2 + p.phase * 2.0F);
               int c = m.colorMode.is("Rainbow") ? Color.HSBtoRGB(p.hue + time * 0.05F, 0.55F, 1.0F) : base;
               float a = fade * twinkle * 0.9F;
               int col = Math.max(0, Math.min(255, Math.round(a * 255.0F))) << 24 | c & 16777215;
               if (p.star) {
                  Glow.star(glow, mat, p.x, p.y, p.z, 0.14 * p.size * sz, p.spin + time * 0.3, col, axes);
               } else {
                  Glow.orb(glow, mat, p.x, p.y, p.z, 0.07 * p.size * sz, col, axes);
               }
            } else {
               m.respawn(p, center, false);
            }
         }
      } else {
         if (!PARTICLES.isEmpty()) {
            PARTICLES.clear();
         }
      }
   }

   private static final class P {
      double x;
      double y;
      double z;
      double vx;
      double vy;
      double vz;
      float age;
      float life;
      float size;
      float spin;
      float phase;
      boolean star;
      float hue;
   }
}
