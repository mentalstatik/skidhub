package dev.nova.client.screen;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.module.rigging.BaccaratRig;
import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.DispenserRoles;
import dev.nova.client.module.rigging.FiftyFiftyRig;
import dev.nova.client.module.rigging.FortyFiveRig;
import dev.nova.client.module.rigging.PaperWinnerTracker;
import dev.nova.client.module.rigging.RussianRouletteRig;
import dev.nova.client.screen.theme.RiggingTheme;
import dev.nova.client.screen.widget.ModuleToggleButton;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(EnvType.CLIENT)
public class RiggingClickGui extends Screen {
   private static final int recoveredState = 24;
   private static final int e = 72;
   private static final int W = 20;
   private static final int c = 24;
   private static final int l = 23;
   private static final Logger K = LoggerFactory.getLogger("CasinoRigger BlackjackMapRig");
   private static final String f = "Nova Rigs";
   private static final String r = "NOVA RIGS / 1.21.11";
   private static final Identifier d = Identifier.of("casinorigger", "nova/nc-logo-mark.png");
   private static final String X = "Paper";
   private static final String g = "50/50";
   private static final String P = "45/45/10";
   private static final String Z = "Blackjack";
   private static final String p = "Russian";
   private static final String Y = "Active Rig: ";
   private static final String E = "Paper Game";
   private static final String B = "Paper rig controls (Host/Viewer items)";
   private static final String z = "50/50 rig controls";
   private static final String h = "Russian roulette controls (Trigger/Normal items)";
   private static final String J = "45/45/10 rig controls";
   private static final String R = "Blackjack controls";
   private final Screen S;
   private RiggingClickGui.Section s = RiggingClickGui.Section.SETTINGS;
   private boolean U = true;
   private RiggingClickGui.Action t;
   private int A = -1;
   private long i;
   private final Map<RiggingClickGui.Action, ModuleToggleButton> N;
   private float F;
   private TextFieldWidget L;
   private TextFieldWidget v;
   private TextFieldWidget ¢;
   private TextFieldWidget C;
   private TextFieldWidget H;
   private TextFieldWidget k;
   private TextFieldWidget x;
   private TextFieldWidget D;
   private String T;
   private String u;
   private int o;
   private TextFieldWidget I;
   private TextFieldWidget £;
   private TextFieldWidget w;
   private TextFieldWidget b;
   private TextFieldWidget q;
   private TextFieldWidget n;
   private TextFieldWidget j;
   private boolean G;
   private int m;
   private long y;
   private long V;
   private RiggingClickGui.Section M;
   private float a;
   private int Q;
   private int O;

   public RiggingClickGui(Screen var1) {
      super(Text.literal("Nova Rigs"));
      EnumMap var2 = new EnumMap<>(RiggingClickGui.Action.class);
      this.N = var2;
      this.F = 1.0F;
      this.o = -2;
      this.m = -1;
      this.M = RiggingClickGui.Section.SETTINGS;
      this.a = -1.0F;
      this.S = var1;
   }

   protected void init() {
      long var1 = System.currentTimeMillis();
      this.y = var1;
      this.V = var1;
      this.M = this.s;
      this.a = -1.0F;
      this.H();
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.G = false;
      this.Q = var2;
      this.O = var3;
      super.render(var1, var2, var3, var4);
      this.A(var1);
   }

   public void renderBackground(DrawContext var1, int var2, int var3, float var4) {
      if (!this.G) {
         this.G = true;
         super.renderBackground(var1, var2, var3, var4);
         this.C(var1);
      }
   }

   public void close() {
      if (this.client != null) {
         this.client.setScreen(this.S);
      }
   }

   public boolean keyPressed(KeyInput var1) {
      if (this.t != null) {
         int var2 = var1.key();
         if (this.t.G) {
            return this.C(var2);
         }

         int var3;
         if (var2 != 256 && var2 != 259 && var2 != 261) {
            var3 = var2;
         } else {
            var3 = -1;
         }

         this.A(this.t, var3);
         this.E();
         this.I();
         return true;
      } else {
         int var4 = var1.key();
         if (var4 == 257 || var4 == 335) {
            this.A();
            return true;
         } else if (var4 == 256) {
            this.close();
            return true;
         } else {
            return super.keyPressed(var1);
         }
      }
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      if (this.t != null) {
         int var3 = var1.button();
         int var4;
         if (var3 >= 0) {
            var4 = CasinoRiggerClient.e(var3);
         } else {
            var4 = -1;
         }

         if (this.t.G) {
            this.A(this.t, var4, -1);
         } else {
            this.A(this.t, var4);
         }

         this.E();
         this.I();
         return true;
      } else {
         return super.mouseClicked(var1, var2);
      }
   }

   public void tick() {
      super.tick();
      if (this.t != null && this.t.G && this.A >= 0 && System.currentTimeMillis() - this.i > 700L) {
         this.A(this.t, this.A, -1);
         this.E();
         this.I();
      }
   }

   private void H() {
      this.clearChildren();
      this.N.clear();
      this.t = null;
      this.F = this.J();
      int var5 = this.B();
      int var6 = (this.width - var5) / 2;
      int var7 = this.K();
      int var8 = this.E(var5);
      int var9 = var7 + this.B(112);
      RiggingClickGui.Section[] var10 = RiggingClickGui.Section.values();
      int var11 = this.B(4);
      int var12 = var8 - this.B(32);
      int var13 = this.B(22);

      for (int var4 = 0; var4 < var10.length; var4++) {
         RiggingClickGui.Section var16 = var10[var4];
         RiggingClickGui.Section var33 = var16;
         int var23 = this.B(16);
         int var31 = var6 + var23;
         int var28 = var13 + var11;
         int var24 = var4 * var28;
         int var30 = var9 + var24;
         RiggingClickGui.Section var17 = var33;
         String var34 = var17.B();
         RiggingClickGui.Section var18 = this.s;
         RiggingClickGui.Section var25 = var33;
         MutableText var21;
         if (var18 == var25) {
            String var19 = "[" + var34 + "]";
            var21 = Text.literal(var19);
         } else {
            var21 = Text.literal(var34);
         }

         RiggingClickGui.Section var1 = var33;
         ModuleToggleButton.State var29 = var2x -> {
            this.A(var1);
            this.H();
         };
         ModuleToggleButton var26 = new ModuleToggleButton(var31, var30, var12, var13, var21, var29);
         Element var20 = this.addDrawableChild(var26);
      }

      int var32 = this.C(var6, var5, var8);
      int var14 = this.A(var5, var8);
      byte var27;
      if (this.s == RiggingClickGui.Section.SETTINGS) {
         var27 = 72;
      } else {
         var27 = 80;
      }

      int var3 = var7 + this.B(var27);
      switch (this.s) {
         case SETTINGS:
            this.E(var32, var14, var3);
            break;
         case EXTRAS:
            this.D(var32, var14, var3);
            break;
         case PROFILES:
            this.K(var32, var14, var3);
            break;
         case PAPER:
            this.G(var32, var14, var3);
            break;
         case FIFTY:
            this.L(var32, var14, var3);
            break;
         case RUSSIAN:
            this.H(var32, var14, var3);
            break;
         case FORTY_FIVE_TEN:
            this.B(var32, var14, var3);
            break;
         case BLACKJACK:
            this.F(var32, var14, var3);
            break;
         case BACCARAT:
            this.J(var32, var14, var3);
            break;
         case LARPING:
            this.I(var32, var14, var3);
      }

      this.G();
      int var2 = this.B(120);
      ModuleToggleButton var22 = new ModuleToggleButton(
         this.C(var6, var5, var8) + (this.A(var5, var8) - var2) / 2,
         var7 + this.N() - this.B(40),
         var2,
         this.B(20),
         Text.literal("Done"),
         var1x -> this.close()
      );
      Element var15 = this.addDrawableChild(var22);
   }

   private void A(RiggingClickGui.Section var1) {
      if (var1 != null && var1 != this.s) {
         this.M = this.s;
         this.s = var1;
         this.V = System.currentTimeMillis();
      }
   }

   private void C(DrawContext var1) {
      RiggingTheme var2 = RiggingTheme.B();
      int var3 = this.width;
      int var4 = this.height;
      long var5 = System.currentTimeMillis();
      float var7 = A((float)(var5 - this.y) / 200.0F);
      var1.fill(0, 0, var3, var4, Math.round((var2.R >>> 24 & 0xFF) * var7) << 24 | var2.R & 16777215);
      this.A(var1, var3, var4, var5, var7);
      int var8 = Math.round(((float)this.Q / Math.max(1, var3) - 0.5F) * this.B(4));
      int var9 = Math.round(((float)this.O / Math.max(1, var4) - 0.5F) * this.B(4));
      int var10 = this.B();
      int var11 = (var3 - var10) / 2;
      int var12 = this.K();
      int var13 = var12 + this.N();
      int var14 = var11 + var10;
      int var15 = this.E(var10);
      int var16 = Math.round((1.0F - var7) * this.B(18));
      this.C(var1, var11 + var8 - this.B(5), var12 + var9 - this.B(5), var14 + var8 + this.B(5), var13 + var9 + this.B(5), 402653184);
      this.A(var1, var11 + var16, var12 + var16, var14 - var16, var13 - var16, var2.O, -1342177280 | var2.V & 16777215, 22);
      int var19 = var2.I;
      this.A(var1, var11 + this.B(12), var12 + this.B(12), var11 + var15 - this.B(8), var13 - this.B(12), var19, 0, 18);
      this.A(var1, var14 - this.B(64), var12 + this.B(20));
      this.D(var1, var11, var12, var15);
      int var17 = this.C(var11, var10, var15);
      int var18 = var17 + this.A(var10, var15);
      this.A(var1, var17, var12 + this.B(12), var18, var13 - this.B(16), var5);
      if (this.s == RiggingClickGui.Section.SETTINGS) {
         this.A(var1, var17, var18, var12);
      } else {
         this.C(var1, var17, var18, var12);
      }

      this.B(var1);
   }

   private void A(DrawContext var1) {
      int var2 = this.width;
      int var3 = this.B();
      int var4 = (var2 - var3) / 2;
      int var5 = this.K();
      int var6 = this.E(var3);
      int var7 = var4 + var6 + this.B(28);
      this.B(var1, var4, var5 + this.B(16), var6);
      this.B(var1, var4 + this.B(28), var5 + this.N() - this.B(36));
   }

   private void B(DrawContext var1, int var2, int var3, int var4) {
      int var5 = var2 + var4 / 2;
      int var6 = this.B(100);
      var1.drawTexture(RenderPipelines.GUI_TEXTURED, d, var5 - var6 / 2, var3, 0.0F, 0.0F, var6, this.B(59), 100, 59);
      this.B(var1, "Nova Rigs", var5, var3 + this.B(64), RiggingTheme.B().N, 1.06F);
      this.B(var1, "NOVA RIGS / 1.21.11", var5, var3 + this.B(80), RiggingTheme.B().D, 0.72F);
   }

   private void B(DrawContext var1, int var2, int var3) {
      int var4 = this.B(84);
      this.A(var1, var2, var3 - this.B(5), var2 + var4, var3 + this.B(17), this.B(7), 603979776);
      var1.drawCenteredTextWithShadow(this.textRenderer, Text.literal("ESC Close"), var2 + var4 / 2, var3 + this.B(2), -536870913);
   }

   private void D(DrawContext var1, int var2, int var3, int var4) {
      int var5 = this.B(22);
      int var6 = var3 + this.B(112) + this.L() * (var5 + this.B(4));
      float var10;
      if (this.a < 0.0F) {
         var10 = var6;
      } else {
         var10 = this.a + (var6 - this.a) * 0.2F;
      }

      this.a = var10;
      int var7 = Math.round(this.a);
      int var8 = var2 + this.B(13);
      int var9 = RiggingTheme.B().V;
      this.A(var1, var8 - this.B(2), var7 + this.B(3), var8 + this.B(5), var7 + var5 - this.B(3), this.B(3), 637534208 | var9 & 16777215);
      this.A(var1, var8, var7 + this.B(5), var8 + this.B(3), var7 + var5 - this.B(5), this.B(2), var9);
   }

   private int L() {
      int var1 = 0;
      RiggingClickGui.Section[] var2 = RiggingClickGui.Section.values();

      for (int var3 = 0; var3 < var2.length; var3++) {
         RiggingClickGui.Section var5 = var2[var3];
         RiggingClickGui.Section var4 = var5;
         RiggingClickGui.Section var6 = var4;
         RiggingClickGui.Section var7 = this.s;
         if (var6 == var7) {
            return var1;
         }

         var1++;
      }

      return 0;
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, long var6) {
      RiggingTheme var8 = RiggingTheme.B();
      float var9 = A((float)(var6 - this.V) / 200.0F);
      byte var14;
      if (this.s.ordinal() >= this.M.ordinal()) {
         var14 = 1;
      } else {
         var14 = -1;
      }

      int var10 = Math.round((1.0F - var9) * this.B(18)) * var14;
      this.A(var1, var2 + var10, var3, var4 + var10, var5, var8.L, 0, 18);
      String var11 = this.A(this.s.J, Math.round((var4 - var2 - this.B(36)) / 1.18F));
      String var12 = this.A(this.s.I, Math.round((var4 - var2 - this.B(36)) / 0.82F));
      int var13 = (var2 + var4) / 2;
      int var15 = var8.N;
      this.A(var1, var11, var13 - Math.round(this.textRenderer.getWidth(var11) * 1.28F / 2.0F), var3 + this.B(16), var15, 1.28F);
      int var16 = var8.D;
      this.A(var1, var12, var13 - Math.round(this.textRenderer.getWidth(var12) * 0.82F / 2.0F), var3 + this.B(36), var16, 0.82F);
      this.A(var1, var2 + var10 + this.B(18), var3 + this.B(44), var4 + var10 - this.B(18), var3 + this.B(45), var6, 1358954495);
   }

   private void A(DrawContext var1, int var2, int var3, int var4) {
      RiggingTheme var5 = RiggingTheme.B();
      int var6 = var2 + this.B(8);
      int var7 = var3 - this.B(8);
      int var11 = var5.O;
      this.A(var1, var6, var4 + this.B(64), var7, var4 + this.B(184), var11, 0, 18);
      int var12 = var5.O;
      this.A(var1, var6, var4 + this.B(192), var7, var4 + this.B(280), var12, 0, 18);
      int var13 = var5.O;
      this.A(var1, var6, var4 + this.B(288), var7, var4 + this.B(352), var13, 0, 18);
      int var8 = var5.D;
      this.A(var1, "GENERAL", var6 + this.B(16), var4 + this.B(70), var8, 0.72F);
      int var9 = var5.D;
      this.A(var1, "RIG CONTROLS", var6 + this.B(16), var4 + this.B(198), var9, 0.72F);
      int var10 = var5.D;
      this.A(var1, "APPEARANCE", var6 + this.B(16), var4 + this.B(294), var10, 0.72F);
   }

   private void C(DrawContext var1, int var2, int var3, int var4) {
      RiggingTheme var5 = RiggingTheme.B();
      int var6 = var2 + this.B(8);
      int var7 = var3 - this.B(8);
      switch (this.s) {
         case EXTRAS:
            int var13 = var5.O;
            this.A(var1, var6, var4 + this.B(64), var7, var4 + this.B(168), var13, 0, 18);
            break;
         case PROFILES:
            int var8 = var5.O;
            this.A(var1, var6, var4 + this.B(64), var7, var4 + this.B(152), var8, 0, 18);
            int var9 = var5.O;
            this.A(var1, var6, var4 + this.B(160), var7, var4 + this.B(352), var9, 0, 18);
            break;
         case PAPER:
         case FORTY_FIVE_TEN:
         case BLACKJACK:
         case BACCARAT:
            int var14 = var5.O;
            this.A(var1, var6, var4 + this.B(64), var7, var4 + this.B(184), var14, 0, 18);
            int var15 = var5.O;
            this.A(var1, var6, var4 + this.B(192), var7, var4 + this.B(352), var15, 0, 18);
            break;
         case FIFTY:
         case RUSSIAN:
            int var11 = var5.O;
            this.A(var1, var6, var4 + this.B(64), var7, var4 + this.B(168), var11, 0, 18);
            int var12 = var5.O;
            this.A(var1, var6, var4 + this.B(176), var7, var4 + this.B(280), var12, 0, 18);
            break;
         case LARPING:
            int var10 = var5.O;
            this.A(var1, var6, var4 + this.B(64), var7, var4 + this.B(264), var10, 0, 18);
      }
   }

   private void A(DrawContext var1, int var2, int var3, long var4, float var6) {
      for (int var7 = 0; var7 < 18; var7++) {
         int var21 = var7 * 67;
         int var8 = 43 + var21;
         int var22 = var7 * 41;
         int var9 = 29 + var22;
         long var31 = var7 * 4L;
         long var28 = 52L + var31;
         long var13 = var4 / var28;
         int var15 = var8 + (int)var13;
         int var23 = Math.max(1, var2);
         int var10 = Math.floorMod(var15, var23);
         int var24 = (int)var13 / 3;
         int var16 = var9 + var24;
         int var25 = Math.max(1, var3);
         int var11 = Math.floorMod(var16, var25);
         int var26 = var7 % 4;
         float var27 = var26 * 10.0F;
         float var17 = 22.0F + var27;
         float var18 = var17 * var6;
         int var12 = Math.round(var18);
         int var19 = var7 % 5;
         int var20;
         if (var19 == 0) {
            var20 = this.B(2);
         } else {
            var20 = this.B(1);
         }

         int var30 = var10 + var20;
         int var33 = var11 + var20;
         int var34 = var12 << 24;
         int var35 = var34 | 16777215;
         var1.fill(var10, var11, var30, var33, var35);
      }
   }

   private void A(DrawContext var1, int var2, int var3) {
      var1.fill(var2, var3 + this.B(5), var2 + this.B(12), var3 + this.B(6), -1996488705);
      int var4 = var2 + this.B(34);
      var1.fill(var4, var3, var4 + this.B(2), var3 + this.B(2), -1996488705);
      int var11 = this.B(10);
      var1.fill(var4 + this.B(8), var3, var4 + var11, var3 + this.B(2), -1996488705);
      int var5 = this.B(2);
      int var12 = this.B(4);
      var1.fill(var4 + this.B(2), var3 + var5, var4 + var12, var3 + this.B(4), -1996488705);
      int var6 = this.B(2);
      int var13 = this.B(8);
      var1.fill(var4 + this.B(6), var3 + var6, var4 + var13, var3 + this.B(4), -1996488705);
      int var7 = this.B(4);
      int var14 = this.B(6);
      var1.fill(var4 + this.B(4), var3 + var7, var4 + var14, var3 + this.B(6), -1996488705);
      int var8 = this.B(6);
      int var15 = this.B(4);
      var1.fill(var4 + this.B(2), var3 + var8, var4 + var15, var3 + this.B(8), -1996488705);
      int var9 = this.B(6);
      int var16 = this.B(8);
      var1.fill(var4 + this.B(6), var3 + var9, var4 + var16, var3 + this.B(8), -1996488705);
      var1.fill(var4, var3 + this.B(8), var4 + this.B(2), var3 + this.B(10), -1996488705);
      int var10 = this.B(8);
      int var17 = this.B(10);
      var1.fill(var4 + this.B(8), var3 + var10, var4 + var17, var3 + this.B(10), -1996488705);
   }

   private int B() {
      return Math.min(this.B(600), this.width - this.B(32));
   }

   private int N() {
      return Math.min(this.B(404), this.height - this.B(32));
   }

   private int K() {
      return Math.max(this.B(16), (this.height - this.N()) / 2);
   }

   private int E(int var1) {
      return Math.min(this.B(150), Math.max(this.B(146), var1 / 4));
   }

   private int C(int var1, int var2, int var3) {
      return var1 + var3 + this.B(24);
   }

   private int A(int var1, int var2) {
      return Math.max(this.B(120), var1 - var2 - this.B(48));
   }

   private void B(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.A(var1, var2, var3, var4, var5, var6, var7, 14);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      int var9 = this.B(var8);
      this.A(var1, var2 + this.B(4), var3 + this.B(6), var4 + this.B(4), var5 + this.B(6), var9, 469762048);
      this.A(var1, var2 + this.B(1), var3 + this.B(2), var4 + this.B(1), var5 + this.B(3), var9, 268435456);
      if (var7 != 0) {
         this.A(var1, var2, var3, var4, var5, var9, var7);
         this.A(var1, var2 + this.B(1), var3 + this.B(1), var4 - this.B(1), var5 - this.B(1), Math.max(this.B(6), var9 - this.B(1)), var6);
      } else {
         this.A(var1, var2, var3, var4, var5, var9, var6);
      }

      int var10 = var3 + var9;
      int var11 = var5 - var9 - var10;
      if (var11 > 8) {
         int var12 = A(var6, -1, 0.035F);
         int var13 = A(var6, -16777216, 0.065F);

         for (int var14 = 0; var14 < 16; var14++) {
            int var17 = var11 * var14;
            int var18 = var17 / 16;
            int var15 = var10 + var18;
            int var22 = var14 + 1;
            int var19 = var11 * var22;
            int var20 = var19 / 16;
            int var16 = var10 + var20;
            int var23 = this.B(1);
            int var21 = var2 + var23;
            int var25 = this.B(1);
            int var24 = var4 - var25;
            int var26 = var15 + 1;
            int var27 = Math.max(var26, var16);
            float var29 = var14 / 15.0F;
            int var28 = A(var12, var13, var29);
            var1.fill(var21, var15, var24, var27, var28);
         }
      }

      var1.fill(var2 + var9, var3 + this.B(1), var4 - var9, var3 + this.B(2), 352321535);
   }

   private TextFieldWidget[] M() {
      return new TextFieldWidget[]{this.L, this.v, this.¢, this.C, this.H, this.k, this.x, this.D, this.I, this.£, this.w, this.b, this.q, this.n, this.j};
   }

   private void G() {
      TextFieldWidget[] var1 = this.M();

      for (int var2 = 0; var2 < var1.length; var2++) {
         TextFieldWidget var4 = var1[var2];
         TextFieldWidget var3 = var4;
         TextFieldWidget var5 = var3;
         if (var5 != null) {
            TextFieldWidget var6 = var3;
            var6.setDrawsBackground(false);
         }
      }
   }

   private void B(DrawContext var1) {
      RiggingTheme var2 = RiggingTheme.B();
      TextFieldWidget[] var3 = this.M();

      for (int var4 = 0; var4 < var3.length; var4++) {
         TextFieldWidget var11 = var3[var4];
         TextFieldWidget var5 = var11;
         TextFieldWidget var12 = var5;
         if (var12 != null) {
            TextFieldWidget var13 = var5;
            int var6 = var13.getX();
            TextFieldWidget var14 = var5;
            int var7 = var14.getY();
            TextFieldWidget var15 = var5;
            int var8 = var15.getWidth();
            TextFieldWidget var16 = var5;
            int var9 = var16.getHeight();
            int var17 = this.B(14);
            int var18 = this.B(7);
            int var21 = var9 / 2;
            int var19 = Math.max(var18, var21);
            int var10 = Math.min(var17, var19);
            int var24 = this.B(1);
            int var22 = var6 + var24;
            int var29 = this.B(2);
            int var25 = var7 + var29;
            int var30 = var6 + var8;
            int var34 = this.B(1);
            int var31 = var30 - var34;
            int var35 = var7 + var9;
            this.A(var1, var22, var25, var31, var35, var10, 570425344);
            int var32 = var6 + var8;
            int var36 = var7 + var9;
            int var38 = var2.T;
            this.A(var1, var6, var7, var32, var36, var10, var38);
            int var20 = var6 + var10;
            int var26 = this.B(1);
            int var23 = var7 + var26;
            int var27 = var6 + var8;
            int var28 = var27 - var10;
            int var37 = this.B(2);
            int var33 = var7 + var37;
            var1.fill(var20, var23, var28, var33, 184549375);
         }
      }
   }

   private void C(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      var1.fill(var2, var3, var4, var5, var6);
      int var7 = this.B(8);
      var1.fill(var2 + this.B(8), var3 + var7, var4 - this.B(8), var5 + this.B(10), 268435456);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      this.B(var1, var2 - this.B(1), var3 - this.B(1), var4 + this.B(1), var5 + this.B(1), var6);
   }

   private void A(DrawContext var1, String var2, int var3, int var4, int var5, float var6) {
      Matrix3x2fStack var7 = var1.getMatrices().pushMatrix();
      if (Math.abs(var6 - 1.0F) >= 0.001F) {
         Matrix3x2f var8 = var1.getMatrices().scale(var6, var6);
         var3 = Math.round(var3 / var6);
         var4 = Math.round(var4 / var6);
      }

      var1.drawTextWithShadow(this.textRenderer, Text.literal(var2), var3, var4, var5);
      Matrix3x2fStack var9 = var1.getMatrices().popMatrix();
   }

   private void B(DrawContext var1, String var2, int var3, int var4, int var5, float var6) {
      this.A(var1, var2, var3 - Math.round(this.textRenderer.getWidth(var2) * var6) / 2, var4, var5, var6);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, long var6, int var8) {
      if (var4 > var2) {
         int var9 = var2 + Math.floorMod(var6 / 14L, Math.max(1, var4 - var2));
         var1.fill(var2, var3, var4, var5, 385875967);
         var1.fill(Math.max(var2, var9 - this.B(14)), var3, Math.min(var4, var9 + this.B(14)), var5, var8);
      }
   }

   private void B(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      var1.fill(var2 + 1, var3, var4 - 1, var3 + 1, var6);
      var1.fill(var2 + 1, var5 - 1, var4 - 1, var5, var6);
      var1.fill(var2, var3 + 1, var2 + 1, var5 - 1, var6);
      var1.fill(var4 - 1, var3 + 1, var4, var5 - 1, var6);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = Math.max(1, Math.min(var6, Math.min((var4 - var2) / 2, (var5 - var3) / 2)));
      var1.fill(var2 + var8, var3, var4 - var8, var5, var7);
      var1.fill(var2, var3 + var8, var4, var5 - var8, var7);

      for (int var9 = 0; var9 < var8; var9++) {
         int var11 = var8 - var9;
         int var12 = var11 - 1;
         int var31 = var8 * var8;
         double var34 = (double)var12 * var12;
         double var32 = var31 - var34;
         double var22 = Math.max(0.0, var32);
         double var24 = Math.sqrt(var22);
         double var13 = var8 - var24;
         long var15 = Math.round(var13);
         int var10 = Math.max(0, (int)var15);
         int var17 = var2 + var10;
         int var19 = var3 + var9;
         int var26 = var4 - var10;
         int var28 = var3 + var9;
         int var29 = var28 + 1;
         var1.fill(var17, var19, var26, var29, var7);
         int var18 = var2 + var10;
         int var20 = var5 - var9;
         int var21 = var20 - 1;
         int var27 = var4 - var10;
         int var30 = var5 - var9;
         var1.fill(var18, var21, var27, var30, var7);
      }
   }

   private String A(String var1, int var2) {
      if (var1 == null) {
         return "";
      }

      if (this.textRenderer.getWidth(var1) <= var2) {
         return var1;
      }

      while (true) {
         int var3 = var1.length();
         if (var3 <= 1) {
            break;
         }

         TextRenderer var4 = this.textRenderer;
         String var7 = var1 + "...";
         int var5 = var4.getWidth(var7);
         if (var5 <= var2) {
            break;
         }

         int var8 = var1.length();
         int var9 = var8 - 1;
         String var6 = var1.substring(0, var9);
         var1 = var6;
      }

      return var1 + "...";
   }

   private static float A(float var0) {
      float var1 = 1.0F - Math.max(0.0F, Math.min(1.0F, var0));
      return 1.0F - var1 * var1 * var1;
   }

   private static int A(int var0, int var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, var2));
      return Math.round((var0 >>> 24 & 0xFF) + ((var1 >>> 24 & 0xFF) - (var0 >>> 24 & 0xFF)) * var3) << 24
         | Math.round((var0 >>> 16 & 0xFF) + ((var1 >>> 16 & 0xFF) - (var0 >>> 16 & 0xFF)) * var3) << 16
         | Math.round((var0 >>> 8 & 0xFF) + ((var1 >>> 8 & 0xFF) - (var0 >>> 8 & 0xFF)) * var3) << 8
         | Math.round((var0 & 0xFF) + ((var1 & 0xFF) - (var0 & 0xFF)) * var3);
   }

   private void E(int var1, int var2, int var3) {
      CasinoRiggerClient var4 = CasinoRiggerClient.getInstance();
      if (var4 != null) {
         int var5 = this.D(var2);
         int var6 = this.A(var1, var2, var5);
         int var7 = this.B(20);
         int var8 = this.B(24);
         int var15 = var3 + this.B(16);
         ModuleToggleButton var12 = new ModuleToggleButton(var6, var15, var5, var7, Text.literal("Overlay: " + C(var4.z())), var1x -> {
            boolean var2x;
            if (!var4.z()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var4.C(var2x);
            var1x.setMessage(Text.literal("Overlay: " + C(var4.z())));
         });
         Element var9 = this.addDrawableChild(var12);
         int var16 = var15 + var8;
         this.A(RiggingClickGui.Action.OPEN_MENU, var6, var16, var5);
         int var17 = var16 + var8;
         this.A(RiggingClickGui.Action.OPEN_EXTERNAL_OVERLAY, var6, var17, var5);
         int var18 = var17 + var8;
         this.A(RiggingClickGui.Action.TOGGLE_OVERLAY, var6, var18, var5);
         int var19 = var18 + this.B(24) + var8;
         this.A(RiggingClickGui.Action.CYCLE_MODE_UP, var6, var19, var5);
         int var20 = var19 + var8;
         this.A(RiggingClickGui.Action.CYCLE_MODE_DOWN, var6, var20, var5);
         int var21 = var20 + var8;
         this.A(RiggingClickGui.Action.ALL_RIGS_OFF, var6, var21, var5);
         int var22 = var21 + this.B(24) + var8;
         ModuleToggleButton var13 = new ModuleToggleButton(var6, var22, var5, var7, Text.literal("Theme: " + RiggingTheme.A(var4.á()).K), var1x -> {
            var4.G(var4.á() + 1);
            var1x.setMessage(Text.literal("Theme: " + RiggingTheme.A(var4.á()).K));
         });
         Element var10 = this.addDrawableChild(var13);
         ModuleToggleButton var14 = new ModuleToggleButton(var6, var22 + var8, var5, var7, Text.literal("Open External Overlay"), var1x -> var4.f());
         Element var11 = this.addDrawableChild(var14);
      }
   }

   private void D(int var1, int var2, int var3) {
      CasinoRiggerClient var4 = CasinoRiggerClient.getInstance();
      if (var4 != null) {
         int var5 = this.D(var2);
         int var6 = this.A(var1, var2, var5);
         ModuleToggleButton var10 = new ModuleToggleButton(var6, var3, var5, this.B(18), Text.literal("Safety Pay: " + C(var4.Ò())), var1x -> {
            boolean var2x;
            if (!var4.Ò()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var4.M(var2x);
            var1x.setMessage(Text.literal("Safety Pay: " + C(var4.Ò())));
         });
         Element var7 = this.addDrawableChild(var10);
         TextRenderer var14 = this.textRenderer;
         int var16 = var3 + this.B(21);
         TextFieldWidget var12 = new TextFieldWidget(var14, var6, var16, var5, this.B(18), Text.literal("Safety threshold"));
         this.n = (TextFieldWidget)this.addDrawableChild(var12);
         this.n.setText(var4.Ñ());
         TextFieldWidget var8 = this.n;
         Object var13 = Objects.requireNonNull(var4);
         var8.setChangedListener(var4::i);
         int var15 = this.B(18);
         ModuleToggleButton var11 = new ModuleToggleButton(var6, var16 + this.B(21), var5, var15, Text.literal("Solid Schematic: " + C(var4.Ü())), var1x -> {
            boolean var2x;
            if (!var4.Ü()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var4.B(var2x);
            var1x.setMessage(Text.literal("Solid Schematic: " + C(var4.Ü())));
         });
         Element var9 = this.addDrawableChild(var11);
      }
   }

   private void K(int var1, int var2, int var3) {
      CasinoRiggerClient var4 = CasinoRiggerClient.getInstance();
      if (var4 != null) {
         int var5 = this.D(var2);
         int var6 = this.A(var1, var2, var5);
         TextFieldWidget var30 = new TextFieldWidget(this.textRenderer, var6, var3, var5, this.B(18), Text.literal("Profile name"));
         this.j = (TextFieldWidget)this.addDrawableChild(var30);
         this.j.setText(var4.Î());
         int var7 = (var5 - this.B(4)) / 2;
         int var39 = var3 + this.B(21);
         ModuleToggleButton var22 = new ModuleToggleButton(var6, var39, var7, this.B(18), Text.literal("Prev Profile"), var2x -> {
            var4.P(-1);
            this.H();
         });
         Element var10 = this.addDrawableChild(var22);
         ModuleToggleButton var23 = new ModuleToggleButton(var6 + var7 + this.B(4), var39, var7, this.B(18), Text.literal("Next Profile"), var2x -> {
            var4.P(1);
            this.H();
         });
         Element var11 = this.addDrawableChild(var23);
         int var40 = var39 + this.B(21);
         ModuleToggleButton var24 = new ModuleToggleButton(var6, var40, var7, this.B(18), Text.literal("Create From Current"), var2x -> {
            String var3x;
            if (this.j != null) {
               var3x = this.j.getText();
            } else {
               var3x = "";
            }

            var4.h(var3x);
            this.H();
         });
         Element var12 = this.addDrawableChild(var24);
         ModuleToggleButton var25 = new ModuleToggleButton(var6 + var7 + this.B(4), var40, var7, this.B(18), Text.literal("Rename Current"), var2x -> {
            String var3x;
            if (this.j != null) {
               var3x = this.j.getText();
            } else {
               var3x = "";
            }

            var4.f(var3x);
            this.H();
         });
         Element var13 = this.addDrawableChild(var25);
         int var41 = var40 + this.B(21);
         ModuleToggleButton var26 = new ModuleToggleButton(var6, var41, var7, this.B(18), Text.literal("Apply Selected"), var2x -> {
            String var3x;
            if (this.j != null) {
               var3x = this.j.getText();
            } else {
               var3x = var4.Î();
            }

            var4.U(var3x);
            this.H();
         });
         Element var14 = this.addDrawableChild(var26);
         ModuleToggleButton var27 = new ModuleToggleButton(var6 + var7 + this.B(4), var41, var7, this.B(18), Text.literal("Delete Current"), var2x -> {
            var4.í();
            this.H();
         });
         Element var15 = this.addDrawableChild(var27);
         int var42 = var41 + this.B(23);
         int var8 = 0;
         Iterator var9 = var4.F().iterator();

         while (true) {
            boolean var16 = var9.hasNext();
            if (!var16) {
               return;
            }

            Object var17 = var9.next();
            if ((CasinoRiggerClient.Profile)var17 != null) {
               String var18 = ((CasinoRiggerClient.Profile)var17).name;
               String var28 = var4.Î();
               boolean var19 = var18.equalsIgnoreCase(var28);
               String var21;
               if (var19) {
                  var21 = "[Active] ";
               } else {
                  var21 = "";
               }

               int var33 = this.B(21);
               int var32 = var8 * var33;
               int var31 = var42 + var32;
               int var34 = this.B(18);
               String var37 = ((CasinoRiggerClient.Profile)var17).name;
               String var35 = var21 + var37;
               MutableText var36 = Text.literal(var35);
               ModuleToggleButton.State var38 = var3x -> {
                  var4.U(((CasinoRiggerClient.Profile)var17).name);
                  this.H();
               };
               ModuleToggleButton var29 = new ModuleToggleButton(var6, var31, var5, var34, var36, var38);
               Element var20 = this.addDrawableChild(var29);
               if (++var8 >= 8) {
               }
            }
         }
      }
   }

   private int D(int var1) {
      return Math.min(Math.max(this.B(120), var1 - this.B(32)), this.B(430));
   }

   private int A(int var1, int var2, int var3) {
      return var1 + (var2 - var3) / 2;
   }

   private void I(int var1, int var2, int var3) {
      CasinoRiggerClient var4 = CasinoRiggerClient.getInstance();
      if (var4 != null) {
         int var5 = this.B(18);
         int var6 = this.B(4);
         int var7 = Math.max(this.B(80), var2 - var5 - var6);
         ModuleToggleButton var8 = new ModuleToggleButton(var1, var3, var7, this.B(18), Text.literal("Fake Media: " + C(var4.j())), var1x -> {
            boolean var2x;
            if (!var4.j()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var4.F(var2x);
            var1x.setMessage(Text.literal("Fake Media: " + C(var4.j())));
         });
         Element var13 = this.addDrawableChild(var8);
         ModuleToggleButton var22 = new ModuleToggleButton(
            var1 + var7 + var6, var3, var5, this.B(18), Text.literal("S"), var1x -> this.A(FakeMediaConfigScreen.LarpingModule.FAKE_MEDIA)
         );
         Element var14 = this.addDrawableChild(var22);
         int var28 = var3 + this.B(21);
         ModuleToggleButton var9 = new ModuleToggleButton(var1, var28, var7, this.B(18), Text.literal("Fake Lootdrop: " + C(var4.k())), var1x -> {
            boolean var2x;
            if (!var4.k()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var4.H(var2x);
            var1x.setMessage(Text.literal("Fake Lootdrop: " + C(var4.k())));
         });
         Element var15 = this.addDrawableChild(var9);
         ModuleToggleButton var23 = new ModuleToggleButton(
            var1 + var7 + var6, var28, var5, this.B(18), Text.literal("S"), var1x -> this.A(FakeMediaConfigScreen.LarpingModule.FAKE_LOOTDROP)
         );
         Element var16 = this.addDrawableChild(var23);
         int var29 = var28 + this.B(21);
         ModuleToggleButton var10 = new ModuleToggleButton(var1, var29, var7, this.B(18), Text.literal("Fake Pay: " + C(var4.¤())), var1x -> {
            boolean var2x;
            if (!var4.¤()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var4.I(var2x);
            var1x.setMessage(Text.literal("Fake Pay: " + C(var4.¤())));
         });
         Element var17 = this.addDrawableChild(var10);
         RiggingClickGui.Action var24 = RiggingClickGui.Action.TOGGLE_FAKE_PAY;
         int var30 = var29 + this.B(21);
         this.A(var24, var1, var30, var2);
         int var31 = var30 + this.B(21);
         ModuleToggleButton var11 = new ModuleToggleButton(var1, var31, var7, this.B(18), Text.literal("Fake Scoreboard: " + C(var4.£())), var1x -> {
            boolean var2x;
            if (!var4.£()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var4.P(var2x);
            var1x.setMessage(Text.literal("Fake Scoreboard: " + C(var4.£())));
         });
         Element var18 = this.addDrawableChild(var11);
         ModuleToggleButton var25 = new ModuleToggleButton(var1 + var7 + var6, var31, var5, this.B(18), Text.literal("S"), var1x -> this.D());
         Element var19 = this.addDrawableChild(var25);
         int var32 = var31 + this.B(21);
         ModuleToggleButton var12 = new ModuleToggleButton(var1, var32, var7, this.B(18), Text.literal("Fake Skelly: " + C(var4.ï())), var1x -> {
            boolean var2x;
            if (!var4.ï()) {
               var2x = true;
            } else {
               var2x = false;
            }

            var4.U(var2x);
            var1x.setMessage(Text.literal("Fake Skelly: " + C(var4.ï())));
         });
         Element var20 = this.addDrawableChild(var12);
         ModuleToggleButton var26 = new ModuleToggleButton(
            var1 + var7 + var6, var32, var5, this.B(18), Text.literal("S"), var1x -> this.A(FakeMediaConfigScreen.LarpingModule.FAKE_SKELETON_SPAWNER)
         );
         Element var21 = this.addDrawableChild(var26);
         RiggingClickGui.Action var27 = RiggingClickGui.Action.TOGGLE_FAKE_SKELLY;
         int var33 = var32 + this.B(21);
         this.A(var27, var1, var33, var2);
         int var34 = var33 + this.B(21) + this.B(2);
      }
   }

   private void A(DrawContext var1, TextFieldWidget var2, String var3) {
      if (var2 != null) {
         int var4 = var2.getX();
         var1.drawTextWithShadow(this.textRenderer, Text.literal(var3), var4 + this.B(2), var2.getY() - this.B(10), RiggingTheme.B().D);
      }
   }

   private void G(int var1, int var2, int var3) {
      PaperWinnerTracker var5 = PaperWinnerTracker.I();
      CasinoRiggerClient var6 = CasinoRiggerClient.getInstance();
      if (var6 != null) {
         ModuleToggleButton var4 = new ModuleToggleButton(var1, var3, var2, this.B(18), Text.literal("Active Rig: Paper"), var1x -> var6.Þ());
         Element var14 = this.addDrawableChild(var4);
         ModuleToggleButton var23;
         int var56 = var3 + this.B(21);
         int var46 = this.B(18);
         String var53;
         if (var5.D) {
            var53 = "Host";
         } else {
            var53 = "Viewer";
         }

         var23 = new ModuleToggleButton(var1, var56, var2, var46, Text.literal("Winner: " + var53), var2x -> {
            boolean var3x;
            if (!var5.D) {
               var3x = true;
            } else {
               var3x = false;
            }

            var5.D = var3x;
            var6.þ();
            String var4x;
            if (var5.D) {
               var4x = "Host";
            } else {
               var4x = "Viewer";
            }

            var2x.setMessage(Text.literal("Winner: " + var4x));
         });
         Element var15 = this.addDrawableChild(var23);
         ModuleToggleButton var24;
         int var57 = var56 + this.B(21);
         int var47 = this.B(18);
         String var52;
         if (var5.G()) {
            var52 = "Single Item";
         } else {
            var52 = "Multi Item";
         }

         var24 = new ModuleToggleButton(var1, var57, var2, var47, Text.literal("Mode: " + var52), var3x -> {
            boolean var4x;
            if (!var5.G()) {
               var4x = true;
            } else {
               var4x = false;
            }

            var5.A(var4x);
            if (!var5.G()) {
               var5.C(false);
            }

            var6.þ();
            this.H();
         });
         Element var16 = this.addDrawableChild(var24);
         RiggingClickGui.Action var25 = RiggingClickGui.Action.TOGGLE_PAPER;
         int var58 = var57 + this.B(21);
         this.A(var25, var1, var58, var2);
         RiggingClickGui.Action var26 = RiggingClickGui.Action.SWITCH_PAPER_SIDE;
         int var59 = var58 + this.B(21);
         this.A(var26, var1, var59, var2);
         TextRenderer var44 = this.textRenderer;
         int var60 = var59 + this.B(23);
         TextFieldWidget var37 = new TextFieldWidget(var44, var1, var60, (var2 - this.B(8)) / 2, this.B(18), Text.literal("Host suffix (after number)"));
         this.¢ = (TextFieldWidget)this.addDrawableChild(var37);
         this.¢.setText(var5.K());
         TextFieldWidget var38 = new TextFieldWidget(
            this.textRenderer, var1 + (var2 + this.B(8)) / 2, var60, (var2 - this.B(8)) / 2, this.B(18), Text.literal("Player suffix (after number)")
         );
         this.C = (TextFieldWidget)this.addDrawableChild(var38);
         this.C.setText(var5.F());
         int var61 = var60 + this.B(23);
         ModuleToggleButton var27 = new ModuleToggleButton(var1, var61, var2, this.B(18), Text.literal("Import Hotbar -> 1-9"), var1x -> {
            this.B(this.U);
            this.H();
         });
         Element var17 = this.addDrawableChild(var27);
         int var62 = var61 + this.B(23);
         if (var5.G()) {
            TextFieldWidget var39 = new TextFieldWidget(this.textRenderer, var1, var62, var2 - this.B(96), this.B(18), Text.literal("host"));
            this.L = (TextFieldWidget)this.addDrawableChild(var39);
            this.L.setText(A(var5.K));
            ModuleToggleButton var28 = new ModuleToggleButton(
               var1 + var2 - this.B(92), var62, this.B(92), this.B(18), Text.literal("Host Item"), var1x -> this.A(true, false, false)
            );
            Element var18 = this.addDrawableChild(var28);
            TextRenderer var45 = this.textRenderer;
            int var63 = var62 + this.B(21);
            TextFieldWidget var40 = new TextFieldWidget(var45, var1, var63, var2 - this.B(96), this.B(18), Text.literal("viewer"));
            this.v = (TextFieldWidget)this.addDrawableChild(var40);
            this.v.setText(A(var5.I));
            ModuleToggleButton var29 = new ModuleToggleButton(
               var1 + var2 - this.B(92), var63, this.B(92), this.B(18), Text.literal("Viewer Item"), var1x -> this.A(false, false, false)
            );
            Element var19 = this.addDrawableChild(var29);
         } else {
            ModuleToggleButton var30;
            String var51;
            if (this.U) {
               var51 = "Host [1-9]";
            } else {
               var51 = "Viewer [1-9]";
            }

            MutableText var49 = Text.literal("Editing: " + var51);
            ModuleToggleButton.State var54 = var1x -> {
               boolean var2x;
               if (!this.U) {
                  var2x = true;
               } else {
                  var2x = false;
               }

               this.U = var2x;
               this.H();
            };
            var30 = new ModuleToggleButton(var1, var62, var2, this.B(18), var49, var54);
            Element var20 = this.addDrawableChild(var30);
            int var64 = var62 + this.B(21);
            int var7 = (var2 - this.B(8)) / 2;

            for (int var8 = 0; var8 < 9; var8++) {
               int var31 = var8 % 2;
               int var43 = this.B(8);
               int var41 = var7 + var43;
               int var32 = var31 * var41;
               int var9 = var1 + var32;
               int var33 = var8 / 2;
               int var42 = this.B(19);
               int var34 = var33 * var42;
               int var10 = var64 + var34;
               boolean var35 = this.U;
               Item var11 = var5.A(var35, var8);
               ItemStack var12 = new ItemStack(var11);
               int var21 = var8 + 1;
               String var13 = Integer.toString(var21);
               int var48 = this.B(18);
               MutableText var50 = Text.literal(var13);
               final int slotIndex = var8;
               ModuleToggleButton.State var55 = var2x -> {
                  this.A(this.U, slotIndex);
                  this.H();
               };
               RiggingClickGui.ProfileButton var36 = new RiggingClickGui.ProfileButton(var9, var10, var7, var48, var50, var12, var55);
               Element var22 = this.addDrawableChild(var36);
            }
         }
      }
   }

   private void L(int var1, int var2, int var3) {
      FiftyFiftyRig var5 = FiftyFiftyRig.D();
      CasinoRiggerClient var6 = CasinoRiggerClient.getInstance();
      if (var6 != null) {
         ModuleToggleButton var4 = new ModuleToggleButton(var1, var3, var2, this.B(18), Text.literal("Active Rig: 50/50"), var1x -> var6.Ù());
         Element var7 = this.addDrawableChild(var4);
         ModuleToggleButton var11;
         int var23 = var3 + this.B(21);
         int var21 = this.B(18);
         String var22;
         if (var5.E) {
            var22 = "1st Item";
         } else {
            var22 = "2nd Item";
         }

         var11 = new ModuleToggleButton(var1, var23, var2, var21, Text.literal("Winner: " + var22), var2x -> {
            boolean var3x;
            if (!var5.E) {
               var3x = true;
            } else {
               var3x = false;
            }

            var5.E = var3x;
            var6.þ();
            String var4x;
            if (var5.E) {
               var4x = "1st Item";
            } else {
               var4x = "2nd Item";
            }

            var2x.setMessage(Text.literal("Winner: " + var4x));
         });
         Element var8 = this.addDrawableChild(var11);
         RiggingClickGui.Action var12 = RiggingClickGui.Action.TOGGLE_FIFTY;
         int var24 = var23 + this.B(21);
         this.A(var12, var1, var24, var2);
         RiggingClickGui.Action var13 = RiggingClickGui.Action.SWITCH_FIFTY_SIDE;
         int var25 = var24 + this.B(21);
         this.A(var13, var1, var25, var2);
         RiggingClickGui.Action var14 = RiggingClickGui.Action.FIFTY_QUICK_MOVE;
         int var26 = var25 + this.B(21);
         this.A(var14, var1, var26, var2);
         TextRenderer var19 = this.textRenderer;
         int var27 = var26 + this.B(23);
         TextFieldWidget var17 = new TextFieldWidget(var19, var1, var27, var2 - this.B(96), this.B(18), Text.literal("left"));
         this.H = (TextFieldWidget)this.addDrawableChild(var17);
         this.H.setText(A(var5.M));
         ModuleToggleButton var15 = new ModuleToggleButton(
            var1 + var2 - this.B(92), var27, this.B(92), this.B(18), Text.literal("From Hand"), var1x -> this.A(true, true, false)
         );
         Element var9 = this.addDrawableChild(var15);
         TextRenderer var20 = this.textRenderer;
         int var28 = var27 + this.B(21);
         TextFieldWidget var18 = new TextFieldWidget(var20, var1, var28, var2 - this.B(96), this.B(18), Text.literal("right"));
         this.k = (TextFieldWidget)this.addDrawableChild(var18);
         this.k.setText(A(var5.K));
         ModuleToggleButton var16 = new ModuleToggleButton(
            var1 + var2 - this.B(92), var28, this.B(92), this.B(18), Text.literal("From Hand"), var1x -> this.A(false, true, false)
         );
         Element var10 = this.addDrawableChild(var16);
      }
   }

   private void H(int var1, int var2, int var3) {
      BaccaratRig var5 = BaccaratRig.D();
      CasinoRiggerClient var6 = CasinoRiggerClient.getInstance();
      if (var6 != null) {
         ModuleToggleButton var4 = new ModuleToggleButton(var1, var3, var2, this.B(18), Text.literal("Active Rig: Russian"), var1x -> var6.º());
         Element var7 = this.addDrawableChild(var4);
         ModuleToggleButton var11;
         int var21 = var3 + this.B(21);
         int var19 = this.B(18);
         String var20;
         if (var5.B) {
            var20 = "Armed";
         } else {
            var20 = "Arm Next Spin";
         }

         var11 = new ModuleToggleButton(var1, var21, var2, var19, Text.literal(var20), var1x -> {
            var5.A();
            var1x.setMessage(Text.literal("Armed"));
         });
         Element var8 = this.addDrawableChild(var11);
         RiggingClickGui.Action var12 = RiggingClickGui.Action.ARM_RUSSIAN_NEXT_SPIN;
         int var22 = var21 + this.B(21);
         this.A(var12, var1, var22, var2);
         TextRenderer var17 = this.textRenderer;
         int var23 = var22 + this.B(23);
         TextFieldWidget var15 = new TextFieldWidget(var17, var1, var23, var2 - this.B(96), this.B(18), Text.literal("trigger"));
         this.I = (TextFieldWidget)this.addDrawableChild(var15);
         this.I.setText(A(var5.G));
         ModuleToggleButton var13 = new ModuleToggleButton(
            var1 + var2 - this.B(92), var23, this.B(92), this.B(18), Text.literal("Set Trigger"), var1x -> this.A(true, false, true)
         );
         Element var9 = this.addDrawableChild(var13);
         TextRenderer var18 = this.textRenderer;
         int var24 = var23 + this.B(21);
         TextFieldWidget var16 = new TextFieldWidget(var18, var1, var24, var2 - this.B(96), this.B(18), Text.literal("normal"));
         this.£ = (TextFieldWidget)this.addDrawableChild(var16);
         this.£.setText(A(var5.F));
         ModuleToggleButton var14 = new ModuleToggleButton(
            var1 + var2 - this.B(92), var24, this.B(92), this.B(18), Text.literal("Set Normal"), var1x -> this.A(false, false, true)
         );
         Element var10 = this.addDrawableChild(var14);
      }
   }

   private void B(int var1, int var2, int var3) {
      DispenserRoles var5 = DispenserRoles.A();
      CasinoRiggerClient var6 = CasinoRiggerClient.getInstance();
      if (var6 != null) {
         ModuleToggleButton var4 = new ModuleToggleButton(var1, var3, var2, this.B(18), Text.literal("Active Rig: 45/45/10"), var1x -> var6.è());
         Element var7 = this.addDrawableChild(var4);
         int var28 = var3 + this.B(21);
         ModuleToggleButton var13 = new ModuleToggleButton(var1, var28, var2, this.B(18), Text.literal("Winner: " + var5.E.A), var2x -> {
            var5.E();
            var6.þ();
            var2x.setMessage(Text.literal("Winner: " + var5.E.A));
         });
         Element var8 = this.addDrawableChild(var13);
         RiggingClickGui.Action var14 = RiggingClickGui.Action.TOGGLE_FORTY_FIVE_TEN;
         int var29 = var28 + this.B(21);
         this.A(var14, var1, var29, var2);
         RiggingClickGui.Action var15 = RiggingClickGui.Action.SWITCH_FORTY_FIVE_TEN;
         int var30 = var29 + this.B(21);
         this.A(var15, var1, var30, var2);
         int var31 = var30 + this.B(21);
         ModuleToggleButton var16 = new ModuleToggleButton(var1, var31, var2, this.B(18), Text.literal("Choose Slots"), var1x -> this.C());
         Element var9 = this.addDrawableChild(var16);
         TextRenderer var23 = this.textRenderer;
         int var32 = var31 + this.B(23);
         TextFieldWidget var20 = new TextFieldWidget(var23, var1, var32, var2, this.B(18), Text.literal("1st Item ID (slots marked 1)"));
         this.w = (TextFieldWidget)this.addDrawableChild(var20);
         this.w.setText(A(var5.K));
         int var33 = var32 + this.B(21);
         ModuleToggleButton var17 = new ModuleToggleButton(
            var1, var33, var2, this.B(18), Text.literal("Set 1st From Hand"), var1x -> this.A(DispenserRoles.RigSide.FIRST)
         );
         Element var10 = this.addDrawableChild(var17);
         TextRenderer var24 = this.textRenderer;
         int var34 = var33 + this.B(23);
         TextFieldWidget var21 = new TextFieldWidget(var24, var1, var34, var2, this.B(18), Text.literal("2nd Item ID (slots marked 2)"));
         this.b = (TextFieldWidget)this.addDrawableChild(var21);
         this.b.setText(A(var5.L));
         int var35 = var34 + this.B(21);
         ModuleToggleButton var18 = new ModuleToggleButton(
            var1, var35, var2, this.B(18), Text.literal("Set 2nd From Hand"), var1x -> this.A(DispenserRoles.RigSide.SECOND)
         );
         Element var11 = this.addDrawableChild(var18);
         TextRenderer var25 = this.textRenderer;
         int var36 = var35 + this.B(23);
         TextFieldWidget var22 = new TextFieldWidget(var25, var1, var36, var2, this.B(18), Text.literal("Middle Item ID (center slot)"));
         this.q = (TextFieldWidget)this.addDrawableChild(var22);
         this.q.setText(A(var5.B));
         int var26 = this.B(18);
         MutableText var27 = Text.literal("Set Middle From Hand");
         ModuleToggleButton var19 = new ModuleToggleButton(var1, var36 + this.B(21), var2, var26, var27, var1x -> this.A(DispenserRoles.RigSide.MIDDLE));
         Element var12 = this.addDrawableChild(var19);
      }
   }

   private void F(int var1, int var2, int var3) {
      RussianRouletteRig var5 = RussianRouletteRig.D();
      BlackjackRig var6 = BlackjackRig.R();
      CasinoRiggerClient var7 = CasinoRiggerClient.getInstance();
      if (var7 != null) {
         ModuleToggleButton var4 = new ModuleToggleButton(var1, var3, var2, this.B(18), Text.literal("Active Rig: Blackjack"), var1x -> var7.â());
         Element var14 = this.addDrawableChild(var4);
         int var33 = var3 + this.B(21);
         ModuleToggleButton var18 = new ModuleToggleButton(
            var1, var33, var2, this.B(18), Text.literal("Import Hotbar Maps (" + var6.B(false) + "/9)"), var2x -> {
               this.A(false);
               var2x.setMessage(Text.literal("Import Hotbar Maps (" + var6.B(false) + "/9)"));
            }
         );
         Element var15 = this.addDrawableChild(var18);
         int var34 = var33 + this.B(21);
         ModuleToggleButton var19 = new ModuleToggleButton(var1, var34, var2, this.B(18), Text.literal("Clear Pending Force (" + var5.G() + ")"), var1x -> {
            var5.C();
            var1x.setMessage(Text.literal("Clear Pending Force (" + var5.G() + ")"));
         });
         Element var16 = this.addDrawableChild(var19);
         RiggingClickGui.Action var20 = RiggingClickGui.Action.TOGGLE_BLACKJACK;
         int var35 = var34 + this.B(21);
         this.A(var20, var1, var35, var2);
         RiggingClickGui.Action var21 = RiggingClickGui.Action.CLEAR_BLACKJACK_FORCE;
         int var36 = var35 + this.B(21);
         this.A(var21, var1, var36, var2);
         int var37 = var36 + this.B(23);
         int var8 = (var2 - this.B(8)) / 2;

         for (int var9 = 1; var9 <= 10; var9++) {
            RiggingClickGui.Action var10 = RiggingClickGui.Action.A(var9);
            int var11 = var9 - 1;
            int var22 = var11 % 2;
            int var29 = this.B(8);
            int var27 = var8 + var29;
            int var23 = var22 * var27;
            int var12 = var1 + var23;
            int var24 = var11 / 2;
            int var28 = this.B(21);
            int var25 = var24 * var28;
            int var13 = var37 + var25;
            this.A(var10, var12, var13, var8);
         }

         int var30 = this.B(21);
         int var31 = this.B(18);
         MutableText var32 = Text.literal("Reset Blackjack Force Keys");
         ModuleToggleButton var26 = new ModuleToggleButton(var1, var37 + 5 * var30 + this.B(8), var2, var31, var32, var2x -> {
            var7.D();
            this.I();
         });
         Element var17 = this.addDrawableChild(var26);
      }
   }

   private void J(int var1, int var2, int var3) {
      FortyFiveRig var5 = FortyFiveRig.E();
      BlackjackRig var6 = BlackjackRig.R();
      CasinoRiggerClient var7 = CasinoRiggerClient.getInstance();
      if (var7 != null) {
         ModuleToggleButton var4 = new ModuleToggleButton(var1, var3, var2, this.B(18), Text.literal("Active Rig: Baccarat"), var1x -> var7.û());
         Element var14 = this.addDrawableChild(var4);
         int var33 = var3 + this.B(21);
         ModuleToggleButton var18 = new ModuleToggleButton(
            var1, var33, var2, this.B(18), Text.literal("Import Hotbar Maps (" + var6.B(true) + "/9)"), var2x -> {
               this.A(true);
               var2x.setMessage(Text.literal("Import Hotbar Maps (" + var6.B(true) + "/9)"));
            }
         );
         Element var15 = this.addDrawableChild(var18);
         int var34 = var33 + this.B(21);
         ModuleToggleButton var19 = new ModuleToggleButton(var1, var34, var2, this.B(18), Text.literal("Clear Pending Force (" + var5.F() + ")"), var1x -> {
            var5.C();
            var1x.setMessage(Text.literal("Clear Pending Force (" + var5.F() + ")"));
         });
         Element var16 = this.addDrawableChild(var19);
         RiggingClickGui.Action var20 = RiggingClickGui.Action.TOGGLE_BACCARAT;
         int var35 = var34 + this.B(21);
         this.A(var20, var1, var35, var2);
         RiggingClickGui.Action var21 = RiggingClickGui.Action.CLEAR_BLACKJACK_FORCE;
         int var36 = var35 + this.B(21);
         this.A(var21, var1, var36, var2);
         int var37 = var36 + this.B(23);
         int var8 = (var2 - this.B(8)) / 2;

         for (int var9 = 1; var9 <= 10; var9++) {
            RiggingClickGui.Action var10 = RiggingClickGui.Action.A(var9);
            int var11 = var9 - 1;
            int var22 = var11 % 2;
            int var29 = this.B(8);
            int var27 = var8 + var29;
            int var23 = var22 * var27;
            int var12 = var1 + var23;
            int var24 = var11 / 2;
            int var28 = this.B(21);
            int var25 = var24 * var28;
            int var13 = var37 + var25;
            this.A(var10, var12, var13, var8);
         }

         int var30 = this.B(21);
         int var31 = this.B(18);
         MutableText var32 = Text.literal("Reset Baccarat Force Keys");
         ModuleToggleButton var26 = new ModuleToggleButton(var1, var37 + 5 * var30 + this.B(8), var2, var31, var32, var2x -> {
            var7.D();
            this.I();
         });
         Element var17 = this.addDrawableChild(var26);
      }
   }

   private void A(RiggingClickGui.Action var1, int var2, int var3, int var4) {
      ModuleToggleButton var5 = new ModuleToggleButton(var2, var3, var4, this.B(20), Text.literal(""), var2x -> {
         this.t = var1;
         this.A = -1;
         this.i = 0L;
         this.I();
      }, 10);
      Object var6 = this.N.put(var1, var5);
      Element var7 = this.addDrawableChild(var5);
      this.A(var1);
   }

   private void I() {
      Iterator var1 = this.N.keySet().iterator();

      while (true) {
         boolean var2 = var1.hasNext();
         if (!var2) {
            return;
         }

         Object var3 = var1.next();
         this.A((RiggingClickGui.Action)var3);
      }
   }

   private void A(RiggingClickGui.Action var1) {
      Object var2 = this.N.get(var1);
      if ((ModuleToggleButton)var2 != null) {
         if (this.t != var1) {
            ((ModuleToggleButton)var2).setMessage(Text.literal(var1.A + ": " + this.B(var1)));
         } else {
            String var3;
            if (var1.G && this.A >= 0) {
               var3 = this.B(var1) + " + <press key>";
            } else {
               var3 = "<press key>";
            }

            ((ModuleToggleButton)var2).setMessage(Text.literal(var1.A + ": " + var3));
         }
      }
   }

   private String B(RiggingClickGui.Action var1) {
      CasinoRiggerClient var2 = CasinoRiggerClient.getInstance();
      if (var2 == null) {
         return "UNBOUND";
      } else if (var1.G) {
         int var3 = var2.N(var1.Q);
         int var4 = var2.c(var1.Q);
         String var5 = this.C(var2.C(var3));
         return var4 < 0 ? var5 : this.C(var2.C(var4)) + "+" + var5;
      } else {
         return this.C(var2.C(this.C(var1)));
      }
   }

   private String C(String var1) {
      if (var1 != null && !var1.isBlank()) {
         String var2 = var1.trim().replace("key.mouse.", "Mouse ").replace("key.keyboard.", "");
         if (var2.matches("(?i)mouse\\s*\\d+")) {
            return "MB" + var2.replaceAll("\\D+", "");
         } else if (var2.equals("79")) {
            return "O";
         } else if (var2.equals("80")) {
            return "P";
         } else if (var2.equals("295")) {
            return "F6";
         } else if (var2.equals("299")) {
            return "F10";
         } else if (var2.equals("262")) {
            return "ARROW RIGHT";
         } else if (var2.equals("263")) {
            return "ARROW LEFT";
         } else if (var2.equals("264")) {
            return "ARROW DOWN";
         } else if (var2.equals("265")) {
            return "ARROW UP";
         } else if (var2.equals("266")) {
            return "PAGE UP";
         } else {
            return var2.equals("267") ? "PAGE DOWN" : var2.toUpperCase(Locale.ROOT);
         }
      } else {
         return "UNBOUND";
      }
   }

   private int C(RiggingClickGui.Action var1) {
      CasinoRiggerClient var2 = CasinoRiggerClient.getInstance();
      if (var2 == null) {
         return -1;
      }

      return switch (var1) {
         case OPEN_MENU -> var2.ì();
         case OPEN_EXTERNAL_OVERLAY -> var2.s();
         case TOGGLE_OVERLAY -> var2.A();
         case TOGGLE_FAKE_PAY -> var2.G();
         case TOGGLE_FAKE_SKELLY -> var2.x();
         case CYCLE_MODE_UP -> var2.C();
         case CYCLE_MODE_DOWN -> var2.S();
         case ALL_RIGS_OFF -> var2.Ó();
         case TOGGLE_PAPER -> var2.E();
         case SWITCH_PAPER_SIDE -> var2.È();
         case TOGGLE_FIFTY -> var2.æ();
         case SWITCH_FIFTY_SIDE -> var2.È();
         case FIFTY_QUICK_MOVE -> var2.ù();
         case TOGGLE_FORTY_FIVE_TEN -> var2.µ();
         case SWITCH_FORTY_FIVE_TEN -> var2.Ö();
         case ARM_RUSSIAN_NEXT_SPIN -> var2.W();
         case TOGGLE_BLACKJACK -> var2.Ê();
         case CLEAR_BLACKJACK_FORCE -> var2.Æ();
         case BLACKJACK_FORCE_1, BLACKJACK_FORCE_2, BLACKJACK_FORCE_3, BLACKJACK_FORCE_4, BLACKJACK_FORCE_5, BLACKJACK_FORCE_6, BLACKJACK_FORCE_7, BLACKJACK_FORCE_8, BLACKJACK_FORCE_9, BLACKJACK_FORCE_10 -> var2.N(
            var1.Q
         );
         case TOGGLE_BACCARAT -> var2.h();
         default -> {
            MatchException var3 = new MatchException(null, null);
            throw var3;
         }
      };
   }

   private void A(RiggingClickGui.Action var1, int var2) {
      CasinoRiggerClient var3 = CasinoRiggerClient.getInstance();
      if (var3 != null) {
         switch (var1) {
            case OPEN_MENU:
               var3.B(var2);
               break;
            case OPEN_EXTERNAL_OVERLAY:
               var3.Y(var2);
               break;
            case TOGGLE_OVERLAY:
               var3.F(var2);
               break;
            case TOGGLE_FAKE_PAY:
               var3.recoveredHelper(var2);
               break;
            case TOGGLE_FAKE_SKELLY:
               var3.O(var2);
               break;
            case CYCLE_MODE_UP:
               var3.R(var2);
               break;
            case CYCLE_MODE_DOWN:
               var3.J(var2);
               break;
            case ALL_RIGS_OFF:
               var3.H(var2);
               break;
            case TOGGLE_PAPER:
               var3.X(var2);
               break;
            case SWITCH_PAPER_SIDE:
               var3.E(var2);
               break;
            case TOGGLE_FIFTY:
               var3.D(var2);
               break;
            case SWITCH_FIFTY_SIDE:
               var3.E(var2);
               break;
            case FIFTY_QUICK_MOVE:
               var3.Q(var2);
               break;
            case TOGGLE_FORTY_FIVE_TEN:
               var3.L(var2);
               break;
            case SWITCH_FORTY_FIVE_TEN:
               var3.W(var2);
               break;
            case ARM_RUSSIAN_NEXT_SPIN:
               var3.A(var2);
               break;
            case TOGGLE_BLACKJACK:
               var3.f(var2);
               break;
            case CLEAR_BLACKJACK_FORCE:
               var3.a(var2);
               break;
            case BLACKJACK_FORCE_1:
            case BLACKJACK_FORCE_2:
            case BLACKJACK_FORCE_3:
            case BLACKJACK_FORCE_4:
            case BLACKJACK_FORCE_5:
            case BLACKJACK_FORCE_6:
            case BLACKJACK_FORCE_7:
            case BLACKJACK_FORCE_8:
            case BLACKJACK_FORCE_9:
            case BLACKJACK_FORCE_10:
               var3.A(var1.Q, var2, -1);
               break;
            case TOGGLE_BACCARAT:
               var3.M(var2);
         }

         var3.i();
      }
   }

   private boolean C(int var1) {
      if (var1 == 256 || var1 == 259 || var1 == 261) {
         this.A(this.t, -1, -1);
         this.E();
         this.I();
         return true;
      }

      if (var1 != 257 && var1 != 335) {
         if (this.A < 0) {
            this.A = var1;
            this.i = System.currentTimeMillis();
            this.I();
            return true;
         } else {
            this.A(this.t, var1, this.A);
            this.E();
            this.I();
            return true;
         }
      } else {
         if (this.A >= 0) {
            this.A(this.t, this.A, -1);
         }

         this.E();
         this.I();
         return true;
      }
   }

   private void A(RiggingClickGui.Action var1, int var2, int var3) {
      CasinoRiggerClient var4 = CasinoRiggerClient.getInstance();
      if (var4 != null && var1 != null && var1.G) {
         var4.A(var1.Q, var2, var3);
      }
   }

   private void E() {
      this.t = null;
      this.A = -1;
      this.i = 0L;
   }

   private void A() {
      if (this.¢ != null) {
         PaperWinnerTracker.I().B(this.¢.getText());
      }

      if (this.C != null) {
         PaperWinnerTracker.I().A(this.C.getText());
      }

      this.A(this.L, true, false, false);
      this.A(this.v, false, false, false);
      this.A(this.H, true, true, false);
      this.A(this.k, false, true, false);
      this.A(this.w, DispenserRoles.RigSide.FIRST);
      this.A(this.b, DispenserRoles.RigSide.SECOND);
      this.A(this.q, DispenserRoles.RigSide.MIDDLE);
      this.A(this.I, true, false, true);
      this.A(this.£, false, false, true);
   }

   private void A(boolean var1, int var2) {
      if (this.client != null && this.client.player != null) {
         Item var3 = this.client.player.getMainHandStack().getItem();
         if (var3 != Items.AIR) {
            PaperWinnerTracker.I().A(var1, var2, var3);
            CasinoRiggerClient.getInstance().þ();
         }
      }
   }

   private void B(boolean var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null) {
         PaperWinnerTracker var3 = PaperWinnerTracker.I();

         for (int var4 = 0; var4 < 9; var4++) {
            ClientPlayerEntity var6 = var2.player;
            PlayerInventory var7 = var6.getInventory();
            ItemStack var8 = var7.getStack(var4);
            Item var5 = var8.getItem();
            Item var9 = Items.AIR;
            if (var5 != var9) {
               var3.A(var1, var4, var5);
            }
         }

         CasinoRiggerClient.getInstance().þ();
      }
   }

   private static String A(JsonObject var0, String var1) {
      if (var0 != null && var1 != null && var0.has(var1)) {
         JsonElement var2 = var0.get(var1);
         return var2 != null && !var2.isJsonNull() ? var2.getAsString() : "";
      } else {
         return "";
      }
   }

   private static String D(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.trim();
      if (var1.isEmpty()) {
         return "";
      }

      if (var1.matches(".*[a-zA-Z].*")) {
         return var1;
      }

      String var2 = var1.replace(",", "");

      int var3;
      double var4;
      String[] var6;
      try {
         var4 = Double.parseDouble(var2);
         var6 = new String[]{"", "K", "M", "B", "T", "Q"};

         for (var3 = 0; var4 >= 1000.0; var3++) {
            int var12 = var6.length - 1;
            if (var3 >= var12) {
               break;
            }

            double var9 = var4 / 1000.0;
            var4 = var9;
         }
      } catch (NumberFormatException var21) {
         return var1;
      }

      String var11;
      label76: {
         try {
            if (var4 >= 100.0) {
               Object[] var16 = new Object[]{var4};
               var11 = String.format("%.0f", var16);
               break label76;
            }
         } catch (NumberFormatException var20) {
            return var1;
         }

         try {
            if (var4 >= 10.0) {
               Object[] var15 = new Object[]{var4};
               var11 = String.format("%.1f", var15);
               break label76;
            }
         } catch (NumberFormatException var19) {
            return var1;
         }

         try {
            Object[] var13 = new Object[]{var4};
            var11 = String.format("%.2f", var13);
         } catch (NumberFormatException var18) {
            return var1;
         }
      }

      try {
         String var14 = var6[var3];
         return var11.replaceAll("\\.?0+$", "") + var14;
      } catch (NumberFormatException var17) {
         return var1;
      }
   }

   private static String B(String var0) {
      if (var0 == null) {
         return "";
      }

      String var1 = var0.trim();
      if (var1.isEmpty()) {
         return "";
      }

      if (var1.matches(".*[a-zA-Z].*")) {
         return var1;
      }

      String var2 = var1.replace(",", "");

      try {
         long var3 = Long.parseLong(var2);
         long var5 = var3 / 86400L;
         long var7 = var3 % 86400L / 3600L;
         long var9 = var3 % 3600L / 60L;
         if (var5 > 0L) {
            return var5 + "d " + var7 + "h";
         } else {
            return var7 > 0L ? var7 + "h " + var9 + "m" : var9 + "m";
         }
      } catch (NumberFormatException var15) {
         return var1;
      }
   }

   private void A(boolean var1, boolean var2, boolean var3) {
      if (this.client != null && this.client.player != null) {
         Item var4 = this.client.player.getMainHandStack().getItem();
         if (var4 != Items.AIR) {
            if (var3) {
               BaccaratRig var7 = BaccaratRig.D();
               if (var1) {
                  var7.G = var4;
                  if (this.I != null) {
                     this.I.setText(A(var4));
                  }
               } else {
                  var7.F = var4;
                  if (this.£ != null) {
                     this.£.setText(A(var4));
                  }
               }
            } else if (var2) {
               FiftyFiftyRig var6 = FiftyFiftyRig.D();
               if (var1) {
                  var6.M = var4;
                  if (this.H != null) {
                     this.H.setText(A(var4));
                  }
               } else {
                  var6.K = var4;
                  if (this.k != null) {
                     this.k.setText(A(var4));
                  }
               }
            } else {
               PaperWinnerTracker var5 = PaperWinnerTracker.I();
               if (var1) {
                  var5.K = var4;
                  if (this.L != null) {
                     this.L.setText(A(var4));
                  }
               } else {
                  var5.I = var4;
                  if (this.v != null) {
                     this.v.setText(A(var4));
                  }
               }
            }

            CasinoRiggerClient.getInstance().þ();
         }
      }
   }

   private void A(DispenserRoles.RigSide var1) {
      if (this.client != null && this.client.player != null) {
         Item var2 = this.client.player.getMainHandStack().getItem();
         if (var2 != Items.AIR) {
            DispenserRoles var3 = DispenserRoles.A();
            switch (var1) {
               case FIRST:
                  var3.K = var2;
                  if (this.w != null) {
                     this.w.setText(A(var2));
                  }
                  break;
               case SECOND:
                  var3.L = var2;
                  if (this.b != null) {
                     this.b.setText(A(var2));
                  }
                  break;
               case MIDDLE:
                  var3.B = var2;
                  if (this.q != null) {
                     this.q.setText(A(var2));
                  }
            }

            CasinoRiggerClient.getInstance().þ();
         }
      }
   }

   private void A(TextFieldWidget var1, boolean var2, boolean var3, boolean var4) {
      if (var1 != null) {
         String var5 = var1.getText().trim();
         if (!var5.isEmpty()) {
            Identifier var8;
            if (var5.contains(":")) {
               var8 = Identifier.tryParse(var5);
            } else {
               var8 = Identifier.tryParse("minecraft:" + var5);
            }

            if (var8 != null && Registries.ITEM.containsId(var8)) {
               Object var7 = Registries.ITEM.get(var8);
               if (var4) {
                  BaccaratRig var10 = BaccaratRig.D();
                  if (var2) {
                     var10.G = (Item)var7;
                  } else {
                     var10.F = (Item)var7;
                  }
               } else if (var3) {
                  FiftyFiftyRig var6 = FiftyFiftyRig.D();
                  if (var2) {
                     var6.M = (Item)var7;
                  } else {
                     var6.K = (Item)var7;
                  }
               } else {
                  PaperWinnerTracker var9 = PaperWinnerTracker.I();
                  if (var2) {
                     var9.K = (Item)var7;
                  } else {
                     var9.I = (Item)var7;
                  }
               }

               var1.setText(A((Item)var7));
               CasinoRiggerClient.getInstance().þ();
            }
         }
      }
   }

   private void A(TextFieldWidget var1, DispenserRoles.RigSide var2) {
      if (var1 != null) {
         String var3 = var1.getText().trim();
         if (!var3.isEmpty()) {
            Identifier var6;
            if (var3.contains(":")) {
               var6 = Identifier.tryParse(var3);
            } else {
               var6 = Identifier.tryParse("minecraft:" + var3);
            }

            if (var6 != null && Registries.ITEM.containsId(var6)) {
               Object var5 = Registries.ITEM.get(var6);
               DispenserRoles var4 = DispenserRoles.A();
               switch (var2) {
                  case FIRST:
                     var4.K = (Item)var5;
                     break;
                  case SECOND:
                     var4.L = (Item)var5;
                     break;
                  case MIDDLE:
                     var4.B = (Item)var5;
               }

               var1.setText(A((Item)var5));
               CasinoRiggerClient.getInstance().þ();
            }
         }
      }
   }

   private static String A(Item var0) {
      return Registries.ITEM.getId(var0).toString();
   }

   private static String C(boolean var0) {
      String var1;
      if (var0) {
         var1 = "ON";
      } else {
         var1 = "OFF";
      }

      return var1;
   }

   private void A(boolean var1) {
      MinecraftClient var2 = this.client;
      CasinoRiggerClient var3 = CasinoRiggerClient.getInstance();
      if (var2 != null && var2.player != null && var3 != null) {
         int[] var4 = new int[]{1, 3, 4, 5, 6, 7, 8, 9, 10};
         BlackjackRig var5 = BlackjackRig.R();
         var5.Y();
         K.warn("import hotbar templates started");

         for (int var6 = 0; var6 < var4.length; var6++) {
            ClientPlayerEntity var9 = var2.player;
            PlayerInventory var10 = var9.getInventory();
            ItemStack var7 = var10.getStack(var6);
            MapIdComponent var16;
            if (var7 == null) {
               var16 = null;
            } else {
               ComponentMap var14 = var7.getComponents();
               ComponentType var20 = DataComponentTypes.MAP_ID;
               Object var15 = var14.get(var20);
               var16 = (MapIdComponent)var15;
            }

            if (var7 != null) {
               Item var18 = Items.FILLED_MAP;
               boolean var11 = var7.isOf(var18);
               if (var11 && var16 != null) {
                  int var19 = var4[var6];
                  var5.A(var19, var16, var1);
                  Logger var12 = K;
                  Object[] var21 = new Object[3];
                  int var23 = var6 + 1;
                  Integer var24 = var23;
                  var21[0] = var24;
                  int var25 = var4[var6];
                  String var26 = A(var25);
                  var21[1] = var26;
                  int var27 = var16.id();
                  Integer var28 = var27;
                  var21[2] = var28;
                  var12.warn("import slot={} value={} map={}", var21);
                  continue;
               }
            }

            Logger var13 = K;
            Object[] var22 = new Object[3];
            int var29 = var6 + 1;
            Integer var30 = var29;
            var22[0] = var30;
            int var31 = var4[var6];
            String var32 = A(var31);
            var22[1] = var32;
            String var34;
            if (var7 == null) {
               var34 = "null";
            } else {
               Item var33 = var7.getItem();
               var34 = var33.toString();
            }

            var22[2] = var34;
            var13.warn("import slot={} value={} skipped item={} map=none", var22);
         }

         var3.þ();
         ClientPlayerEntity var8 = var2.player;
         String var17;
         if (var1) {
            var17 = "Baccarat";
         } else {
            var17 = "Blackjack";
         }

         var8.sendMessage(Text.literal(var17 + " maps imported. Check log for slot -> map ids."), true);
      }
   }

   private static String A(int var0) {
      String var1;
      if (var0 == 1) {
         var1 = "1/11";
      } else {
         var1 = String.valueOf(var0);
      }

      return var1;
   }

   private static String A(CasinoRiggerClient var0) {
      if (var0 == null) {
         return "0";
      }

      double var1 = var0.ô();
      if (Math.abs(var1) < 1.0E-7) {
         return "0";
      }

      String var3 = var0.B(var1);
      if (var1 > 0.0 && !var3.startsWith("+")) {
         var3 = "+" + var3;
      }

      return var3;
   }

   private String A(String var1) {
      if (var1 == null) {
         return "";
      }

      Locale var2 = Locale.ROOT;
      String var3 = var1.trim().toLowerCase(var2);
      if (var3.isEmpty()) {
         return "";
      }

      String var5;
      if (var3.contains(":")) {
         var5 = var3;
      } else {
         var5 = "minecraft:" + var3;
      }

      Identifier var4 = Identifier.tryParse(var5);
      return var4 != null && Registries.ITEM.containsId(var4) ? var4.toString() : "";
   }

   private void A(Consumer<Identifier> var1) {
      if (this.client != null) {
         MinecraftClient var3 = this.client;
         ItemPickerScreen var2 = new ItemPickerScreen(this, var1);
         var3.setScreen(var2);
      }
   }

   private void C() {
      if (this.client != null) {
         MinecraftClient var2 = this.client;
         FortyFiveSlotsScreen var1 = new FortyFiveSlotsScreen(this);
         var2.setScreen(var1);
      }
   }

   private void F() {
      this.A(FakeMediaConfigScreen.LarpingModule.ALL);
   }

   private void A(FakeMediaConfigScreen.LarpingModule var1) {
      if (this.client != null) {
         MinecraftClient var3 = this.client;
         FakeMediaConfigScreen var2 = new FakeMediaConfigScreen(this, var1);
         var3.setScreen(var2);
      }
   }

   private void D() {
      if (this.client != null) {
         MinecraftClient var2 = this.client;
         FakeScoreboardConfigScreen var1 = new FakeScoreboardConfigScreen(this);
         var2.setScreen(var1);
      }
   }

   private static String B(String var0, int var1) {
      return var0 != null && var0.length() > var1 ? var0.substring(0, Math.max(0, var1 - 1)) + "~" : var0;
   }

   private int B(int var1) {
      return Math.max(1, Math.round(var1 * this.F));
   }

   private float J() {
      return Math.max(0.5F, Math.min(0.95F, Math.min(Math.max(0.1F, (this.width - 44.0F) / 680.0F), Math.max(0.1F, (this.height - 44.0F) / 500.0F))));
   }

   private enum Action {
   OPEN_MENU("Open Menu", "Menu"),
   OPEN_EXTERNAL_OVERLAY("Open External Overlay", "Overlay"),
   TOGGLE_OVERLAY("Toggle Overlay", "HUD"),
   TOGGLE_FAKE_PAY("Toggle Fake Pay", "Fake Pay"),
   TOGGLE_FAKE_SKELLY("Toggle Fake Skelly", "Skelly"),
   CYCLE_MODE_UP("Cycle Mode Up", "Mode +"),
   CYCLE_MODE_DOWN("Cycle Mode Down", "Mode -"),
   ALL_RIGS_OFF("All Rigs Off", "All Off"),
   TOGGLE_PAPER("Select Paper Rig", "Paper"),
   SWITCH_PAPER_SIDE("Switch Paper Side", "Side"),
   TOGGLE_FIFTY("Select 50/50 Rig", "50/50"),
   SWITCH_FIFTY_SIDE("Switch 50/50 Side", "Winner"),
   FIFTY_QUICK_MOVE("50/50 Quick Move", "Quick Move"),
   TOGGLE_FORTY_FIVE_TEN("Select 45/45/10 Rig", "45/45/10"),
   SWITCH_FORTY_FIVE_TEN("Switch 45/45/10 Winner", "Winner"),
   ARM_RUSSIAN_NEXT_SPIN("Arm Russian Next Spin", "Arm"),
   TOGGLE_BLACKJACK("Select Blackjack Rig", "Blackjack"),
   CLEAR_BLACKJACK_FORCE("Clear Blackjack Force", "Clear Force"),
   BLACKJACK_FORCE_1("Force 1/11", "1/11", 1, true),
   BLACKJACK_FORCE_2("Force 2", "2", 2, true),
   BLACKJACK_FORCE_3("Force 3", "3", 3, true),
   BLACKJACK_FORCE_4("Force 4", "4", 4, true),
   BLACKJACK_FORCE_5("Force 5", "5", 5, true),
   BLACKJACK_FORCE_6("Force 6", "6", 6, true),
   BLACKJACK_FORCE_7("Force 7", "7", 7, true),
   BLACKJACK_FORCE_8("Force 8", "8", 8, true),
   BLACKJACK_FORCE_9("Force 9", "9", 9, true),
   BLACKJACK_FORCE_10("Force 10", "10", 10, true),
   TOGGLE_BACCARAT("Select Baccarat Rig", "Baccarat");

      public final String M;
      public final String A;
      public final int Q;
      public final boolean G;

      Action(String var3, String var4) {
         this(var3, var4, -1, false);
      }

      Action(String var3, String var4, int var5, boolean var6) {
         this.M = var3;
         this.A = var4;
         this.Q = var5;
         this.G = var6;
      }

      public static RiggingClickGui.Action A(int var0) {
         return switch (var0) {
            case 1 -> BLACKJACK_FORCE_1;
            case 2 -> BLACKJACK_FORCE_2;
            case 3 -> BLACKJACK_FORCE_3;
            case 4 -> BLACKJACK_FORCE_4;
            case 5 -> BLACKJACK_FORCE_5;
            case 6 -> BLACKJACK_FORCE_6;
            case 7 -> BLACKJACK_FORCE_7;
            case 8 -> BLACKJACK_FORCE_8;
            case 9 -> BLACKJACK_FORCE_9;
            default -> BLACKJACK_FORCE_10;
         };
      }

      private static RiggingClickGui.Action[] A() {
         return new RiggingClickGui.Action[]{
            OPEN_MENU,
            OPEN_EXTERNAL_OVERLAY,
            TOGGLE_OVERLAY,
            TOGGLE_FAKE_PAY,
            TOGGLE_FAKE_SKELLY,
            CYCLE_MODE_UP,
            CYCLE_MODE_DOWN,
            ALL_RIGS_OFF,
            TOGGLE_PAPER,
            SWITCH_PAPER_SIDE,
            TOGGLE_FIFTY,
            SWITCH_FIFTY_SIDE,
            FIFTY_QUICK_MOVE,
            TOGGLE_FORTY_FIVE_TEN,
            SWITCH_FORTY_FIVE_TEN,
            ARM_RUSSIAN_NEXT_SPIN,
            TOGGLE_BLACKJACK,
            CLEAR_BLACKJACK_FORCE,
            BLACKJACK_FORCE_1,
            BLACKJACK_FORCE_2,
            BLACKJACK_FORCE_3,
            BLACKJACK_FORCE_4,
            BLACKJACK_FORCE_5,
            BLACKJACK_FORCE_6,
            BLACKJACK_FORCE_7,
            BLACKJACK_FORCE_8,
            BLACKJACK_FORCE_9,
            BLACKJACK_FORCE_10,
            TOGGLE_BACCARAT
         };
      }

   }

   public static final class ProfileButton extends ModuleToggleButton {
      private final ItemStack O;

      public ProfileButton(int var1, int var2, int var3, int var4, Text var5, ItemStack var6, ModuleToggleButton.State var7) {
         super(var1, var2, var3, var4, var5, var7);
         this.O = var6;
      }

      @Override
      protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
         super.renderWidget(var1, var2, var3, var4);
         if (!this.O.isEmpty()) {
            int var5 = this.getX() + 6;
            int var6 = this.getY() + (this.getHeight() - 16) / 2;
            var1.drawItem(this.O, var5, var6);
            var1.drawStackOverlay(MinecraftClient.getInstance().textRenderer, this.O, var5, var6);
         }
      }
   }

   private enum Section {
   SETTINGS("⚙", "Settings", "Global menu + overlay"),
   EXTRAS("✦", "Extras", "Extra toggles + larping tools"),
   PROFILES("◉", "Profiles", "Switch item setups per base"),
   PAPER("□", "Paper", "Paper rig controls (Host/Viewer items)"),
   FIFTY("◐", "50/50", "50/50 rig controls"),
   RUSSIAN("⚑", "Russian", "Russian roulette controls (Trigger/Normal items)"),
   FORTY_FIVE_TEN("◴", "45/45/10", "45/45/10 rig controls"),
   BLACKJACK("♠", "Blackjack", "Blackjack controls"),
   BACCARAT("♦", "Baccarat", "Baccarat controls"),
   LARPING("◇", "Larping", "Media, lootdrop, and fake spawner");

      public final String G;
      public final String J;
      public final String I;

      Section(String var3, String var4, String var5) {
         this.G = var3;
         this.J = var4;
         this.I = var5;
      }

      private String B() {
         return this.J;
      }

      private static RiggingClickGui.Section[] A() {
         return new RiggingClickGui.Section[]{SETTINGS, EXTRAS, PROFILES, PAPER, FIFTY, RUSSIAN, FORTY_FIVE_TEN, BLACKJACK, BACCARAT, LARPING};
      }

   }
}
