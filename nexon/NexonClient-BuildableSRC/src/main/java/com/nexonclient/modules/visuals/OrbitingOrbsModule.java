package com.nexonclient.modules.visuals;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Fx;
import com.nexonclient.render.Glow;
import com.nexonclient.render.NexonPaint;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class OrbitingOrbsModule extends Module {
   public final NexonPaint paint = new NexonPaint(this, -4743937, -9448449);
   public final SliderSetting count = this.addSetting(new SliderSetting("Orbs", 1.0F, 12.0F, 4.0F, 1.0F));
   public final SliderSetting radius = this.addSetting(new SliderSetting("Radius", 0.4F, 2.5F, 0.9F, 0.05F, " blocks"));
   public final SliderSetting height = this.addSetting(
      new SliderSetting("Height", "How high the orbit sits above your feet.", 0.0F, 2.2F, 1.0F, 0.05F, " blocks")
   );
   public final SliderSetting speed = this.addSetting(new SliderSetting("Speed", 0.1F, 3.0F, 1.0F, 0.05F, "x"));
   public final SliderSetting size = this.addSetting(new SliderSetting("Size", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
   public final SliderSetting tilt = this.addSetting(new SliderSetting("Tilt", "How far the orbit leans.", 0.0F, 60.0F, 18.0F, 1.0F, "°"));
   public final SliderSetting bob = this.addSetting(new SliderSetting("Bob", "How much each orb floats up and down.", 0.0F, 0.5F, 0.12F, 0.01F, " blocks"));
   public final BooleanSetting tails = this.addSetting(new BooleanSetting("Tails", true));
   public final SliderSetting tailLength = this.addSetting(new SliderSetting("Tail length", 0.05F, 1.0F, 0.35F, 0.05F, "s"));
   public final SliderSetting intensity = this.addSetting(new SliderSetting("Intensity", 0.1F, 1.0F, 0.85F, 0.05F));
   public final BooleanSetting firstPerson = this.addSetting(new BooleanSetting("In first person", "Show your orbs while looking through your own eyes.", true));
   public final BooleanSetting others = this.addSetting(new BooleanSetting("Other players too", false));
   private static OrbitingOrbsModule instance;
   private static final int TAIL_STEPS = 10;

   public OrbitingOrbsModule() {
      super("Orbiting Orbs", "VISUALS", "Glowing spheres that orbit your character.");
      instance = this;
      this.tailLength.visibleWhen(this.tails::get);
      WorldRenderEvents.AFTER_ENTITIES.register(OrbitingOrbsModule::render);
   }

   private static void render(WorldRenderContext context) {
      OrbitingOrbsModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && mc.world != null && mc.player != null && context.matrices() != null) {
         float tick = mc.getRenderTickCounter().getTickProgress(true);
         Matrix4f mat = Esp3D.matrix(context);
         VertexConsumer glow = Esp3D.glow(context);
         Vector3f[] axes = Glow.billboardAxes();
         double t = System.currentTimeMillis() / 1000.0;

         for (PlayerEntity p : mc.world.getPlayers()) {
            boolean self = p == mc.player;
            if ((self || m.others.get() && !p.isInvisible()) && (!self || m.firstPerson.get() || !Fx.firstPerson())) {
               Vec3d pos = p.getLerpedPos(tick);
               m.drawOrbs(glow, mat, axes, pos.x, pos.y + m.height.getFloat(), pos.z, t, p.getId());
            }
         }
      }
   }

   private double[] orbit(int i, int n, double t, double cx, double cy, double cz, int salt) {
      double r = this.radius.getFloat();
      double a = t * this.speed.getFloat() * 1.6 + (Math.PI * 2) * i / n + salt * 0.7;
      double lean = Math.toRadians(this.tilt.getFloat());
      double roll = t * 0.25 * this.speed.getFloat();
      double ox = Math.cos(a) * r;
      double oz = Math.sin(a) * r;
      double oy = Math.sin(a + roll) * Math.sin(lean) * r;
      oy += Math.sin(t * 2.1 + i * 1.7) * this.bob.getFloat();
      return new double[]{cx + ox, cy + oy, cz + oz};
   }

   private void drawOrbs(VertexConsumer glow, Matrix4f mat, Vector3f[] axes, double cx, double cy, double cz, double t, int salt) {
      int n = this.count.getInt();
      float a = this.intensity.getFloat();
      double s = 0.075 * this.size.getFloat();

      for (int i = 0; i < n; i++) {
         int color = this.paint.at((double)i / n);
         double[] at = this.orbit(i, n, t, cx, cy, cz, salt);
         if (this.tails.get()) {
            double span = this.tailLength.getFloat();
            double[] prev = at;

            for (int k = 1; k <= 10; k++) {
               double[] q = this.orbit(i, n, t - span * k / 10.0, cx, cy, cz, salt);
               float f = 1.0F - k / 11.0F;
               Glow.streak(glow, mat, q[0], q[1], q[2], prev[0], prev[1], prev[2], s * 0.55 * f, NexonPaint.alpha(color, a * 0.55F * f), axes);
               prev = q;
            }
         }

         float shimmer = 0.85F + 0.15F * (float)Math.sin(t * 5.0 + i * 2.3);
         Fx.dot(glow, mat, at[0], at[1], at[2], s * shimmer, color, a, axes);
         Glow.orb(glow, mat, at[0], at[1], at[2], s * 0.45, NexonPaint.alpha(16777215, a * 0.9F), axes);
      }
   }
}
