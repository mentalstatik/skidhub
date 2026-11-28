package com.nexonclient.modules.render;

import com.nexonclient.NexonClient;
import com.nexonclient.compat.CullingCompat;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class FreecamModule {
   public static float speed = 1.0F;
   public static float verticalMultiplier = 1.0F;
   public static boolean smoothing = true;
   public static boolean showPlayerModel = true;
   public static boolean showHands = true;
   public static float lookSensitivity = 1.0F;
   private static boolean enabled;
   private static boolean active;
   private static ClientPlayerEntity owner;
   private static double x;
   private static double y;
   private static double z;
   private static double prevX;
   private static double prevY;
   private static double prevZ;
   private static double vx;
   private static double vy;
   private static double vz;
   private static float yaw;
   private static float pitch;
   private static boolean savedCull;
   private static Perspective savedPerspective;
   private static boolean switchedPerspective;
   private static boolean speedChanged;

   public static void init() {
      ClientTickEvents.START_CLIENT_TICK.register(FreecamModule::blockActions);
      ClientTickEvents.END_CLIENT_TICK.register(FreecamModule::tick);
      ClientLifecycleEvents.CLIENT_STOPPING.register(client -> setEnabled(false));
   }

   public static boolean isActive() {
      return active;
   }

   public static boolean isEnabled() {
      return enabled;
   }

   public static void setEnabled(boolean value) {
      if (enabled != value) {
         enabled = value;
         MinecraftClient client = MinecraftClient.getInstance();
         if (value) {
            onEnable(client);
         } else {
            onDisable(client);
         }
      }
   }

   private static void onEnable(MinecraftClient client) {
      if (client.player != null && client.world != null) {
         owner = client.player;
         Camera camera = client.gameRenderer.getCamera();
         Vec3d pos = camera.getCameraPos();
         x = prevX = pos.x;
         y = prevY = pos.y;
         z = prevZ = pos.z;
         vz = 0.0;
         vy = 0.0;
         vx = 0.0;
         yaw = camera.getYaw();
         pitch = camera.getPitch();
         savedCull = client.chunkCullingEnabled;
         client.chunkCullingEnabled = false;
         savedPerspective = client.options.getPerspective();
         switchedPerspective = false;
         Perspective want = showHands ? Perspective.FIRST_PERSON : (showPlayerModel ? Perspective.THIRD_PERSON_BACK : savedPerspective);
         if (want != savedPerspective) {
            client.options.setPerspective(want);
            switchedPerspective = true;
         }

         owner.setSprinting(false);
         speedChanged = false;
         active = true;
      } else {
         enabled = false;
      }
   }

   private static void onDisable(MinecraftClient client) {
      active = false;
      owner = null;
      if (switchedPerspective) {
         client.options.setPerspective(savedPerspective);
         switchedPerspective = false;
      }

      client.chunkCullingEnabled = savedCull;
      CullingCompat.update(FreelookModule.seeThroughWalls());
      if (speedChanged && NexonClient.moduleManager != null) {
         NexonClient.moduleManager.save();
      }

      speedChanged = false;
   }

   private static void turnOff() {
      FreecamModuleWrapper wrapper = FreecamModuleWrapper.getInstance();
      if (wrapper != null && wrapper.isEnabled()) {
         wrapper.setEnabled(false);
      } else {
         setEnabled(false);
      }
   }

   private static void blockActions(MinecraftClient client) {
      if (active && client.currentScreen == null) {
         GameOptions o = client.options;

         for (KeyBinding key : new KeyBinding[]{o.useKey, o.pickItemKey, o.dropKey, o.swapHandsKey}) {
            while (key.wasPressed()) {
            }
         }

         o.useKey.setPressed(false);
      }
   }

   private static void tick(MinecraftClient client) {
      CullingCompat.update(active || FreelookModule.seeThroughWalls());
      if (enabled) {
         if (client.player != null && client.world != null && client.player == owner) {
            FreecamModuleWrapper wrapper = FreecamModuleWrapper.getInstance();
            if (wrapper != null) {
               wrapper.syncSettings();
            }

            prevX = x;
            prevY = y;
            prevZ = z;
            GameOptions o = client.options;
            boolean typing = client.currentScreen != null;
            double forward = typing ? 0.0 : (o.forwardKey.isPressed() ? 1.0 : 0.0) - (o.backKey.isPressed() ? 1.0 : 0.0);
            double strafe = typing ? 0.0 : (o.leftKey.isPressed() ? 1.0 : 0.0) - (o.rightKey.isPressed() ? 1.0 : 0.0);
            double vertical = typing ? 0.0 : (o.jumpKey.isPressed() ? 1.0 : 0.0) - (o.sneakKey.isPressed() ? 1.0 : 0.0);
            double len = Math.sqrt(forward * forward + strafe * strafe);
            if (len > 1.0) {
               forward /= len;
               strafe /= len;
            }

            double spd = speed * 0.5 * (!typing && o.sprintKey.isPressed() ? 2.5 : 1.0);
            double yr = Math.toRadians(yaw);
            double tx = (-Math.sin(yr) * forward + Math.cos(yr) * strafe) * spd;
            double tz = (Math.cos(yr) * forward + Math.sin(yr) * strafe) * spd;
            double ty = vertical * spd * verticalMultiplier;
            double k = smoothing ? 0.32 : 1.0;
            vx = vx + (tx - vx) * k;
            vy = vy + (ty - vy) * k;
            vz = vz + (tz - vz) * k;
            if (Math.abs(vx) < 1.0E-4) {
               vx = 0.0;
            }

            if (Math.abs(vy) < 1.0E-4) {
               vy = 0.0;
            }

            if (Math.abs(vz) < 1.0E-4) {
               vz = 0.0;
            }

            x = x + vx;
            y = y + vy;
            z = z + vz;
         } else {
            turnOff();
         }
      }
   }

   public static void changeLookDirection(double cursorDeltaX, double cursorDeltaY) {
      pitch = MathHelper.clamp(pitch + (float)(cursorDeltaY * 0.15 * lookSensitivity), -90.0F, 90.0F);
      yaw = yaw + (float)(cursorDeltaX * 0.15 * lookSensitivity);
   }

   public static Vec3d getRenderCameraPos(float tickDelta) {
      double t = tickDelta;
      return new Vec3d(prevX + (x - prevX) * t, prevY + (y - prevY) * t, prevZ + (z - prevZ) * t);
   }

   public static void scrollSpeed(double amount) {
      float next = (float)(speed * Math.pow(1.15, Math.signum(amount)));
      next = MathHelper.clamp(Math.round(next * 100.0F) / 100.0F, 0.05F, 50.0F);
      speed = next;
      speedChanged = true;
      FreecamModuleWrapper wrapper = FreecamModuleWrapper.getInstance();
      if (wrapper != null) {
         wrapper.speed.setValue(next);
      }

      MinecraftClient client = MinecraftClient.getInstance();
      if (client.player != null) {
         client.player.sendMessage(Text.literal(String.format("§bFreecam speed §f%.2f", next)), true);
      }
   }

   public static float getYaw() {
      return yaw;
   }

   public static float getPitch() {
      return pitch;
   }
}
