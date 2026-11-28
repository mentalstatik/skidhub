package com.nexonclient.util;

import org.lwjgl.glfw.GLFW;

public final class Keys {
   public static final int MOUSE = 1000;

   private Keys() {
   }

   public static int mouse(int button) {
      return 1000 + button;
   }

   public static boolean isMouse(int key) {
      return key >= 1000 && key <= 1007;
   }

   public static int state(long window, int key) {
      if (isMouse(key)) {
         return GLFW.glfwGetMouseButton(window, key - 1000);
      } else {
         return key > 0 && key <= 348 ? GLFW.glfwGetKey(window, key) : 0;
      }
   }

   public static boolean isDown(long window, int key) {
      return state(window, key) == 1;
   }

   public static String mouseName(int key) {
      if (!isMouse(key)) {
         return null;
      } else {
         return switch (key - 1000) {
            case 0 -> "LMB";
            case 1 -> "RMB";
            case 2 -> "MMB";
            default -> "MOUSE " + (key - 1000 + 1);
         };
      }
   }
}
