package dev.nova.client.screen;

import dev.nova.client.paper.PaperGameClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class PaperWinnerScreen extends Screen {
   public PaperWinnerScreen() {
      super(MinecraftClient.getInstance(), MinecraftClient.getInstance().textRenderer, Text.literal("Pick the Winner"));
      PaperGameClient.P();
   }

   protected void init() {
      int var1 = this.width / 2;
      int var2 = this.height / 2 - 88;
      Element var3 = this.addDrawableChild(
         ButtonWidget.builder(Text.literal("HOST WINS"), var1x -> this.A(PaperGameClient.WinnerSide.HOST)).dimensions(var1 - 220 / 2, var2, 220, 34).build()
      );
      int var7 = var2 + 34 + 6;
      Element var4 = this.addDrawableChild(
         ButtonWidget.builder(Text.literal("VIEWER WINS"), var1x -> this.A(PaperGameClient.WinnerSide.VIEWER))
            .dimensions(var1 - 220 / 2, var7, 220, 34)
            .build()
      );
      int var8 = var7 + 34 + 6;
      Element var5 = this.addDrawableChild(
         ButtonWidget.builder(Text.literal("TIE"), var1x -> this.A(PaperGameClient.WinnerSide.TIE)).dimensions(var1 - 220 / 2, var8, 220, 34).build()
      );
      Element var6 = this.addDrawableChild(
         ButtonWidget.builder(Text.literal("AUTO - show the real result"), var1x -> this.A(PaperGameClient.WinnerSide.NONE))
            .dimensions(var1 - 220 / 2, var8 + 34 + 6, 220, 34)
            .build()
      );
   }

   private void A(PaperGameClient.WinnerSide var1) {
      PaperGameClient.A(var1);
      MinecraftClient.getInstance().setScreen(null);
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
      int var5 = this.width;
      var1.drawCenteredTextWithShadow(
         this.textRenderer, Text.literal("HOST: " + A(PaperGameClient.H()) + "      VIEWER: " + A(PaperGameClient.N())), var5 / 2, 34, -1
      );
      var1.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Visual result: " + B(PaperGameClient.K())), var5 / 2, 48, -5592406);
      var1.drawCenteredTextWithShadow(this.textRenderer, Text.literal("HOST = left dispenser     VIEWER = right dispenser"), var5 / 2, 59, -5592406);
      var1.drawCenteredTextWithShadow(
         this.textRenderer, Text.literal("HOST WINS forces the HOST-side item HIGHER than the VIEWER-side item."), var5 / 2, 72, -7829368
      );
      var1.drawCenteredTextWithShadow(
         this.textRenderer, Text.literal("VIEWER WINS forces the VIEWER-side item HIGHER. Close, then flick a lever."), var5 / 2, 84, -7829368
      );
   }

   private static String A(int var0) {
      String var1;
      if (var0 < 1) {
         var1 = "?";
      } else {
         var1 = String.valueOf(var0);
      }

      return var1;
   }

   private static String B(PaperGameClient.WinnerSide var0) {
      return switch (var0) {
         case HOST -> "HOST WINS";
         case VIEWER -> "VIEWER WINS";
         case TIE -> "TIE";
         default -> "waiting for a selection...";
      };
   }
}
