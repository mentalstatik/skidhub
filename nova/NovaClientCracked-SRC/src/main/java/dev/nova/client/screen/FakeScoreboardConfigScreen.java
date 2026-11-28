package dev.nova.client.screen;

import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.screen.render.RiggingBranding;
import java.util.function.Consumer;
import java.util.function.UnaryOperator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;

@Environment(EnvType.CLIENT)
public class FakeScoreboardConfigScreen extends Screen {
   private final Screen O;
   private ButtonWidget I;
   private TextFieldWidget G;
   private TextFieldWidget J;
   private TextFieldWidget C;
   private TextFieldWidget E;
   private TextFieldWidget N;
   private TextFieldWidget L;
   private TextFieldWidget D;
   private TextFieldWidget H;
   private TextFieldWidget F;
   private int P;
   private int K;
   private int B;
   private int A;
   private int M;

   public FakeScoreboardConfigScreen(Screen var1) {
      super(Text.literal("Fake Scoreboard"));
      this.O = var1;
   }

   protected void init() {
      this.P = RiggingBranding.C(this.width);
      this.K = RiggingBranding.B(this.width);
      this.B = RiggingBranding.A(this.height);
      int var1 = RiggingBranding.C(12, this.width, this.height);
      int var2 = RiggingBranding.C(24, this.width, this.height);
      int var3 = RiggingBranding.B(this.width, this.height);
      int var4 = RiggingBranding.F(this.width, this.height);
      int var5 = RiggingBranding.C(12, this.width, this.height);
      int var6 = var4 + var5;
      this.A = this.P + var1;
      this.M = Math.max(120, this.K - this.P - var2);
      int var7 = RiggingBranding.A(this.B, this.width, this.height);
      int var9 = this.A;
      int var10 = this.M;
      this.I = (ButtonWidget)this.addDrawableChild(RiggingBranding.A(Text.empty(), var1x -> {
         CasinoRiggerClient var2x = CasinoRiggerClient.getInstance();
         boolean var3x;
         if (!var2x.£()) {
            var3x = true;
         } else {
            var3x = false;
         }

         var2x.P(var3x);
         this.A();
      }, var9, var7, var10, var3));
      int var8 = var7 + var4 + var5;
      this.G = this.A("Title", var8, var3, var0 -> CasinoRiggerClient.getInstance().d(var0));
      int var11 = var8 + var6;
      this.J = this.A("Money", var11, var3, var0 -> CasinoRiggerClient.getInstance().R(var0));
      int var12 = var11 + var6;
      this.C = this.A("Shards", var12, var3, var0 -> CasinoRiggerClient.getInstance().J(var0));
      int var13 = var12 + var6;
      this.E = this.A("Kills", var13, var3, var0 -> CasinoRiggerClient.getInstance().D(var0));
      int var14 = var13 + var6;
      this.N = this.A("Deaths", var14, var3, var0 -> CasinoRiggerClient.getInstance().g(var0));
      int var15 = var14 + var6;
      this.L = this.A("Keyall Timer", var15, var3, var0 -> CasinoRiggerClient.getInstance().H(var0));
      int var16 = var15 + var6;
      this.D = this.A("Playtime", var16, var3, var0 -> CasinoRiggerClient.getInstance().b(var0));
      int var17 = var16 + var6;
      this.H = this.A("Team", var17, var3, var0 -> CasinoRiggerClient.getInstance().W(var0));
      this.F = this.A("Footer", var17 + var6, var3, var0 -> CasinoRiggerClient.getInstance().L(var0));
      this.A();
   }

   private TextFieldWidget A(String var1, int var2, int var3, Consumer<String> var4) {
      TextFieldWidget var5 = new TextFieldWidget(this.textRenderer, this.A, var2, this.M, var3, Text.literal(var1));
      var5.setMaxLength(64);
      var5.setDrawsBackground(true);
      var5.setChangedListener(var4);
      Element var6 = this.addDrawableChild(var5);
      return var5;
   }

   private void A() {
      CasinoRiggerClient var1 = CasinoRiggerClient.getInstance();
      if (this.I != null) {
         ButtonWidget var2 = this.I;
         String var3;
         if (var1.£()) {
            var3 = "ON";
         } else {
            var3 = "OFF";
         }

         var2.setMessage(Text.literal("Fake Scoreboard: " + var3));
      }

      if (this.G != null) {
         this.G.setText(var1.Õ());
      }

      if (this.J != null) {
         this.J.setText(var1.É());
      }

      if (this.C != null) {
         this.C.setText(var1.b());
      }

      if (this.E != null) {
         this.E.setText(var1.Y());
      }

      if (this.N != null) {
         this.N.setText(var1.d());
      }

      if (this.L != null) {
         this.L.setText(var1.ê());
      }

      if (this.D != null) {
         this.D.setText(var1.¢());
      }

      if (this.H != null) {
         this.H.setText(var1.ö());
      }

      if (this.F != null) {
         this.F.setText(var1.ø());
      }
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      RiggingBranding.PreviewMode var5 = RiggingBranding.PreviewMode.FAKEBOARD;
      RiggingBranding.A(var1, this.textRenderer, this.width, this.height, var2, var3, Text.literal("Fake Scoreboard"), var5);
      int var6 = RiggingBranding.A(this.B, this.width, this.height);
      int var7 = RiggingBranding.B(this.width, this.height);
      int var8 = RiggingBranding.F(this.width, this.height);
      int var9 = RiggingBranding.C(12, this.width, this.height);
      int var10 = var6 + var8 + var9 + (var8 + var9) * 8 + var7;
      RiggingBranding.B(var1, this.P, this.B, this.K, RiggingBranding.C(var10, this.height));
      int var11 = RiggingBranding.B(this.B, this.width, this.height);
      int var12 = RiggingBranding.A(var11, this.textRenderer, this.width, this.height);
      int var14 = this.P;
      int var16 = this.K;
      RiggingBranding.A(var1, this.textRenderer, Text.literal("FAKE SCOREBOARD"), var14, var16, var11);
      int var15 = this.P;
      int var17 = this.K;
      RiggingBranding.B(var1, this.textRenderer, Text.literal("Glazed-style custom sidebar"), var15, var17, var12);
      int var13 = RiggingBranding.C(6, this.width, this.height);
      RiggingBranding.A(var1, this.A - var13, var6 - var13, this.A + this.M + var13, var10 + var13);
      this.A(var1, this.G, "Title");
      this.B(var1, this.J, "Money");
      this.B(var1, this.C, "Shards");
      this.B(var1, this.E, "Kills");
      this.B(var1, this.N, "Deaths");
      this.B(var1, this.L, "Keyall Timer (e.g. 59m 59s)");
      this.B(var1, this.D, "Playtime");
      this.B(var1, this.H, "Team");
      this.B(var1, this.F, "Footer (e.g. Oceania or AUTO)");
      super.render(var1, var2, var3, var4);
   }

   private void B(DrawContext var1, TextFieldWidget var2, String var3) {
      if (var2 != null) {
         int var4 = RiggingBranding.E(this.width, this.height);
         TextRenderer var5 = this.textRenderer;
         MutableText var6 = Text.literal(var3);
         int var7 = var2.getY();
         int var8 = this.width;
         int var9 = this.width;
         int var10 = this.height;
         RiggingBranding.A(var1, var5, var6, var2.getX() + var4, var7 - RiggingBranding.C(14, var8, this.height), -1, var9, var10);
      }
   }

   private void A(DrawContext var1, TextFieldWidget var2, String var3) {
      if (var2 != null) {
         int var4 = RiggingBranding.E(this.width, this.height);
         this.A(var1, var3, var2.getX() + var4, var2.getY() - RiggingBranding.C(14, this.width, this.height), 31993, 50937);
      }
   }

   private void A(DrawContext var1, String var2, int var3, int var4, int var5, int var6) {
      if (var2 != null && !var2.isEmpty()) {
         int var7 = var5 >> 16 & 0xFF;
         int var8 = var5 >> 8 & 0xFF;
         int var9 = var5 & 0xFF;
         int var10 = var6 >> 16 & 0xFF;
         int var11 = var6 >> 8 & 0xFF;
         int var12 = var6 & 0xFF;
         int var13 = var2.length();
         float var14 = RiggingBranding.D(this.width, this.height);
         Matrix3x2fStack var22 = var1.getMatrices().pushMatrix();
         if (Math.abs(var14 - 1.0F) >= 0.001F) {
            Matrix3x2f var23 = var1.getMatrices().scale(var14, var14);
            var3 = Math.round(var3 / var14);
            var4 = Math.round(var4 / var14);
         }

         for (int var15 = 0; var15 < var13; var15++) {
            int var34 = var13 - 1;
            int var35 = Math.max(var34, 1);
            float var16 = (float)var15 / var35;
            int var36 = var10 - var7;
            float var37 = var36 * var16;
            float var24 = var7 + var37;
            int var17 = Math.round(var24);
            int var38 = var11 - var8;
            float var39 = var38 * var16;
            float var25 = var8 + var39;
            int var18 = Math.round(var25);
            int var40 = var12 - var9;
            float var41 = var40 * var16;
            float var26 = var9 + var41;
            int var19 = Math.round(var26);
            int var27 = var17 << 16;
            int var42 = var18 << 8;
            int var28 = var27 | var42;
            int var20 = var28 | var19;
            char var29 = var2.charAt(var15);
            String var30 = String.valueOf(var29);
            MutableText var31 = Text.literal(var30);
            UnaryOperator<net.minecraft.text.Style> var43 = var1x -> var1x.withColor(var20).withBold(true);
            MutableText var21 = var31.styled(var43);
            TextRenderer var44 = this.textRenderer;
            var1.drawTextWithShadow(var44, var21, var3, var4, var20);
            TextRenderer var45 = this.textRenderer;
            char var47 = var2.charAt(var15);
            String var48 = String.valueOf(var47);
            int var46 = var45.getWidth(var48);
            int var32 = var3 + var46;
            var3 = var32;
         }

         Matrix3x2fStack var33 = var1.getMatrices().popMatrix();
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      return RiggingBranding.A(this, this.client, var1, var2, RiggingBranding.PreviewMode.FAKEBOARD, false) ? true : super.mouseClicked(var1, var2);
   }
}
