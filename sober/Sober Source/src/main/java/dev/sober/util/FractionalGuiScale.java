package dev.sober.util;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;

public final class FractionalGuiScale {
   private static final MethodHandle SCALE_FOR = find();
   private static boolean failed;

   private FractionalGuiScale() {
   }

   private static MethodHandle find() {
      if (!FabricLoader.getInstance().isModLoaded("precise-gui-scale")) {
         return null;
      }

      try {
         Class<?> controller = Class.forName("com.scale.preciseguiscale.ScaleController");
         return MethodHandles.publicLookup().findStatic(controller, "scaleFor", MethodType.methodType(double.class, MinecraftClient.class));
      } catch (ReflectiveOperationException | LinkageError e) {
         return null;
      }
   }

   public static double uncorrectedScale(MinecraftClient mc) {
      if (SCALE_FOR == null || failed) {
         return 0.0;
      }

      if (mc.currentScreen != null && !(mc.currentScreen instanceof ChatScreen)) {
         return 0.0;
      }

      double scale;
      try {
         scale = (double)SCALE_FOR.invokeExact((MinecraftClient)mc);
      } catch (Throwable e) {
         failed = true;
         return 0.0;
      }

      if (!(scale > 0.0)) {
         return 0.0;
      }

      scale = Math.max(0.5, Math.min(8.0, scale));
      return Math.abs(scale - mc.getWindow().getScaleFactor()) > 0.001 ? scale : 0.0;
   }
}
