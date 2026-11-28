package dev.nova.client.autobuild.builder;

import dev.nova.client.autobuild.schematic.MaterialPalette;
import dev.nova.client.network.NetworkGuard;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.math.BlockPos;

public final class BaritoneBridge {
   private static final String C = "dev.nova.client.autobuild.builder.BaritoneBuildController";
   private static final String D = "Baritone is not available. UI/AH/cost features still work without it.";
   private static boolean A = false;
   private static boolean B = false;

   private BaritoneBridge() {
   }

   public static boolean A() {
      if (!A) {
         A = true;
         B = C();
      }

      return B;
   }

   private static boolean C() {
      try {
         if (!FabricLoader.getInstance().isModLoaded("baritone")) {
            return false;
         }

         dev.nova.client.loader.MappedReflection.forName("baritone.api.BaritoneAPI", false, BaritoneBridge.class.getClassLoader());
         dev.nova.client.loader.MappedReflection.forName("baritone.api.IBaritone", false, BaritoneBridge.class.getClassLoader());
         return true;
      } catch (Throwable var0) {
         return false;
      }
   }

   public static String A(MaterialPalette var0, BlockPos var1) {
      if (!A()) {
         return "Baritone is not available. UI/AH/cost features still work without it.";
      } else if (var0 == null) {
         return "No schematic selected.";
      } else {
         return var1 == null
            ? "No origin set. Use 'Set to Player' or 'Set to Target' first."
            : A("startBuild", new Class[]{MaterialPalette.class, BlockPos.class}, var0, var1);
      }
   }

   public static String A(int var0, int var1, int var2) {
      if (!A()) {
         return "Baritone is not available. UI/AH/cost features still work without it.";
      }

      var0 = Math.max(1, Math.min(var0, 64));
      var1 = Math.max(1, Math.min(var1, 64));
      var2 = Math.max(1, Math.min(var2, 64));
      return A("startMine", new Class[]{int.class, int.class, int.class}, var0, var1, var2);
   }

   public static String D() {
      return !A() ? "Baritone is not installed." : A("stopBuild", new Class[0]);
   }

   private static String A(String var0, Class<?>[] var1, Object... var2) {
      try {
         Method var3 = dev.nova.client.loader.MappedReflection.getMethod(B(), var0, var1);
         Object var7 = NetworkGuard.invoke(var3, null, var2);
         return var7 == null ? "OK" : String.valueOf(var7);
      } catch (InvocationTargetException var5) {
         Throwable var4 = var5.getCause() != null ? var5.getCause() : var5;
         if (var4 instanceof LinkageError || var4 instanceof Error) {
            B = false;
         }

         return "Failed (" + var0 + "): " + A(var4);
      } catch (Throwable var6) {
         if (var6 instanceof LinkageError || var6 instanceof Error) {
            B = false;
         }

         return "Failed (" + var0 + "): " + A(var6);
      }
   }

   private static String A(Throwable var0) {
      if (var0 == null) {
         return "unknown error";
      }

      String var1 = var0.getClass().getSimpleName();
      if (var0.getMessage() != null && !var0.getMessage().isEmpty()) {
         var1 = var1 + ": " + var0.getMessage();
      }

      return var1;
   }

   private static Class<?> B() throws ClassNotFoundException {
      return dev.nova.client.loader.MappedReflection.forName("dev.nova.client.autobuild.builder.BaritoneBuildController", true, BaritoneBridge.class.getClassLoader());
   }
}
