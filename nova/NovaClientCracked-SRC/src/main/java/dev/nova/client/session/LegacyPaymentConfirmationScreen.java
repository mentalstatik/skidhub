package dev.nova.client.session;

import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;

public final class LegacyPaymentConfirmationScreen extends Screen {
   private static final Text F = Text.literal("Confirm DonutSMP Payment");
   private final Screen B;
   private final DisabledPaymentTransfer.PendingTransfer D;
   private final Consumer<DisabledPaymentTransfer.PendingTransfer> A;
   private final Consumer<DisabledPaymentTransfer.PendingTransfer> C;
   private boolean E;

   public LegacyPaymentConfirmationScreen(
      Screen var1,
      DisabledPaymentTransfer.PendingTransfer var2,
      Consumer<DisabledPaymentTransfer.PendingTransfer> var3,
      Consumer<DisabledPaymentTransfer.PendingTransfer> var4
   ) {
      super(F);
      this.B = var1;
      this.D = var2;
      this.A = var3;
      this.C = var4;
   }

   protected void init() {
      this.clearChildren();
      int var1 = this.width / 2 - 155;
      int var2 = this.height / 2 + 52;
      LegacyPaymentConfirmationScreen.State var5 = new LegacyPaymentConfirmationScreen.State(var1, var2, 150, 22, "Confirm real /pay", this::B);
      Element var3 = this.addDrawableChild(var5);
      LegacyPaymentConfirmationScreen.State var6 = new LegacyPaymentConfirmationScreen.State(var1 + 160, var2, 150, 22, "Cancel", this::A);
      Element var4 = this.addDrawableChild(var6);
   }

   public boolean shouldCloseOnEsc() {
      return true;
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      var1.fill(0, 0, this.width, this.height, -435154144);
      int var5 = this.width / 2 - 170;
      int var6 = this.height / 2 - 105;
      var1.fill(var5, var6, var5 + 340, var6 + 205, -233103573);
      this.A(var1, var5 + 18, var6 + 16, -42322, "Confirm DonutSMP Payment");
      this.A(var1, var5 + 18, var6 + 43, -1, "Recipient: " + this.D.component1());
      this.A(var1, var5 + 18, var6 + 59, -1, "Real amount: $" + this.D.component2());
      this.A(var1, var5 + 18, var6 + 82, -2828319, "This sends a real server /pay command only after you confirm.");
      this.A(var1, var5 + 18, var6 + 98, -13864, "The action cannot be undone by Nova or the dashboard.");
      this.A(var1, var5 + 18, var6 + 121, -6360910, A("Trigger: " + this.D.component3(), 72));
      super.render(var1, var2, var3, var4);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, String var5) {
      var1.drawText(this.textRenderer, Text.literal(var5), var2, var3, var4, false);
   }

   private void B() {
      if (!this.E) {
         this.E = true;
         this.A.accept(this.D);
         MinecraftClient.getInstance().setScreen(this.B);
      }
   }

   private void A() {
      if (!this.E) {
         this.E = true;
         this.C.accept(this.D);
         MinecraftClient.getInstance().setScreen(this.B);
      }
   }

   private static String A(String var0, int var1) {
      if (var0.length() > var1) {
         var0 = var0.substring(0, var1 - 1) + "…";
      }

      return var0;
   }

   private final class State extends ClickableWidget {
      private final Runnable B;

      private State(int var2, int var3, int var4, int var5, String var6, Runnable var7) {
         super(var2, var3, var4, var5, Text.literal(var6));
         this.B = var7;
      }

      public void onClick(Click var1, boolean var2) {
         this.B.run();
      }

      protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
         int var5;
         if (this.isHovered()) {
            var5 = -4712599;
         } else {
            var5 = -10153924;
         }

         var1.fill(this.getX(), this.getY(), this.getX() + this.getWidth(), this.getY() + this.getHeight(), var5);
         var1.drawText(LegacyPaymentConfirmationScreen.this.textRenderer, this.getMessage(), this.getX() + 7, this.getY() + 7, -1, false);
      }

      protected void appendClickableNarrations(NarrationMessageBuilder var1) {
         var1.put(NarrationPart.TITLE, this.getMessage());
      }
   }
}
