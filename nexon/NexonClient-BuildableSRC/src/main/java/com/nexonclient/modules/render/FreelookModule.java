package com.nexonclient.modules.render;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public final class FreelookModule {
   public static String mode = "Camera";
   public static boolean togglePerspective = true;
   public static boolean throughWalls = false;
   public static float lookSpeed = 1.0F;
   public static boolean arrows = true;
   public static float arrowSpeed = 4.0F;
   private static boolean enabled;
   private static boolean active;
   private static float cameraYaw;
   private static float cameraPitch;
   private static Perspective savedPerspective;
   private static boolean switchedPerspective;
   private static boolean cullingOff;
   private static boolean savedCull;

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(FreelookModule::tick);
   }

   public static boolean isActive() {
      return active;
   }

   public static boolean isCameraMode() {
      return "Camera".equals(mode);
   }

   public static boolean seeThroughWalls() {
      return active && throughWalls;
   }

   public static void setEnabled(boolean value) {
      enabled = value;
      MinecraftClient client = MinecraftClient.getInstance();
      if (!value) {
         onDisable(client);
      } else if (client.player == null) {
         active = false;
      } else {
         cameraYaw = client.player.getYaw();
         cameraPitch = client.player.getPitch();
         savedPerspective = client.options.getPerspective();
         switchedPerspective = false;
         if (togglePerspective && savedPerspective.isFirstPerson()) {
            client.options.setPerspective(Perspective.THIRD_PERSON_BACK);
            switchedPerspective = true;
         }

         active = true;
      }
   }

   private static void onDisable(MinecraftClient client) {
      active = false;
      if (switchedPerspective) {
         client.options.setPerspective(savedPerspective);
         switchedPerspective = false;
      }

      updateCulling(client);
   }

   private static void updateCulling(MinecraftClient client) {
      boolean want = seeThroughWalls();
      if (want && !cullingOff) {
         savedCull = client.chunkCullingEnabled;
         client.chunkCullingEnabled = false;
         cullingOff = true;
      } else if (!want && cullingOff) {
         client.chunkCullingEnabled = savedCull;
         cullingOff = false;
      }
   }

   private static void tick(MinecraftClient client) {
      FreelookModuleWrapper wrapper = FreelookModuleWrapper.getInstance();
      if (wrapper != null) {
         wrapper.syncSettings();
      }

      if (enabled && client.player != null) {
         updateCulling(client);
         if (arrows) {
            long window = client.getWindow().getHandle();
            boolean left = GLFW.glfwGetKey(window, 263) == 1;
            boolean right = GLFW.glfwGetKey(window, 262) == 1;
            boolean up = GLFW.glfwGetKey(window, 265) == 1;
            boolean down = GLFW.glfwGetKey(window, 264) == 1;
            int steps = (int)(arrowSpeed * 2.0F);

            for (int i = 0; i < steps; i++) {
               if (isCameraMode()) {
                  if (left) {
                     cameraYaw -= 0.5F;
                  }

                  if (right) {
                     cameraYaw += 0.5F;
                  }

                  if (up) {
                     cameraPitch -= 0.5F;
                  }

                  if (down) {
                     cameraPitch += 0.5F;
                  }
               } else {
                  float yaw = client.player.getYaw();
                  float pitch = client.player.getPitch();
                  if (left) {
                     yaw -= 0.5F;
                  }

                  if (right) {
                     yaw += 0.5F;
                  }

                  if (up) {
                     pitch -= 0.5F;
                  }

                  if (down) {
                     pitch += 0.5F;
                  }

                  client.player.setYaw(yaw);
                  client.player.setPitch(pitch);
               }
            }
         }

         cameraPitch = MathHelper.clamp(cameraPitch, -90.0F, 90.0F);
      } else {
         active = false;
         updateCulling(client);
      }
   }

   public static void changeLookDirection(double cursorDeltaX, double cursorDeltaY) {
      cameraPitch = MathHelper.clamp(cameraPitch + (float)(cursorDeltaY * 0.15 * lookSpeed), -90.0F, 90.0F);
      cameraYaw = cameraYaw + (float)(cursorDeltaX * 0.15 * lookSpeed);
   }

   public static float getYaw() {
      return cameraYaw;
   }

   public static float getPitch() {
      return cameraPitch;
   }
}
