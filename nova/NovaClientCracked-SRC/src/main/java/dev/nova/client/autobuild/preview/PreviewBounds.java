package dev.nova.client.autobuild.preview;

import java.util.ArrayList;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.render.DrawStyle;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.world.debug.gizmo.GizmoDrawing;

public final class PreviewBounds {
   private static final int G = 12000;
   private static final int E = A(255, 255, 170, 60);
   private static final int B = A(48, 255, 170, 60);
   private static final int A = A(200, 120, 220, 255);
   private static final int F = A(40, 120, 220, 255);
   private static volatile boolean D;
   private static volatile int[][] C;

   private PreviewBounds() {
   }

   public static void B() {
      WorldRenderEvents.BEFORE_DEBUG_RENDER
         .register(
            var0 -> {
               if (D && C != null) {
                  try {
                     int[][] var4 = C;
                     int var3 = C.length;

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
                     D = false;
                     C = null;
                  }
               }
            }
         );
   }

   public static boolean A() {
      return D;
   }

   public static void C() {
      D = false;
      C = null;
   }

   public static void A(BlockPos var0, Direction var1, Direction var2, int var3, int var4, int var5, boolean var6) {
      if (D) {
         C();
      } else if (var0 != null && var1 != null && var2 != null) {
         try {
            C = B(var0, var1, var2, var3, var4, var5, var6);
            D = C.length > 0;
         } catch (Throwable var7) {
            C();
         }
      }
   }

   private static int[][] B(BlockPos var0, Direction var1, Direction var2, int var3, int var4, int var5, boolean var6) {
      int var7 = var6 ? 2 : 0;
      int var8 = var6 ? 3 - var4 : -(var4 - 1);
      ArrayList var9 = new ArrayList();

      for (int var10 = 0; var10 < var3 && var9.size() < 12000; var10++) {
         for (int var11 = var8; var11 <= var7 && var9.size() < 12000; var11++) {
            for (int var12 = 1; var12 <= var5 && var9.size() < 12000; var12++) {
               boolean var13 = var10 == 0 || var10 == var3 - 1 || var11 == var8 || var11 == var7 || var12 == 1 || var12 == var5;
               if (var13) {
                  BlockPos var14 = var0.offset(var2, var10).up(var11).offset(var1, var12);
                  boolean var15 = var11 == var8;
                  var9.add(new int[]{var14.getX(), var14.getY(), var14.getZ(), var15 ? A : E, var15 ? F : B});
               }
            }
         }
      }

      return (int[][])var9.toArray(new int[0][]);
   }

   private static int A(int var0, int var1, int var2, int var3) {
      return var0 << 24 | var1 << 16 | var2 << 8 | var3;
   }
}
