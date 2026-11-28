package com.nexonclient.render;

import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class Fx {
   private Fx() {
   }

   public static void step(List<Fx.Mote> motes, float dt) {
      Iterator<Fx.Mote> it = motes.iterator();

      while (it.hasNext()) {
         Fx.Mote m = it.next();
         m.age += dt;
         if (m.age >= m.life) {
            it.remove();
         } else {
            if (m.drag < 1.0F) {
               double k = Math.pow(m.drag, dt);
               m.vx *= k;
               m.vy *= k;
               m.vz *= k;
            }

            m.vy = m.vy - m.gravity * dt;
            m.x = m.x + m.vx * dt;
            m.y = m.y + m.vy * dt;
            m.z = m.z + m.vz * dt;
         }
      }
   }

   public static void dot(VertexConsumer glow, Matrix4f m, double x, double y, double z, double size, int color, float alpha, Vector3f[] axes) {
      if (!(alpha <= 0.004F) && !(size <= 0.0)) {
         Glow.orb(glow, m, x, y, z, size * 2.4, NexonPaint.alpha(color, alpha * 0.32F), axes);
         Glow.orb(glow, m, x, y, z, size, NexonPaint.alpha(color, alpha), axes);
      }
   }

   public static void star(VertexConsumer glow, Matrix4f m, double x, double y, double z, double size, double spin, int color, float alpha, Vector3f[] axes) {
      if (!(alpha <= 0.004F) && !(size <= 0.0)) {
         Glow.star(glow, m, x, y, z, size, spin, NexonPaint.alpha(color, alpha), axes);
      }
   }

   public static float clamp01(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }

   public static double groundBelow(ClientWorld world, double x, double y, double z) {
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

   public static Vec3d camera() {
      return MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos();
   }

   public static boolean firstPerson() {
      MinecraftClient mc = MinecraftClient.getInstance();
      return mc.options.getPerspective().isFirstPerson();
   }

   public static Vector3f[] cameraFrame() {
      Camera cam = MinecraftClient.getInstance().gameRenderer.getCamera();
      double yaw = Math.toRadians(cam.getYaw());
      double pitch = Math.toRadians(cam.getPitch());
      Vector3f forward = new Vector3f((float)(-Math.sin(yaw) * Math.cos(pitch)), (float)(-Math.sin(pitch)), (float)(Math.cos(yaw) * Math.cos(pitch)));
      Vector3f right = new Vector3f((float)(-Math.cos(yaw)), 0.0F, (float)(-Math.sin(yaw)));
      Vector3f up = new Vector3f(right).cross(forward).normalize();
      return new Vector3f[]{forward, right, up};
   }

   public static Vector3f[] bodyFrame(float yawDeg) {
      double yaw = Math.toRadians(yawDeg);
      Vector3f forward = new Vector3f((float)(-Math.sin(yaw)), 0.0F, (float)Math.cos(yaw));
      Vector3f right = new Vector3f((float)(-Math.cos(yaw)), 0.0F, (float)(-Math.sin(yaw)));
      return new Vector3f[]{forward, right, new Vector3f(0.0F, 1.0F, 0.0F)};
   }

   public static final class Clock {
      private long last;

      public float tick() {
         long now = System.nanoTime();
         float dt = this.last == 0L ? 0.0F : Math.min(0.1F, (float)(now - this.last) / 1.0E9F);
         this.last = now;
         return dt;
      }

      public void reset() {
         this.last = 0L;
      }
   }

   public static final class Mote {
      public double x;
      public double y;
      public double z;
      public double vx;
      public double vy;
      public double vz;
      public float age;
      public float life;
      public float size;
      public int color;
      public float drag = 1.0F;
      public float gravity;
      public float spin;
      public float seed;

      public Mote(double x, double y, double z, double vx, double vy, double vz, float life, float size, int color) {
         this.x = x;
         this.y = y;
         this.z = z;
         this.vx = vx;
         this.vy = vy;
         this.vz = vz;
         this.life = Math.max(0.01F, life);
         this.size = size;
         this.color = color;
         this.seed = (float)Math.random();
      }

      public float fade() {
         float t = this.age / this.life;
         if (t < 0.12F) {
            return t / 0.12F;
         } else {
            float out = 1.0F - (t - 0.12F) / 0.88F;
            return Math.max(0.0F, out * out * (3.0F - 2.0F * out));
         }
      }
   }

   public static final class WorldWatch {
      private Object world;

      public boolean changed() {
         Object w = MinecraftClient.getInstance().world;
         if (w != this.world) {
            this.world = w;
            return true;
         } else {
            return false;
         }
      }
   }
}
