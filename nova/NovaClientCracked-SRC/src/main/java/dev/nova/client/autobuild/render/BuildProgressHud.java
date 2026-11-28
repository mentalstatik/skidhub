package dev.nova.client.autobuild.render;

import dev.nova.client.autobuild.builder.AutoBuildController;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

public final class BuildProgressHud {
   private static final float G = 0.58F;
   private static final int E = 125;
   private static final int F = 31;
   private static boolean H;
   private static double D = -1.0;
   private static double B;
   private static double A;
   private static long C;

   private BuildProgressHud() {
   }

   public static void A() {
      if (!H) {
         H = true;
         HudElementRegistry.addLast(Identifier.of("autobuild", "progress_hud"), (var0, var1) -> A(var0));
      }
   }

   private static void A(DrawContext var0, int var1, int var2, int var3, int var4, int var5) {
      var0.fill(var1, var2, var1 + var3, var2 + var4, var5);
   }

   private static void C(DrawContext var0, int var1, int var2, int var3, int var4, int var5) {
      A(var0, var1 + 3, var2, var3 - 6, var4, var5);
      A(var0, var1 + 2, var2 + 1, var3 - 4, var4 - 2, var5);
      A(var0, var1 + 1, var2 + 2, var3 - 2, var4 - 4, var5);
      A(var0, var1, var2 + 3, var3, var4 - 6, var5);
   }

   private static void B(DrawContext var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.min(8, Math.min(var3, var4) / 2);
      A(var0, var1, var2 + var6, var3, var4 - var6 * 2, var5);

      for (int var7 = 0; var7 < var6; var7++) {
         int var10 = var6 - var7;
         double var8 = var10 - 0.5;
         int var17 = var6 * var6;
         double var28 = var8 * var8;
         double var18 = var17 - var28;
         double var20 = Math.sqrt(var18);
         double var11 = var6 - var20;
         double var13 = Math.ceil(var11);
         int var15 = var1 + (int)var13;
         int var22 = var2 + var7;
         int var30 = (int)var13 * 2;
         int var26 = var3 - var30;
         A(var0, var15, var22, var26, 1, var5);
         int var16 = var1 + (int)var13;
         int var23 = var2 + var4;
         int var24 = var23 - var7;
         int var25 = var24 - 1;
         int var31 = (int)var13 * 2;
         int var27 = var3 - var31;
         A(var0, var16, var25, var27, 1, var5);
      }
   }

   private static void A(DrawContext var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && AutoBuildController.E()) {
         int var2 = Math.max(1, AutoBuildController.c());
         double var3 = A(Math.max(0, Math.min(var2, AutoBuildController.L())) * 100.0 / var2);
         String var5 = Math.round(var3) + "%";
         int var6 = Math.max(0, var0.getScaledWindowWidth() / 2 - 62);
         Matrix3x2fStack var10 = var0.getMatrices().pushMatrix();
         Matrix3x2f var11 = var0.getMatrices().translate(var6, 10);
         Matrix3x2f var12 = var0.getMatrices().scale(0.58F, 0.58F);

         try {
            B(var0, 0, 0, 214, 52, -15724520);
            B(var0, 1, 1, 212, 50, -16645628);
            Matrix3x2fStack var13 = var0.getMatrices().pushMatrix();
            Matrix3x2f var14 = var0.getMatrices().translate(15.0F, 10.0F);
            Matrix3x2f var15 = var0.getMatrices().scale(1.08F, 1.1F);
            var0.drawText(var1.textRenderer, Text.literal("| Build Progress"), 0, 0, -1, false);
            Matrix3x2fStack var16 = var0.getMatrices().popMatrix();
            int var7 = var1.textRenderer.getWidth(var5);
            Matrix3x2fStack var17 = var0.getMatrices().pushMatrix();
            Matrix3x2f var18 = var0.getMatrices().translate(193.0F - var7 * 1.29F, 10.0F);
            Matrix3x2f var19 = var0.getMatrices().scale(1.29F, 1.1F);
            var0.drawText(var1.textRenderer, Text.literal(var5), 0, 0, -12788616, false);
            Matrix3x2fStack var20 = var0.getMatrices().popMatrix();
            C(var0, 15 - 1, 37 - 1, 179 + 2, 7 + 2, -16313587);
            C(var0, 15, 37, 179, 7, -16643834);
            long var21 = Math.round(179 * var3 / 100.0);
            if ((int)var21 > 0) {
               int var8 = Math.max(6, (int)var21);
               C(var0, 15 - 2, 37 - 2, var8 + 4, 7 + 4, 605607281);
               C(var0, 15 - 1, 37 - 1, var8 + 2, 7 + 2, 1377220449);
               C(var0, 15, 37, var8, 7, -12788616);
               A(var0, 15 + 3, 37, Math.max(1, var8 - 6), 1, -10031717);
               A(var0, 15 + 3, 37 + 7 - 1, Math.max(1, var8 - 6), 1, -15560118);
            }
         } catch (Throwable var25) {
            Matrix3x2fStack var23 = var0.getMatrices().popMatrix();
            throw var25;
         }

         Matrix3x2fStack var24 = var0.getMatrices().popMatrix();
      }
   }

   private static double A(double var0) {
      long var2 = System.nanoTime();
      if (!(D < 0.0) && (!(var0 <= 0.0) || !(D > 50.0))) {
         D = B + (A - B) * (1.0 - Math.pow(1.0 - Math.min(1.0, (var2 - C) / 1.4E8), 3.0));
         if (Math.abs(var0 - A) > 1.0E-4) {
            B = D;
            A = var0;
            C = var2;
         }

         return D;
      } else {
         D = var0;
         B = var0;
         A = var0;
         C = var2;
         return var0;
      }
   }
}
