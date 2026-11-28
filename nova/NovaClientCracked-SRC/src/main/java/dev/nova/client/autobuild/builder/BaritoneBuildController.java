package dev.nova.client.autobuild.builder;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.Settings;
import baritone.api.process.IBuilderProcess;
import baritone.api.schematic.ISchematic;
import dev.nova.client.autobuild.schematic.MaterialPalette;
import java.lang.reflect.Field;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class BaritoneBuildController {
   private BaritoneBuildController() {
   }

   public static String A(MaterialPalette var0, BlockPos var1) {
      if (var0 == null || var1 == null) {
         return "Missing schematic or origin.";
      }

      if (var0.A != null && var0.D > 0 && var0.Q > 0 && var0.F > 0) {
         try {
            B();
            IBaritone var2 = A();
            if (var2 == null) {
               return "Baritone primary instance is not ready.";
            }

            IBuilderProcess var3 = var2.getBuilderProcess();
            if (var3 == null) {
               return "Baritone builder process is not available.";
            }

            if (var3.isActive()) {
               return "Baritone is already busy. Stop it first.";
            }

            var3.build("AutoBuild", new BaritoneBuildController.State(var0), var1);
            return "Build started at " + var1.toShortString();
         } catch (Throwable var4) {
            return "Failed to start Baritone build: " + var4.getClass().getSimpleName() + (var4.getMessage() == null ? "" : ": " + var4.getMessage());
         }
      } else {
         return "Schematic data is invalid.";
      }
   }

   public static String A(int var0, int var1, int var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.player == null) {
         return "Player not found.";
      }

      var0 = Math.max(1, Math.min(var0, 64));
      var1 = Math.max(1, Math.min(var1, 64));
      var2 = Math.max(1, Math.min(var2, 64));

      try {
         B();
         IBaritone var4 = A();
         if (var4 == null) {
            return "Baritone primary instance is not ready.";
         }

         IBuilderProcess var5 = var4.getBuilderProcess();
         if (var5 == null) {
            return "Baritone builder process is not available.";
         }

         if (var5.isActive()) {
            return "Baritone is already busy. Stop it first.";
         }

         BlockPos var6 = var3.player.getBlockPos();
         Direction var7 = var3.player.getHorizontalFacing();
         Direction var8 = var7.rotateYClockwise();
         BlockPos var9 = var6.offset(var7);
         BlockPos var10 = var9.add(
            var8.getOffsetX() * (var0 - 1) + var7.getOffsetX() * (var2 - 1), var1 - 1, var8.getOffsetZ() * (var0 - 1) + var7.getOffsetZ() * (var2 - 1)
         );
         var5.clearArea(var9, var10);
         return "Mining " + var0 + " x " + var1 + " x " + var2 + " box at " + var9.toShortString();
      } catch (Throwable var11) {
         return "Failed to start mining: " + var11.getClass().getSimpleName() + (var11.getMessage() == null ? "" : ": " + var11.getMessage());
      }
   }

   public static String C() {
      try {
         IBaritone var0 = A();
         if (var0 == null) {
            return "Baritone primary instance is not ready.";
         }

         if (var0.getBuilderProcess() != null) {
            var0.getBuilderProcess().onLostControl();
         }

         if (var0.getPathingBehavior() != null) {
            var0.getPathingBehavior().cancelEverything();
         }

         return "Stopped.";
      } catch (Throwable var1) {
         return "Failed to stop: " + var1.getClass().getSimpleName() + (var1.getMessage() == null ? "" : ": " + var1.getMessage());
      }
   }

   private static IBaritone A() {
      return BaritoneAPI.getProvider() == null ? null : BaritoneAPI.getProvider().getPrimaryBaritone();
   }

   private static void B() {
      try {
         Settings var0 = BaritoneAPI.getSettings();
         if (var0 == null) {
            return;
         }

         String[] var4;
         int var3 = (
            var4 = new String[]{"chatDebug", "echoCommands", "notificationOnPathComplete", "notificationOnFailedPath", "logAsToast", "desktopNotifications"}
         ).length;

         for (int var2 = 0; var2 < var3; var2++) {
            String var1 = var4[var2];

            try {
               Field var5 = dev.nova.client.loader.MappedReflection.getField(var0.getClass(), var1);
               Object var6 = var5.get(var0);
               Field var7 = dev.nova.client.loader.MappedReflection.getField(var6.getClass(), "value");
               var7.set(var6, Boolean.FALSE);
            } catch (Throwable var9) {
            }
         }

         try {
            Field var11 = dev.nova.client.loader.MappedReflection.getField(var0.getClass(), "logger");
            Object var12 = var11.get(var0);
            Field var13 = dev.nova.client.loader.MappedReflection.getField(var12.getClass(), "value");
            var13.set(var12, (Consumer<Object>)var0x -> {});
         } catch (Throwable var8) {
         }
      } catch (Throwable var10) {
      }
   }

   private static final class State implements ISchematic {
      private final MaterialPalette D;
      private final int B;
      private final int A;
      private final int C;

      public State(MaterialPalette var1) {
         this.D = var1;
         this.B = var1.D;
         this.A = var1.Q;
         this.C = var1.F;
      }

      @Override
      public int widthX() {
         return this.B;
      }

      @Override
      public int heightY() {
         return this.A;
      }

      @Override
      public int lengthZ() {
         return this.C;
      }

      @Override
      public BlockState desiredState(int var1, int var2, int var3, BlockState var4, List<BlockState> var5) {
         if (this.D == null || var1 < 0 || var2 < 0 || var3 < 0 || var1 >= this.B || var2 >= this.A || var3 >= this.C) {
            return Blocks.AIR.getDefaultState();
         }

         if (!this.D.C(var1, var2, var3)) {
            return var4;
         }

         BlockState var6 = this.D.F(var1, var2, var3);
         return var6 != null ? var6 : var4;
      }
   }
}
