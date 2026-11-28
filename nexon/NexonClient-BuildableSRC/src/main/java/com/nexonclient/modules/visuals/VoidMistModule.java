package com.nexonclient.modules.visuals;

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
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class VoidMistModule extends Module {
   public final NexonPaint paint = new NexonPaint(this, -6591489, -11850594);
   public final SliderSetting density = this.addSetting(new SliderSetting("Smoke density", "How many puffs of smoke.", 10.0F, 200.0F, 70.0F, 5.0F));
   public final SliderSetting darkness = this.addSetting(new SliderSetting("Darkness", 0.1F, 1.0F, 0.55F, 0.05F));
   public final SliderSetting radius = this.addSetting(new SliderSetting("Radius", 1.0F, 6.0F, 2.4F, 0.1F, " blocks"));
   public final SliderSetting height = this.addSetting(new SliderSetting("Height", 0.4F, 3.0F, 1.6F, 0.1F, " blocks"));
   public final SliderSetting size = this.addSetting(new SliderSetting("Size", 0.4F, 3.0F, 1.0F, 0.05F, "x"));
   public final SliderSetting motes = this.addSetting(new SliderSetting("Glowing motes", 0.0F, 80.0F, 26.0F, 1.0F));
   public final SliderSetting glowStrength = this.addSetting(new SliderSetting("Glow", 0.0F, 1.0F, 0.7F, 0.05F));
   public final SliderSetting speed = this.addSetting(new SliderSetting("Drift speed", 0.2F, 3.0F, 1.0F, 0.05F, "x"));
   private static VoidMistModule instance;
   private static final int SMOKE_RGB = 722450;
   private final List<Fx.Mote> smoke = new ArrayList<>();
   private final List<Fx.Mote> sparks = new ArrayList<>();
   private final Random random = new Random();
   private final Fx.Clock clock = new Fx.Clock();
   private final Fx.WorldWatch watch = new Fx.WorldWatch();

   public VoidMistModule() {
      super("Void Mist", "VISUALS", "Dark smoke and drifting motes of light with a soft glow around you.");
      instance = this;
      WorldRenderEvents.AFTER_ENTITIES.register(VoidMistModule::render);
   }

   @Override
   protected void onDisable() {
      this.smoke.clear();
      this.sparks.clear();
      this.clock.reset();
   }

   private static void render(WorldRenderContext context) {
      VoidMistModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && mc.world != null && mc.player != null && context.matrices() != null) {
         if (m.watch.changed()) {
            m.smoke.clear();
            m.sparks.clear();
         }

         float dt = m.clock.tick();
         Vec3d pos = mc.player.getLerpedPos(mc.getRenderTickCounter().getTickProgress(true));
         m.update(pos, dt);
         m.draw(context, pos);
      }
   }

   private void update(Vec3d pos, float dt) {
      double r = this.radius.getFloat();
      double h = this.height.getFloat();
      float sp = this.speed.getFloat();
      double far = r * 1.7 * (r * 1.7);
      this.smoke.removeIf(px -> sq(px.x - pos.x) + sq(px.z - pos.z) > far);
      this.sparks.removeIf(px -> sq(px.x - pos.x) + sq(px.z - pos.z) > far);
      int wantSmoke = this.density.getInt();
      int wantSparks = this.motes.getInt();

      for (int i = 0; i < 8 && this.smoke.size() < wantSmoke; i++) {
         double a = this.random.nextDouble() * Math.PI * 2.0;
         double d = Math.sqrt(this.random.nextDouble()) * r;
         Fx.Mote p = new Fx.Mote(
            pos.x + Math.cos(a) * d,
            pos.y + this.random.nextDouble() * h * 0.8,
            pos.z + Math.sin(a) * d,
            0.0,
            (0.04 + this.random.nextDouble() * 0.08) * sp,
            0.0,
            3.0F + this.random.nextFloat() * 3.5F,
            (0.35F + this.random.nextFloat() * 0.45F) * this.size.getFloat(),
            722450
         );
         this.smoke.add(p);
      }

      for (int i = 0; i < 4 && this.sparks.size() < wantSparks; i++) {
         double a = this.random.nextDouble() * Math.PI * 2.0;
         double d = Math.sqrt(this.random.nextDouble()) * r * 0.9;
         Fx.Mote p = new Fx.Mote(
            pos.x + Math.cos(a) * d,
            pos.y + this.random.nextDouble() * h * 0.4,
            pos.z + Math.sin(a) * d,
            0.0,
            (0.15 + this.random.nextDouble() * 0.25) * sp,
            0.0,
            2.0F + this.random.nextFloat() * 2.5F,
            (0.018F + this.random.nextFloat() * 0.022F) * this.size.getFloat(),
            this.paint.at(this.random.nextDouble())
         );
         this.sparks.add(p);
      }

      for (Fx.Mote p : this.smoke) {
         double dx = p.x - pos.x;
         double dz = p.z - pos.z;
         p.vx = -dz * 0.12 * sp + Math.sin(p.age * 0.9 + p.seed * 9.0) * 0.03 * sp;
         p.vz = dx * 0.12 * sp + Math.cos(p.age * 0.8 + p.seed * 7.0) * 0.03 * sp;
         if (p.y > pos.y + h) {
            p.vy = Math.min(p.vy, 0.0);
         }
      }

      for (Fx.Mote px : this.sparks) {
         px.vx = Math.sin(px.age * 2.0 + px.seed * 11.0) * 0.08 * sp;
         px.vz = Math.cos(px.age * 1.7 + px.seed * 13.0) * 0.08 * sp;
      }

      Fx.step(this.smoke, dt);
      Fx.step(this.sparks, dt);
   }

   private void draw(WorldRenderContext context, Vec3d pos) {
      Matrix4f mat = Esp3D.matrix(context);
      VertexConsumer soft = Esp3D.soft(context);
      VertexConsumer glow = Esp3D.glow(context);
      Vector3f[] axes = Glow.billboardAxes();
      float dark = this.darkness.getFloat();
      float shine = this.glowStrength.getFloat();
      Vec3d cam = Fx.camera();
      boolean firstPerson = Fx.firstPerson();
      double ground = Fx.groundBelow(MinecraftClient.getInstance().world, pos.x, pos.y, pos.z) + 0.012;
      double r = this.radius.getFloat();
      Glow.groundDisc(soft, mat, pos.x, ground, pos.z, r * 0.9, NexonPaint.alpha(722450, dark * 0.55F), 36);
      if (shine > 0.01F) {
         Glow.groundDisc(glow, mat, pos.x, ground + 0.002, pos.z, r * 0.55, NexonPaint.alpha(this.paint.at(0.0), shine * 0.14F), 32);
      }

      for (Fx.Mote p : this.smoke) {
         float a = p.fade() * dark * 0.55F * nearCamera(p, cam, firstPerson);
         if (a > 0.005F) {
            Glow.orb(soft, mat, p.x, p.y, p.z, p.size * (0.85 + 0.3 * p.age / p.life), NexonPaint.alpha(722450, a), axes);
         }
      }

      if (shine > 0.01F) {
         for (Fx.Mote px : this.sparks) {
            float flicker = 0.65F + 0.35F * (float)Math.sin(px.age * 9.0 + px.seed * 20.0);
            Fx.dot(glow, mat, px.x, px.y, px.z, px.size, px.color, px.fade() * shine * flicker * nearCamera(px, cam, firstPerson), axes);
         }
      }
   }

   private static float nearCamera(Fx.Mote p, Vec3d cam, boolean firstPerson) {
      if (!firstPerson) {
         return 1.0F;
      } else {
         double d = Math.sqrt(sq(p.x - cam.x) + sq(p.y - cam.y) + sq(p.z - cam.z));
         return Fx.clamp01((float)((d - 0.6) / 1.2));
      }
   }

   private static double sq(double v) {
      return v * v;
   }
}
