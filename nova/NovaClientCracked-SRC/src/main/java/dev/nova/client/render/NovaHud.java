package dev.nova.client.render;

import dev.nova.client.auth.AuthenticationState;
import dev.nova.client.config.NovaSettings;
import dev.nova.client.mixin.visual.InGameHudHooksMixin;
import dev.nova.client.screen.theme.NovaTheme;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public final class NovaHud {
   private static final int I = 5046092;
   private static final int B = 15990784;
   private static final int G = 11184810;
   private static final int O = 4979787;
   private static final int P = 43775;
   private static final int M = 71;
   private static final long F = 2300L;
   private static final long U = 950L;
   private static final int A = -670692846;
   private static final int L = -1207233504;
   private static final int S = -1377798;
   private static final int N = -7627864;
   private static final int Q = 2;
   private static final int R = 4;
   private static String E = "You have ";
   private static String C = "";
   private static String T = "$0.";
   private static int D = 11184810;
   private static int K = 43775;
   private static int W = 5046092;
   private static long V;
   private static Text X;
   private static int J = 16733525;
   private static long H;

   private NovaHud() {
   }

   public static void A(String var0) {
      if (var0 == null || var0.isBlank()) {
         var0 = "$0";
      }

      A("You have ", "", var0 + ".", 11184810, 43775, 4979787);
   }

   public static void A(String var0, String var1) {
      if (var0 == null) {
         var0 = "";
      }

      if (var1 == null || var1.isBlank()) {
         var1 = "$0";
      }

      A("You paid ", var0, " " + var1 + ".", 11184810, 43775, 5046092);
   }

   public static void B(String var0) {
      if (var0 == null || var0.isBlank()) {
         var0 = "That number is invalid.";
      }

      X = Text.literal(var0).withColor(16733525);
      J = 16733525;
      H = System.currentTimeMillis();
      V = 0L;
      E = "";
      C = "";
      T = "";
      D = 11184810;
      K = 43775;
      W = 5046092;
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.inGameHud != null) {
         Text var2 = X;
         var1.inGameHud.getChatHud().addMessage(var2);
      }
   }

   public static void A(int var0) {
      X = Text.literal("You just added another spawner! There are now " + Math.max(1, var0) + " spawners in the stack.").withColor(15990784);
      J = 15990784;
      H = System.currentTimeMillis();
      V = 0L;
      E = "";
      C = "";
      T = "";
      D = 11184810;
      K = 43775;
      W = 5046092;
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.inGameHud != null) {
         Text var2 = X;
         var1.inGameHud.getChatHud().addMessage(var2);
      }
   }

   private static void A(String var0, String var1, String var2) {
      A(var0, var1, var2, 11184810, 43775, 5046092);
   }

   private static void A(String var0, String var1, String var2, int var3, int var4, int var5) {
      X = null;
      H = 0L;
      if (var0 == null) {
         var0 = "";
      }

      E = var0;
      if (var1 == null) {
         var1 = "";
      }

      C = var1;
      if (var2 == null) {
         var2 = "";
      }

      T = var2;
      D = var3;
      K = var4;
      W = var5;
      V = System.currentTimeMillis();
   }

   public static void A(DrawContext var0) {
      if (AuthenticationState.isAuthenticated()) {
         boolean var1 = NovaSettings.ğ();
         boolean var2 = NovaSettings.p();
         boolean var3 = C();
         boolean var4 = D();
         if (var1 || var2 || var3 || var4) {
            MinecraftClient var5 = MinecraftClient.getInstance();
            if (!var5.options.hudHidden) {
               A(var0, var5);
               B(var0, var5);
               int var6 = Math.min(176, Math.max(124, var0.getScaledWindowWidth() - 12));
               if (var1) {
                  int var7 = A(var5.textRenderer, var6);
                  int var8 = A(var0, var5.textRenderer, var0.getScaledWindowWidth() - var7 - 6, 6, var6);
               }

               if (var2) {
                  int var9 = A(var0, var5.textRenderer, 6, 6, var6, var0.getScaledWindowHeight());
               }
            }
         }
      }
   }

   private static int A(TextRenderer var0, int var1) {
      String var2 = NovaSettings.l();
      String var3;
      if (var2 != null && !var2.isBlank()) {
         var3 = var2;
      } else {
         var3 = "0";
      }

      return Math.min(var1, Math.max(108, Math.max(var0.getWidth("Fake /bal"), var0.getWidth("$ " + var3)) + 18));
   }

   private static int A(DrawContext var0, TextRenderer var1, int var2, int var3, int var4) {
      NovaTheme.State var5 = NovaTheme.D();
      String var6 = NovaSettings.l();
      String var9;
      if (var6 != null && !var6.isBlank()) {
         var9 = var6;
      } else {
         var9 = "0";
      }

      String var7 = "$ " + var9;
      int var8 = A(var1, var4);
      A(var0, var2 + 2, var3 + 3, var8, 32, 8, 1912602624);
      A(var0, var2, var3, var8, 32, 8, B(var5.E, 238));
      A(var0, var2, var3, 3, 32, 2, 0xFF000000 | NovaTheme.A());
      int var10 = 0xFF000000 | var5.J;
      var0.drawText(var1, Text.literal("Fake /bal"), var2 + 9, var3 + 5, var10, false);
      int var11 = 0xFF000000 | var5.O;
      var0.drawText(var1, Text.literal(A(var1, var7, var8 - 18)), var2 + 9, var3 + 18, var11, false);
      return var3 + 32;
   }

   private static int A(DrawContext var0, TextRenderer var1, int var2, int var3, int var4, int var5) {
      NovaTheme.State var6 = NovaTheme.D();
      List var7 = NovaSettings.e();
      int var8 = Math.min(A(var3, var5), var7.size());
      int var9 = Math.min(var4, Math.max(152, A(var1, var7, var8) + 18));
      byte var16;
      if (var7.size() > var8) {
         var16 = 12;
      } else {
         var16 = 0;
      }

      int var10 = 72 + Math.max(1, var8) * 12 + var16;
      A(var0, var2 + 2, var3 + 3, var9, var10, 10, 1912602624);
      A(var0, var2, var3, var9, var10, 10, B(var6.E, 238));
      var0.drawStrokedRectangle(var2, var3, var9, var10, B(var6.F, 80));
      var0.drawText(var1, Text.literal("Nova Client"), var2 + 9, var3 + 7, 0xFF000000 | NovaTheme.A(), false);
      int var24 = 0xFF000000 | var6.J;
      var0.drawText(var1, Text.literal("modules"), var2 + var9 - 45, var3 + 7, var24, false);
      int var11 = var3 + 22;
      A(var0, var1, var2 + 9, var11, var9 - 18, "Lootdrop", NovaSettings.U());
      int var32 = var11 + 13;
      A(var0, var1, var2 + 9, var32, var9 - 18, "Fake /bal", NovaSettings.£());
      int var33 = var32 + 13;
      A(var0, var1, var2 + 9, var33, var9 - 18, "Fake Pay", NovaSettings.u());
      int var34 = var33 + 16;
      int var25 = 0xFF000000 | var6.J;
      var0.drawText(var1, Text.literal("Lootdrop swaps"), var2 + 9, var34, var25, false);
      int var35 = var34 + 12;
      if (var7.isEmpty()) {
         A(var0, var2 + 8, var35 - 2, var9 - 16, 12, 5, B(var6.L, 226));
         int var26 = 0xFF000000 | var6.J;
         var0.drawText(var1, Text.literal("No swaps saved"), var2 + 13, var35 + 1, var26, false);
         return var3 + var10;
      }

      for (int var12 = 0; var12 < var8; var12++) {
         Object var14 = var7.get(var12);
         String var13 = C((String)var14);
         int var15 = var2 + 8;
         int var17 = var35 - 2;
         int var20 = var9 - 16;
         int var29 = var6.L;
         int var30 = B(var29, 226);
         A(var0, var15, var17, var20, 12, 5, var30);
         int var22 = var9 - 22;
         String var18 = A(var1, var13, var22);
         MutableText var19 = Text.literal(var18);
         int var21 = var2 + 13;
         int var23 = var35 + 1;
         int var31 = var6.P;
         int var27 = 0xFF000000 | var31;
         var0.drawText(var1, var19, var21, var23, var27, false);
         var35 += 12;
      }

      if (var7.size() > var8) {
         int var28 = 0xFF000000 | var6.J;
         var0.drawText(var1, Text.literal("+" + (var7.size() - var8) + " more"), var2 + 13, var35, var28, false);
      }

      return var3 + var10;
   }

   private static int A(int var0, int var1) {
      return Math.max(2, Math.min(4, Math.max(0, var1 - var0 - 88) / 12));
   }

   private static void A(DrawContext var0, TextRenderer var1, int var2, int var3, int var4, String var5, boolean var6) {
      NovaTheme.State var7 = NovaTheme.D();
      int var10 = 0xFF000000 | var7.P;
      var0.drawText(var1, Text.literal(A(var1, var5, var4 - 30 - 10)), var2, var3 + 1, var10, false);
      int var11;
      if (var6) {
         var11 = var7.O;
      } else {
         var11 = var7.M;
      }

      A(var0, var2 + var4 - 30, var3, 30, 10, 5, B(var11, 116));
      String var8;
      if (var6) {
         var8 = "ON";
      } else {
         var8 = "OFF";
      }

      byte var9;
      if (var6) {
         var9 = 8;
      } else {
         var9 = 5;
      }

      int var12;
      if (var6) {
         var12 = var7.O;
      } else {
         var12 = var7.M;
      }

      var0.drawText(var1, Text.literal(var8), var2 + var4 - 30 + var9, var3 + 2, 0xFF000000 | var12, false);
   }

   private static boolean C() {
      boolean var0;
      if (V > 0L && System.currentTimeMillis() - V < 3250L) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static boolean D() {
      boolean var0;
      if (X != null && H > 0L && System.currentTimeMillis() - H < 3250L) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static void A(DrawContext var0, MinecraftClient var1) {
      if (!D()) {
         if (C()) {
            long var5 = System.currentTimeMillis() - V;
            float var14;
            if (var5 <= 2300L) {
               var14 = 0.0F;
            } else {
               var14 = Math.min(1.0F, (float)(var5 - 2300L) / 950.0F);
            }

            int var7 = Math.max(0, Math.round(255.0F * (1.0F - var14 * var14 * (3.0F - 2.0F * var14))));
            if (var7 > 0) {
               TextRenderer var8 = var1.textRenderer;
               String var9 = C;
               int var10 = var1.textRenderer.getWidth(E);
               int var15 = var8.getWidth(var9);
               int var4 = var15;
               int var3 = var8.getWidth(T);
               int var11 = var10 + var15 + var3;
               int var16 = Math.max(96, var11 + 22);
               int var2 = Math.max(20, Math.min(var0.getScaledWindowWidth() - 24, var16) - 22);
               if (var11 > var2) {
                  var9 = A(var8, var9, Math.max(0, var2 - var10 - var3));
                  var4 = var8.getWidth(var9);
                  var11 = var10 + var4 + var3;
               }

               int var12 = (var0.getScaledWindowWidth() - var11) / 2;
               if (A(var1)) {
                  B();
               } else {
                  int var13 = var0.getScaledWindowHeight() - 71;
                  A(var0, var8, E, var12, var13, var7, D);
                  int var17 = var12 + var10;
                  A(var0, var8, var9, var17, var13, var7, K);
                  A(var0, var8, T, var17 + var4, var13, var7, W);
               }
            }
         }
      }
   }

   private static void B(DrawContext var0, MinecraftClient var1) {
      if (D()) {
         long var2 = System.currentTimeMillis() - H;
         float var7;
         if (var2 <= 2300L) {
            var7 = 0.0F;
         } else {
            var7 = Math.min(1.0F, (float)(var2 - 2300L) / 950.0F);
         }

         int var4 = Math.max(0, Math.round(255.0F * (1.0F - var7 * var7 * (3.0F - 2.0F * var7))));
         if (var4 > 0) {
            TextRenderer var5 = var1.textRenderer;
            String var6 = X.getString();
            if (A(var1, var6)) {
               A();
            } else {
               A(var0, var5, var6, (var0.getScaledWindowWidth() - var5.getWidth(var6)) / 2, var0.getScaledWindowHeight() - 71, var4, J);
            }
         }
      }
   }

   private static void A(DrawContext var0, TextRenderer var1, String var2, int var3, int var4, int var5, int var6) {
      if (!var2.isEmpty()) {
         int var7 = B(var6);
         var0.drawText(var1, Text.literal(var2), var3 + 1, var4 + 1, var5 << 24 | var7, false);
         var0.drawText(var1, Text.literal(var2), var3, var4, var5 << 24 | var6, false);
      }
   }

   private static int B(int var0) {
      return (var0 >> 16 & 0xFF) >> 2 << 16 | (var0 >> 8 & 0xFF) >> 2 << 8 | (var0 & 0xFF) >> 2;
   }

   private static boolean A(MinecraftClient var0) {
      if (var0 != null && C()) {
         String var1 = B(var0);
         if (var1 != null) {
            boolean var2;
            if (!var1.equalsIgnoreCase((E + C + T).trim())) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      }

      return false;
   }

   private static boolean A(MinecraftClient var0, String var1) {
      if (var0 != null && var1 != null && !var1.isBlank()) {
         String var2 = B(var0);
         if (var2 != null) {
            boolean var3;
            if (!var2.equalsIgnoreCase(var1.trim())) {
               var3 = true;
            } else {
               var3 = false;
            }

            return var3;
         }
      }

      return false;
   }

   private static String B(MinecraftClient var0) {
      if (var0 != null && var0.inGameHud != null) {
         InGameHudHooksMixin var2 = (InGameHudHooksMixin)var0.inGameHud;
         if (((InGameHudHooksMixin)var0.inGameHud).larpTabs$getOverlayMessageTime() > 0) {
            Text var1 = var2.larpTabs$getOverlayMessage();
            if (var1 != null) {
               String var3 = var1.getString();
               if (var3 == null) {
                  return null;
               }

               String var5 = var3.trim();
               String var4;
               if (var5.isEmpty()) {
                  var4 = null;
               } else {
                  var4 = var5;
               }

               return var4;
            }
         }
      }

      return null;
   }

   private static void B() {
      V = 0L;
      E = "";
      C = "";
      T = "";
      D = 11184810;
      K = 43775;
      W = 5046092;
   }

   private static void A() {
      X = null;
      J = 16733525;
      H = 0L;
   }

   private static int A(TextRenderer var0, List<String> var1, int var2) {
      int var3 = var0.getWidth("Lootdrop swaps");

      for (int var4 = 0; var4 < var2; var4++) {
         Object var7 = var1.get(var4);
         String var8 = C((String)var7);
         int var6 = var0.getWidth(var8);
         int var5 = Math.max(var3, var6);
         var3 = var5;
      }

      if (var1.size() > var2) {
         var3 = Math.max(var3, var0.getWidth("+" + (var1.size() - var2) + " more"));
      }

      return var3;
   }

   private static String C(String var0) {
      return var0.replace("minecraft:", "");
   }

   private static String A(TextRenderer var0, String var1, int var2) {
      if (var0.getWidth(var1) <= var2) {
         return var1;
      }

      int var3 = Math.max(0, var2 - var0.getWidth("..."));

      while (true) {
         boolean var4 = var1.isEmpty();
         if (var4) {
            break;
         }

         int var5 = var0.getWidth(var1);
         if (var5 <= var3) {
            break;
         }

         int var7 = var1.length();
         int var8 = var7 - 1;
         String var6 = var1.substring(0, var8);
         var1 = var6;
      }

      return var1 + "...";
   }

   private static int B(int var0, int var1) {
      return Math.max(0, Math.min(255, var1)) << 24 | var0 & 16777215;
   }

   private static void A(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = Math.max(0, Math.min(var5, Math.min(var3, var4) / 2));
      if (var7 <= 1) {
         var0.fill(var1, var2, var1 + var3, var2 + var4, var6);
      } else {
         var0.fill(var1 + var7, var2, var1 + var3 - var7, var2 + var4, var6);
         var0.fill(var1, var2 + var7, var1 + var3, var2 + var4 - var7, var6);

         for (int var8 = 0; var8 < var7; var8++) {
            int var9 = var7 - var8;
            int var11 = var7 * var7;
            int var17 = var9 * var9;
            int var12 = var11 - var17;
            double var13 = Math.sqrt(var12);
            int var10 = var7 - (int)var13;
            int var15 = var1 + var10;
            int var18 = var2 + var8;
            int var22 = var1 + var3;
            int var23 = var22 - var10;
            int var26 = var2 + var8;
            int var27 = var26 + 1;
            var0.fill(var15, var18, var23, var27, var6);
            int var16 = var1 + var10;
            int var19 = var2 + var4;
            int var20 = var19 - var8;
            int var21 = var20 - 1;
            int var24 = var1 + var3;
            int var25 = var24 - var10;
            int var28 = var2 + var4;
            int var29 = var28 - var8;
            var0.fill(var16, var21, var25, var29, var6);
         }
      }
   }
}
