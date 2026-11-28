package com.nexonclient.combat;

import com.nexonclient.modules.render.FreecamModule;
import com.nexonclient.modules.render.FreelookModule;
import com.nexonclient.schematic.BuildCamera;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class Rotations {
   private static Vec3d target;
   private static float maxSpeed = 360.0F;
   private static float smoothing = 12.0F;
   private static long expires;
   private static Object owner;
   private static int ownerPriority;
   private static Vec3d ownerTarget;
   private static float ownerSpeed;
   private static float ownerSmoothTime;
   private static long ownerExpires;
   private static long lastFrame;
   private static float velYaw;
   private static float velPitch;
   private static float lastYaw = Float.NaN;
   private static float lastPitch = Float.NaN;
   private static long yieldUntil;

   private Rotations() {
   }

   public static void lookAt(Vec3d point, float speed, float smooth) {
      target = point;
      maxSpeed = speed;
      smoothing = smooth;
      expires = System.currentTimeMillis() + 150L;
   }

   public static void clear() {
      target = null;
   }

   public static boolean active() {
      long now = System.currentTimeMillis();
      return ownerTarget != null && now < ownerExpires || target != null && now < expires;
   }

   public static void aim(Object who, int priority, Vec3d point, float degPerSec, float smoothTimeSec) {
      long now = System.currentTimeMillis();
      if (ownerTarget == null || now >= ownerExpires || owner == who || ownerPriority <= priority) {
         owner = who;
         ownerPriority = priority;
         ownerTarget = point;
         ownerSpeed = degPerSec;
         ownerSmoothTime = Math.max(0.03F, smoothTimeSec);
         ownerExpires = now + 150L;
      }
   }

   public static void release(Object who) {
      if (owner == who) {
         owner = null;
         ownerTarget = null;
      }
   }

   public static boolean userOverride() {
      return System.currentTimeMillis() < yieldUntil;
   }

   public static boolean cameraBusy() {
      return FreecamModule.isActive() || FreelookModule.isActive() && FreelookModule.isCameraMode() || BuildCamera.isActive();
   }

   public static void frame() {
      long nanos = System.nanoTime();
      float dt = lastFrame == 0L ? 0.016F : Math.min(0.05F, (float)(nanos - lastFrame) / 1.0E9F);
      lastFrame = nanos;
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity p = mc.player;
      if (p != null && mc.currentScreen == null && !cameraBusy()) {
         long now = System.currentTimeMillis();
         if (!Float.isNaN(lastYaw)) {
            float userYaw = MathHelper.wrapDegrees(p.getYaw() - lastYaw);
            float userPitch = p.getPitch() - lastPitch;
            if (Math.abs(userYaw) + Math.abs(userPitch) > 1.5F) {
               yieldUntil = now + 300L;
               velPitch = 0.0F;
               velYaw = 0.0F;
            }
         }

         lastYaw = p.getYaw();
         lastPitch = p.getPitch();
         boolean owned = ownerTarget != null && now < ownerExpires;
         Vec3d goal = owned ? ownerTarget : (target != null && now < expires ? target : null);
         if (goal != null && now >= yieldUntil) {
            float speed = owned ? ownerSpeed : maxSpeed;
            float smoothTime = owned ? ownerSmoothTime : Math.max(0.06F, Math.min(0.35F, 2.2F / Math.max(1.0F, smoothing)));
            float[] want = angles(p.getEyePos(), goal);
            float yaw = p.getYaw();
            float pitch = p.getPitch();
            float goalYaw = yaw + MathHelper.wrapDegrees(want[0] - yaw);
            float newYaw = damp(yaw, goalYaw, true, smoothTime, speed, dt);
            float newPitch = MathHelper.clamp(damp(pitch, want[1], false, smoothTime, speed * 0.75F, dt), -90.0F, 90.0F);
            float sy = newYaw - yaw;
            float sp = newPitch - pitch;
            if (!(Math.abs(sy) < 1.0E-4F) || !(Math.abs(sp) < 1.0E-4F)) {
               p.setYaw(newYaw);
               p.setPitch(newPitch);
               p.lastYaw += sy;
               p.lastPitch = MathHelper.clamp(p.lastPitch + sp, -90.0F, 90.0F);
               lastYaw = newYaw;
               lastPitch = newPitch;
            }
         } else {
            velYaw *= 0.5F;
            velPitch *= 0.5F;
         }
      } else {
         velPitch = 0.0F;
         velYaw = 0.0F;
         lastYaw = Float.NaN;
      }
   }

   private static float damp(float cur, float goal, boolean yaw, float smoothTime, float maxSpeed, float dt) {
      float vel = yaw ? velYaw : velPitch;
      float omega = 2.0F / smoothTime;
      float x = omega * dt;
      float exp = 1.0F / (1.0F + x + 0.48F * x * x + 0.235F * x * x * x);
      float change = cur - goal;
      float maxChange = maxSpeed * smoothTime;
      change = Math.max(-maxChange, Math.min(maxChange, change));
      float tgt = cur - change;
      float temp = (vel + omega * change) * dt;
      vel = (vel - omega * temp) * exp;
      float out = tgt + (change + temp) * exp;
      if (goal - cur > 0.0F == out > goal) {
         out = goal;
         vel = 0.0F;
      }

      if (yaw) {
         velYaw = vel;
      } else {
         velPitch = vel;
      }

      return out;
   }

   public static float[] angles(Vec3d from, Vec3d to) {
      double dx = to.x - from.x;
      double dy = to.y - from.y;
      double dz = to.z - from.z;
      double h = Math.sqrt(dx * dx + dz * dz);
      float yaw = (float)Math.toDegrees(Math.atan2(dz, dx)) - 90.0F;
      float pitch = (float)(-Math.toDegrees(Math.atan2(dy, h)));
      return new float[]{yaw, pitch};
   }

   public static float angleTo(Vec3d point) {
      ClientPlayerEntity p = MinecraftClient.getInstance().player;
      if (p == null) {
         return 180.0F;
      } else {
         float[] want = angles(p.getEyePos(), point);
         float dy = Math.abs(MathHelper.wrapDegrees(want[0] - p.getYaw()));
         float dp = Math.abs(want[1] - p.getPitch());
         return (float)Math.sqrt(dy * dy + dp * dp);
      }
   }

   public static float lookAngle(Vec3d point) {
      ClientPlayerEntity p = MinecraftClient.getInstance().player;
      if (p == null) {
         return 180.0F;
      } else {
         Vec3d look = p.getRotationVec(1.0F);
         Vec3d to = point.subtract(p.getEyePos());
         double len = Math.sqrt(to.lengthSquared());
         if (len < 1.0E-6) {
            return 0.0F;
         } else {
            double cos = look.dotProduct(to) / len;
            return (float)Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, cos))));
         }
      }
   }

   public static boolean inFov(Vec3d point, float fovDeg) {
      return lookAngle(point) <= fovDeg / 2.0F;
   }
}
