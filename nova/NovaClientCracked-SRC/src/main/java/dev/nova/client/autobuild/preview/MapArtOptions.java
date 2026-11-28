package dev.nova.client.autobuild.preview;

import dev.nova.client.autobuild.MaterialTotals;
import dev.nova.client.autobuild.builder.AutoBuildController;
import dev.nova.client.autobuild.schematic.MaterialPalette;
import java.util.ArrayList;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.debug.gizmo.GizmoDrawing;

public final class MapArtOptions {
   private static final int D = 16000;
   private static volatile boolean B;
   private static volatile int[][] F;
   private static volatile int A = -1;
   private static MaterialPalette C;
   private static BlockPos E;

   private MapArtOptions() {
   }

   public static void B() {
      WorldRenderEvents.END_MAIN.register(var0 -> AutoBuildController.p(MinecraftClient.getInstance()));
      WorldRenderEvents.BEFORE_DEBUG_RENDER
         .register(
            var0 -> {
               if (B && F != null) {
                  try {
                     int[][] var4 = F;
                     int var3 = F.length;

                     for (int var2 = 0; var2 < var3; var2++) {
                        int[] var1 = var4[var2];
                        if (var1 != null && var1.length >= 5) {
                           GizmoDrawing.box(
                              new Box(var1[0], var1[1], var1[2], var1[0] + 1.0, var1[1] + 1.0, var1[2] + 1.0),
                              DrawStyle.filledAndStroked(var1[3], 1.0F, var1[4])
                           );
                        }
                     }
                  } catch (Throwable var5) {
                     B = false;
                     F = null;
                  }
               }
            }
         );
   }

   public static boolean A() {
      return B;
   }

   public static void A(int var0) {
      if (A != var0) {
         A = var0;
         if (B && C != null && E != null) {
            F = B(C, E);
         }
      }
   }

   public static int C() {
      return A;
   }

   public static void A(MaterialPalette var0, BlockPos var1) {
      if (B) {
         B = false;
         F = null;
         C = null;
         E = null;
      } else if (var0 != null && var0.A != null && var1 != null) {
         try {
            C = var0;
            E = var1;
            F = B(var0, var1);
            B = true;
         } catch (Throwable var2) {
            B = false;
            F = null;
         }
      }
   }

   private static int[][] B(MaterialPalette var0, BlockPos var1) {
      int var4 = var0.D;
      int var5 = var0.Q;
      int var6 = var0.F;
      if (var0.A != null && var4 > 0 && var5 > 0 && var6 > 0) {
         int var7 = var1.getX();
         int var8 = var1.getY();
         int var9 = var1.getZ();
         ArrayList var10 = new ArrayList();
         int var11 = 0;

         for (MaterialPalette.State var12 : var0.D()) {
            int var14 = var12.D;
            if (A < 0 || var14 <= A) {
               boolean var15 = A >= 0 && var14 == A;
               int var2 = var12.A;
               int var3 = var12.C;
               BlockState var16 = var12.B;
               if (var11 >= 16000) {
                  break;
               }

               int var17 = var16.getBlock().hashCode();
               int var18 = 90 + (var17 >> 4 & 15) * 10;
               int var19 = 190 + (var17 >> 8 & 15) * 4;
               int var20 = 240 + (var17 >> 12 & 15) * 1;
               if (var18 > 255) {
                  var18 = 255;
               }

               if (var19 > 255) {
                  var19 = 255;
               }

               if (var20 > 255) {
                  var20 = 255;
               }

               int var21 = var15 ? 80 : 48;
               var10.add(new int[]{var7 + var2, var8 + var14, var9 + var3, A(255, var18, var19, var20), A(var21, var18, var19, var20)});
               var11++;
            }
         }

         int var22 = var0.C();
         String var23 = A >= 0 ? " [layer " + A + "]" : "";
         String var24 = var0.E() ? " [MapArt]" : "";
         MaterialTotals.A("Preview: " + var4 + "x" + var5 + "x" + var6 + " (" + var22 + " blocks)" + var24 + var23);
         return (int[][])var10.toArray(new int[0][]);
      } else {
         return new int[0][];
      }
   }

   private static int A(int var0, int var1, int var2, int var3) {
      return var0 << 24 | var1 << 16 | var2 << 8 | var3;
   }
}
