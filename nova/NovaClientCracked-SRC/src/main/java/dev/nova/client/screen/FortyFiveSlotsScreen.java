package dev.nova.client.screen;

import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.module.rigging.DispenserRoles;
import dev.nova.client.screen.theme.RiggingTheme;
import dev.nova.client.screen.widget.ModuleToggleButton;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.screen.narration.NarrationPart;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public class FortyFiveSlotsScreen extends Screen {
   private final Screen D;
   private DispenserRoles.RigSide C = DispenserRoles.RigSide.FIRST;
   private ModuleToggleButton F;
   private ModuleToggleButton B;
   private ModuleToggleButton A;
   private float E = 1.0F;

   public FortyFiveSlotsScreen(Screen var1) {
      super(Text.literal("45/45/10 Slots"));
      this.D = var1;
   }

   protected void init() {
      this.clearChildren();
      this.E = this.A();
      int var1 = Math.min(this.A(220), this.width - this.A(24));
      int var2 = (this.width - var1) / 2;
      int var3 = this.A(28);
      int var4 = (var1 - this.A(8)) / 3;
      ModuleToggleButton var21 = new ModuleToggleButton(var2, var3, var4, this.A(20), Text.empty(), var1x -> {
         this.C = DispenserRoles.RigSide.FIRST;
         this.B();
      });
      this.F = (ModuleToggleButton)this.addDrawableChild(var21);
      ModuleToggleButton var22 = new ModuleToggleButton(var2 + var4 + this.A(4), var3, var4, this.A(20), Text.empty(), var1x -> {
         this.C = DispenserRoles.RigSide.SECOND;
         this.B();
      });
      this.B = (ModuleToggleButton)this.addDrawableChild(var22);
      ModuleToggleButton var23 = new ModuleToggleButton(var2 + 2 * (var4 + this.A(4)), var3, var4, this.A(20), Text.empty(), var1x -> {
         this.C = DispenserRoles.RigSide.MIDDLE;
         this.B();
      });
      this.A = (ModuleToggleButton)this.addDrawableChild(var23);
      this.B();
      int var5 = this.A(24);
      int var6 = this.A(4);
      int var7 = (this.width - (var5 * 3 + var6 * 2)) / 2;
      int var8 = var3 + this.A(32);

      for (int var9 = 0; var9 < 3; var9++) {
         for (int var10 = 0; var10 < 3; var10++) {
            int var15 = var9 * 3;
            int var11 = var15 + var10;
            int var24 = var5 + var6;
            int var18 = var10 * var24;
            int var12 = var7 + var18;
            int var25 = var5 + var6;
            int var19 = var9 * var25;
            int var13 = var8 + var19;
            FortyFiveSlotsScreen.State var20 = new FortyFiveSlotsScreen.State(var12, var13, var5, var5, var11);
            Element var16 = this.addDrawableChild(var20);
         }
      }

      int var26 = this.A(90);
      ModuleToggleButton var17 = new ModuleToggleButton(
         (this.width - var26) / 2, this.height - this.A(28), var26, this.A(20), Text.literal("Done"), var1x -> this.close()
      );
      Element var14 = this.addDrawableChild(var17);
   }

   public void close() {
      if (this.client != null) {
         this.client.setScreen(this.D);
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      super.render(var1, var2, var3, var4);
      TextRenderer var5 = this.textRenderer;
      int var6 = this.width / 2;
      var1.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Choose 45/45/10 Slots"), var6, this.A(8), 16777215);
      int var7 = this.width / 2;
      var1.drawCenteredTextWithShadow(var5, Text.literal("Left click = place, Right click = clear"), var7, this.A(16), 11579568);
      int var8 = this.width / 2;
      var1.drawCenteredTextWithShadow(var5, Text.literal("Middle always stays in the center"), var8, this.A(24), 11579568);
   }

   private void B() {
      if (this.F != null) {
         String var2;
         if (this.C == DispenserRoles.RigSide.FIRST) {
            var2 = "[1]";
         } else {
            var2 = "1";
         }

         this.F.setMessage(Text.literal(var2));
      }

      if (this.B != null) {
         String var3;
         if (this.C == DispenserRoles.RigSide.SECOND) {
            var3 = "[2]";
         } else {
            var3 = "2";
         }

         this.B.setMessage(Text.literal(var3));
      }

      if (this.A != null) {
         String var1;
         if (this.C == DispenserRoles.RigSide.MIDDLE) {
            var1 = "[M]";
         } else {
            var1 = "M";
         }

         this.A.setMessage(Text.literal(var1));
      }
   }

   private int A(int var1) {
      return Math.max(1, Math.round(var1 * this.E));
   }

   private float A() {
      return Math.max(0.75F, Math.min(1.0F, Math.min((this.width - 12.0F) / 320.0F, (this.height - 12.0F) / 240.0F)));
   }

   private final class State extends ClickableWidget {
      private final int B;

      private State(int var2, int var3, int var4, int var5, int var6) {
         super(var2, var3, var4, var5, Text.empty());
         this.B = var6;
      }

      public void onClick(Click var1, boolean var2) {
         DispenserRoles var3 = DispenserRoles.A();
         if (var1.button() == 1) {
            var3.C(this.B);
         } else {
            var3.A(this.B, FortyFiveSlotsScreen.this.C);
         }

         CasinoRiggerClient var4 = CasinoRiggerClient.getInstance();
         if (var4 != null) {
            var4.þ();
         }
      }

      protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
         RiggingTheme var5 = RiggingTheme.B();
         boolean var6 = this.isHovered();
         int var13;
         if (var6) {
            var13 = var5.W;
         } else {
            var13 = var5.L;
         }

         int var10;
         if (var6) {
            var10 = var5.V;
         } else {
            var10 = var5.G;
         }

         var1.fill(this.getX(), this.getY(), this.getX() + this.getWidth(), this.getY() + this.getHeight(), var13);
         var1.fill(this.getX(), this.getY(), this.getX() + this.getWidth(), this.getY() + 1, var10);
         var1.fill(this.getX(), this.getY() + this.getHeight() - 1, this.getX() + this.getWidth(), this.getY() + this.getHeight(), var10);
         int var14 = this.getX();
         int var16 = this.getY();
         int var19 = this.getY();
         int var22 = this.getHeight();
         var1.fill(var14, var16, this.getX() + 1, var19 + var22, var10);
         int var17 = this.getY();
         int var18 = this.getX();
         int var20 = this.getWidth();
         int var21 = this.getY();
         var1.fill(this.getX() + this.getWidth() - 1, var17, var18 + var20, var21 + this.getHeight(), var10);
         int var15 = this.B;
         DispenserRoles.RigSide var7 = DispenserRoles.A().B(var15);
         String var8 = "";
         int var9 = -1;
         if (var7 == DispenserRoles.RigSide.FIRST) {
            var8 = "1";
            var9 = -11649;
         } else if (var7 == DispenserRoles.RigSide.SECOND) {
            var8 = "2";
            var9 = -7351297;
         } else if (var7 == DispenserRoles.RigSide.MIDDLE) {
            var8 = "M";
            var9 = -5963873;
         }

         if (!var8.isEmpty()) {
            int var11 = this.getX();
            int var12 = this.getY();
            var1.drawCenteredTextWithShadow(
               MinecraftClient.getInstance().textRenderer, Text.literal(var8), var11 + this.getWidth() / 2, var12 + (this.getHeight() - 8) / 2, var9
            );
         }
      }

      protected void appendClickableNarrations(NarrationMessageBuilder var1) {
         var1.put(NarrationPart.TITLE, Text.literal("Slot " + (this.B + 1)));
      }
   }
}
