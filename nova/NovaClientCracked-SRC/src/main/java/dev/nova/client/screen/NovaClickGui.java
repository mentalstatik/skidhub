package dev.nova.client.screen;

import dev.nova.client.autobuild.AutoBuildClient;
import dev.nova.client.autobuild.BlockSelection;
import dev.nova.client.autobuild.builder.AutoBuildController;
import dev.nova.client.autobuild.builder.BaritoneBridge;
import dev.nova.client.autobuild.mining.AutoMineController;
import dev.nova.client.autobuild.preview.LitematicaPreview;
import dev.nova.client.autobuild.preview.PreviewBounds;
import dev.nova.client.autobuild.price.CurrencyFormatter;
import dev.nova.client.autobuild.price.DonutAuctionPrices;
import dev.nova.client.autobuild.price.PriceCollectionController;
import dev.nova.client.autobuild.purchase.AuctionBuyController;
import dev.nova.client.autobuild.schematic.MaterialPalette;
import dev.nova.client.autobuild.schematic.SchematicLibrary;
import dev.nova.client.autobuild.screen.SchematicMaterialsScreen;
import dev.nova.client.config.NovaSettings;
import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.module.media.MinecraftProfileTextures;
import dev.nova.client.module.orders.OrdersUsernameOverride;
import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.FortyFiveRig;
import dev.nova.client.overlay.SwingOverlayBridge;
import dev.nova.client.render.NovaHud;
import dev.nova.client.screen.render.ClickGuiBranding;
import dev.nova.client.screen.render.ModuleButtonRenderer;
import dev.nova.client.screen.render.RoundedRectangleRenderer;
import dev.nova.client.screen.theme.NovaTheme;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.narration.NarrationMessageBuilder;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.text.MutableText;
import net.minecraft.text.StyleSpriteSource;
import net.minecraft.text.Text;
import net.minecraft.text.StyleSpriteSource.Font;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;

@Environment(EnvType.CLIENT)
public class NovaClickGui extends Screen {
   private static final StyleSpriteSource t;
   private static final StyleSpriteSource i;
   private static final StyleSpriteSource T;
   private static final StyleSpriteSource Ä;
   private static final Text ¥ = B("Nova Larping");
   private static final String G = "https://trillium.solutions";
   private static final int Z = 560;
   private static final int w = 340;
   private static final int ¢ = 16;
   private static final int Å = 8;
   private static final int Ë = 144;
   private static final int U = 170;
   private static final int z = 58;
   private static final int E = 23;
   private static final int a = 124;
   private static final int f = 18;
   private static final int R = 4;
   private static final Identifier g = Identifier.of("larp-tabs", "textures/gui/nova-header.png");
   private static final Identifier CORE_LOGO_TEXTURE = Identifier.of("larp-tabs", "textures/gui/nova-logo-clean.png");
   private static final Identifier CORE_WORDMARK_TEXTURE = Identifier.of("larp-tabs", "textures/gui/nova-wordmark.png");
   private static final Identifier º = Identifier.of("larp-tabs", "textures/gui/nova-sidebar-icons.png");
   private static final Identifier SIDEBAR_ICONS_SELECTED_TEXTURE = Identifier.of("larp-tabs", "textures/gui/nova-sidebar-icons-selected.png");
   private static final NovaClickGui.Module[] MODULES;
   private static final NovaClickGui.AutoBuildTab[] Á;
   private static final NovaClickGui.LarpingTab[] È;
   private static final NovaClickGui.RiggingTab[] M;
   private NovaClickGui.Module selectedModule = NovaClickGui.Module.FAKE_LOOTDROP;
   private NovaClickGui.LarpingTab Ì = NovaClickGui.LarpingTab.FAKE_MEDIA;
   private NovaClickGui.RiggingTab Ê = NovaClickGui.RiggingTab.SETTINGS;
   private TextFieldWidget searchBox;
   private TextFieldWidget Ã;
   private TextFieldWidget x;
   private TextFieldWidget Â;
   private TextFieldWidget N;
   private TextFieldWidget n;
   private TextFieldWidget À;
   private TextFieldWidget É;
   private TextFieldWidget Í;
   private TextFieldWidget F;
   private TextFieldWidget V;
   private TextFieldWidget O;
   private TextFieldWidget £;
   private TextFieldWidget L;
   private TextFieldWidget r;
   private TextFieldWidget D;
   private TextFieldWidget Ç;
   private TextFieldWidget Y;
   private TextFieldWidget l;
   private TextFieldWidget S;
   private TextFieldWidget H;
   private TextFieldWidget e;
   private TextFieldWidget k;
   private TextFieldWidget P;
   private TextFieldWidget recoveredState;
   private TextFieldWidget µ;
   private TextFieldWidget W;
   private TextFieldWidget h;
   private TextFieldWidget y;
   private TextFieldWidget o;
   private TextFieldWidget ¤;
   private TextFieldWidget v;
   private TextFieldWidget ª;
   private TextFieldWidget A;
   private TextFieldWidget s;
   private TextFieldWidget j;
   private TextFieldWidget J;
   private TextFieldWidget K;
   private NovaClickGui.AutoBuildTab I = NovaClickGui.AutoBuildTab.BUILD;
   private String searchText = "";
   private String message = this.A(NovaSettings.Ď());
   private long m = System.currentTimeMillis();
   private long Q = System.currentTimeMillis();
   private boolean Æ;
   private int Î;
   private int X;
   private boolean u;
   private String b = null;
   private TextFieldWidget q;
   private static final int d = 10;
   private static final int C = 6;
   private static final int c = 20;
   private static volatile int[] p;

   static {
      Font var0 = new Font(Identifier.of("larp-tabs", "nova"));
      t = var0;
      Font var1 = new Font(Identifier.of("larp-tabs", "nova_small"));
      i = var1;
      Font var2 = new Font(Identifier.of("larp-tabs", "nova_icons"));
      T = var2;
      Font var3 = new Font(Identifier.of("larp-tabs", "nova_title"));
      Ä = var3;
      NovaClickGui.Module[] var4 = new NovaClickGui.Module[]{
         NovaClickGui.Module.FAKE_LOOTDROP,
         NovaClickGui.Module.FAKE_BAL,
         NovaClickGui.Module.FAKE_PAY,
         NovaClickGui.Module.BAL_UPDATER,
         NovaClickGui.Module.FAKE_STATS,
         NovaClickGui.Module.LARPING,
         NovaClickGui.Module.AUTOBUILD,
         NovaClickGui.Module.ORDERS,
         NovaClickGui.Module.SETTINGS,
         NovaClickGui.Module.THEME
      };
      MODULES = var4;
      NovaClickGui.AutoBuildTab[] var5 = new NovaClickGui.AutoBuildTab[]{
         NovaClickGui.AutoBuildTab.BUILD, NovaClickGui.AutoBuildTab.SCHEMATIC, NovaClickGui.AutoBuildTab.MATERIALS, NovaClickGui.AutoBuildTab.MINE
      };
      Á = var5;
      NovaClickGui.LarpingTab[] var6 = new NovaClickGui.LarpingTab[]{
         NovaClickGui.LarpingTab.FAKE_MEDIA, NovaClickGui.LarpingTab.FAKE_SKELETON_SPAWNER, NovaClickGui.LarpingTab.SOLID_SCHEMATIC
      };
      È = var6;
      NovaClickGui.RiggingTab[] var7 = new NovaClickGui.RiggingTab[]{
         NovaClickGui.RiggingTab.SETTINGS,
         NovaClickGui.RiggingTab.PAPER,
         NovaClickGui.RiggingTab.FIFTY,
         NovaClickGui.RiggingTab.RUSSIAN,
         NovaClickGui.RiggingTab.FORTY_FIVE_TEN,
         NovaClickGui.RiggingTab.BACCARAT,
         NovaClickGui.RiggingTab.BLACKJACK
      };
      M = var7;
   }

   public NovaClickGui() {
      super(¥);
   }

   public NovaClickGui(int var1) {
      super(¥);
      NovaClickGui.Module[] var2 = NovaClickGui.Module.values();
      if (var1 >= 0 && var1 < var2.length) {
         NovaClickGui.Module var3 = var2[var1];
         this.selectedModule = var3;
      }
   }

   public static MutableText B(String var0) {
      return Text.literal(var0).styled(var0x -> var0x.withFont(t));
   }

   public static MutableText E(String var0) {
      return Text.literal(var0).styled(var0x -> var0x.withFont(i));
   }

   public static MutableText C(String var0) {
      return Text.literal(var0).styled(var0x -> var0x.withFont(T));
   }

   public static MutableText F(String var0) {
      return Text.literal(var0).styled(var0x -> var0x.withFont(Ä).withBold(Boolean.TRUE));
   }

   public int D(String var1) {
      return this.textRenderer.getWidth(B(var1));
   }

   protected void init() {
      System.out.println("[FakeMediaUI][TEMP] Core UI initialization");
      this.Q = System.currentTimeMillis();
      this.Ê = this.Ù();
      this.Ì();
   }

   private <T extends net.minecraft.client.gui.Element & net.minecraft.client.gui.Drawable & net.minecraft.client.gui.Selectable> T registerWidget(T widget) {
      T registered = addDrawableChild(widget);
      if (selectedModule == Module.LARPING && Ì == LarpingTab.FAKE_MEDIA)
         System.out.println("[FakeMediaUI][TEMP] widget registered type=" + widget.getClass().getSimpleName());
      return registered;
   }

   private <T extends net.minecraft.client.gui.Element & net.minecraft.client.gui.Drawable & net.minecraft.client.gui.Selectable> T A(T widget) { return registerWidget(widget); }

   private void Ì() {
      this.clearChildren();
      int[] var4 = this.frame();
      int var5 = var4[0];
      int var6 = var4[1];
      int var7 = var5 + 144 + 14;
      int var8 = var4[2] - 144 - 28;
      int var9 = Math.min(240, Math.max(200, var8 - 110));
      TextFieldWidget var29 = new TextFieldWidget(
         this.textRenderer, var7 + Math.max(0, (var8 - var9) / 2) + 26, var6 + 14, var9 - 38, 12, B("trillium.solutions")
      );
      this.searchBox = this.registerWidget((TextFieldWidget)var29);
      this.searchBox.setMaxLength(32);
      this.u = true;
      this.searchBox.setText(this.searchText);
      this.u = false;
      this.searchBox.setChangedListener(this::G);
      this.A(this.searchBox);
      if (!this.C(this.selectedModule)) {
         NovaClickGui.Module var3 = this.ö();
         if (var3 != null) {
            this.selectedModule = var3;
         }
      }

      int var10 = var6 + 58;
      NovaClickGui.Module[] var14 = MODULES;
      int var13 = MODULES.length;

      for (int var12 = 0; var12 < var13; var12++) {
         NovaClickGui.Module var20 = var14[var12];
         NovaClickGui.Module var52 = var20;
         NovaClickGui.Module var21 = var52;
         boolean var22 = var21.C();
         if (!var22) {
            NovaClickGui.Module var27 = var52;
            boolean var23 = this.C(var27);
            if (var23) {
               NovaClickGui.SettingButton var28;
               int var31 = var5 + 9;
               NovaClickGui.Module var35 = var52;
               String var36 = var35.A();
               NovaClickGui.Module var42 = var52;
               String var43 = var42.B();
               String var37 = var36 + "  " + var43;
               NovaClickGui.Module var44 = this.selectedModule;
               NovaClickGui.Module var46 = var52;
               boolean var45;
               if (var44 == var46) {
                  var45 = true;
               } else {
                  var45 = false;
               }

               NovaClickGui.Module var49 = var52;
               Runnable var48 = () -> this.E(var49);
               var28 = new NovaClickGui.SettingButton(var31, var10, 126, 20, var37, var45, false, var48);
               Object var24 = this.A(var28);
               var10 += 23;
            }
         }
      }

      int var50 = this.sidebarGeneralHeadingY() + 16;
      NovaClickGui.Module[] var55 = MODULES;
      int var54 = MODULES.length;

      for (int var53 = 0; var53 < var54; var53++) {
         NovaClickGui.Module var15 = var55[var53];
         NovaClickGui.Module var11 = var15;
         NovaClickGui.Module var16 = var11;
         boolean var17 = var16.C();
         if (var17) {
            NovaClickGui.Module var25 = var11;
            boolean var18 = this.C(var25);
            if (var18) {
               NovaClickGui.SettingButton var26;
               int var30 = var5 + 9;
               NovaClickGui.Module var32 = var11;
               String var33 = var32.A();
               NovaClickGui.Module var38 = var11;
               String var39 = var38.B();
               String var34 = var33 + "  " + var39;
               NovaClickGui.Module var40 = this.selectedModule;
               NovaClickGui.Module var1 = var11;
               boolean var41;
               if (var40 == var1) {
                  var41 = true;
               } else {
                  var41 = false;
               }

               NovaClickGui.Module var2 = var11;
               Runnable var47 = () -> this.E(var2);
               var26 = new NovaClickGui.SettingButton(var30, var50, 126, 20, var34, var41, false, var47);
               Object var19 = this.A(var26);
               var50 += 23;
            }
         }
      }

      int var51 = var6 + 72;
      switch (this.selectedModule) {
         case FAKE_LOOTDROP:
            this.G(var7, var51, var8);
            break;
         case FAKE_BAL:
            this.P(var7, var51, var8);
            break;
         case FAKE_PAY:
            this.A(var7, var51);
            break;
         case BAL_UPDATER:
            this.B(var7, var51);
            break;
         case FAKE_STATS:
            this.Y(var7, var51, var8);
            break;
         case LARPING:
            this.K(var7, var51, var8);
            break;
         case RIGGING:
            this.Z(var7, var51, var8);
            break;
         case ORDERS:
            this.I(var7, var51, var8);
            break;
         case SETTINGS:
            this.W(var7, var51, var8);
            break;
         case THEME:
            this.C(var7, var51);
            break;
         case AUTOBUILD:
            this.L(var7, var51, var8);
      }
   }

   private void E(NovaClickGui.Module var1) {
      if (this.selectedModule != var1) {
         this.selectedModule = var1;
         this.m = System.currentTimeMillis();
      }

      this.Ì();
   }

   private void A(NovaClickGui.LarpingTab var1) {
      this.selectedModule = NovaClickGui.Module.LARPING;
      this.Ì = var1;
      this.m = System.currentTimeMillis();
      this.Ì();
   }

   private void G(String var1) {
      if (!this.u && !this.searchText.equals(var1)) {
         this.searchText = var1;
         this.Ì();
         if (this.searchBox != null) {
            this.searchBox.setFocused(true);
            this.setFocused(this.searchBox);
         }
      }
   }

   private boolean C(NovaClickGui.Module var1) {
      String var2 = this.searchText.trim().toLowerCase(Locale.ROOT);
      return var2.isEmpty() || var1.B().toLowerCase(Locale.ROOT).contains(var2) || var1.D().contains(var2);
   }

   private NovaClickGui.Module ö() {
      NovaClickGui.Module[] var4 = MODULES;
      int var3 = MODULES.length;

      for (int var2 = 0; var2 < var3; var2++) {
         NovaClickGui.Module var5 = var4[var2];
         NovaClickGui.Module var1 = var5;
         NovaClickGui.Module var7 = var1;
         boolean var6 = this.C(var7);
         if (var6) {
            return var1;
         }
      }

      return null;
   }

   private void K(int var1, int var2, int var3) {
      int var8 = Math.max(90, (var3 - 4 * (È.length - 1)) / È.length);
      int var9 = var2 + 2;
      int var7 = 0;

      while (true) {
         NovaClickGui.LarpingTab[] var16 = È;
         if (var7 >= var16.length) {
            int var27 = var2 + 42;
            switch (this.Ì) {
               case FAKE_MEDIA:
                  this.V(var1, var27, var3);
                  break;
               case FAKE_SKELETON_SPAWNER:
                  this.D(var1, var27, var3);
                  break;
               case SOLID_SCHEMATIC:
                  this.A(var1, var27, var3);
            }

            return;
         }

         NovaClickGui.LarpingTab[] var12 = È;
         NovaClickGui.LarpingTab var13 = var12[var7];
         NovaClickGui.LarpingTab var10 = var13;
         int var22 = var8 + 4;
         int var17 = var7 * var22;
         int var11 = var1 + var17;
         NovaClickGui.LarpingTab[] var18 = È;
         int var19 = var18.length - 1;
         int var15;
         if (var7 == var19) {
            int var20 = var11 - var1;
            var15 = var3 - var20;
         } else {
            var15 = var8;
         }

         NovaClickGui.SettingButton var21;
         NovaClickGui.LarpingTab var4 = var10;
         String var23 = var4.A();
         NovaClickGui.LarpingTab var24 = this.Ì;
         NovaClickGui.LarpingTab var5 = var10;
         boolean var25;
         if (var24 == var5) {
            var25 = true;
         } else {
            var25 = false;
         }

         NovaClickGui.LarpingTab var6 = var10;
         Runnable var26 = () -> {
            this.Ì = var6;
            this.m = System.currentTimeMillis();
            this.Ì();
         };
         var21 = new NovaClickGui.SettingButton(var11, var9, var15, 18, var23, var25, false, var26);
         Object var14 = this.A(var21);
         var7++;
      }
   }

   private void A(int var1, int var2, int var3) {
      TextFieldWidget var4 = new TextFieldWidget(this.textRenderer, var1 + 82, var2 + 36, var3 - 96, 14, B("Schematic file path"));
      this.Ç = this.registerWidget((TextFieldWidget)var4);
      this.Ç.setMaxLength(260);
      this.Ç.setText(NovaSettings.getSchematicFilePath());
      this.A(this.Ç);
      NovaClickGui.SettingButton var8 = new NovaClickGui.SettingButton(var1 + 10, var2 + 74, 50, 20, "save", false, false, () -> {
         this.message = this.A(NovaSettings.U(this.Ç.getText()));
         this.Ì();
      });
      Object var5 = this.A(var8);
      Object var6 = this.A(this.A(var1 + 66, var2 + 74, 110, "solid schem", NovaSettings.È(), () -> {
         this.message = this.A(NovaSettings.ĝ());
         this.Ì();
      }));
      Object var7 = this.A(this.A(var1 + 182, var2 + 74, 102, "hide snow", NovaSettings.Ĉ(), () -> {
         this.message = this.A(NovaSettings.à());
         this.ª();
         this.Ì();
      }));
   }

   private void V(int var1, int var2, int var3) {
      TextFieldWidget var4 = new TextFieldWidget(this.textRenderer, var1 + 80, var2 + 35, Math.min(178, var3 - 96), 14, B("Fake media custom name"));
      this.£ = this.registerWidget((TextFieldWidget)var4);
      this.£.setMaxLength(32);
      this.£.setText(NovaSettings.getFakeMediaCustomName());
      this.A(this.£);
      NovaClickGui.SettingButton var9 = new NovaClickGui.SettingButton(var1 + 10, var2 + 72, 50, 20, "save", false, false, () -> {
         this.message = this.A(NovaSettings.J(this.£.getText()));
         MinecraftProfileTextures.refreshProfile();
         System.out.println("[FakeMediaUI][TEMP] Apply refreshed preview name=" + NovaSettings.getFakeMediaCustomName());
         this.Ì();
      });
      Object var5 = this.A(var9);
      Object var6 = this.A(this.A(var1 + 66, var2 + 72, 76, "Media", NovaSettings.ø(), () -> {
         this.message = this.A(NovaSettings.Ě());
         this.Ì();
      }));
      NovaClickGui.SettingButton var10;
      String var11;
      if (NovaSettings.isFakeMediaShowPluses()) {
         var11 = NovaSettings.Æ();
      } else {
         var11 = "icon only";
      }

      var10 = new NovaClickGui.SettingButton(var1 + 148, var2 + 72, 76, 20, var11, false, false, () -> {
         this.message = this.A(NovaSettings.ð());
         this.Ì();
      });
      Object var7 = this.A(var10);
      Object var8 = this.A(this.A(var1 + 230, var2 + 72, 94, "show +'s", NovaSettings.isFakeMediaShowPluses(), () -> {
         this.message = this.A(NovaSettings.V());
         this.Ì();
      }));
   }

   private void G(int var1, int var2, int var3) {
      TextFieldWidget var4 = new TextFieldWidget(this.textRenderer, var1 + 68, var2 + 34, var3 - 130, 14, B("Original item or block"));
      this.Ã = this.registerWidget((TextFieldWidget)var4);
      this.Ã.setMaxLength(80);
      this.Ã.setText(NovaSettings.getSourceId());
      this.A(this.Ã);
      TextFieldWidget var32 = new TextFieldWidget(this.textRenderer, var1 + 68, var2 + 60, var3 - 130, 14, B("Fake item or block"));
      this.x = this.registerWidget((TextFieldWidget)var32);
      this.x.setMaxLength(80);
      this.x.setText(NovaSettings.getTargetId());
      this.A(this.x);
      NovaClickGui.SettingButton var21 = new NovaClickGui.SettingButton(var1 + var3 - 52, var2 + 32, 42, 18, "Hand", false, false, () -> this.B(this.Ã));
      Object var9 = this.A(var21);
      NovaClickGui.SettingButton var22 = new NovaClickGui.SettingButton(var1 + var3 - 52, var2 + 58, 42, 18, "Hand", false, false, () -> this.B(this.x));
      Object var10 = this.A(var22);
      NovaClickGui.SettingButton var23 = new NovaClickGui.SettingButton(var1 + 10, var2 + 84, 58, 20, "Apply", false, false, () -> {
         String var1x = NovaSettings.B(this.Ã.getText(), this.x.getText());
         this.message = "Saved " + NovaSettings.d() + " lootdrop swaps.";
         this.ª();
         this.Ì();
      });
      Object var11 = this.A(var23);
      NovaClickGui.SettingButton var24 = new NovaClickGui.SettingButton(var1 + 76, var2 + 84, 50, 20, "Clear", false, false, () -> {
         this.message = this.A(NovaSettings.Ę());
         this.Î = 0;
         this.ª();
         this.Ì();
      });
      Object var12 = this.A(var24);
      Object var13 = this.A(this.A(var1 + var3 - 110, var2 + 84, 100, "Lootdrop", NovaSettings.U(), () -> {
         this.message = this.A(NovaSettings.À());
         this.ª();
         this.Ì();
      }));
      List<NovaSettings.BlockSwap> var5 = NovaSettings.ñ();
      this.E(var5.size());
      int var6 = Math.min(4, var5.size() - this.Î);

      for (int var7 = 0; var7 < var6; var7++) {
         int var28 = this.Î;
         int var29 = var28 + var7;
         NovaSettings.BlockSwap var17 = var5.get(var29);
         int var18 = var2 + 124;
         int var19 = var18 - 8;
         int var30 = var7 * 18;
         int var38 = var19 + var30;
         int var34 = var1 + var3;
         int var35 = var34 - 32;
         Runnable var36 = () -> {
            this.message = this.A(NovaSettings.W(var17.component1()));
            this.E(NovaSettings.d());
            this.b = null;
            this.ª();
            this.Ì();
         };
         NovaClickGui.SettingButton var31 = new NovaClickGui.SettingButton(var35, var38, 20, 16, "×", false, false, var36);
         Object var20 = this.A(var31);
      }

      if (this.b != null && !var5.stream().anyMatch(var1x -> this.b.equals(var1x.component2()))) {
         this.b = null;
      }

      if (this.b != null) {
         int var37 = var2 + 124 - 8 + var6 * 18 + 6;
         String var8 = NovaSettings.M(this.b);
         TextFieldWidget var33 = new TextFieldWidget(this.textRenderer, var1 + 10, var37, 110, 14, B("Worth for " + this.b.replace("minecraft:", "")));
         this.q = this.registerWidget((TextFieldWidget)var33);
         this.q.setMaxLength(24);
         TextFieldWidget var14 = this.q;
         String var25;
         if (var8 != null) {
            var25 = var8;
         } else {
            var25 = "";
         }

         var14.setText(var25);
         this.A(this.q);
         NovaClickGui.SettingButton var26 = new NovaClickGui.SettingButton(var1 + 126, var37 - 2, 50, 18, "save $", false, false, () -> {
            this.message = this.A(NovaSettings.F(this.b, this.q.getText()));
            this.b = null;
            this.Ì();
         });
         Object var15 = this.A(var26);
         NovaClickGui.SettingButton var27 = new NovaClickGui.SettingButton(var1 + 182, var37 - 2, 40, 18, "clear", false, false, () -> {
            this.message = this.A(NovaSettings.F(this.b, ""));
            this.b = null;
            this.Ì();
         });
         Object var16 = this.A(var27);
      }
   }

   private void P(int var1, int var2, int var3) {
      TextFieldWidget var4 = new TextFieldWidget(this.textRenderer, var1 + 68, var2 + 36, 124, 14, B("Fake balance"));
      this.Â = this.registerWidget((TextFieldWidget)var4);
      this.Â.setMaxLength(32);
      this.Â.setText(NovaSettings.l());
      this.A(this.Â);
      NovaClickGui.SettingButton var8 = new NovaClickGui.SettingButton(var1 + 10, var2 + 75, 52, 20, "save", false, false, () -> {
         this.message = this.A(NovaSettings.Q(this.Â.getText()));
         this.V();
         this.Ì();
      });
      Object var5 = this.A(var8);
      Object var6 = this.A(this.A(var1 + 68, var2 + 75, 86, "fake /bal", NovaSettings.£(), () -> {
         this.message = this.A(NovaSettings.R());
         this.Ì();
      }));
      Object var7 = this.A(this.A(var1 + 160, var2 + 75, 78, "overlay", NovaSettings.ğ(), () -> {
         this.message = this.A(NovaSettings.Į());
         this.Ì();
      }));
   }

   private void B(int var1, int var2) {
      Object var3 = this.A(this.A(var1 + 10, var2 + 72, 106, "bal updater", NovaSettings.æ(), () -> {
         this.message = this.A(NovaSettings.Ā());
         this.Ì();
      }));
      NovaClickGui.SettingButton var5 = new NovaClickGui.SettingButton(var1 + 122, var2 + 72, 50, 20, "clear", false, false, () -> {
         this.message = this.A(NovaSettings.Ċ());
         this.Ì();
      });
      Object var4 = this.A(var5);
   }

   private void A(int var1, int var2) {
      Object var3 = this.A(this.A(var1 + 10, var2 + 72, 86, "fake pay", NovaSettings.u(), () -> {
         this.message = this.A(NovaSettings.ċ());
         this.Ì();
      }));
   }

   private void D(int var1, int var2, int var3) {
      int var5 = (var3 - 30) / 2;
      TextFieldWidget var4 = new TextFieldWidget(this.textRenderer, var1 + 68, var2 + 35, var3 - 130, 14, B("Item to fake as skeleton spawner"));
      this.L = this.registerWidget((TextFieldWidget)var4);
      this.L.setMaxLength(80);
      this.L.setText(NovaSettings.getFakeSkeletonSpawnerSourceId());
      this.A(this.L);
      NovaClickGui.SettingButton var11 = new NovaClickGui.SettingButton(var1 + var3 - 52, var2 + 30, 42, 20, "hand", false, false, () -> this.B(this.L));
      Object var6 = this.A(var11);
      NovaClickGui.SettingButton var12 = new NovaClickGui.SettingButton(var1 + 10, var2 + 60, 54, 20, "apply", false, false, () -> {
         this.message = this.A(NovaSettings.I(this.L.getText()));
         this.ª();
         this.Ì();
      });
      Object var7 = this.A(var12);
      TextFieldWidget var14 = new TextFieldWidget(this.textRenderer, var1 + 68, var2 + 95, var5 - 70, 14, B("Spawner item name"));
      this.r = this.registerWidget((TextFieldWidget)var14);
      this.r.setMaxLength(64);
      this.r.setText(NovaSettings.getFakeSkeletonSpawnerItemName());
      this.A(this.r);
      TextFieldWidget var15 = new TextFieldWidget(this.textRenderer, var1 + var5 + 82, var2 + 95, 58, 14, B("Count"));
      this.D = this.registerWidget((TextFieldWidget)var15);
      this.D.setMaxLength(5);
      this.D.setText(Integer.toString(NovaSettings.getFakeSkeletonSpawnerCount()));
      this.A(this.D);
      NovaClickGui.SettingButton var13 = new NovaClickGui.SettingButton(var1 + 10, var2 + 132, 50, 20, "save", false, false, () -> {
         TextFieldWidget var1x = this.D;
         this.message = this.A(NovaSettings.H(this.r.getText(), var1x.getText()));
         this.Ì();
      });
      Object var8 = this.A(var13);
      Object var9 = this.A(this.A(var1 + 66, var2 + 132, 94, "fake skelly", NovaSettings.D(), () -> {
         this.message = this.A(NovaSettings.þ());
         this.ª();
         this.Ì();
      }));
      Object var10 = this.A(this.A(var1 + 166, var2 + 132, 78, "glint", NovaSettings.recoveredHelper(), () -> {
         this.message = this.A(NovaSettings.Ä());
         this.Ì();
      }));
   }

   private void Y(int var1, int var2, int var3) {
      this.N = this.A(var1 + 58, var2 + 31, 116, NovaSettings.getFakeStatsName(), "Name");
      this.n = this.A(var1 + 58, var2 + 58, 116, NovaSettings.ģ(), "Money");
      this.À = this.A(var1 + 58, var2 + 85, 116, NovaSettings.getFakeStatsShards(), "Shards");
      this.É = this.A(var1 + 58, var2 + 112, 116, NovaSettings.getFakeStatsKills(), "Kills");
      int var4 = var1 + var3 / 2 + 34;
      this.Í = this.A(var4, var2 + 31, 116, NovaSettings.getFakeStatsDeaths(), "Deaths");
      this.F = this.A(var4, var2 + 58, 116, NovaSettings.getFakeStatsPlaytime(), "Playtime");
      this.V = this.A(var4, var2 + 85, 116, NovaSettings.getFakeStatsTeam(), "Team");
      this.O = this.A(var4, var2 + 112, 116, NovaSettings.getFakeStatsRegion(), "Region");
      NovaClickGui.SettingButton var13 = new NovaClickGui.SettingButton(
         var1 + 10,
         var2 + 145,
         50,
         20,
         "save",
         false,
         false,
         () -> {
            this.message = this.A(
               NovaSettings.A(
                  this.N.getText(),
                  this.n.getText(),
                  this.À.getText(),
                  this.É.getText(),
                  this.Í.getText(),
                  this.F.getText(),
                  this.V.getText(),
                  this.O.getText()
               )
            );
            this.Ì();
         }
      );
      Object var5 = this.A(var13);
      Object var6 = this.A(this.A(var1 + 66, var2 + 145, 96, "fake stats", NovaSettings.ê(), () -> {
         this.message = this.A(NovaSettings.a());
         this.Ì();
      }));
      Object var7 = this.A(this.A(var1 + 10, var2 + 176, 84, "money", NovaSettings.Ê(), () -> {
         this.message = this.A(NovaSettings.M());
         this.Ì();
      }));
      Object var8 = this.A(this.A(var1 + 100, var2 + 176, 84, "shards", NovaSettings.s(), () -> {
         this.message = this.A(NovaSettings.ò());
         this.Ì();
      }));
      Object var9 = this.A(this.A(var1 + 190, var2 + 176, 74, "kills", NovaSettings.I(), () -> {
         this.message = this.A(NovaSettings.Ù());
         this.Ì();
      }));
      Object var10 = this.A(this.A(var1 + 10, var2 + 204, 84, "deaths", NovaSettings.ó(), () -> {
         this.message = this.A(NovaSettings.ô());
         this.Ì();
      }));
      Object var11 = this.A(this.A(var1 + 100, var2 + 204, 110, "playtime", NovaSettings.Ć(), () -> {
         this.message = this.A(NovaSettings.Ą());
         this.Ì();
      }));
      Object var12 = this.A(this.A(var1 + 216, var2 + 204, 108, "donut /stats", NovaSettings.Ã(), () -> {
         this.message = this.A(NovaSettings.Ï());
         this.Ì();
      }));
   }

   private void Z(int var1, int var2, int var3) {
      int var8 = var1 + 10;
      int var9 = var2 + 28;
      int var10 = Math.max(88, (var3 - 20 - 6 * (4 - 1)) / 4);
      int var11 = 0;
      NovaClickGui.RiggingTab var7 = this.Ê;
      this.Ê = this.Ê;
      NovaClickGui.RiggingTab[] var15 = M;
      int var14 = M.length;

      for (int var13 = 0; var13 < var14; var13++) {
         NovaClickGui.RiggingTab var20 = var15[var13];
         NovaClickGui.RiggingTab var12 = var20;
         int var16 = var11 % 4;
         int var17 = var11 / 4;
         int var31 = var10 + 6;
         int var26 = var16 * var31;
         int var18 = var8 + var26;
         int var27 = var17 * 24;
         int var19 = var9 + var27;
         int var28 = 4 - 1;
         int var24;
         if (var16 == var28) {
            int var22 = var1 + var3;
            int var23 = var22 - 10;
            var24 = var23 - var18;
         } else {
            var24 = var10;
         }

         NovaClickGui.SettingButton var29;
         NovaClickGui.RiggingTab var4 = var12;
         String var32 = var4.A();
         NovaClickGui.RiggingTab var5 = var12;
         boolean var33;
         if (var7 == var5) {
            var33 = true;
         } else {
            var33 = false;
         }

         NovaClickGui.RiggingTab var6 = var12;
         Runnable var34 = () -> {
            if (var6.B() != null) {
               this.message = this.A(RoundedRectangleRenderer.B(var6.B()));
               if (var6 == NovaClickGui.RiggingTab.BACCARAT) {
                  CasinoRiggerClient.getInstance().û();
               }
            }

            this.Ê = var6;
            this.Ė();
            this.X = 0;
            this.m = System.currentTimeMillis();
            this.Ì();
         };
         var29 = new NovaClickGui.SettingButton(var18, var19, var24, 20, var32, var33, false, var34);
         Object var21 = this.A(var29);
         var11++;
      }

      int var35 = var9 + (M.length + 4 - 1) / 4 * 24 + 8;
      NovaClickGui.SettingButton var30 = new NovaClickGui.SettingButton(
         var8, var35, var3 - 20, 18, "Selected: " + RoundedRectangleRenderer.A().A(), false, false, () -> {}
      );
      Object var25 = this.A(var30);
      this.ă();
      int var36 = var35 + 28 - this.X;
      switch (this.Ê) {
         case SETTINGS:
            this.S(var1, var36, var3);
            break;
         case PAPER:
            this.T(var1, var36, var3);
            break;
         case FIFTY:
            this.Q(var1, var36, var3);
            break;
         case RUSSIAN:
            this.U(var1, var36, var3);
            break;
         case FORTY_FIVE_TEN:
            this.O(var1, var36, var3);
            break;
         case BLACKJACK:
            this.H(var1, var36, var3);
            break;
         case BACCARAT:
            this.F(var1, var36, var3);
      }
   }

   private void S(int var1, int var2, int var3) {
      int var4 = this.B(var1, var3, this.I(var3));
      int var5 = this.I(var3);
      NovaClickGui.SettingButton var13;
      String var20;
      if (NovaSettings.p()) {
         var20 = "ON";
      } else {
         var20 = "OFF";
      }

      var13 = new NovaClickGui.SettingButton(var4, var2, var5, 23, "Overlay: " + var20, false, NovaSettings.p(), () -> {
         this.message = this.A(NovaSettings.h());
         this.Ì();
      });
      Object var6 = this.A(var13);
      int var21 = var2 + 31;
      NovaClickGui.SettingButton var14 = new NovaClickGui.SettingButton(
         var4, var21, var5, 23, "Menu: " + NovaSettings.getRiggingMenuKey(), false, false, () -> {
            this.message = this.A(NovaSettings.P());
            this.Ì();
         }
      );
      Object var7 = this.A(var14);
      int var22 = var21 + 31;
      NovaClickGui.SettingButton var15 = new NovaClickGui.SettingButton(
         var4, var22, var5, 23, "Overlay: " + NovaSettings.getRiggingOverlayKey(), false, false, () -> {
            this.message = this.A(NovaSettings.Ġ());
            this.Ì();
         }
      );
      Object var8 = this.A(var15);
      int var23 = var22 + 31;
      NovaClickGui.SettingButton var16 = new NovaClickGui.SettingButton(
         var4, var23, var5, 23, "Mode +: " + NovaSettings.getRiggingModeUpKey(), false, false, () -> {
            this.message = this.A(NovaSettings.Ö());
            this.Ì();
         }
      );
      Object var9 = this.A(var16);
      int var24 = var23 + 31;
      NovaClickGui.SettingButton var17 = new NovaClickGui.SettingButton(
         var4, var24, var5, 23, "Mode -: " + NovaSettings.getRiggingModeDownKey(), false, false, () -> {
            this.message = this.A(NovaSettings.ù());
            this.Ì();
         }
      );
      Object var10 = this.A(var17);
      int var25 = var24 + 31;
      NovaClickGui.SettingButton var18 = new NovaClickGui.SettingButton(
         var4, var25, var5, 23, "All Off: " + NovaSettings.getRiggingAllOffKey(), false, false, () -> {
            this.message = this.A(NovaSettings.Č());
            this.Ì();
         }
      );
      Object var11 = this.A(var18);
      int var26 = var25 + 31;
      NovaClickGui.SettingButton var19 = new NovaClickGui.SettingButton(var4, var26, var5, 23, "Open External Overlay", false, false, () -> {
         this.message = this.A(SwingOverlayBridge.I());
         this.Ì();
      });
      Object var12 = this.A(var19);
      this.M(var4, var26 + 31, var5);
   }

   private void T(int var1, int var2, int var3) {
      int var4 = this.B(var1, var3, this.I(var3));
      int var5 = this.I(var3);
      int var6 = (var5 - 6) / 2;
      NovaClickGui.SettingButton var19 = new NovaClickGui.SettingButton(var4, var2, var5, 23, "Active Rig: Paper", false, false, () -> {});
      Object var10 = this.A(var19);
      NovaClickGui.SettingButton var20;
      int var43 = var2 + 31;
      String var34;
      if (NovaSettings.isRigPaperWinnerHost()) {
         var34 = "Host";
      } else {
         var34 = "Viewer";
      }

      var20 = new NovaClickGui.SettingButton(var4, var43, var5, 23, "Winner: " + var34, false, false, () -> {
         this.message = this.A(NovaSettings.Ç());
         this.Ì();
      });
      Object var11 = this.A(var20);
      NovaClickGui.SettingButton var21;
      int var44 = var43 + 31;
      String var35;
      if (NovaSettings.isRigPaperMultiItem()) {
         var35 = "Multi Item";
      } else {
         var35 = "Single Item";
      }

      var21 = new NovaClickGui.SettingButton(var4, var44, var5, 23, "Mode: " + var35, false, false, () -> {
         this.message = this.A(NovaSettings.ī());
         this.Ì();
      });
      Object var12 = this.A(var21);
      int var45 = var44 + 31;
      NovaClickGui.SettingButton var22 = new NovaClickGui.SettingButton(var4, var45, var5, 23, "Paper: " + NovaSettings.getRigPaperKey(), false, false, () -> {
         this.message = this.A(NovaSettings.ě());
         this.Ì();
      });
      Object var13 = this.A(var22);
      int var46 = var45 + 31;
      NovaClickGui.SettingButton var23 = new NovaClickGui.SettingButton(
         var4, var46, var5, 23, "Side: " + NovaSettings.getRigPaperSideKey(), false, false, () -> {
            this.message = this.A(NovaSettings.Ħ());
            this.Ì();
         }
      );
      Object var14 = this.A(var23);
      int var47 = var46 + 33;
      TextFieldWidget var31 = new TextFieldWidget(this.textRenderer, var4, var47, var6, 20, B("Host suffix"));
      this.l = this.registerWidget((TextFieldWidget)var31);
      this.l.setMaxLength(32);
      this.l.setText(NovaSettings.getRigPaperHostSuffix());
      this.A(this.l);
      TextFieldWidget var32 = new TextFieldWidget(this.textRenderer, var4 + var6 + 6, var47, var6, 20, B("Viewer suffix"));
      this.S = this.registerWidget((TextFieldWidget)var32);
      this.S.setMaxLength(32);
      this.S.setText(NovaSettings.getRigPaperViewerSuffix());
      this.A(this.S);
      int var48 = var47 + 31;
      NovaClickGui.SettingButton var24 = new NovaClickGui.SettingButton(
         var4, var48, var5, 23, "Import Hotbar -> 1-9", false, false, () -> this.message = "Paper hotbar import is UI-only."
      );
      Object var15 = this.A(var24);
      NovaClickGui.SettingButton var25;
      int var49 = var48 + 31;
      String var39;
      if (NovaSettings.isRigPaperEditingHost()) {
         var39 = "Host [1-9]";
      } else {
         var39 = "Viewer [1-9]";
      }

      var25 = new NovaClickGui.SettingButton(var4, var49, var5, 23, "Editing: " + var39, false, false, () -> {
         this.message = this.A(NovaSettings.Þ());
         this.Ì();
      });
      Object var16 = this.A(var25);

      for (int var7 = 0; var7 < 9; var7++) {
         int var26 = var7 % 2;
         int var33 = var6 + 6;
         int var27 = var26 * var33;
         int var8 = var4 + var27;
         int var17 = var49 + 31;
         int var28 = var7 / 2;
         int var29 = var28 * 24;
         int var9 = var17 + var29;
         int var36 = var7 + 1;
         String var37 = Integer.toString(var36);
         boolean var40 = NovaSettings.isRigPaperEditingHost();
         String var41 = NovaSettings.A(var40, var7);
         String var38 = var37 + ": " + var41;
         final int slotIndex = var7;
         Runnable var42 = () -> {
            this.message = this.A(NovaSettings.A(NovaSettings.isRigPaperEditingHost(), slotIndex, "Slot " + (slotIndex + 1)));
            this.Ì();
         };
         NovaClickGui.SettingButton var30 = new NovaClickGui.SettingButton(var8, var9, var6, 20, var38, false, false, var42);
         Object var18 = this.A(var30);
      }

      this.A(var4, var49 + 31 + 120 + 6, var5, () -> {
         TextFieldWidget var1x = this.S;
         this.message = this.A(NovaSettings.A(this.l.getText(), var1x.getText()));
         this.Ì();
      });
   }

   private void Q(int var1, int var2, int var3) {
      int var4 = this.B(var1, var3, this.I(var3));
      int var5 = this.I(var3);
      NovaClickGui.SettingButton var13 = new NovaClickGui.SettingButton(var4, var2, var5, 23, "Active Rig: 50/50", false, false, () -> {});
      Object var6 = this.A(var13);
      NovaClickGui.SettingButton var14;
      int var23 = var2 + 31;
      String var22;
      if (NovaSettings.isRigFiftyWinnerFirst()) {
         var22 = "1st Item";
      } else {
         var22 = "2nd Item";
      }

      var14 = new NovaClickGui.SettingButton(var4, var23, var5, 23, "Winner: " + var22, false, false, () -> {
         this.message = this.A(NovaSettings.ą());
         this.Ì();
      });
      Object var7 = this.A(var14);
      int var24 = var23 + 31;
      NovaClickGui.SettingButton var15 = new NovaClickGui.SettingButton(var4, var24, var5, 23, "50/50: " + NovaSettings.getRigFiftyKey(), false, false, () -> {
         this.message = this.A(NovaSettings.Ĥ());
         this.Ì();
      });
      Object var8 = this.A(var15);
      int var25 = var24 + 31;
      NovaClickGui.SettingButton var16 = new NovaClickGui.SettingButton(
         var4, var25, var5, 23, "Winner: " + NovaSettings.getRigFiftyWinnerKey(), false, false, () -> {
            this.message = this.A(NovaSettings.Í());
            this.Ì();
         }
      );
      Object var9 = this.A(var16);
      int var26 = var25 + 31;
      NovaClickGui.SettingButton var17 = new NovaClickGui.SettingButton(
         var4, var26, var5, 23, "Quick Move: " + NovaSettings.getRigFiftyQuickKey(), false, false, () -> {
            this.message = this.A(NovaSettings.B());
            this.Ì();
         }
      );
      Object var10 = this.A(var17);
      int var27 = var26 + 33;
      TextFieldWidget var20 = new TextFieldWidget(this.textRenderer, var4, var27, var5 - 98, 20, B("1st item"));
      this.H = this.registerWidget((TextFieldWidget)var20);
      this.H.setMaxLength(80);
      this.H.setText(NovaSettings.getRigFiftyFirstItem());
      this.A(this.H);
      NovaClickGui.SettingButton var18 = new NovaClickGui.SettingButton(var4 + var5 - 92, var27, 92, 20, "From Hand", false, false, () -> this.B(this.H));
      Object var11 = this.A(var18);
      int var28 = var27 + 24;
      TextFieldWidget var21 = new TextFieldWidget(this.textRenderer, var4, var28, var5 - 98, 20, B("2nd item"));
      this.e = this.registerWidget((TextFieldWidget)var21);
      this.e.setMaxLength(80);
      this.e.setText(NovaSettings.getRigFiftySecondItem());
      this.A(this.e);
      NovaClickGui.SettingButton var19 = new NovaClickGui.SettingButton(var4 + var5 - 92, var28, 92, 20, "From Hand", false, false, () -> this.B(this.e));
      Object var12 = this.A(var19);
      this.A(var4, var28 + 31, var5, () -> {
         TextFieldWidget var1x = this.e;
         this.message = this.A(NovaSettings.C(this.H.getText(), var1x.getText()));
         this.Ì();
      });
   }

   private void U(int var1, int var2, int var3) {
      int var4 = this.B(var1, var3, this.I(var3));
      int var5 = this.I(var3);
      NovaClickGui.SettingButton var11 = new NovaClickGui.SettingButton(var4, var2, var5, 23, "Active Rig: Russian", false, false, () -> {});
      Object var6 = this.A(var11);
      NovaClickGui.SettingButton var12;
      int var19 = var2 + 31;
      String var18;
      if (NovaSettings.isRigRussianArmed()) {
         var18 = "Armed";
      } else {
         var18 = "Arm Next Spin";
      }

      var12 = new NovaClickGui.SettingButton(var4, var19, var5, 23, var18, false, false, () -> {
         this.message = this.A(NovaSettings.setRigRussianArmed());
         this.Ì();
      });
      Object var7 = this.A(var12);
      int var20 = var19 + 31;
      NovaClickGui.SettingButton var13 = new NovaClickGui.SettingButton(
         var4, var20, var5, 23, "Arm: " + NovaSettings.getRigRussianArmKey(), false, false, () -> {
            this.message = this.A(NovaSettings.è());
            this.Ì();
         }
      );
      Object var8 = this.A(var13);
      int var21 = var20 + 33;
      TextFieldWidget var16 = new TextFieldWidget(this.textRenderer, var4, var21, var5 - 98, 20, B("trigger"));
      this.k = this.registerWidget((TextFieldWidget)var16);
      this.k.setMaxLength(80);
      this.k.setText(NovaSettings.getRigRussianTriggerItem());
      this.A(this.k);
      NovaClickGui.SettingButton var14 = new NovaClickGui.SettingButton(var4 + var5 - 92, var21, 92, 20, "Set Trigger", false, false, () -> this.B(this.k));
      Object var9 = this.A(var14);
      int var22 = var21 + 24;
      TextFieldWidget var17 = new TextFieldWidget(this.textRenderer, var4, var22, var5 - 98, 20, B("normal"));
      this.P = this.registerWidget((TextFieldWidget)var17);
      this.P.setMaxLength(80);
      this.P.setText(NovaSettings.getRigRussianNormalItem());
      this.A(this.P);
      NovaClickGui.SettingButton var15 = new NovaClickGui.SettingButton(var4 + var5 - 92, var22, 92, 20, "Set Normal", false, false, () -> this.B(this.P));
      Object var10 = this.A(var15);
      this.A(var4, var22 + 31, var5, () -> {
         TextFieldWidget var1x = this.P;
         this.message = this.A(NovaSettings.D(this.k.getText(), var1x.getText()));
         this.Ì();
      });
   }

   private void O(int var1, int var2, int var3) {
      int var4 = this.B(var1, var3, this.I(var3));
      int var5 = this.I(var3);
      NovaClickGui.SettingButton var14 = new NovaClickGui.SettingButton(var4, var2, var5, 23, "Active Rig: 45/45/10", false, false, () -> {});
      Object var6 = this.A(var14);
      int var25 = var2 + 31;
      NovaClickGui.SettingButton var15 = new NovaClickGui.SettingButton(var4, var25, var5, 23, "Winner: " + NovaSettings.Ğ(), false, false, () -> {
         this.message = this.A(NovaSettings.ª());
         this.Ì();
      });
      Object var7 = this.A(var15);
      int var26 = var25 + 31;
      NovaClickGui.SettingButton var16 = new NovaClickGui.SettingButton(
         var4, var26, var5, 23, "45/45/10: " + NovaSettings.getRigFortyKey(), false, false, () -> {
            this.message = this.A(NovaSettings.Q());
            this.Ì();
         }
      );
      Object var8 = this.A(var16);
      int var27 = var26 + 31;
      NovaClickGui.SettingButton var17 = new NovaClickGui.SettingButton(
         var4, var27, var5, 23, "Winner: " + NovaSettings.getRigFortyWinnerKey(), false, false, () -> {
            this.message = this.A(NovaSettings.ü());
            this.Ì();
         }
      );
      Object var9 = this.A(var17);
      int var28 = var27 + 31;
      NovaClickGui.SettingButton var18 = new NovaClickGui.SettingButton(
         var4, var28, var5, 23, "Choose Slots", false, false, () -> this.message = "Slot picker is UI-only."
      );
      Object var10 = this.A(var18);
      int var29 = var28 + 33;
      TextFieldWidget var22 = new TextFieldWidget(this.textRenderer, var4, var29, var5, 20, B("1st item"));
      this.recoveredState = this.registerWidget((TextFieldWidget)var22);
      this.recoveredState.setMaxLength(80);
      this.recoveredState.setText(NovaSettings.getRecoveredState());
      this.A(this.recoveredState);
      int var30 = var29 + 24;
      NovaClickGui.SettingButton var19 = new NovaClickGui.SettingButton(
         var4, var30, var5, 20, "Set 1st From Hand", false, false, () -> this.B(this.recoveredState)
      );
      Object var11 = this.A(var19);
      int var31 = var30 + 28;
      TextFieldWidget var23 = new TextFieldWidget(this.textRenderer, var4, var31, var5, 20, B("2nd item"));
      this.µ = this.registerWidget((TextFieldWidget)var23);
      this.µ.setMaxLength(80);
      this.µ.setText(NovaSettings.getRigFortySecondItem());
      this.A(this.µ);
      int var32 = var31 + 24;
      NovaClickGui.SettingButton var20 = new NovaClickGui.SettingButton(var4, var32, var5, 20, "Set 2nd From Hand", false, false, () -> this.B(this.µ));
      Object var12 = this.A(var20);
      int var33 = var32 + 28;
      TextFieldWidget var24 = new TextFieldWidget(this.textRenderer, var4, var33, var5, 20, B("middle item"));
      this.W = this.registerWidget((TextFieldWidget)var24);
      this.W.setMaxLength(80);
      this.W.setText(NovaSettings.getRigFortyMiddleItem());
      this.A(this.W);
      int var34 = var33 + 24;
      NovaClickGui.SettingButton var21 = new NovaClickGui.SettingButton(var4, var34, var5, 20, "Set Middle From Hand", false, false, () -> this.B(this.W));
      Object var13 = this.A(var21);
      this.A(var4, var34 + 31, var5, () -> {
         this.message = this.A(NovaSettings.A(this.recoveredState.getText(), this.µ.getText(), this.W.getText()));
         this.Ì();
      });
   }

   private void H(int var1, int var2, int var3) {
      int var4 = this.B(var1, var3, this.I(var3));
      int var5 = this.I(var3);
      int var6 = (var5 - 6) / 2;
      NovaClickGui.SettingButton var17 = new NovaClickGui.SettingButton(var4, var2, var5, 23, "Active Rig: Black jack", false, false, () -> {});
      Object var10 = this.A(var17);
      int var34 = var2 + 31;
      NovaClickGui.SettingButton var18 = new NovaClickGui.SettingButton(
         var4, var34, var5, 23, "Import Hotbar Maps (" + NovaSettings.getRigBlackjackImportedCount() + "/10)", false, false, () -> {
            this.message = this.A(NovaSettings.Ĭ());
            this.Ì();
         }
      );
      Object var11 = this.A(var18);
      int var35 = var34 + 31;
      NovaClickGui.SettingButton var19 = new NovaClickGui.SettingButton(
         var4, var35, var5, 23, "Clear Pending Force (" + NovaSettings.getRigBlackjackPendingForce() + ")", false, false, () -> {
            this.message = this.A(NovaSettings.setRigBlackjackPendingForce());
            this.Ì();
         }
      );
      Object var12 = this.A(var19);
      int var36 = var35 + 31;
      NovaClickGui.SettingButton var20 = new NovaClickGui.SettingButton(
         var4, var36, var5, 23, "Black jack: " + NovaSettings.getRigBlackjackKey(), false, false, () -> {
            this.message = this.A(NovaSettings.n());
            this.Ì();
         }
      );
      Object var13 = this.A(var20);
      int var37 = var36 + 31;
      NovaClickGui.SettingButton var21 = new NovaClickGui.SettingButton(
         var4, var37, var5, 23, "Clear Force: " + NovaSettings.getRigBlackjackClearKey(), false, false, () -> {
            this.message = this.A(NovaSettings.č());
            this.Ì();
         }
      );
      Object var14 = this.A(var21);
      int var38 = var37 + 35;

      for (int var7 = 0; var7 < 10; var7++) {
         int var23 = var7 % 2;
         int var28 = var6 + 6;
         int var24 = var23 * var28;
         int var8 = var4 + var24;
         int var25 = var7 / 2;
         int var26 = var25 * 24;
         int var9 = var38 + var26;
         int var29 = var7 + 1;
         String var30 = Integer.toString(var29);
         String var32 = NovaSettings.D(var7);
         String var31 = var30 + ": " + var32;
         final int slotIndex = var7;
         Runnable var33 = () -> {
            this.message = this.A(NovaSettings.C(slotIndex));
            this.Ì();
         };
         NovaClickGui.SettingButton var27 = new NovaClickGui.SettingButton(var8, var9, var6, 20, var31, false, false, var33);
         Object var16 = this.A(var27);
      }

      NovaClickGui.SettingButton var22 = new NovaClickGui.SettingButton(var4, var38 + 120 + 6, var5, 20, "Reset Black jack Force Keys", false, false, () -> {
         this.message = this.A(NovaSettings.Å());
         this.Ì();
      });
      Object var15 = this.A(var22);
      this.M(var4, var38 + 120 + 32, var5);
   }

   private void F(int var1, int var2, int var3) {
      int var4 = this.B(var1, var3, this.I(var3));
      int var5 = this.I(var3);
      BlackjackRig var6 = BlackjackRig.R();
      FortyFiveRig var7 = FortyFiveRig.E();
      NovaClickGui.SettingButton var11 = new NovaClickGui.SettingButton(var4, var2, var5, 23, "Active Rig: Baccarat", false, false, () -> {});
      Object var8 = this.A(var11);
      int var14 = var2 + 31;
      NovaClickGui.SettingButton var12 = new NovaClickGui.SettingButton(
         var4, var14, var5, 23, "Import Hotbar Maps (" + var6.B(true) + "/9)", false, false, () -> {
            this.message = this.A(this.l());
            this.Ì();
         }
      );
      Object var9 = this.A(var12);
      int var15 = var14 + 31;
      NovaClickGui.SettingButton var13 = new NovaClickGui.SettingButton(var4, var15, var5, 23, "Clear Pending Force (" + var7.F() + ")", false, false, () -> {
         var7.C();
         this.message = "Baccarat pending force cleared.";
         this.Ì();
      });
      Object var10 = this.A(var13);
      this.M(var4, var15 + 31, var5);
   }

   private String l() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         int[] var2 = new int[]{1, 3, 4, 5, 6, 7, 8, 9, 10};
         BlackjackRig var3 = BlackjackRig.R();
         int var4 = 0;

         for (int var5 = 0; var5 < var2.length; var5++) {
            ClientPlayerEntity var7 = var1.player;
            PlayerInventory var8 = var7.getInventory();
            ItemStack var6 = var8.getStack(var5);
            MapIdComponent var12;
            if (var6 == null) {
               var12 = null;
            } else {
               ComponentMap var10 = var6.getComponents();
               ComponentType var16 = DataComponentTypes.MAP_ID;
               Object var11 = var10.get(var16);
               var12 = (MapIdComponent)var11;
            }

            if (var6 != null) {
               Item var14 = Items.FILLED_MAP;
               boolean var9 = var6.isOf(var14);
               if (var9 && var12 != null) {
                  int var15 = var2[var5];
                  var3.A(var15, var12, true);
                  var4++;
               }
            }
         }

         if (var4 > 0) {
            CasinoRiggerClient.getInstance().þ();
         }

         String var13;
         if (var4 > 0) {
            var13 = "Imported " + var4 + " Baccarat maps.";
         } else {
            var13 = "No filled maps found in the hotbar.";
         }

         return var13;
      } else {
         return "Join a world before importing Baccarat maps.";
      }
   }

   private NovaClickGui.RiggingTab Ù() {
      String var1 = NovaSettings.getRiggingUiSection();
      if (var1 != null && !var1.isBlank()) {
         try {
            return NovaClickGui.RiggingTab.valueOf(var1.trim().toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var4) {
            return NovaClickGui.RiggingTab.SETTINGS;
         }
      } else {
         return NovaClickGui.RiggingTab.SETTINGS;
      }
   }

   private void Ė() {
      NovaSettings.A(this.Ê.name());
   }

   private String A(NovaSettings.RigMode var1) {
      String var2 = var1.A();
      return RoundedRectangleRenderer.A(var1) ? var2 + " (Active)" : var2;
   }

   private int I(int var1) {
      return Math.min(Math.max(180, var1 - 36), 250);
   }

   private int B(int var1, int var2, int var3) {
      return var1 + Math.max(0, (var2 - var3) / 2);
   }

   private void M(int var1, int var2, int var3) {
      this.A(var1, var2, var3, () -> {
         this.message = "Saved.";
         this.Ì();
      });
   }

   private void A(int var1, int var2, int var3, Runnable var4) {
      NovaClickGui.SettingButton var5 = new NovaClickGui.SettingButton(var1, var2, Math.min(120, var3), 22, "Done", false, false, var4);
      Object var6 = this.A(var5);
   }

   private TextFieldWidget A(int var1, int var2, int var3, String var4, String var5) {
      TextFieldWidget var6 = new TextFieldWidget(this.textRenderer, var1, var2 + 5, var3, 14, B(var5));
      Object var7 = this.registerWidget((TextFieldWidget)var6);
      ((TextFieldWidget)var7).setMaxLength(48);
      ((TextFieldWidget)var7).setText(var4);
      this.registerWidget((TextFieldWidget)var7);
      return (TextFieldWidget)var7;
   }

   private void W(int var1, int var2, int var3) {
      Object var4 = this.A(this.A(var1 + var3 - 76, var2 + 8, 66, "toggle", NovaSettings.p(), () -> {
         this.message = this.A(NovaSettings.h());
         this.Ì();
      }));
      Object var5 = this.A(this.A(var1 + var3 - 76, var2 + 39, 66, "toggle", NovaSettings.ğ(), () -> {
         this.message = this.A(NovaSettings.Į());
         this.Ì();
      }));
      Object var6 = this.A(this.A(var1 + var3 - 76, var2 + 70, 66, "toggle", NovaSettings.u(), () -> {
         this.message = this.A(NovaSettings.ċ());
         this.Ì();
      }));
      Object var7 = this.A(this.A(var1 + var3 - 76, var2 + 101, 66, "toggle", NovaSettings.ê(), () -> {
         this.message = this.A(NovaSettings.a());
         this.Ì();
      }, () -> this.E(NovaClickGui.Module.FAKE_STATS)));
      Object var8 = this.A(this.A(var1 + var3 - 76, var2 + 132, 66, "toggle", NovaSettings.æ(), () -> {
         this.message = this.A(NovaSettings.Ā());
         this.Ì();
      }, () -> this.E(NovaClickGui.Module.BAL_UPDATER)));
      Object var9 = this.A(this.A(var1 + var3 - 76, var2 + 163, 66, "toggle", NovaSettings.ø(), () -> {
         this.message = this.A(NovaSettings.Ě());
         this.Ì();
      }, () -> this.A(NovaClickGui.LarpingTab.FAKE_MEDIA)));
      Object var10 = this.A(this.A(var1 + var3 - 76, var2 + 194, 66, "toggle", NovaSettings.D(), () -> {
         this.message = this.A(NovaSettings.þ());
         this.Ì();
      }, () -> this.A(NovaClickGui.LarpingTab.FAKE_SKELETON_SPAWNER)));
   }

   private void I(int var1, int var2, int var3) {
      int var4 = Math.min(300, Math.max(220, var3 - 22));
      int var5 = var1 + Math.max(0, (var3 - var4) / 2);
      Object var6 = this.A(this.A(var5 + var4 - 82, var2 + 34, 76, "toggle", OrdersUsernameOverride.C(), () -> {
         this.message = this.A(OrdersUsernameOverride.D());
         this.Ì();
      }));
      TextFieldWidget var11 = new TextFieldWidget(this.textRenderer, var5, var2 + 80, var4, 18, B("Override username"));
      this.Y = this.registerWidget((TextFieldWidget)var11);
      this.Y.setMaxLength(32);
      this.Y.setText(OrdersUsernameOverride.getUsername());
      this.A(this.Y);
      NovaClickGui.SettingButton var9 = new NovaClickGui.SettingButton(var5, var2 + 108, 76, 20, "Apply", false, false, () -> {
         this.message = this.A(OrdersUsernameOverride.A(this.Y.getText()));
         this.Ì();
      });
      Object var7 = this.A(var9);
      NovaClickGui.SettingButton var10 = new NovaClickGui.SettingButton(var5 + 82, var2 + 108, 76, 20, "Clear", false, false, () -> {
         this.message = this.A(OrdersUsernameOverride.B());
         this.Ì();
      });
      Object var8 = this.A(var10);
   }

   private int R(int var1, int var2, int var3) {
      return (var1 - 20 - 6 * (var2 - 1)) / var2 * var3 + 6 * (var3 - 1);
   }

   private int A(int var1, int var2, int var3, int var4) {
      return var1 + 10 + var4 * ((var2 - 20 - 6 * (var3 - 1)) / var3 + 6);
   }

   private void L(int var1, int var2, int var3) {
      this.h = null;
      this.y = null;
      this.o = null;
      this.¤ = null;
      this.v = null;
      this.ª = null;
      this.A = null;
      this.s = null;
      this.j = null;
      this.J = null;
      this.K = null;
      int var7 = 0;

      while (true) {
         NovaClickGui.AutoBuildTab[] var12 = Á;
         if (var7 >= var12.length) {
            switch (µ()[this.I.ordinal()]) {
               case 1:
                  this.N(var1, var2, var3);
                  break;
               case 2:
                  this.C(var1, var2, var3);
                  break;
               case 3:
                  this.X(var1, var2, var3);
                  break;
               case 4:
                  this.E(var1, var2, var3);
            }

            return;
         }

         NovaClickGui.AutoBuildTab[] var9 = Á;
         NovaClickGui.AutoBuildTab var10 = var9[var7];
         NovaClickGui.AutoBuildTab var8 = var10;
         NovaClickGui.SettingButton var13;
         NovaClickGui.AutoBuildTab[] var4 = Á;
         int var14 = this.A(var1, var3, var4.length, var7);
         int var15 = var2 + 2;
         NovaClickGui.AutoBuildTab[] var17 = Á;
         int var16 = this.R(var3, var17.length, 1);
         NovaClickGui.AutoBuildTab var18 = var8;
         String var19 = var18.A();
         NovaClickGui.AutoBuildTab var20 = this.I;
         NovaClickGui.AutoBuildTab var5 = var8;
         boolean var21;
         if (var20 == var5) {
            var21 = true;
         } else {
            var21 = false;
         }

         NovaClickGui.AutoBuildTab var6 = var8;
         Runnable var22 = () -> {
            this.I = var6;
            this.m = System.currentTimeMillis();
            this.Ì();
         };
         var13 = new NovaClickGui.SettingButton(var14, var15, var16, 18, var19, var21, false, var22);
         Object var11 = this.A(var13);
         var7++;
      }
   }

   private void N(int var1, int var2, int var3) {
      boolean var4 = AutoBuildController.E();
      boolean var6;
      if (AutoBuildClient.F != null && AutoBuildClient.F.E()) {
         var6 = true;
      } else {
         var6 = false;
      }

      NovaClickGui.SettingButton var5;
      int var21 = this.A(var1, var3, 3, 0);
      int var22 = this.R(var3, 3, 2);
      String var23;
      if (var4) {
         var23 = "Stop Building";
      } else {
         var23 = "Start Building";
      }

      var5 = new NovaClickGui.SettingButton(var21, var2 + 34, var22, 20, var23, var4, false, this::ú);
      boolean var20;
      if (!var4 && !var6) {
         var20 = false;
      } else {
         var20 = true;
      }

      var5.active = var20;
      Object var7 = this.A(var5);
      NovaClickGui.SettingButton var14 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 2), var2 + 34, this.R(var3, 3, 1), 20, "Preview", false, LitematicaPreview.A(), this::z
      );
      Object var8 = this.A(var14);
      NovaClickGui.SettingButton var15 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 0), var2 + 60, this.R(var3, 3, 1), 20, "Origin: Player", false, false, () -> {
            BlockSelection.B();
            this.message = "Origin set to your position.";
            this.Ì();
         }
      );
      Object var9 = this.A(var15);
      NovaClickGui.SettingButton var16 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 1), var2 + 60, this.R(var3, 3, 1), 20, "Origin: Looking", false, false, () -> {
            BlockSelection.A();
            this.message = "Origin set to the block you are looking at.";
            this.Ì();
         }
      );
      Object var10 = this.A(var16);
      NovaClickGui.SettingButton var17 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 2), var2 + 60, this.R(var3, 3, 1), 20, "Stop All", false, false, () -> {
            this.message = this.e();
            this.Ì();
         }
      );
      Object var11 = this.A(var17);
      NovaClickGui.SettingButton var18 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 0), var2 + 86, this.R(var3, 3, 2), 20, "Human Pace", false, AutoBuildController.Q(), () -> {
            boolean var1x;
            if (AutoBuildController.Q()) {
               var1x = false;
            } else {
               var1x = true;
            }

            AutoBuildController.C(var1x);
            if (AutoBuildClient.D != null) {
               AutoBuildClient.D.Q = var1x;
               AutoBuildClient.D.B();
            }

            String var2x;
            if (var1x) {
               var2x = "Building at the recorded human cadence.";
            } else {
               var2x = "Building as fast as placements verify.";
            }

            this.message = var2x;
            this.Ì();
         }
      );
      Object var12 = this.A(var18);
      NovaClickGui.SettingButton var19 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 2), var2 + 86, this.R(var3, 3, 1), 20, "MapArt Mode", false, MaterialPalette.H(), this::T
      );
      Object var13 = this.A(var19);
   }

   private void T() {
      if (AutoBuildController.E()) {
         this.message = "Stop AutoBuild before changing MapArt Mode.";
      } else {
         boolean var1;
         if (MaterialPalette.H()) {
            var1 = false;
         } else {
            var1 = true;
         }

         MaterialPalette.A(var1);
         if (AutoBuildClient.D != null) {
            AutoBuildClient.D.T = var1;
            AutoBuildClient.D.B();
         }

         MaterialPalette var2;
         if (AutoBuildClient.F == null) {
            var2 = null;
         } else {
            var2 = AutoBuildClient.F.D;
         }

         if (var2 != null) {
            var2.L();
         }

         LitematicaPreview.A(var2);
         AutoBuildController.A(var2);
         String var3;
         if (var1) {
            var3 = "MapArt Mode ON. Cobblestone, black carpet, and black wool are excluded.";
         } else {
            var3 = "MapArt Mode OFF. Every schematic block is required.";
         }

         this.message = var3;
         this.Ì();
      }
   }

   private void C(int var1, int var2, int var3) {
      NovaClickGui.SettingButton var4 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 0), var2 + 34, this.R(var3, 3, 1), 20, "Previous", false, false, () -> {
            if (AutoBuildClient.F != null) {
               AutoBuildClient.F.C();
            }

            this.Ì();
         }
      );
      Object var5 = this.A(var4);
      NovaClickGui.SettingButton var10 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 1), var2 + 34, this.R(var3, 3, 1), 20, "Next", false, false, () -> {
            if (AutoBuildClient.F != null) {
               AutoBuildClient.F.D();
            }

            this.Ì();
         }
      );
      Object var6 = this.A(var10);
      NovaClickGui.SettingButton var11 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 2), var2 + 34, this.R(var3, 3, 1), 20, "Refresh", false, false, () -> {
            if (AutoBuildClient.F != null) {
               AutoBuildClient.F.B();
            }

            this.Ì();
         }
      );
      Object var7 = this.A(var11);
      NovaClickGui.SettingButton var12 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 0), var2 + 86, this.R(var3, 3, 3), 20, "Open Schematics Folder", false, false, this::d
      );
      Object var8 = this.A(var12);
      int var14 = this.A(var1, var3, 3, 0);
      int var15 = this.R(var3, 3, 2);
      String var16;
      if (AutoBuildClient.D == null) {
         var16 = null;
      } else {
         var16 = AutoBuildClient.D.R;
      }

      this.h = this.A(var14, var2 + 132, var15, "config/autobuild/schematics", var16, 180, null);
      NovaClickGui.SettingButton var13 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 2), var2 + 131, this.R(var3, 3, 1), 20, "Apply", false, false, this::ë
      );
      Object var9 = this.A(var13);
   }

   private void X(int var1, int var2, int var3) {
      NovaClickGui.SettingButton var4;
      int var15 = this.A(var1, var3, 2, 0);
      int var17 = this.R(var3, 2, 1);
      boolean var22;
      if (AuctionBuyController.A() && !AuctionBuyController.C()) {
         var22 = true;
      } else {
         var22 = false;
      }

      var4 = new NovaClickGui.SettingButton(var15, var2 + 34, var17, 20, "Buy Needed", false, var22, () -> {
         this.r();
         if (AutoBuildClient.F != null) {
            AuctionBuyController.B(AutoBuildClient.F.D);
         }

         this.Ì();
      });
      Object var6 = this.A(var4);
      NovaClickGui.SettingButton var11;
      int var16 = this.A(var1, var3, 2, 1);
      int var18 = this.R(var3, 2, 1);
      boolean var21;
      if (AuctionBuyController.A() && AuctionBuyController.C()) {
         var21 = true;
      } else {
         var21 = false;
      }

      var11 = new NovaClickGui.SettingButton(var16, var2 + 34, var18, 20, "Auto Restock", false, var21, () -> {
         this.r();
         if (AutoBuildClient.F != null) {
            AuctionBuyController.A(AutoBuildClient.F.D);
         }

         this.Ì();
      });
      Object var7 = this.A(var11);
      NovaClickGui.SettingButton var12 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 2, 0), var2 + 60, this.R(var3, 2, 1), 20, "Materials", false, false, this::H
      );
      Object var8 = this.A(var12);
      NovaClickGui.SettingButton var13 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 2, 1), var2 + 60, this.R(var3, 2, 1), 20, "Refresh Prices", false, PriceCollectionController.B(), () -> {
            if (AutoBuildClient.F != null) {
               PriceCollectionController.B(AutoBuildClient.F.D);
            }

            this.Ì();
         }
      );
      Object var9 = this.A(var13);
      int var5 = var1 + var3 / 2;
      long var19;
      if (AutoBuildClient.D == null) {
         var19 = 50000000L;
      } else {
         var19 = AutoBuildClient.D.B;
      }

      this.s = this.A(var5 - 104, var2 + 112, 138, "Max price (50m)", this.A(var19), 14, "[0-9kKmMbB.]{0,14}");
      this.s.setCentered(true);
      NovaClickGui.SettingButton var14 = new NovaClickGui.SettingButton(var5 + 42, var2 + 111, 62, 20, "Apply", false, false, this::L);
      Object var10 = this.A(var14);
   }

   private void E(int var1, int var2, int var3) {
      boolean var4 = AutoMineController.C();
      int var12 = this.A(var1, var3, 4, 0);
      int var15 = this.R(var3, 4, 1);
      int var22;
      if (AutoBuildClient.D == null) {
         var22 = 3;
      } else {
         var22 = Math.max(1, AutoBuildClient.D.G);
      }

      this.K = this.A(var12, var2 + 48, var15, "Length", String.valueOf(var22), 2, "[0-9]{0,2}");
      int var13 = this.A(var1, var3, 4, 1);
      int var16 = this.R(var3, 4, 1);
      int var20;
      if (AutoBuildClient.D == null) {
         var20 = 3;
      } else {
         var20 = Math.max(1, AutoBuildClient.D.Z);
      }

      this.J = this.A(var13, var2 + 48, var16, "Height", String.valueOf(var20), 2, "[0-9]{0,2}");
      int var14 = this.A(var1, var3, 4, 2);
      int var17 = this.R(var3, 4, 1);
      int var21;
      if (AutoBuildClient.D == null) {
         var21 = 5;
      } else {
         var21 = Math.max(1, AutoBuildClient.D.Y);
      }

      this.j = this.A(var14, var2 + 48, var17, "width", String.valueOf(var21), 2, "[0-9]{0,2}");
      this.K.setCentered(true);
      this.J.setCentered(true);
      this.j.setCentered(true);
      NovaClickGui.SettingButton var5 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 4, 3), var2 + 47, this.R(var3, 4, 1), 20, AutoMineController.D(), false, false, () -> {
            AutoMineController.L();
            if (AutoBuildClient.D != null) {
               AutoBuildClient.D.P = AutoMineController.N().name();
               AutoBuildClient.D.B();
            }

            this.Ì();
         }
      );
      boolean var9;
      if (var4) {
         var9 = false;
      } else {
         var9 = true;
      }

      var5.active = var9;
      Object var6 = this.A(var5);
      NovaClickGui.SettingButton var10;
      int var18 = this.A(var1, var3, 3, 0);
      int var19 = this.R(var3, 3, 2);
      String var23;
      if (var4) {
         var23 = "Stop Mine";
      } else {
         var23 = "Start Mine";
      }

      var10 = new NovaClickGui.SettingButton(var18, var2 + 88, var19, 20, var23, var4, false, this::ÿ);
      Object var7 = this.A(var10);
      NovaClickGui.SettingButton var11 = new NovaClickGui.SettingButton(
         this.A(var1, var3, 3, 2), var2 + 88, this.R(var3, 3, 1), 20, "Mine Box", false, PreviewBounds.A(), this::í
      );
      Object var8 = this.A(var11);
   }

   private TextFieldWidget A(int var1, int var2, int var3, String var4, String var5, int var6, String var7) {
      TextFieldWidget var8 = new TextFieldWidget(this.textRenderer, var1, var2 + 5, Math.max(24, var3), 18, B(var4));
      Object var9 = this.registerWidget((TextFieldWidget)var8);
      ((TextFieldWidget)var9).setMaxLength(var6);
      if (var5 == null) {
         var5 = "";
      }

      ((TextFieldWidget)var9).setText(var5);
      if (var7 != null) {
         ((TextFieldWidget)var9).setTextPredicate(var1x -> var1x.matches(var7));
      }

      this.registerWidget((TextFieldWidget)var9);
      return (TextFieldWidget)var9;
   }

   private void ú() {
      if (AutoBuildController.E()) {
         AutoBuildController.f();
         this.message = "AutoBuild stopped.";
         this.Ì();
      } else if (AutoBuildClient.F == null) {
         this.message = "AutoBuild is still initialising.";
      } else {
         if (AutoMineController.C()) {
            AutoMineController.A();
         }

         BlockPos var1 = LitematicaPreview.C();
         if (var1 == null) {
            var1 = BlockSelection.E();
         }

         this.message = this.A(AutoBuildController.A(AutoBuildClient.F.D, var1));
         if (AutoBuildController.E()) {
            MinecraftClient.getInstance().setScreen(null);
         } else {
            this.Ì();
         }
      }
   }

   private void z() {
      MaterialPalette var1;
      if (AutoBuildClient.F == null) {
         var1 = null;
      } else {
         var1 = AutoBuildClient.F.D;
      }

      if (var1 == null) {
         this.message = "No schematic selected to preview.";
         this.Ì();
      } else {
         this.message = this.A(LitematicaPreview.B(var1, BlockSelection.E()));
         this.Ì();
      }
   }

   private void ÿ() {
      if (AutoMineController.C()) {
         AutoMineController.A();
         this.message = "Auto-mine stopped.";
         this.Ì();
      } else {
         int var1 = this.A(this.j, 5);
         int var2 = this.A(this.J, 3);
         int var3 = this.A(this.K, 3);
         if (AutoBuildClient.D != null) {
            AutoBuildClient.D.Y = var1;
            AutoBuildClient.D.Z = var2;
            AutoBuildClient.D.G = var3;
            AutoBuildClient.D.P = AutoMineController.N().name();
            AutoBuildClient.D.B();
         }

         if (BaritoneBridge.A()) {
            String var4 = BaritoneBridge.D();
         }

         this.message = this.A(AutoMineController.B(var1, var2, var3));
         if (AutoMineController.C()) {
            MinecraftClient.getInstance().setScreen(null);
         } else {
            this.Ì();
         }
      }
   }

   private void í() {
      this.message = this.A(AutoMineController.C(this.A(this.j, 5), this.A(this.J, 3), this.A(this.K, 3)));
      this.Ì();
   }

   private String e() {
      StringBuilder var1 = new StringBuilder();
      if (AutoBuildController.E()) {
         AutoBuildController.f();
         StringBuilder var2 = var1.append("AutoBuild stopped. ");
      }

      if (AutoMineController.C()) {
         AutoMineController.A();
         StringBuilder var3 = var1.append("Auto-mine stopped. ");
      }

      if (AuctionBuyController.A()) {
         AuctionBuyController.B();
         StringBuilder var4 = var1.append("Buying stopped. ");
      }

      if (PriceCollectionController.B()) {
         PriceCollectionController.A();
         StringBuilder var5 = var1.append("Price collection stopped. ");
      }

      try {
         if (BaritoneBridge.A()) {
            String var6 = BaritoneBridge.D();
         }
      } catch (Throwable var9) {
      }

      String var8;
      if (var1.length() == 0) {
         var8 = "Nothing was running.";
      } else {
         var8 = var1.toString().trim();
      }

      return var8;
   }

   private int A(TextFieldWidget var1, int var2) {
      if (var1 == null) {
         return var2;
      }

      int var5;
      label31: {
         try {
            int var3 = Integer.parseInt(var1.getText().trim());
            if (var3 > 0) {
               var5 = var3;
               break label31;
            }
         } catch (NumberFormatException var8) {
            return var2;
         }

         try {
            var5 = var2;
         } catch (NumberFormatException var7) {
            return var2;
         }
      }

      try {
         return var5;
      } catch (NumberFormatException var6) {
         return var2;
      }
   }

   private int B(TextFieldWidget var1, int var2) {
      if (var1 == null) {
         return var2;
      }

      int var5;
      label32: {
         try {
            int var3 = Integer.parseInt(var1.getText().trim());
            if (var3 >= 0) {
               var5 = var3;
               break label32;
            }
         } catch (NumberFormatException var8) {
            return var2;
         }

         try {
            var5 = var2;
         } catch (NumberFormatException var7) {
            return var2;
         }
      }

      try {
         return var5;
      } catch (NumberFormatException var6) {
         return var2;
      }
   }

   private long A(TextFieldWidget var1, long var2) {
      if (var1 == null) {
         return var2;
      }

      Locale var4 = Locale.ROOT;
      String var5 = var1.getText().trim().toLowerCase(var4);
      if (var5.isEmpty()) {
         return var2;
      }

      double var6;
      label101: {
         char var8;
         try {
            var6 = 1.0;
            var8 = var5.charAt(var5.length() - 1);
            if (var8 != 'k' && var8 != 'm' && var8 != 'b') {
               break label101;
            }
         } catch (NumberFormatException var23) {
            return var2;
         }

         double var12;
         label98: {
            try {
               var5 = var5.substring(0, var5.length() - 1);
               if (var8 == 'k') {
                  var12 = 1000.0;
                  break label98;
               }
            } catch (NumberFormatException var22) {
               return var2;
            }

            try {
               if (var8 == 'm') {
                  var12 = 1000000.0;
                  break label98;
               }
            } catch (NumberFormatException var21) {
               return var2;
            }

            try {
               var12 = 1.0E9;
            } catch (NumberFormatException var19) {
               return var2;
            }
         }

         try {
            var6 = var12;
         } catch (NumberFormatException var18) {
            return var2;
         }
      }

      long var14;
      label102: {
         try {
            double var9 = Double.parseDouble(var5) * var6;
            if (var9 > 0.0 && var9 <= 9.223372E18F) {
               var14 = (long)var9;
               break label102;
            }
         } catch (NumberFormatException var20) {
            return var2;
         }

         try {
            var14 = var2;
         } catch (NumberFormatException var17) {
            return var2;
         }
      }

      try {
         return var14;
      } catch (NumberFormatException var16) {
         return var2;
      }
   }

   private String A(long var1) {
      if (var1 >= 1000000000L && var1 % 1000000000L == 0L) {
         return var1 / 1000000000L + "b";
      } else if (var1 >= 1000000L && var1 % 1000000L == 0L) {
         return var1 / 1000000L + "m";
      } else {
         return var1 >= 1000L && var1 % 1000L == 0L ? var1 / 1000L + "k" : Long.toString(var1);
      }
   }

   private void ë() {
      if (AutoBuildClient.D != null && this.h != null) {
         String var1 = this.h.getText().trim();
         if (var1.isEmpty()) {
            this.message = "Enter a schematics folder.";
         } else {
            AutoBuildClient.D.R = var1;
            AutoBuildClient.D.B();
            SchematicLibrary var2 = new SchematicLibrary(var1);
            AutoBuildClient.F = var2;
            AutoBuildClient.F.B();
            this.message = this.Ã();
            this.Ì();
         }
      }
   }

   private void L() {
      if (AutoBuildClient.D != null) {
         this.r();
         this.message = "Max buy price saved: " + this.A(AutoBuildClient.D.B);
         this.Ì();
      }
   }

   private void r() {
      if (AutoBuildClient.D != null) {
         AutoBuildClient.D.B = this.A(this.s, AutoBuildClient.D.B);
         AutoBuildClient.D.B();
      }
   }

   private void d() {
      try {
         if (AutoBuildClient.F == null) {
            this.message = "AutoBuild is still initialising.";
            return;
         }

         Path var2 = Files.createDirectories(AutoBuildClient.F.C);
         Util.getOperatingSystem().open(AutoBuildClient.F.C);
         this.message = "Opened the schematics folder.";
      } catch (Exception var3) {
         this.message = "Could not open folder: " + var3;
      }
   }

   private void H() {
      MaterialPalette var1;
      if (AutoBuildClient.F == null) {
         var1 = null;
      } else {
         var1 = AutoBuildClient.F.D;
      }

      if (var1 == null) {
         this.message = "No schematic selected.";
         this.Ì();
      } else {
         MinecraftClient var2 = MinecraftClient.getInstance();
         SchematicMaterialsScreen var3 = new SchematicMaterialsScreen(this, var1);
         var2.setScreen(var3);
      }
   }

   private void ė() {
      MaterialPalette var2;
      if (AutoBuildClient.F == null) {
         var2 = null;
      } else {
         var2 = AutoBuildClient.F.D;
      }

      if (var2 == null) {
         this.message = "No schematic selected.";
         this.Ì();
      } else {
         this.message = "Fetching prices from donut.auction...";
         Thread var1 = new Thread(() -> {
            if (!DonutAuctionPrices.E()) {
               boolean var3 = DonutAuctionPrices.G();
            }

            CurrencyFormatter.MaterialCostSummary var2x = CurrencyFormatter.estimateMaterialCosts(var2);
            MinecraftClient.getInstance().execute(() -> {
               String var2xx;
               if (var2x.unpricedMaterialCount > 0) {
                  String var3x;
                  if (var2x.unpricedMaterialCount == 1) {
                     var3x = "";
                  } else {
                     var3x = "s";
                  }

                  var2xx = "Missing prices for " + var2x.unpricedMaterialCount + " material" + var3x + ". Use Scan AH Prices first.";
               } else {
                  var2xx = "Estimated cost: " + CurrencyFormatter.formatCurrency(var2x.totalCost);
               }

               this.message = var2xx;
            });
         }, "Nova-AutoBuild-Cost");
         var1.start();
      }
   }

   private String Ã() {
      if (AutoBuildClient.F == null) {
         return "AutoBuild is still initialising.";
      }

      MaterialPalette var1 = AutoBuildClient.F.D;
      String var2;
      if (AutoBuildClient.F.D == null) {
         var2 = AutoBuildClient.F.A();
      } else {
         var2 = var1.B;
      }

      return var2;
   }

   private String ĉ() {
      String var1;
      if (BlockSelection.B && BlockSelection.A != null) {
         var1 = BlockSelection.A.toShortString();
      } else {
         var1 = "unset (uses player position)";
      }

      return var1;
   }

   private String ċ() {
      if (AutoBuildController.E()) {
         String var1 = AutoBuildController.W();
         if (var1 != null) {
            return "Waiting for " + var1;
         }

         int var2 = AutoBuildController.c();
         String var3 = AutoBuildController.L() + " / " + var2 + "  ·  layer " + (AutoBuildController.R() + 1) + " of " + Math.max(1, AutoBuildController.g());
         String var4;
         if (AutoBuildController.a() > 200) {
            var4 = "Recovering  ·  " + var3;
         } else {
            var4 = "Building  ·  " + var3;
         }

         return var4;
      } else {
         return BlockSelection.B && BlockSelection.A != null ? "Origin  " + BlockSelection.A.toShortString() : null;
      }
   }

   private void J(int var1, int var2, int var3) {
      NovaClickGui.SettingButton var5 = new NovaClickGui.SettingButton(
         var1 + var3 - 82, var2 + 11, 70, 20, "Blur", false, NovaSettings.isProfileBlurEnabled(), () -> {
            this.message = this.A(NovaSettings.ė());
            this.Ì();
         }
      );
      Object var4 = this.A(var5);
   }

   private void C(int var1, int var2) {
      int var3 = this.frame()[2];
      ThemeControlsBridge.A(this, var1, var2, var3 - 144 - 28);
   }

   private void selectTheme(int var1) {
      int var2 = Math.floorMod(var1, NovaTheme.E());
      if (NovaSettings.getThemeIndex2() != var2) {
         this.m = System.currentTimeMillis();
      }

      this.message = this.A(NovaSettings.B(var2));

      try {
         CasinoRiggerClient var3 = CasinoRiggerClient.getInstance();
         if (var3 != null && var3.á() != var2) {
            var3.G(var2);
         }
      } catch (Throwable var5) {
      }

      this.Ì();
   }

   private String A(String var1) {
      if (var1 == null || var1.isBlank()) {
         return "Ready.";
      } else {
         return var1.startsWith("Locked in:") ? "Saved." : var1.replace(" -> ", " to ");
      }
   }

   private void A(TextFieldWidget var1) {
      var1.setDrawsBackground(false);
      var1.setTextShadow(false);
      var1.setEditableColor(0xFF000000 | NovaTheme.D().P);
      var1.setUneditableColor(0xFF000000 | NovaTheme.D().G);
      var1.addFormatter((var0, var1x) -> B(var0).asOrderedText());
   }

   private NovaClickGui.SettingButton A(int var1, int var2, int var3, String var4, boolean var5, Runnable var6) {
      return this.A(var1, var2, var3, var4, var5, var6, null);
   }

   private NovaClickGui.SettingButton A(int var1, int var2, int var3, String var4, boolean var5, Runnable var6, Runnable var7) {
      NovaClickGui.SettingButton var8;
      String var9;
      if (var5) {
         var9 = "ON";
      } else {
         var9 = "OFF";
      }

      var8 = new NovaClickGui.SettingButton(var1, var2, var3, 20, var4 + " " + var9, false, var5, var6, var7);
      return var8;
   }

   private void B(TextFieldWidget var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player == null) {
         this.message = "Join a world first.";
      } else {
         ItemStack var3 = var2.player.getMainHandStack();
         if (var3.isEmpty()) {
            this.message = "Hold an item first.";
         } else {
            Identifier var4 = Registries.ITEM.getId(var3.getItem());
            var1.setText(var4.toString());
            this.message = "Imported " + var4 + ".";
         }
      }
   }

   private void ª() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.worldRenderer != null) {
         var1.worldRenderer.reload();
      }
   }

   private void V() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.inGameHud != null) {
         String var3;
         if (NovaSettings.l().startsWith("$")) {
            var3 = NovaSettings.l();
         } else {
            var3 = "$" + NovaSettings.l();
         }

         MutableText var2 = Text.empty().append(B("You have ")).append(B(var3 + ".").withColor(5046092));
         var1.inGameHud.getChatHud().addMessage(var2);
         NovaHud.A(var3);
      }
   }

   public boolean keyPressed(KeyInput var1) {
      boolean var6;
      if ((var1.modifiers() & 2) != 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      boolean var5;
      if ((var1.modifiers() & 1) != 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var6 && var1.key() == 70 && this.searchBox != null) {
         this.searchBox.setFocused(true);
         this.setFocused(this.searchBox);
         return true;
      }

      if (var6 && var1.key() == 83) {
         if (!this.Q()) {
            this.message = "Nothing to save here.";
         }

         this.Ì();
         return true;
      } else {
         int var2 = var1.key();
         if (!this.Ċ() || var2 != 258 && var2 != 268 && var2 != 269 && var2 != 263 && var2 != 262 && var2 != 266 && var2 != 267) {
            if (var1.key() == 258) {
               byte var10;
               if (var5) {
                  var10 = -1;
               } else {
                  var10 = 1;
               }

               this.G(var10);
               return true;
            } else {
               if (var1.key() == 268) {
                  this.n();
                  return true;
               }

               if (var1.key() == 269) {
                  this.¢();
                  return true;
               }

               if (this.searchBox == null || !this.searchBox.isFocused() || var1.key() != 257 && var1.key() != 335) {
                  if (this.selectedModule != NovaClickGui.Module.LARPING || var1.key() != 263 && var1.key() != 262) {
                     if (this.selectedModule != NovaClickGui.Module.RIGGING || var1.key() != 263 && var1.key() != 262) {
                        if (var1.key() == 266 || var1.key() == 267) {
                           byte var7;
                           if (var1.key() == 267) {
                              var7 = 1;
                           } else {
                              var7 = -1;
                           }

                           if (this.selectedModule == NovaClickGui.Module.FAKE_LOOTDROP) {
                              int var4 = this.B(NovaSettings.d());
                              if (var4 > 0) {
                                 this.Î = Math.max(0, Math.min(var4, this.Î + var7 * 4));
                                 this.Ì();
                                 return true;
                              }
                           } else if (this.selectedModule == NovaClickGui.Module.RIGGING) {
                              int var3 = this.Ĕ();
                              if (var3 > 0) {
                                 this.X = Math.max(0, Math.min(var3, this.X + var7 * 48));
                                 this.Ì();
                                 return true;
                              }
                           }
                        }

                        return super.keyPressed(var1);
                     } else {
                        byte var9;
                        if (var1.key() == 262) {
                           var9 = 1;
                        } else {
                           var9 = -1;
                        }

                        this.C(var9);
                        return true;
                     }
                  } else {
                     byte var8;
                     if (var1.key() == 262) {
                        var8 = 1;
                     } else {
                        var8 = -1;
                     }

                     this.D(var8);
                     return true;
                  }
               } else {
                  NovaClickGui.Module var11 = this.ö();
                  if (var11 != null) {
                     this.E(var11);
                  }

                  return true;
               }
            }
         } else {
            return super.keyPressed(var1);
         }
      }
   }

   private boolean Ċ() {
      TextFieldWidget[] var3 = new TextFieldWidget[]{
         this.searchBox,
         this.Ã,
         this.x,
         this.Â,
         this.N,
         this.n,
         this.À,
         this.É,
         this.Í,
         this.F,
         this.V,
         this.O,
         this.£,
         this.L,
         this.r,
         this.D,
         this.Ç,
         this.Y,
         this.l,
         this.S,
         this.H,
         this.e,
         this.k,
         this.P,
         this.recoveredState,
         this.µ,
         this.W
      };

      for (int var2 = 0; var2 < var3.length; var2++) {
         TextFieldWidget var4 = var3[var2];
         TextFieldWidget var1 = var4;
         TextFieldWidget var5 = var1;
         if (var5 != null) {
            TextFieldWidget var6 = var1;
            boolean var7 = var6.isFocused();
            if (var7) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean mouseClicked(Click var1, boolean var2) {
      if (var1.button() == 0 && this.A(var1.x(), var1.y())) {
         Util.getOperatingSystem().open("https://trillium.solutions");
         return true;
      }

      if (var1.button() == 0 && this.selectedModule == NovaClickGui.Module.FAKE_LOOTDROP) {
         int[] var3 = this.frame();
         int var4 = var3[0] + 144 + 14;
         int var5 = var3[1] + 72;
         int var6 = var3[2] - 144 - 28;
         double var7 = var1.x();
         double var9 = var1.y();
         List var11 = NovaSettings.ñ();
         int var12 = Math.min(4, var11.size() - this.Î);

         for (int var13 = 0; var13 < var12; var13++) {
            int var16 = var5 + 124;
            int var17 = var16 - 8;
            int var21 = var13 * 18;
            int var18 = var17 + var21;
            int var14 = var18 - 2;
            int var19 = var4 + var6;
            int var15 = var19 - 34;
            if (var7 >= var4 && var7 < var15 && var9 >= var14) {
               int var22 = var14 + 20;
               if (var9 < var22) {
                  Object var20 = var11.get(this.Î + var13);
                  this.b = ((NovaSettings.BlockSwap)var20).component2();
                  this.message = "Set worth for " + ((NovaSettings.BlockSwap)var20).component2().replace("minecraft:", "") + " below.";
                  this.Ì();
                  return true;
               }
            }
         }
      }

      return super.mouseClicked(var1, var2);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      int[] var12 = this.frame();
      int var13 = var12[0];
      int var14 = var12[1];
      if (var7 != 0.0 && var1 >= var13 + 9 && var1 <= var13 + 144 - 9 && var3 >= var14 + 58) {
         int var19 = var12[3];
         if (var3 <= var14 + var19 - 10) {
            byte var15;
            if (var7 < 0.0) {
               var15 = 1;
            } else {
               var15 = -1;
            }

            this.G(var15);
            return true;
         }
      }

      if (this.selectedModule == NovaClickGui.Module.LARPING && var7 != 0.0) {
         int var11 = var14 + 66 + 2;
         if (var1 >= var13 + 144 + 18) {
            int var20 = var12[2];
            if (var1 <= var13 + var20 - 18 && var3 >= var11 && var3 <= var11 + 18) {
               byte var16;
               if (var7 < 0.0) {
                  var16 = 1;
               } else {
                  var16 = -1;
               }

               this.D(var16);
               return true;
            }
         }
      }

      if (this.selectedModule == NovaClickGui.Module.FAKE_LOOTDROP && var7 != 0.0) {
         int var10 = this.B(NovaSettings.d());
         if (var10 > 0) {
            byte var17;
            if (var7 < 0.0) {
               var17 = 1;
            } else {
               var17 = -1;
            }

            this.Î = Math.max(0, Math.min(var10, this.Î + var17));
            this.Ì();
            return true;
         }
      }

      if (this.selectedModule == NovaClickGui.Module.RIGGING && var7 != 0.0) {
         int var9 = this.Ĕ();
         if (var9 > 0) {
            byte var18;
            if (var7 < 0.0) {
               var18 = 12;
            } else {
               var18 = -12;
            }

            this.X = Math.max(0, Math.min(var9, this.X + var18));
            this.Ì();
            return true;
         }
      }

      return super.mouseScrolled(var1, var3, var5, var7);
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      this.Æ = false;
      int[] var5 = this.frame();
      int var6 = var5[0];
      int var7 = var5[1];
      int var8 = var5[2];
      int var9 = var5[3];
      NovaTheme.State var10 = NovaTheme.D();
      int var11 = NovaTheme.A();
      int var12 = this.Ē();
      int var13 = this.Ø();
      int var14 = this.c();
      float var15 = this.£();
      var1.fill(0, 0, this.width, this.height, this.withAlpha(0, Math.max(0, Math.min(255, Math.round(var10.K * this.ä())))));
      this.fillRound(var1, var6 + 2, var7 + 3, var8, var9, 18, this.withAlpha(0, 58));
      this.drawRoundOutline(var1, var6, var7, var8, var9, 16, this.withAlpha(var11, 148), var12, 1);
      this.drawRoundOutline(var1, var6 + 1, var7 + 1, var8 - 2, var9 - 2, 15, this.withAlpha(var10.D, 38), var12, 1);
      this.fillRound(var1, var6 + 1, var7 + 1, 143, var9 - 2, 15, var13);
      var1.fill(var6 + 144 - 10, var7 + 1, var6 + 144, var7 + var9 - 1, var13);
      var1.fill(var6 + 144, var7 + 1, var6 + 144 + 1, var7 + var9 - 1, this.withAlpha(var10.F, 112));
      int var16 = var6 + 144 + 14;
      int var17 = var8 - 144 - 28;
      int var18 = Math.min(240, Math.max(200, var17 - 110));
      int var19 = var16 + Math.max(0, (var17 - var18) / 2);
      var1.enableScissor(var6 + 1, var7 + 1, var6 + var8 - 1, var7 + var9 - 1);

      try {
         this.A(var1, var19, var7 + 9, var18, 22);
         this.A(var1, var6, var7, var8, var11, var4);
         this.A(var1, var16, var7 + 62 + 0, var17, var11, var14, var15);
         this.D(var1, var16, var7 + var9 - 24, var17);
         this.C(var1, var6, var7, var8, var9);
         this.E(var1, var6 + 1, var7 + 1, var8 - 2, var9 - 2);
         this.A(var1);
         super.render(var1, var2, var3, var4);
         this.D(var1, var6, var7, var8, var11);
         this.A(var1, var6, var7);
         this.A(var1, var16, var7 + 62 + 0, var17, var15);
      } catch (Throwable var21) {
         var1.disableScissor();
         throw var21;
      }

      var1.disableScissor();
   }

   private void D(DrawContext var1, int var2, int var3, int var4, int var5) {
      ClickGuiBranding.B(this, var1, var2, var3, var4, var5);
   }

   private void C(DrawContext var1, int var2, int var3, int var4, int var5) {
      ClickGuiBranding.A(this, var1, var2, var3, var4, var5);
   }

   private String formatRemaining(long var1) {
      long var3 = Math.max(0L, var1 / 1000L);
      long var5 = var3 / 31536000L;
      if (var5 >= 1L) {
         String var17;
         if (var5 == 1L) {
            var17 = " year";
         } else {
            var17 = " years";
         }

         return var5 + var17;
      } else {
         long var7 = var3 / 2592000L;
         if (var7 >= 1L) {
            String var18;
            if (var7 == 1L) {
               var18 = " month";
            } else {
               var18 = " months";
            }

            return var7 + var18;
         } else {
            long var9 = var3 / 604800L;
            if (var9 >= 1L) {
               String var19;
               if (var9 == 1L) {
                  var19 = " week";
               } else {
                  var19 = " weeks";
               }

               return var9 + var19;
            } else {
               long var11 = var3 / 86400L;
               if (var11 >= 1L) {
                  String var20;
                  if (var11 == 1L) {
                     var20 = " day";
                  } else {
                     var20 = " days";
                  }

                  return var11 + var20;
               } else {
                  long var13 = var3 / 3600L;
                  if (var13 >= 1L) {
                     String var21;
                     if (var13 == 1L) {
                        var21 = " hour";
                     } else {
                        var21 = " hours";
                     }

                     return var13 + var21;
                  } else {
                     long var15 = var3 / 60L;
                     if (var15 >= 1L) {
                        String var23;
                        if (var15 == 1L) {
                           var23 = " minute";
                        } else {
                           var23 = " minutes";
                        }

                        return var15 + var23;
                     } else {
                        String var22;
                        if (var3 == 1L) {
                           var22 = " second";
                        } else {
                           var22 = " seconds";
                        }

                        return var3 + var22;
                     }
                  }
               }
            }
         }
      }
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, float var6) {
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7, float var8, int var9) {
      int var10 = var2 - 1;
      int var11 = var3 - 1;
      int var12 = var4 + 2;
      int var13 = var6 + 2;
      int var14 = var7 + 2;
      this.A(var1, var8, Math.min(var10, var13), Math.min(var11, var14), Math.max(var10 + var12, var13 + 18), Math.max(var11 + var5, var14 + 18));
      this.fillRound(var1, var10, var11, var12, var5, 7, -535552732);
      this.fillRound(var1, var10 + 1, var11 + 1, var12 - 2, var5 - 2, 6, -1606263443);
      this.A(var1, var10 + 2, var11 + 2, Math.max(8, var12 - 4), Math.max(8, var5 - 4), var9, 5);
      this.drawRoundOutline(var1, var10, var11, var12, var5, 7, this.withAlpha(var9, 44), -1606263443, 1);
      this.fillRound(var1, var13, var14, 18, 18, 7, -485352928);
      this.fillRound(var1, var13 + 1, var14 + 1, 16, 16, 6, -1505863061);
      this.A(var1, var13 + 1, var14 + 1, 16, 16, var9, 11);
      this.drawRoundOutline(var1, var13, var14, 18, 18, 7, this.withAlpha(var9, 58), -1505863061, 1);
   }

   private void A(DrawContext var1, float var2, int var3, int var4, int var5, int var6) {
      var1.enableScissor(var3, var4, var5, var6);

      try {
         this.A(var1, var2);
      } catch (Throwable var8) {
         var1.disableScissor();
         throw var8;
      }

      var1.disableScissor();
   }

   private void A(DrawContext var1, float var2) {
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      if (var4 > 0 && var5 > 0) {
         long var9 = System.currentTimeMillis() / 45L;

         for (byte var8 = 0; var8 < var5; var8 += 2) {
            for (byte var44 = 0; var44 < var4; var44 += 2) {
               int var12 = var2 + var44;
               long var13 = var12 * 1103515245L;
               int var27 = var3 + var8;
               long var28 = var27 * 12345L;
               long var15 = var13 + var28;
               long var17 = var15 + var9;
               long var30 = var7 * 3271L;
               long var19 = var17 + var30;
               int var24 = (int)var19 >>> 13;
               int var46 = (int)var19 ^ var24;
               int var25 = Math.floorMod(var46, 56);
               int var11 = 30 + var25;
               int var21 = var46 & 1;
               int var22;
               if (var21 == 0) {
                  var22 = 1713970;
               } else {
                  var22 = 2242118;
               }

               int var26 = var2 + var44;
               int var32 = var3 + var8;
               int var39 = var44 + 2;
               int var36 = Math.min(var4, var39);
               int var34 = var2 + var36;
               int var42 = var8 + 2;
               int var40 = Math.min(var5, var42);
               int var37 = var3 + var40;
               int var41 = this.withAlpha(var22, var11);
               var1.fill(var26, var32, var34, var37, var41);
            }
         }

         int var45 = 26 + (int)(8.0 * (0.5 + 0.5 * Math.sin((float)var9 * 0.18F + var7)));
         int var43 = var3;

         while (true) {
            int var23 = var3 + var5;
            if (var43 >= var23) {
               return;
            }

            int var33 = var2 + var4;
            int var35 = var43 + 1;
            int var38 = this.withAlpha(var6, var45);
            var1.fill(var2, var43, var33, var35, var38);
            var43 += 3;
         }
      }
   }

   private String Ä() {
      return "Player";
   }

   private SkinTextures X() {
      return null;
   }

   private void A(DrawContext var1, int var2, int var3) {
      boolean var4 = false;
      NovaClickGui.Module[] var8 = MODULES;
      int var7 = MODULES.length;

      for (int var6 = 0; var6 < var7; var6++) {
         boolean var11;
         label22: {
            NovaClickGui.Module var9 = var8[var6];
            NovaClickGui.Module var5 = var9;
            if (!var4) {
               NovaClickGui.Module var12 = var5;
               boolean var10 = this.C(var12);
               if (!var10) {
                  var11 = false;
                  break label22;
               }
            }

            var11 = true;
         }

         var4 = var11;
      }

      if (!var4) {
         var1.drawText(this.textRenderer, B("No matches"), var2 + 18, var3 + 55, 0xFF000000 | NovaTheme.D().J, false);
      }
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, int var6, float var7) {
      ModuleButtonRenderer.A(this, var1, var2, var3, var4, var5, var6, var7);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, float var5) {
      NovaTheme.State var6 = NovaTheme.D();
      int var7 = this.A(var6.P, 255, var5);
      int var8 = this.A(var6.J, 255, var5);
      int var15 = this.A(var6.G, 255, var5);
      if (this.selectedModule == NovaClickGui.Module.LARPING) {
         int var44 = var3 + 38;
         switch (this.Ì) {
            case FAKE_MEDIA:
               var1.drawText(this.textRenderer, B("Fake Media"), var2 + 10, var44 + 9, var7, false);
               var1.drawText(this.textRenderer, B("Name"), var2 + 10, var44 + 36, var8, false);
               break;
            case FAKE_LOOTDROP:
               var1.drawText(this.textRenderer, B("Fake Lootdrop"), var2 + 10, var44 + 9, var7, false);
               var1.drawText(this.textRenderer, B("Original"), var2 + 10, var44 + 43, var8, false);
               var1.drawText(this.textRenderer, B("Fake"), var2 + 10, var44 + 69, var8, false);
               List var45 = NovaSettings.ñ();
               this.E(var45.size());
               if (!var45.isEmpty()) {
                  int var9 = Math.min(4, var45.size() - this.Î);

                  for (int var10 = 0; var10 < var9; var10++) {
                     String var17;
                     String var28;
                     label84: {
                        int var20 = this.Î;
                        int var21 = var20 + var10;
                        Object var16 = var45.get(var21);
                        String var11 = ((NovaSettings.BlockSwap)var16).A();
                        var17 = ((NovaSettings.BlockSwap)var16).B();
                        if (var11 != null) {
                           boolean var22 = var11.isBlank();
                           if (!var22) {
                              var28 = "  $" + var11;
                              break label84;
                           }
                        }

                        var28 = "";
                     }

                     String var12 = var17 + var28;
                     int var30 = var4 - 72;
                     String var13 = this.trimToWidth(var12, var30);
                     TextRenderer var23 = this.textRenderer;
                     MutableText var31 = B(var13);
                     int var34 = var2 + 18;
                     int var36 = var44 + 124;
                     int var37 = var36 + 5;
                     int var42 = var10 * 18;
                     int var38 = var37 + var42;
                     var1.drawText(var23, var31, var34, var38, var7, false);
                  }

                  if (var45.size() <= 4) {
                  }
               }
               break;
            case FAKE_BAL:
               var1.drawText(this.textRenderer, B("Fake /bal"), var2 + 10, var44 + 9, var7, false);
               var1.drawText(this.textRenderer, B("Balance"), var2 + 10, var44 + 37, var8, false);
               break;
            case FAKE_PAY:
               var1.drawText(this.textRenderer, B("Fake /pay"), var2 + 10, var44 + 11, var7, false);
               break;
            case BAL_UPDATER:
               var1.drawText(this.textRenderer, B("Bal Updater"), var2 + 10, var44 + 11, var7, false);
               break;
            case FAKE_STATS:
               int var46 = var2 + var4 / 2 - 14;
               var1.drawText(this.textRenderer, B("Fake Stats"), var2 + 10, var44 + 9, var7, false);
               var1.drawText(this.textRenderer, B("Name"), var2 + 10, var44 + 41, var8, false);
               var1.drawText(this.textRenderer, B("Money"), var2 + 10, var44 + 68, var8, false);
               var1.drawText(this.textRenderer, B("Shards"), var2 + 10, var44 + 95, var8, false);
               var1.drawText(this.textRenderer, B("Kills"), var2 + 10, var44 + 122, var8, false);
               var1.drawText(this.textRenderer, B("Deaths"), var46, var44 + 41, var8, false);
               var1.drawText(this.textRenderer, B("Playtime"), var46, var44 + 68, var8, false);
               var1.drawText(this.textRenderer, B("Team"), var46, var44 + 95, var8, false);
               var1.drawText(this.textRenderer, B("Region"), var46, var44 + 122, var8, false);
               break;
            case FAKE_SKELETON_SPAWNER:
               var1.drawText(this.textRenderer, B("Fake Skeleton Spawner"), var2 + 10, var44 + 9, var7, false);
               var1.drawText(this.textRenderer, B("Item"), var2 + 10, var44 + 36, var8, false);
               var1.drawText(this.textRenderer, B("Name"), var2 + 10, var44 + 96, var8, false);
               var1.drawText(this.textRenderer, B("Count"), var2 + (var4 - 30) / 2 + 28, var44 + 96, var8, false);
               break;
            case SOLID_SCHEMATIC:
               var1.drawText(this.textRenderer, B("Solid Schematic"), var2 + 10, var44 + 9, var7, false);
               var1.drawText(this.textRenderer, B("Path"), var2 + 10, var44 + 37, var8, false);
         }
      } else if (this.selectedModule == NovaClickGui.Module.RIGGING) {
         var1.drawText(this.textRenderer, B("Rigging"), var2 + 10, var3 + 9, var7, false);
         var1.drawText(this.textRenderer, B("Modes, saved settings, and external overlay."), var2 + 10, var3 + 20, var8, false);
      } else {
         NovaClickGui.LarpingTab var47 = this.A(this.selectedModule);
         if (var47 == null) {
            switch (this.selectedModule) {
               case RIGGING:
                  var1.drawText(this.textRenderer, B("Rigging"), var2 + 10, var3 + 9, var7, false);
                  break;
               case ORDERS:
                  var1.drawText(this.textRenderer, B("Orders"), var2 + 10, var3 + 9, var7, false);
                  var1.drawText(this.textRenderer, B("Override the username used by /orders."), var2 + 10, var3 + 25, var8, false);
                  var1.drawText(this.textRenderer, B("Enable Orders Override"), var2 + 10, var3 + 47, var8, false);
                  var1.drawText(this.textRenderer, B("Override Username"), var2 + 10, var3 + 72, var8, false);
                  break;
               case SETTINGS:
                  this.A(var1, var2 + 10, var3, "Lootdrop Overlay", "Active module/swap overlay");
                  this.A(var1, var2 + 10, var3 + 31, "Fake /bal Overlay", "Saved fake balance preview");
                  this.A(var1, var2 + 10, var3 + 62, "Fake Pay", "Local /pay visual override");
                  this.A(var1, var2 + 10, var3 + 93, "Fake Stats", "Custom fake stats sidebar scoreboard");
                  this.A(var1, var2 + 10, var3 + 124, "Bal Updater", "Add paid amounts onto targeted /bal replies");
                  this.A(var1, var2 + 10, var3 + 155, "Fake Media", "Name, badge, profile, tab list, and chat");
                  this.A(var1, var2 + 10, var3 + 186, "Fake Skelly", "Spawner name, count, enabled state, and glint");
                  break;
               case THEME:
                  var1.drawText(this.textRenderer, B("Theme"), var2 + 10, var3 + 10, var7, false);
                  String var50 = NovaTheme.D().B;
                  var1.drawText(this.textRenderer, E(var50 + "  •  " + NovaTheme.D().N), var2 + 62, var3 + 12, var8, false);
                  break;
               case AUTOBUILD:
                  this.C(var1, var2 + 10, var3, var8);
            }
         } else {
            switch (var47) {
               case FAKE_LOOTDROP:
                  var1.drawText(this.textRenderer, B("Fake Lootdrop"), var2 + 10, var3 + 9, var7, false);
                  var1.drawText(this.textRenderer, B("Original"), var2 + 10, var3 + 43, var8, false);
                  var1.drawText(this.textRenderer, B("Fake"), var2 + 10, var3 + 69, var8, false);
                  List var49 = NovaSettings.ñ();
                  this.E(var49.size());
                  if (!var49.isEmpty()) {
                     int var51 = Math.min(4, var49.size() - this.Î);

                     for (int var52 = 0; var52 < var51; var52++) {
                        String var19;
                        String var29;
                        label101: {
                           int var24 = this.Î;
                           int var25 = var24 + var52;
                           Object var18 = var49.get(var25);
                           String var53 = ((NovaSettings.BlockSwap)var18).A();
                           var19 = ((NovaSettings.BlockSwap)var18).B();
                           if (var53 != null) {
                              boolean var26 = var53.isBlank();
                              if (!var26) {
                                 var29 = "  $" + var53;
                                 break label101;
                              }
                           }

                           var29 = "";
                        }

                        String var54 = var19 + var29;
                        int var32 = var4 - 72;
                        String var14 = this.trimToWidth(var54, var32);
                        TextRenderer var27 = this.textRenderer;
                        MutableText var33 = B(var14);
                        int var35 = var2 + 18;
                        int var39 = var3 + 124;
                        int var40 = var39 + 5;
                        int var43 = var52 * 18;
                        int var41 = var40 + var43;
                        var1.drawText(var27, var33, var35, var41, var7, false);
                     }

                     if (var49.size() <= 4) {
                     }
                  }
                  break;
               case FAKE_BAL:
                  var1.drawText(this.textRenderer, B("Fake /bal"), var2 + 10, var3 + 9, var7, false);
                  var1.drawText(this.textRenderer, B("Balance"), var2 + 10, var3 + 37, var8, false);
                  break;
               case FAKE_PAY:
                  var1.drawText(this.textRenderer, B("Fake /pay"), var2 + 10, var3 + 11, var7, false);
                  break;
               case BAL_UPDATER:
                  var1.drawText(this.textRenderer, B("Bal Updater"), var2 + 10, var3 + 11, var7, false);
                  break;
               case FAKE_STATS:
                  int var48 = var2 + var4 / 2 - 14;
                  var1.drawText(this.textRenderer, B("Fake Stats"), var2 + 10, var3 + 9, var7, false);
                  var1.drawText(this.textRenderer, B("Name"), var2 + 10, var3 + 41, var8, false);
                  var1.drawText(this.textRenderer, B("Money"), var2 + 10, var3 + 68, var8, false);
                  var1.drawText(this.textRenderer, B("Shards"), var2 + 10, var3 + 95, var8, false);
                  var1.drawText(this.textRenderer, B("Kills"), var2 + 10, var3 + 122, var8, false);
                  var1.drawText(this.textRenderer, B("Deaths"), var48, var3 + 41, var8, false);
                  var1.drawText(this.textRenderer, B("Playtime"), var48, var3 + 68, var8, false);
                  var1.drawText(this.textRenderer, B("Team"), var48, var3 + 95, var8, false);
                  var1.drawText(this.textRenderer, B("Region"), var48, var3 + 122, var8, false);
            }
         }
      }
   }

   private void C(DrawContext var1, int var2, int var3, int var4) {
      int var5 = var3 + 10;
      int var6 = var2 - 10 + 10;
      switch (µ()[this.I.ordinal()]) {
         case 1:
            String var7 = this.ċ();
            if (var7 != null) {
               this.A(var1, var6, var5 + 114, 320, var4, var7);
            }
            break;
         case 2:
            this.A(var1, var6, var5 + 66, 320, var4, this.Ã());
            break;
         case 3:
            this.A(var1, this.s, "MAX LISTING PRICE", var4);
            break;
         case 4:
            this.A(var1, this.K, "LENGTH", var4);
            this.A(var1, this.J, "HEIGHT", var4);
            this.A(var1, this.j, "WIDTH", var4);
      }
   }

   private void A(DrawContext var1, TextFieldWidget var2, String var3, int var4) {
      if (var2 != null && var2.isVisible()) {
         int var5 = this.textRenderer.getWidth(var3);
         var1.drawText(this.textRenderer, E(var3), var2.getX() + (var2.getWidth() - var5) / 2, var2.getY() - 18, var4, false);
      }
   }

   private void A(DrawContext var1, int var2, int var3, int var4, String var5) {
      var1.drawText(this.textRenderer, E(this.trimToWidth(var5, 320)), var2, var3, var4, false);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, String var6) {
      String var7 = this.trimToWidth(var6, var4);
      int var8 = this.textRenderer.getWidth(var7);
      var1.drawText(this.textRenderer, E(var7), var2 + (var4 - var8) / 2, var3, var5, false);
   }

   private void A(DrawContext var1, int var2, int var3, String var4, String var5) {
      NovaTheme.State var6 = NovaTheme.D();
      int var7 = this.withAlpha(var6.E, 232);
      this.fillRound(var1, var2 - 4, var3 + 2, 244, 25, 6, var7);
      this.drawRoundOutline(var1, var2 - 4, var3 + 2, 244, 25, 6, this.withAlpha(var6.F, 86), var7, 1);
      int var8 = 0xFF000000 | var6.P;
      var1.drawText(this.textRenderer, B(var4), var2 + 5, var3 + 5, var8, false);
      int var9 = 0xFF000000 | var6.J;
      var1.drawText(this.textRenderer, E(var5), var2 + 5, var3 + 15, var9, false);
   }

   private void D(DrawContext var1, int var2, int var3, int var4) {
      ModuleButtonRenderer.A(this, var1, var2, var3, var4);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5) {
      NovaTheme.State var6 = NovaTheme.D();
      int var7 = this.withAlpha(var6.I, 240);
      this.fillRound(var1, var2, var3, var4, var5, 7, var7);
      this.drawRoundOutline(var1, var2, var3, var4, var5, 7, this.withAlpha(var6.H, 104), var7, 1);
   }

   private void A(DrawContext var1, int var2, int var3, int var4, int var5, int var6) {
      int var7 = this.B(var5);
      if (var7 > 0) {
         int var8 = Math.max(16, var4 * 4 / var5);
         this.fillRound(var1, var2, var3, 3, var4, 2, this.withAlpha(NovaTheme.D().L, 190));
         this.fillRound(var1, var2, var3 + Math.round(Math.max(1, var4 - var8) * ((float)this.Î / var7)), 3, var8, 2, this.withAlpha(var6, 170));
      }
   }

   private void B(DrawContext var1, int var2, int var3, int var4, int var5) {
      NovaTheme.State var6 = NovaTheme.D();
      int var7 = this.withAlpha(var6.L, 238);
      this.fillRound(var1, var2, var3, var4, var5, 6, var7);
      this.drawRoundOutline(var1, var2, var3, var4, var5, 6, this.withAlpha(var6.F, 92), var7, 1);
   }

   private void A(DrawContext var1) {
      if (this.selectedModule == NovaClickGui.Module.FAKE_LOOTDROP) {
         this.A(var1, this.Ã);
         this.A(var1, this.x);
      } else if (this.selectedModule == NovaClickGui.Module.FAKE_BAL) {
         this.A(var1, this.Â);
      } else if (this.selectedModule == NovaClickGui.Module.FAKE_STATS) {
         this.A(var1, this.N);
         this.A(var1, this.n);
         this.A(var1, this.À);
         this.A(var1, this.É);
         this.A(var1, this.Í);
         this.A(var1, this.F);
         this.A(var1, this.V);
         this.A(var1, this.O);
      } else if (this.selectedModule == NovaClickGui.Module.AUTOBUILD) {
         this.A(var1, this.h);
         this.A(var1, this.y);
         this.A(var1, this.o);
         this.A(var1, this.¤);
         this.A(var1, this.v);
         this.A(var1, this.ª);
         this.A(var1, this.A);
         this.A(var1, this.s);
         this.A(var1, this.j);
         this.A(var1, this.J);
         this.A(var1, this.K);
      } else if (this.selectedModule == NovaClickGui.Module.LARPING) {
         switch (this.Ì) {
            case FAKE_MEDIA:
               this.A(var1, this.£);
               break;
            case FAKE_LOOTDROP:
               this.A(var1, this.Ã);
               this.A(var1, this.x);
               break;
            case FAKE_BAL:
               this.A(var1, this.Â);
               break;
            case FAKE_STATS:
               this.A(var1, this.N);
               this.A(var1, this.n);
               this.A(var1, this.À);
               this.A(var1, this.É);
               this.A(var1, this.Í);
               this.A(var1, this.F);
               this.A(var1, this.V);
               this.A(var1, this.O);
               break;
            case FAKE_SKELETON_SPAWNER:
               this.A(var1, this.L);
               this.A(var1, this.r);
               this.A(var1, this.D);
               break;
            case SOLID_SCHEMATIC:
               this.A(var1, this.Ç);
         }
      } else if (this.selectedModule == NovaClickGui.Module.ORDERS) {
         this.A(var1, this.Y);
      }
   }

   private void A(DrawContext var1, TextFieldWidget var2) {
      if (var2 != null && var2.isVisible()) {
         int var3 = var2.getX() - 2;
         boolean var11;
         if (this.selectedModule != NovaClickGui.Module.AUTOBUILD || var2 != this.h && var2 != this.s && var2 != this.j && var2 != this.J && var2 != this.K) {
            var11 = false;
         } else {
            var11 = true;
         }

         byte var13;
         if (var11) {
            var13 = 6;
         } else {
            var13 = 1;
         }

         int var4 = var2.getY() - var13;
         int var5 = var2.getWidth() + 4;
         int var10 = var2.getHeight();
         byte var14;
         if (var11) {
            var14 = 7;
         } else {
            var14 = 2;
         }

         int var6 = var10 + var14;
         NovaTheme.State var7 = NovaTheme.D();
         int var8 = this.withAlpha(var7.L, 242);
         int var12;
         if (var2.isFocused()) {
            var12 = NovaTheme.A();
         } else {
            var12 = var7.F;
         }

         short var15;
         if (var2.isFocused()) {
            var15 = 184;
         } else {
            var15 = 84;
         }

         int var9 = this.withAlpha(var12, var15);
         this.fillRound(var1, var3, var4, var5, var6, 5, var8);
         this.drawRoundOutline(var1, var3, var4, var5, var6, 5, var9, var8, 1);
      }
   }

   private void A(DrawContext var1, int var2, int var3, int var4) {
      if (var4 > 0) {
         int var5 = Math.min(48, Math.max(16, var4 / 8));

         for (int var6 = 0; var6 < var5; var6++) {
            int var12 = var4 * var6;
            int var13 = var12 / var5;
            int var7 = var2 + var13;
            int var17 = var6 + 1;
            int var14 = var4 * var17;
            int var15 = var14 / var5;
            int var8 = var2 + var15;
            float var11;
            if (var5 <= 1) {
               var11 = 0.0F;
            } else {
               int var16 = var5 - 1;
               var11 = (float)var6 / var16;
            }

            float var10 = var11 * 0.62F;
            int var9 = NovaTheme.A(var10);
            int var19 = var7 + 1;
            int var20 = Math.max(var19, var8);
            int var23 = var3 + 1;
            int var25 = this.withAlpha(var9, 176);
            var1.fill(var7, var3, var20, var23, var25);
            int var18 = var3 + 1;
            int var21 = var7 + 1;
            int var22 = Math.max(var21, var8);
            int var24 = var3 + 2;
            int var26 = this.withAlpha(var9, 28);
            var1.fill(var7, var18, var22, var24, var26);
         }
      }
   }

   private void E(DrawContext var1, int var2, int var3, int var4, int var5) {
      int var6 = NovaSettings.getThemeIndex2();
      if (var6 == 5 || var6 == 6) {
         long var7 = System.currentTimeMillis();
         byte var29;
         if (var6 == 5) {
            var29 = 48;
         } else {
            var29 = 72;
         }

         for (int var9 = 0; var9 < var29; var9++) {
            int var20 = var9 * 1103515245;
            int var21 = var20 + 12345;
            int var31 = var6 * 9973;
            int var10 = var21 + var31;
            float var11 = this.A(var10);
            int var32 = var10 ^ 1515870810;
            float var12 = this.A(var32);
            int var55 = var10 + 19;
            float var33 = this.A(var55);
            float var34 = var33 * 1.1F;
            float var13 = 0.55F + var34;
            float var28;
            if (var6 == 5) {
               var28 = 10.0F;
            } else {
               var28 = 5.0F;
            }

            float var30;
            if (var6 == 5) {
               var30 = 20.0F;
            } else {
               var30 = 10.0F;
            }

            int var56 = var10 + 73;
            float var35 = this.A(var56);
            float var59;
            if (var6 == 5) {
               var59 = 26.0F;
            } else {
               var59 = 16.0F;
            }

            float var36 = var35 * var59;
            float var14 = var30 + var36;
            int var37 = var10 + 271;
            float var22 = this.A(var37);
            float var38 = var5 + 52.0F;
            float var15 = var22 * var38;
            float var23 = (float)var7 * var14;
            float var24 = var23 / 1000.0F;
            float var25 = var24 + var15;
            float var39 = var5 + 54.0F;
            float var26 = var25 % var39;
            float var16 = var26 - 24.0F;
            float var57 = var4 - 8.0F;
            float var40 = var11 * var57;
            float var27 = 4.0F + var40;
            float var41 = (float)var7 / 1000.0F;
            float var42 = var41 * var13;
            float var58 = var12 * (float) (Math.PI * 2);
            float var43 = var42 + var58;
            double var44 = Math.sin(var43);
            float var46 = (float)var44 * var28;
            float var17 = var27 + var46;
            int var47 = Math.round(var17);
            int var18 = var2 + var47;
            int var48 = Math.round(var16);
            int var19 = var3 + var48;
            int var49 = var3 + 2;
            if (var19 >= var49) {
               int var50 = var3 + var5;
               int var51 = var50 - 5;
               if (var19 <= var51) {
                  int var52 = var2 + 2;
                  if (var18 >= var52) {
                     int var53 = var2 + var4;
                     int var54 = var53 - 5;
                     if (var18 <= var54) {
                        if (var6 == 5) {
                           this.B(var1, var18, var19, var10);
                        } else {
                           this.E(var1, var18, var19, var10);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void B(DrawContext var1, int var2, int var3, int var4) {
      int var8 = switch (Math.floorMod(var4, 5)) {
         case 0 -> 12941870;
         case 1 -> 12149802;
         case 2 -> 10308130;
         case 3 -> 13736509;
         default -> 8272413;
      };
      int var5 = 140 + Math.round(this.A(var4 + 7) * 90.0F);
      int var6 = this.withAlpha(var8, var5);
      int var7 = this.withAlpha(6108186, Math.max(90, var5 - 70));
      var1.fill(var2, var3, var2 + 2, var3 + 1, var6);
      var1.fill(var2 - 1, var3 + 1, var2 + 2, var3 + 2, var6);
      var1.fill(var2, var3 + 2, var2 + 2, var3 + 3, var6);
      var1.fill(var2 + 1, var3 + 2, var2 + 2, var3 + 4, var7);
   }

   private void E(DrawContext var1, int var2, int var3, int var4) {
      int var5 = 135 + Math.round(this.A(var4 + 5) * 95.0F);
      int var6 = this.withAlpha(15923967, var5);
      int var7 = this.withAlpha(12511487, Math.max(90, var5 - 55));
      byte var8;
      if (this.A(var4 + 11) > 0.7F) {
         var8 = 2;
      } else {
         var8 = 1;
      }

      var1.fill(var2, var3, var2 + var8, var3 + var8, var6);
      var1.fill(var2 - 1, var3, var2 + var8 + 1, var3 + 1, var7);
      var1.fill(var2, var3 - 1, var2 + 1, var3 + var8 + 1, var7);
   }

   private float A(int var1) {
      int var2 = (var1 ^ var1 >>> 16) * 2146121005;
      int var3 = (var2 ^ var2 >>> 15) * -2073254261;
      return ((var3 ^ var3 >>> 16) & 2147483647) / 2.1474836E9F;
   }

   private void E(int var1) {
      int var2 = this.Î;
      this.Î = Math.max(0, Math.min(this.B(var1), var2));
   }

   private int B(int var1) {
      return Math.max(0, var1 - 4);
   }

   private int I() {
      return switch (this.Ê) {
         case SETTINGS -> 300;
         case PAPER -> 340;
         case FIFTY -> 250;
         case RUSSIAN -> 250;
         case FORTY_FIVE_TEN -> 420;
         case BLACKJACK -> 380;
         case BACCARAT -> 250;
         default -> {
            MatchException var2 = new MatchException(null, null);
            throw var2;
         }
      };
   }

   private int g() {
      return 175;
   }

   private int Ĕ() {
      return Math.max(0, this.I() - this.g());
   }

   private void ă() {
      int var1 = this.X;
      this.X = Math.max(0, Math.min(this.Ĕ(), var1));
   }

   private float £() {
      return 1.0F - (float)Math.pow(1.0F - Math.max(0.0F, Math.min(1.0F, (float)(System.currentTimeMillis() - this.m) / 170.0F)), 3.0);
   }

   private float ä() {
      return 1.0F - (float)Math.pow(1.0F - Math.max(0.0F, Math.min(1.0F, (float)(System.currentTimeMillis() - this.Q) / 220.0F)), 3.0);
   }

   private int Ē() {
      return this.withAlpha(NovaTheme.D().C, 246);
   }

   private int Ø() {
      return this.withAlpha(NovaTheme.D().A, 248);
   }

   private int c() {
      return NovaTheme.D().E;
   }

   private int sidebarGeneralHeadingY() {
      int var1 = 0;
      NovaClickGui.Module[] var5 = MODULES;
      int var4 = MODULES.length;

      for (int var3 = 0; var3 < var4; var3++) {
         NovaClickGui.Module var6 = var5[var3];
         NovaClickGui.Module var2 = var6;
         NovaClickGui.Module var7 = var2;
         boolean var8 = var7.C();
         if (!var8) {
            NovaClickGui.Module var10 = var2;
            boolean var9 = this.C(var10);
            if (var9) {
               var1++;
            }
         }
      }

      return this.frame()[1] + 58 + var1 * 23 + 6;
   }

   private int[] frame() {
      int var1 = Math.min(560, Math.max(1, this.width - 24));
      int var2 = Math.min(340, Math.max(1, this.height - 20));
      return new int[]{Math.max(6, (this.width - var1) / 2), Math.max(6, (this.height - var2) / 2), var1, var2};
   }

   private boolean A(double var1, double var3) {
      int[] var5 = this.frame();
      int var6 = var5[0] + 9;
      int var8 = var5[1];
      int var9 = var5[3];
      int var7 = var8 + var9 - 36;
      return var1 >= var6 && var1 <= var6 + 144 - 18 && var3 >= var7 && var3 <= var7 + 24;
   }

   private String moduleGroupTitle() {
      String var1;
      if (this.selectedModule.C()) {
         var1 = "General";
      } else {
         var1 = "Visual Modules";
      }

      return var1;
   }

   private int â() {
      int var1 = 0;
      NovaClickGui.Module[] var5 = MODULES;
      int var4 = MODULES.length;

      for (int var3 = 0; var3 < var4; var3++) {
         NovaClickGui.Module var6 = var5[var3];
         NovaClickGui.Module var2 = var6;
         NovaClickGui.Module var8 = var2;
         boolean var7 = this.C(var8);
         if (var7) {
            var1++;
         }
      }

      return var1;
   }

   private List<NovaClickGui.Module> đ() {
      ArrayList var1 = new ArrayList();
      NovaClickGui.Module[] var5 = MODULES;
      int var4 = MODULES.length;

      for (int var3 = 0; var3 < var4; var3++) {
         NovaClickGui.Module var6 = var5[var3];
         NovaClickGui.Module var2 = var6;
         NovaClickGui.Module var9 = var2;
         boolean var7 = this.C(var9);
         if (var7) {
            NovaClickGui.Module var10 = var2;
            boolean var8 = var1.add(var10);
         }
      }

      return var1;
   }

   private void G(int var1) {
      List var2 = this.đ();
      if (!var2.isEmpty()) {
         int var3 = var2.indexOf(this.selectedModule);
         if (var3 < 0) {
            this.E((NovaClickGui.Module)var2.get(0));
         } else {
            int var4 = (var3 + var1) % var2.size();
            if (var4 < 0) {
               var4 += var2.size();
            }

            this.E((NovaClickGui.Module)var2.get(var4));
         }
      }
   }

   private void D(int var1) {
      int var4 = 0;
      int var5 = 0;

      while (true) {
         NovaClickGui.LarpingTab[] var2 = È;
         if (var5 >= var2.length) {
            break;
         }

         NovaClickGui.LarpingTab[] var6 = È;
         NovaClickGui.LarpingTab var7 = var6[var5];
         NovaClickGui.LarpingTab var8 = this.Ì;
         if (var7 == var8) {
            var4 = var5;
            break;
         }

         var5++;
      }

      int var3 = (var4 + var1) % È.length;
      if (var3 < 0) {
         var3 += È.length;
      }

      NovaClickGui.LarpingTab var9 = È[var3];
      this.Ì = var9;
      this.m = System.currentTimeMillis();
      this.Ì();
   }

   private void C(int var1) {
      int var2 = (this.Ê.ordinal() + var1) % M.length;
      if (var2 < 0) {
         var2 += M.length;
      }

      NovaClickGui.RiggingTab var3 = M[var2];
      this.Ê = var3;
      if (this.Ê.B() != null) {
         this.message = this.A(RoundedRectangleRenderer.B(this.Ê.B()));
      }

      this.Ė();
      this.X = 0;
      this.m = System.currentTimeMillis();
      this.Ì();
   }

   private void n() {
      List var1 = this.đ();
      if (!var1.isEmpty()) {
         this.E((NovaClickGui.Module)var1.get(0));
      }
   }

   private void ¢() {
      List var1 = this.đ();
      if (!var1.isEmpty()) {
         this.E((NovaClickGui.Module)var1.get(var1.size() - 1));
      }
   }

   private boolean Q() {
      NovaClickGui.LarpingTab var1;
      if (this.selectedModule == NovaClickGui.Module.LARPING) {
         var1 = this.Ì;
      } else {
         var1 = this.A(this.selectedModule);
      }

      if (var1 == null) {
         return false;
      }

      switch (var1) {
         case FAKE_MEDIA:
            if (this.£ == null) {
               return false;
            }

            this.message = this.A(NovaSettings.J(this.£.getText()));
            return true;
         case FAKE_LOOTDROP:
            if (this.Ã != null && this.x != null) {
               this.message = this.A(NovaSettings.B(this.Ã.getText(), this.x.getText()));
               return true;
            }

            return false;
         case FAKE_BAL:
            if (this.Â == null) {
               return false;
            }

            this.message = this.A(NovaSettings.Q(this.Â.getText()));
            return true;
         case FAKE_STATS:
            if (this.N != null && this.n != null && this.À != null && this.É != null && this.Í != null && this.F != null && this.V != null && this.O != null) {
               this.message = this.A(
                  NovaSettings.A(
                     this.N.getText(),
                     this.n.getText(),
                     this.À.getText(),
                     this.É.getText(),
                     this.Í.getText(),
                     this.F.getText(),
                     this.V.getText(),
                     this.O.getText()
                  )
               );
               return true;
            }

            return false;
         case FAKE_SKELETON_SPAWNER:
            if (this.r != null && this.D != null) {
               this.message = this.A(NovaSettings.H(this.r.getText(), this.D.getText()));
               return true;
            }

            return false;
         case SOLID_SCHEMATIC:
            if (this.Ç == null) {
               return false;
            }

            this.message = this.A(NovaSettings.U(this.Ç.getText()));
            return true;
         default:
            return false;
      }
   }

   private NovaClickGui.LarpingTab A(NovaClickGui.Module var1) {
      return switch (var1) {
         case FAKE_LOOTDROP -> NovaClickGui.LarpingTab.FAKE_LOOTDROP;
         case FAKE_BAL -> NovaClickGui.LarpingTab.FAKE_BAL;
         case FAKE_PAY -> NovaClickGui.LarpingTab.FAKE_PAY;
         case BAL_UPDATER -> NovaClickGui.LarpingTab.BAL_UPDATER;
         case FAKE_STATS -> NovaClickGui.LarpingTab.FAKE_STATS;
         default -> null;
      };
   }

   private void fillRound(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = Math.max(0, Math.min(var6, Math.min(var4, var5) / 2));
      if (var8 <= 1) {
         var1.fill(var2, var3, var2 + var4, var3 + var5, var7);
      } else {
         for (int var9 = 0; var9 < var5; var9++) {
            double var61;
            if (var9 < var8) {
               double var27 = var9 + 0.5;
               double var13 = var8 - var27;
               var61 = var13;
            } else {
               int var26 = var5 - var8;
               if (var9 < var26) {
                  int var36 = var3 + var9;
                  int var47 = var2 + var4;
                  int var57 = var3 + var9;
                  int var58 = var57 + 1;
                  var1.fill(var2, var36, var47, var58, var7);
                  continue;
               }

               int var37 = var5 - var9;
               int var38 = var37 - 1;
               double var39 = var38 + 0.5;
               double var19 = var8 - var39;
               var61 = var19;
            }

            int var48 = var8 * var8;
            double var59 = var61 * var61;
            double var49 = var48 - var59;
            double var29 = Math.max(0.0, var49);
            double var31 = Math.sqrt(var29);
            double var10 = var8 - var31;
            double var15 = Math.ceil(var10);
            int var21 = var2 + (int)var15;
            int var33 = var3 + var9;
            int var41 = var2 + var4;
            int var42 = var41 - (int)var15;
            int var51 = var3 + var9;
            int var52 = var51 + 1;
            var1.fill(var21, var33, var42, var52, var7);
            double var17 = (int)var15 - var10;
            if ((int)var15 > 0 && (float)var17 > 0.01F) {
               int var12 = this.A(var7, (float)var17);
               int var22 = var2 + (int)var15;
               int var23 = var22 - 1;
               int var34 = var3 + var9;
               int var43 = var2 + (int)var15;
               int var53 = var3 + var9;
               int var54 = var53 + 1;
               var1.fill(var23, var34, var43, var54, var12);
               int var24 = var2 + var4;
               int var25 = var24 - (int)var15;
               int var35 = var3 + var9;
               int var44 = var2 + var4;
               int var45 = var44 - (int)var15;
               int var46 = var45 + 1;
               int var55 = var3 + var9;
               int var56 = var55 + 1;
               var1.fill(var25, var35, var46, var56, var12);
            }
         }
      }
   }

   private int A(int var1, float var2) {
      return Math.max(0, Math.min(255, Math.round((var1 >>> 24) * var2))) << 24 | var1 & 16777215;
   }

   private void drawRoundOutline(DrawContext var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      int var10 = Math.max(1, var9);
      this.fillRound(var1, var2, var3, var4, var5, var6, var7);
      if (var4 - var10 * 2 > 0 && var5 - var10 * 2 > 0) {
         this.fillRound(var1, var2 + var10, var3 + var10, var4 - var10 * 2, var5 - var10 * 2, Math.max(0, var6 - var10), var8);
      }
   }

   private int withAlpha(int var1, int var2) {
      return var2 << 24 | var1 & 16777215;
   }

   private int A(int var1, int var2, float var3) {
      return Math.max(0, Math.min(255, Math.round(var2 * var3))) << 24 | var1 & 16777215;
   }

   private int B(float var1, float var2, float var3) {
      return 0xFF000000 | this.A(var1, var2, var3);
   }

   private int A(float var1, float var2, float var3) {
      float var4 = Math.max(0.0F, Math.min(1.0F, var2 * 0.58F));
      float var5 = Math.max(0.0F, Math.min(1.0F, var3 * 0.92F));
      float var6 = ((float)(System.currentTimeMillis() % 9000L) / 9000.0F + var1) % 1.0F * 6.0F;
      float var7 = var5 * var4;
      float var8 = var7 * (1.0F - Math.abs(var6 % 2.0F - 1.0F));
      float var9 = var5 - var7;
      float var10;
      if (var6 < 1.0F) {
         var10 = 0.0F;
      } else if (var6 < 2.0F) {
         var10 = 0.0F;
         float var15 = var8;
         var8 = var7;
         var7 = var15;
      } else if (var6 < 3.0F) {
         float var14 = 0.0F;
         var10 = var8;
         var8 = var7;
         var7 = var14;
      } else if (var6 < 4.0F) {
         float var13 = 0.0F;
         var10 = var7;
         var7 = var13;
      } else if (var6 < 5.0F) {
         float var12 = 0.0F;
         var10 = var7;
         var7 = var8;
         var8 = var12;
      } else {
         float var11 = 0.0F;
         var10 = var8;
         var8 = var11;
      }

      return Math.max(0, Math.min(255, Math.round((var7 + var9) * 255.0F))) << 16
         | Math.max(0, Math.min(255, Math.round((var8 + var9) * 255.0F))) << 8
         | Math.max(0, Math.min(255, Math.round((var10 + var9) * 255.0F)));
   }

   private String trimToWidth(String var1, int var2) {
      if (this.D(var1) <= var2) {
         return var1;
      }

      int var3 = Math.max(0, var2 - this.D("..."));

      while (true) {
         boolean var4 = var1.isEmpty();
         if (var4) {
            break;
         }

         int var5 = this.D(var1);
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

   public boolean shouldPause() {
      return false;
   }

   private void F(int var1) {
      this.message = this.A(NovaSettings.B(var1));
      this.Ì();
   }

   public static int[] µ() {
      int[] var0 = p;
      if (p != null) {
         return var0;
      }

      int[] var1 = new int[NovaClickGui.AutoBuildTab.values().length];

      try {
         var1[NovaClickGui.AutoBuildTab.BUILD.ordinal()] = 1;
      } catch (NoSuchFieldError var9) {
      }

      try {
         var1[NovaClickGui.AutoBuildTab.MATERIALS.ordinal()] = 3;
      } catch (NoSuchFieldError var8) {
      }

      try {
         var1[NovaClickGui.AutoBuildTab.MINE.ordinal()] = 4;
      } catch (NoSuchFieldError var7) {
      }

      try {
         var1[NovaClickGui.AutoBuildTab.SCHEMATIC.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      p = var1;
      return var1;
   }

   @Environment(EnvType.CLIENT)
   private enum AutoBuildTab {
   BUILD("Build"),
   SCHEMATIC("Schem"),
   MATERIALS("Materials"),
   MINE("Mine");

      private final String A;

      AutoBuildTab(String var3) {
         this.A = var3;
      }

      private String A() {
         return this.A;
      }
   }

   @Environment(EnvType.CLIENT)
   private enum LarpingTab {
   FAKE_MEDIA("Media"),
   FAKE_LOOTDROP("Loot"),
   FAKE_BAL("/bal"),
   FAKE_PAY("Pay"),
   BAL_UPDATER("Bal+"),
   FAKE_STATS("Stats"),
   FAKE_SKELETON_SPAWNER("Skelly"),
   SOLID_SCHEMATIC("Schem");

      private final String C;

      LarpingTab(String var3) {
         this.C = var3;
      }

      private String A() {
         return this.C;
      }
   }

   @Environment(EnvType.CLIENT)
   private enum Module {
   FAKE_LOOTDROP("Fake Lootdrop", "쫍", "lootdrop fake loot item block swap", false),
   FAKE_BAL("Fake /bal", "쫍", "balance bal money overlay", false),
   FAKE_PAY("Fake Pay", "\uf09d", "pay payment command", false),
   BAL_UPDATER("Bal Updater", "\uf021", "balance updater bal pay add player", false),
   FAKE_STATS(
            "Fake Stats", "\uf080", "stats scoreboard leaderboard money shards kills deaths playtime team region", false
         ),
   LARPING(
            "Larping", "쫍", "larping fake media lootdrop balance bal pay updater stats scoreboard skeleton skelly spawner", false
         ),
   RIGGING("Rigging", "\uf108", "rigging paper 50/50 fifty blackjack", false),
   ORDERS("Orders", "\uf0ea", "orders username override command", false),
   SETTINGS("Settings", "\uf013", "settings config options", true),
   THEME(
            "Theme", "\uf1fc", "theme color nova aurora amethyst bloom crimson pulse azure drift prism emberfall winterglass", true
         ),
   AUTOBUILD(
            "AutoBuild",
            "\uf0ad",
            "autobuild auto build schematic litematic builder origin layer material placement preview progress mine automine baritone",
            false
         );

      private final String N;
      private final String L;
      private final String H;
      private final boolean C;

      Module(String var3, String var4, String var5, boolean var6) {
         this.N = var3;
         this.L = var4;
         this.H = var5;
         this.C = var6;
      }

      private String B() {
         return this.N;
      }

      private String A() {
         return this.L;
      }

      private String D() {
         return this.H;
      }

      private boolean C() {
         return this.C;
      }
   }

   @Environment(EnvType.CLIENT)
   private enum RiggingTab {
   SETTINGS("Settings", null),
   PAPER("Paper", NovaSettings.RigMode.PAPER),
   FIFTY("50/50", NovaSettings.RigMode.FIFTY_FIFTY),
   RUSSIAN("Russian", NovaSettings.RigMode.RUSSIAN),
   FORTY_FIVE_TEN("45/45/10", NovaSettings.RigMode.FORTY_FIVE_FORTY_FIVE_TEN),
   BLACKJACK("Black jack", NovaSettings.RigMode.BLACKJACK),
   BACCARAT("Baccarat", NovaSettings.RigMode.BACCARAT);

      private final String A;
      private final NovaSettings.RigMode C;

      RiggingTab(String var3, NovaSettings.RigMode var4) {
         this.A = var3;
         this.C = var4;
      }

      private String A() {
         return this.A;
      }

      private NovaSettings.RigMode B() {
         return this.C;
      }
   }

   @Environment(EnvType.CLIENT)
   private final class SettingButton extends ClickableWidget {
      private final Runnable A;
      private final Runnable C;
      private final boolean selected;
      private final boolean toggled;
      private float hoverProgress;
      private float selectionProgress;
      private long lastAnimNanos = System.nanoTime();
      private boolean B;

      private SettingButton(int var2, int var3, int var4, int var5, String var6, boolean var7, boolean var8, Runnable var9) {
         this(var2, var3, var4, var5, var6, var7, var8, var9, null);
      }

      private SettingButton(int var2, int var3, int var4, int var5, String var6, boolean var7, boolean var8, Runnable var9, Runnable var10) {
         super(var2, var3, var4, var5, NovaClickGui.B(var6));
         this.selected = var7;
         this.toggled = var8;
         float var11;
         if (var7) {
            var11 = 1.0F;
         } else {
            var11 = 0.0F;
         }

         this.selectionProgress = var11;
         this.A = var9;
         this.C = var10;
      }

      public void onClick(Click var1, boolean var2) {
         if (var1.button() == 1 && this.C != null) {
            this.C.run();
         } else {
            this.A.run();
         }
      }

      protected void renderWidget(DrawContext var1, int var2, int var3, float var4) {
         try {
            ModuleButtonRenderer.A(this, var1, var2, var3, var4);
         } catch (RuntimeException var17) {
            if (!this.B) {
               this.B = true;
               System.err.println("[NovaUI] Polished button renderer failed; using the vanilla renderer: " + var17.getMessage());
            }

            int var6 = this.getX();
            int var7 = this.getY();
            int var8 = this.getWidth();
            int var9 = this.getHeight();
            NovaTheme.State var10 = NovaTheme.D();
            NovaClickGui var14 = NovaClickGui.this;
            int var15;
            if (this.selected) {
               var15 = NovaTheme.B();
            } else {
               var15 = var10.L;
            }

            int var11 = var14.withAlpha(var15, 246);
            NovaClickGui.this.fillRound(var1, var6, var7, var8, var9, Math.min(7, Math.max(5, var9 / 2 - 2)), var11);
            String var12 = NovaClickGui.this.trimToWidth(this.getMessage().getString(), Math.max(8, var8 - 12));
            int var13 = NovaClickGui.this.textRenderer.getWidth(NovaClickGui.B(var12));
            int var16 = 0xFF000000 | var10.P;
            var1.drawText(
               NovaClickGui.this.textRenderer, NovaClickGui.B(var12), var6 + Math.max(5, (var8 - var13) / 2), var7 + Math.max(3, (var9 - 8) / 2), var16, false
            );
         }
      }

      protected void appendClickableNarrations(NarrationMessageBuilder var1) {
      }
   }
}
