package com.nexonclient.schematic;

import com.nexonclient.modules.misc.AutoAreaMineModule;
import com.nexonclient.modules.misc.SchematicBuilderModule;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;

public final class BuildCamera {
   private static boolean active;
   private static boolean follow;
   private static float yaw;
   private static float pitch;
   private static double smoothY = Double.NaN;
   private static long lastFrame;
   private static float lastDt = 0.016F;
   private static Object owner;

   private BuildCamera() {
   }

   public static boolean isActive() {
      return active;
   }

   public static boolean takenBy(Object other) {
      return active && owner != other;
   }

   public static void begin(Object who, ClientPlayerEntity p, boolean followBuilder) {
      if (!active || owner == who) {
         follow = followBuilder;
         if (!active) {
            owner = who;
            yaw = p.getYaw();
            pitch = p.getPitch();
            smoothY = Double.NaN;
            lastFrame = 0L;
            active = true;
         }
      }
   }

   public static void end(Object who, ClientPlayerEntity p) {
      if (active && owner == who) {
         active = false;
         owner = null;
         if (p != null && !follow) {
            p.setYaw(yaw);
            p.setPitch(pitch);
            p.lastYaw = yaw;
            p.lastPitch = pitch;
         }
      }
   }

   public static void look(double dx, double dy) {
      if (!follow) {
         pitch = MathHelper.clamp(pitch + (float)(dy * 0.15), -90.0F, 90.0F);
         yaw += (float)(dx * 0.15);
      }
   }

   public static double steadyY(double y) {
      if (Double.isNaN(smoothY) || Math.abs(y - smoothY) > 2.0) {
         smoothY = y;
      }

      smoothY = smoothY + (y - smoothY) * (1.0 - Math.exp(-lastDt * 7.0));
      return smoothY;
   }

   public static float[] view(float bodyYaw, float bodyPitch, float partial) {
      long nowNs = System.nanoTime();
      lastDt = lastFrame == 0L ? 0.016F : Math.min(0.1F, (float)(nowNs - lastFrame) / 1.0E9F);
      lastFrame = nowNs;
      if (!follow) {
         return new float[]{yaw, pitch};
      } else {
         float[] head = owner instanceof SchematicBuilderModule ? SchematicBuilderModule.headView(partial) : AutoAreaMineModule.headView(partial);
         return head != null ? head : new float[]{bodyYaw, bodyPitch};
      }
   }
}
