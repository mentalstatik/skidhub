package dev.larp.addon.util;

import org.lwjgl.glfw.GLFWNativeWin32;
import org.lwjgl.system.APIUtil;
import org.lwjgl.system.JNI;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class WindowTheme {
   private static long setAttribute = -1L;

   private WindowTheme() {
   }

   public static void reset(long var0) {
      set(var0, 20, 0);
      set(var0, 35, -1);
      set(var0, 36, -1);
   }

   private static void set(long var0, int var2, int var3) {
      long var13 = function();
      if (var13 != 0L) {
         long var15;
         try {
            var15 = GLFWNativeWin32.glfwGetWin32Window(var0);
         } catch (Throwable var12) {
            return;
         }

         if (var15 == 0L) {
            return;
         }

         try (MemoryStack var30 = MemoryStack.stackPush()) {
            long var50 = MemoryUtil.memAddress(var30.ints(var3));
            JNI.callPPI(var15, var2, var50, 4, var13);
         } catch (Throwable var14) {
            return;
         }
      }
   }

   private static synchronized long function() {
      if (setAttribute != -1L) {
         return setAttribute;
      } else {
         setAttribute = 0L;
         if (!System.getProperty("os.name", "").toLowerCase().contains("win")) {
            return 0L;
         } else {
            try {
               setAttribute = APIUtil.apiGetFunctionAddressOptional(APIUtil.apiCreateLibrary("dwmapi"), "DwmSetWindowAttribute");
            } catch (Throwable var1) {
               setAttribute = 0L;
            }

            return setAttribute;
         }
      }
   }

   public static boolean available() {
      return function() != 0L;
   }

   public static void dark(long var0, int var2, int var3, int var4) {
      set(var0, 20, 1);
      int var18 = colorRef(var2, var3, var4);
      set(var0, 35, var18);
      set(var0, 36, 15132390);
   }

   private static int colorRef(int var0, int var1, int var2) {
      return (var2 & 0xFF) << 16 | (var1 & 0xFF) << 8 | var0 & 0xFF;
   }
}
