package dev.nova.client.session;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public final class LegacySessionMonitorScreen extends Screen {
   private static final Text D = Text.literal("Nova Session Monitor");
   private final Screen B;
   private boolean A;
   private String C = "";

   public LegacySessionMonitorScreen(Screen var1) {
      super(D);
      this.B = var1;
   }

   protected void init() {
      this.clearChildren();
      int var1 = this.width / 2 - 155;
      int var2 = this.height / 2 + 62;
      LegacySessionMonitorScreen.State var8 = new LegacySessionMonitorScreen.State(var1, var2, 150, 20, "Enable Session Monitoring", () -> {
         DisabledSessionSharingControls.C();
         this.C = DisabledSessionSharingControls.B();
      });
      Element var3 = this.addDrawableChild(var8);
      LegacySessionMonitorScreen.State var9 = new LegacySessionMonitorScreen.State(var1 + 160, var2, 150, 20, "Disable Session Monitoring", () -> {
         DisabledSessionSharingControls.D();
         this.C = "Monitoring disabled. No status data will be sent.";
      });
      Element var4 = this.addDrawableChild(var9);
      LegacySessionMonitorScreen.State var10 = new LegacySessionMonitorScreen.State(var1, var2 + 26, 150, 20, "View Data Being Sent", () -> {
         boolean var1x;
         if (!this.A) {
            var1x = true;
         } else {
            var1x = false;
         }

         this.A = var1x;
      });
      Element var5 = this.addDrawableChild(var10);
      LegacySessionMonitorScreen.State var11 = new LegacySessionMonitorScreen.State(
         var1 + 160, var2 + 26, 150, 20, "Reset Installation ID", () -> this.C = "New local installation ID: " + InstallationIdBridge.r()
      );
      Element var6 = this.addDrawableChild(var11);
      LegacySessionMonitorScreen.State var12 = new LegacySessionMonitorScreen.State(var1 + 80, var2 + 54, 150, 20, "Done", this::A);
      Element var7 = this.addDrawableChild(var12);
   }

   public boolean shouldCloseOnEsc() {
      return DisabledSessionSharingControls.F();
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      var1.fill(0, 0, this.width, this.height, -435154144);
      int var5 = this.width / 2 - 170;
      int var6 = this.height / 2 - 130;
      var1.fill(var5, var6, var5 + 340, var6 + 255, -233103573);
      var1.drawText(this.textRenderer, D, var5 + 16, var6 + 13, -42322, false);
      this.A(var1, var5 + 16, var6 + 34, -1, "Session Monitor reports approved online/status information");
      this.A(var1, var5 + 16, var6 + 46, -1, "to Nova Session Monitor. Monitoring defaults to OFF.");
      this.A(var1, var5 + 16, var6 + 64, -2828319, "The current site API receives your Minecraft username,");
      this.A(var1, var5 + 16, var6 + 76, -2828319, "approved DonutStats balance, mod version, heartbeat time,");
      this.A(var1, var5 + 16, var6 + 88, -2828319, "and whether session sharing is currently online.");
      this.A(var1, var5 + 16, var6 + 106, -13864, "Never sends login/session tokens, passwords, private chat,");
      this.A(var1, var5 + 16, var6 + 118, -13864, "unrelated files, hardware IDs, browser data, or location.");
      this.A(var1, var5 + 16, var6 + 136, -6445897, "Endpoint: /api/ingest/heartbeat (server expiry: 90 seconds)");
      if (this.A) {
         String var7 = DisabledSessionSharingControls.E();
         this.A(var1, var5 + 16, var6 + 152, -6360910, A(var7, 67));
         String var8;
         if (var7.length() > 67) {
            var8 = A(var7.substring(67), 67);
         } else {
            var8 = "";
         }

         this.A(var1, var5 + 16, var6 + 164, -6360910, var8);
      } else {
         String var9;
         if (this.C.isBlank()) {
            var9 = DisabledSessionSharingControls.B();
         } else {
            var9 = this.C;
         }

         this.A(var1, var5 + 16, var6 + 158, -4932920, var9);
      }

      super.render(var1, var2, var3, var4);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, String var5) {
      var1.drawText(this.textRenderer, Text.literal(var5), var2, var3, var4, false);
   }

   private static String A(String var0, int var1) {
      if (var0 == null) {
         return "";
      }

      if (var0.length() > var1) {
         var0 = var0.substring(0, var1);
      }

      return var0;
   }

   private void A() {
      if (DisabledSessionSharingControls.F()) {
         MinecraftClient.getInstance().setScreen(this.B);
      } else {
         this.C = "Choose Enable or Disable before closing.";
      }
   }

   @Environment(EnvType.CLIENT)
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
         var1.drawText(LegacySessionMonitorScreen.this.textRenderer, this.getMessage(), this.getX() + 7, this.getY() + 6, -1, false);
      }

      protected void appendClickableNarrations(NarrationMessageBuilder var1) {
         var1.put(NarrationPart.TITLE, this.getMessage());
      }
   }
}
