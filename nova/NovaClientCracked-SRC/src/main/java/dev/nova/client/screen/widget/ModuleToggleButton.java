package dev.nova.client.screen.widget;

import dev.nova.client.screen.theme.RiggingTheme;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public class ModuleToggleButton extends ClickableWidget {
   private final ModuleToggleButton.State B;
   private float A;
   private float E;
   private float I;
   private float L;
   private int G;
   private int M;
   private int J;
   private int K;
   private int D;
   private int C;
   private int H;
   private final int F;

   public ModuleToggleButton(int var1, int var2, int var3, int var4, Text var5, ModuleToggleButton.State var6) {
      this(var1, var2, var3, var4, var5, var6, 16);
   }

   public ModuleToggleButton(int var1, int var2, int var3, int var4, Text var5, ModuleToggleButton.State var6, int var7) {
      super(var1, var2, var3, var4, var5);
      this.B = var6;
      this.F = Math.max(6, var7);
      RiggingTheme var8 = RiggingTheme.B();
      this.G = var8.L;
      this.M = var8.G;
      this.J = var8.W;
      this.K = var8.J;
      this.D = var8.V;
      this.C = var8.B;
      this.H = var8.Q;
   }

   public void onClick(Click var1, boolean var2) {
      if (this.active && this.B != null) {
         this.L = 1.0F;
         this.B.A(this);
      }
   }

   protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
      boolean var5 = this.isHovered();
      float var25 = this.A;
      float var31;
      if (var5) {
         var31 = 1.0F;
      } else {
         var31 = 0.0F;
      }

      this.A = var25 + (var31 - this.A) * 0.15F;
      this.L = this.L + (0.0F - this.L) * 0.22F;
      this.A(RiggingTheme.B());
      String var6 = this.getMessage().getString();
      boolean var24;
      if (var6.length() > 2 && var6.startsWith("[") && var6.endsWith("]")) {
         var24 = true;
      } else {
         var24 = false;
      }

      float var27;
      if (var24) {
         var27 = 1.0F;
      } else {
         var27 = 0.0F;
      }

      this.E = this.E + (var27 - this.E) * 0.2F;
      String var21;
      if (var24) {
         var21 = var6.substring(1, var6.length() - 1);
      } else {
         var21 = var6;
      }

      String var7 = var21.replaceAll("(?i)Mouse\\s*(\\d+)", "MB$1");
      boolean var22;
      if (!var7.endsWith(": ON") && !var7.endsWith(": OFF") && !var7.contains(": ON ") && !var7.contains(": OFF ")) {
         var22 = false;
      } else {
         var22 = true;
      }

      boolean var8 = var7.contains(": ON");
      float var26 = this.I;
      float var30;
      if (var8) {
         var30 = 1.0F;
      } else {
         var30 = 0.0F;
      }

      this.I = var26 + (var30 - this.I) * 0.18F;
      int var34;
      int var35;
      int var36;
      if (!this.active) {
         var36 = A(this.G, -15724526, 0.45F);
         var35 = 0;
         var34 = -10066324;
      } else if (var24) {
         var36 = A(this.G, this.K, this.E);
         var35 = A(this.D, Math.round(72.0F * this.E));
         var34 = this.C;
      } else {
         var36 = A(this.G, this.J, this.A);
         float var29 = this.A;
         var35 = A(0, A(this.D, 40), var29);
         var34 = this.C;
      }

      int var9 = this.getX();
      int var10 = this.getY();
      int var11 = this.getWidth();
      int var12 = this.getHeight();
      int var13 = Math.round(this.L * Math.max(1.0F, var11 * 0.01F));
      int var37 = var9 + var13;
      int var38 = var10 + Math.max(0, var13 / 2);
      int var39 = var11 - var13 * 2;
      int var40 = var12 - Math.max(0, var13);
      boolean var33;
      if (!var5 && !var24) {
         var33 = false;
      } else {
         var33 = true;
      }

      this.A(var1, var37, var38, var39, var40, var36, var35, var33, this.isFocused());
      TextRenderer var14 = MinecraftClient.getInstance().textRenderer;
      if (var22) {
         var1.drawTextWithShadow(var14, Text.of(A(var14, var7.replace(": ON", "").replace(": OFF", ""), var39 - 56)), var37 + 8, var38 + (var40 - 8) / 2, var34);
         this.A(var1, var37 + var39 - 34, var38 + (var40 - 13) / 2, this.I, var8);
      } else if (!var24 && var7.contains(": ")) {
         int var15 = var7.indexOf(": ");
         String var16 = var7.substring(var15 + 2);
         int var17 = Math.min(Math.max(64, var39 / 3), Math.max(64, var39 - 80));
         String var18 = A(var14, var7.substring(0, var15), Math.max(20, var39 - var17 - 24));
         int var19 = var37 + var39 - var17 - 8;
         boolean var20 = var18.equalsIgnoreCase("Theme");
         int var23;
         if (var20) {
            var23 = A(this.G, this.K, 0.55F);
         } else {
            var23 = A(this.G, -16250869, 0.35F);
         }

         A(var1, var19, var38 + 4, var37 + var39 - 8, var38 + var40 - 4, 10, var23);
         var1.drawTextWithShadow(var14, Text.of(var18), var37 + 8, var38 + (var40 - 8) / 2, var34);
         Text var28 = Text.of(var16);
         int var32;
         if (var20) {
            var32 = this.D;
         } else {
            var32 = this.H;
         }

         var1.drawCenteredTextWithShadow(var14, var28, var19 + var17 / 2, var38 + (var40 - 8) / 2, var32);
      } else {
         var1.drawCenteredTextWithShadow(var14, Text.of(A(var14, var7, var39 - 16)), var37 + var39 / 2, var38 + (var40 - 8) / 2, var34);
      }
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9) {
      int var10 = Math.min(this.F, Math.max(6, var5 / 2));
      int var11 = Math.max(5, var10 - 1);
      int var13;
      if (var8) {
         var13 = 838860800;
      } else {
         var13 = 570425344;
      }

      A(var1, var2 + 1, var3 + 2, var2 + var4 - 1, var3 + var5 - 1, var11, var13);
      A(var1, var2, var3, var2 + var4, var3 + var5, var10, var6);
      A(var1, var2 + 1, var3 + 1, var2 + var4 - 1, var3 + Math.max(2, var5 / 2), Math.max(5, var10 - 1), 117440511);
      if (var8) {
         A(var1, var2 + 1, var3 + 1, var2 + var4 - 1, var3 + var5 - 1, Math.max(5, var10 - 1), A(this.D, 28));
      }

      if (this.L > 0.02F) {
         int var12 = this.D;
         A(var1, var2 + 2, var3 + 2, var2 + var4 - 2, var3 + var5 - 2, Math.max(5, var10 - 2), A(var12, Math.round(34.0F * this.L)));
      }

      if (var8) {
         A(var1, var2 + 3, var3 + 5, var2 + 6, var3 + var5 - 5, 2, this.D);
      }
   }

   private void A(DrawContext var1, int var2, int var3, float var4, boolean var5) {
      float var6 = Math.max(0.0F, Math.min(1.0F, var4));
      int var8;
      if (var5) {
         var8 = this.D;
      } else {
         var8 = -13355972;
      }

      A(var1, var2, var3, var2 + 26, var3 + 13, 6, var8);
      int var9;
      if (var5) {
         var9 = this.M;
      } else {
         var9 = 944195405;
      }

      A(var1, var2, var3, var2 + 26, var3 + 13, var9);
      int var7 = var2 + 2 + Math.round(var6 * 13.0F);
      A(var1, var7, var3 + 2, var7 + 10, var3 + 12, 5, -921616);
   }

   private static int A(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      return Math.round((var0 >>> 24 & 0xFF) + ((var1 >>> 24 & 0xFF) - (var0 >>> 24 & 0xFF)) * var3) << 24
         | Math.round((var0 >>> 16 & 0xFF) + ((var1 >>> 16 & 0xFF) - (var0 >>> 16 & 0xFF)) * var3) << 16
         | Math.round((var0 >>> 8 & 0xFF) + ((var1 >>> 8 & 0xFF) - (var0 >>> 8 & 0xFF)) * var3) << 8
         | Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var3);
   }

   private static int A(int var0, int var1) {
      return var1 << 24 | var0 & 16777215;
   }

   private void A(RiggingTheme var1) {
      this.G = A(this.G, var1.L, 0.14F);
      this.M = A(this.M, var1.G, 0.14F);
      this.J = A(this.J, var1.W, 0.14F);
      this.K = A(this.K, var1.J, 0.14F);
      this.D = A(this.D, var1.V, 0.14F);
      this.C = A(this.C, var1.B, 0.14F);
      this.H = A(this.H, var1.Q, 0.14F);
   }

   private static void A(DrawContext var0, int var1, int var2, int var3, int var4, int var5) {
      var0.fill(var1 + 1, var2, var3 - 1, var2 + 1, var5);
      var0.fill(var1 + 1, var4 - 1, var3 - 1, var4, var5);
      var0.fill(var1, var2 + 1, var1 + 1, var4 - 1, var5);
      var0.fill(var3 - 1, var2 + 1, var3, var4 - 1, var5);
   }

   private static void A(DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = Math.max(1, Math.min(var5, Math.min((var3 - var1) / 2, (var4 - var2) / 2)));
      var0.fill(var1 + var7, var2, var3 - var7, var4, var6);
      var0.fill(var1, var2 + var7, var3, var4 - var7, var6);

      for (int var8 = 0; var8 < var7; var8++) {
         int var10 = var7 - var8;
         int var11 = var10 - 1;
         int var30 = var7 * var7;
         double var33 = (double)var11 * var11;
         double var31 = var30 - var33;
         double var21 = Math.max(0.0, var31);
         double var23 = Math.sqrt(var21);
         double var12 = var7 - var23;
         long var14 = Math.round(var12);
         int var9 = Math.max(0, (int)var14);
         int var16 = var1 + var9;
         int var18 = var2 + var8;
         int var25 = var3 - var9;
         int var27 = var2 + var8;
         int var28 = var27 + 1;
         var0.fill(var16, var18, var25, var28, var6);
         int var17 = var1 + var9;
         int var19 = var4 - var8;
         int var20 = var19 - 1;
         int var26 = var3 - var9;
         int var29 = var4 - var8;
         var0.fill(var17, var20, var26, var29, var6);
      }
   }

   private static String A(TextRenderer var0, String var1, int var2) {
      if (var0.getWidth(var1) <= var2) {
         return var1;
      }

      while (true) {
         int var3 = var1.length();
         if (var3 <= 1) {
            break;
         }

         String var6 = var1 + "...";
         int var4 = var0.getWidth(var6);
         if (var4 <= var2) {
            break;
         }

         int var7 = var1.length();
         int var8 = var7 - 1;
         String var5 = var1.substring(0, var8);
         var1 = var5;
      }

      return var1 + "...";
   }

   protected void appendClickableNarrations(NarrationMessageBuilder var1) {
      var1.put(NarrationPart.TITLE, this.getMessage());
   }

   @FunctionalInterface
   public interface State {
      void A(ModuleToggleButton var1);
   }
}
