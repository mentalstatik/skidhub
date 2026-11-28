package dev.nova.client.screen.render;

import dev.nova.client.screen.theme.RiggingTheme;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ButtonWidget.PressAction;
import net.minecraft.text.Text;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

@Environment(EnvType.CLIENT)
public final class RiggingBranding {
   private RiggingBranding() {
   }

   private static float A(int var0, int var1) {
      return Math.max(0.75F, Math.min(1.0F, Math.min(var0 / 480.0F, var1 / 270.0F)));
   }

   public static int C(int var0, int var1, int var2) {
      return Math.max(1, Math.round(var0 * A(var1, var2)));
   }

   public static int C(int var0) {
      return Math.max(12, (var0 - Math.min(var0 - 24, 360)) / 2);
   }

   public static int B(int var0) {
      int var1 = Math.min(var0 - 24, 360);
      return Math.min(var0 - 12, (var0 - var1) / 2 + var1);
   }

   public static int A(int var0) {
      return Math.max(12, C(18, 0, var0));
   }

   public static int B(int var0, int var1) {
      return C(20, var0, var1);
   }

   public static int F(int var0, int var1) {
      return C(24, var0, var1);
   }

   public static int A(int var0, int var1, int var2) {
      return var0 + C(86, var1, var2);
   }

   public static int B(int var0, int var1, int var2) {
      return var0 + C(12, var1, var2);
   }

   public static int A(int var0, TextRenderer var1, int var2, int var3) {
      Object var4 = Objects.requireNonNull(var1);
      return var0 + 9 + C(6, var2, var3);
   }

   public static int E(int var0, int var1) {
      return C(6, var0, var1);
   }

   public static float D(int var0, int var1) {
      return A(var0, var1);
   }

   public static int C(int var0, int var1) {
      return Math.min(var1 - C(12, 0, var1), var0 + C(20, 0, var1));
   }

   public static ButtonWidget A(Text var0, PressAction var1, int var2, int var3, int var4, int var5) {
      return ButtonWidget.builder(var0, var1).dimensions(var2, var3, var4, var5).build();
   }

   public static void A(DrawContext var0, TextRenderer var1, int var2, int var3, int var4, int var5, Text var6, RiggingBranding.PreviewMode var7) {
      var0.fill(0, 0, var2, var3, RiggingTheme.B().R);
      var0.drawCenteredTextWithShadow(var1, Text.literal("discord.gg/rigmod"), var2 / 2, C(8, var2, var3), 16747085);
   }

   public static void B(DrawContext var0, int var1, int var2, int var3, int var4) {
      RiggingTheme var5 = RiggingTheme.B();
      A(var0, var1, var2, var3, var4, var5.L, var5.G);
   }

   public static void A(DrawContext var0, int var1, int var2, int var3, int var4) {
      RiggingTheme var5 = RiggingTheme.B();
      A(var0, var1, var2, var3, var4, var5.L, var5.G);
   }

   private static void A(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      var0.fill(var1, var2, var3, var4, var5);
      var0.fill(var1, var2, var3, var2 + 1, var6);
      var0.fill(var1, var4 - 1, var3, var4, var6);
      var0.fill(var1, var2, var1 + 1, var4, var6);
      var0.fill(var3 - 1, var2, var3, var4, var6);
   }

   public static void A(DrawContext var0, TextRenderer var1, Text var2, int var3, int var4, int var5) {
      var0.drawCenteredTextWithShadow(var1, var2, var3 + (var4 - var3) / 2, var5, RiggingTheme.B().N);
   }

   public static void B(DrawContext var0, TextRenderer var1, Text var2, int var3, int var4, int var5) {
      var0.drawCenteredTextWithShadow(var1, var2, var3 + (var4 - var3) / 2, var5, RiggingTheme.B().D);
   }

   public static void A(DrawContext var0, TextRenderer var1, Text var2, int var3, int var4, int var5, int var6, int var7) {
      float var8 = D(var6, var7);
      Matrix3x2fStack var9 = var0.getMatrices().pushMatrix();
      if (Math.abs(var8 - 1.0F) >= 0.001F) {
         Matrix3x2f var10 = var0.getMatrices().scale(var8, var8);
         var3 = Math.round(var3 / var8);
         var4 = Math.round(var4 / var8);
      }

      var0.drawTextWithShadow(var1, var2, var3, var4, var5);
      Matrix3x2fStack var11 = var0.getMatrices().popMatrix();
   }

   public static boolean A(Screen var0, MinecraftClient var1, Click var2, boolean var3, RiggingBranding.PreviewMode var4, boolean var5) {
      return false;
   }

   public enum PreviewMode {
   SCOREBOARD(),
   FAKEBOARD();

      private static RiggingBranding.PreviewMode[] A() {
         return new RiggingBranding.PreviewMode[]{SCOREBOARD, FAKEBOARD};
      }

   }
}
