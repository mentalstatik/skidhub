package dev.nova.client.autobuild.screen;
import dev.nova.client.autobuild.screen.SchematicMaterialsScreen;
import java.nio.file.attribute.FileAttribute;

import dev.nova.client.autobuild.AutoBuildClient;
import dev.nova.client.autobuild.BlockSelection;
import dev.nova.client.autobuild.MaterialTotals;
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
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.gui.widget.ButtonWidget.Builder;
import net.minecraft.client.gui.widget.ButtonWidget.PressAction;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.item.Item;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;

public class AutoBuildScreen extends Screen {
   private static final String[] S;
   private static final String[] F;
   private static final int B = 5;
   private static final int J = 3;
   private static final int L = 3;
   private ButtonWidget C;
   private ButtonWidget P;
   private ButtonWidget G;
   private ButtonWidget Q;
   private ButtonWidget I;
   private ButtonWidget K;
   private TextFieldWidget A;
   private TextFieldWidget E;
   private TextFieldWidget H;
   private ButtonWidget D;
   private ButtonWidget M;
   private ButtonWidget R;
   private String N = "";
   private String O = "";

   static {
      String[] var0 = new String[]{"Open Folder", "Refresh Schematics", "Previous Schematic", "Next Schematic", "Show Materials", "Estimate Cost"};
      S = var0;
      String[] var1 = new String[]{
         "Preview Schematic", "Buy Materials", "Auto-Buy", "Origin: Player", "Origin: Target", "Start Building", "Collect Prices", "Stop"
      };
      F = var1;
   }

   public AutoBuildScreen() {
      super(Text.literal("Auto Build"));
   }

   private void M() {
      if (AutoBuildController.E()) {
         MaterialTotals.A("Stop AutoBuild before changing MapArt Mode.");
      } else {
         if (this.I != null) {
            ButtonWidget var1 = this.I;
            boolean var7;
            if (AutoBuildController.E()) {
               var7 = false;
            } else {
               var7 = true;
            }

            var1.active = var7;
            ButtonWidget var2 = this.I;
            String var6;
            if (MaterialPalette.H()) {
               var6 = "ON";
            } else {
               var6 = "OFF";
            }

            var2.setMessage(Text.literal("MapArt: " + var6));
         }

         boolean var5;
         if (MaterialPalette.H()) {
            var5 = false;
         } else {
            var5 = true;
         }

         MaterialPalette.A(var5);
         if (AutoBuildClient.D != null) {
            AutoBuildClient.D.T = var5;
            AutoBuildClient.D.B();
         }

         MaterialPalette var4;
         if (AutoBuildClient.F == null) {
            var4 = null;
         } else {
            var4 = AutoBuildClient.F.D;
         }

         if (var4 != null) {
            var4.L();
         }

         LitematicaPreview.A(var4);
         String var3;
         if (var5) {
            var3 = "MapArt Mode enabled. Cobblestone, black carpet, and black wool are excluded.";
         } else {
            var3 = "MapArt Mode disabled. Every schematic block is required.";
         }

         MaterialTotals.A(var3);
      }
   }

   protected void init() {
      int var1 = Math.min(440, this.width - 28);
      int var2 = (this.width - var1) / 2;
      int var3 = (this.height - Math.min(388, this.height - 24)) / 2;
      int var4 = var2 + var1 - 124;
      int var5 = var3 + 52;
      String[] var6 = new String[]{
         "Open Folder",
         "Refresh",
         "Previous Schematic",
         "Next Schematic",
         "Show Materials",
         "Preview Schematic",
         "Buy Materials",
         "Estimate Cost",
         "Origin: Player",
         "Origin: Looking",
         "Stop All"
      };
      String[] var7 = new String[]{"Open", "Refresh", "Prev", "Next", "Materials", "Preview", "Buy", "Estimate", "Set to Player", "Set to Target", "Stop"};

      for (int var8 = 0; var8 < var6.length; var8++) {
         String var15 = var7[var8];
         MutableText var16 = Text.literal(var15);
         final int actionIndex = var8;
         PressAction var20 = var2x -> this.C(actionIndex);
         Builder var17 = ButtonWidget.builder(var16, var20);
         int var24 = var8 * 23;
         int var23 = var5 + var24;
         Builder var18 = var17.dimensions(var4, var23, 104, 19);
         ButtonWidget var19 = var18.build();
         Element var11 = this.addDrawableChild(var19);
         if (var8 == 5) {
            this.G = (ButtonWidget)var11;
         }

         if (var8 == 6) {
            this.C = (ButtonWidget)var11;
         }
      }

      this.Q = (ButtonWidget)this.addDrawableChild(
         ButtonWidget.builder(Text.literal("OFF"), var1x -> this.H()).dimensions(var4 + 14, var3 + 13, 60, 18).build()
      );
      String var21;
      if (MaterialPalette.H()) {
         var21 = "ON";
      } else {
         var21 = "OFF";
      }

      this.I = (ButtonWidget)this.addDrawableChild(
         ButtonWidget.builder(Text.literal("MapArt: " + var21), var1x -> this.M()).dimensions(var4 - 76, var3 + 13, 86, 18).build()
      );
      int var25 = var3 + 350;
      int var9 = var2 + 18;
      int var14;
      if (AutoBuildClient.D != null) {
         var14 = Math.max(1, AutoBuildClient.D.Y);
      } else {
         var14 = 5;
      }

      int var12;
      if (AutoBuildClient.D != null) {
         var12 = Math.max(1, AutoBuildClient.D.Z);
      } else {
         var12 = 3;
      }

      int var13;
      if (AutoBuildClient.D != null) {
         var13 = Math.max(1, AutoBuildClient.D.G);
      } else {
         var13 = 3;
      }

      this.A = this.A(var9, var25, 36, var14);
      this.E = this.A(var9 + 36 + 6, var25, 36, var12);
      this.H = this.A(var9 + (36 + 6) * 2, var25, 36, var13);
      int var10 = var9 + (36 + 6) * 3 + 8;
      this.R = (ButtonWidget)this.addDrawableChild(
         ButtonWidget.builder(Text.literal(AutoMineController.D()), var1x -> this.I()).dimensions(var10, var25, 88, 20).build()
      );
      this.D = (ButtonWidget)this.addDrawableChild(
         ButtonWidget.builder(Text.literal("Start Mine"), var1x -> this.B()).dimensions(var10 + 88 + 6, var25, 68, 20).build()
      );
      String var22;
      if (PreviewBounds.A()) {
         var22 = "Hide Box";
      } else {
         var22 = "Preview";
      }

      this.M = (ButtonWidget)this.addDrawableChild(
         ButtonWidget.builder(Text.literal(var22), var1x -> this.D()).dimensions(var10 + 88 + 68 + 12, var25, 76, 20).build()
      );
   }

   private void C(int var1) {
      switch (var1) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
            this.B(var1);
            break;
         case 5:
            this.A(0);
            break;
         case 6:
            this.A(1);
            break;
         case 7:
            this.B(5);
            break;
         case 8:
            this.A(3);
            break;
         case 9:
            this.A(4);
            break;
         case 10:
            this.A(7);
      }
   }

   private void D() {
      MaterialTotals.A(AutoMineController.C(A(this.A, 5), A(this.E, 3), A(this.H, 3)));
      this.A();
   }

   private TextFieldWidget A(int var1, int var2, int var3, int var4) {
      TextFieldWidget var5 = new TextFieldWidget(this.textRenderer, var1, var2, var3, 18, Text.literal("size"));
      Element var6 = this.addDrawableChild(var5);
      ((TextFieldWidget)var6).setText(String.valueOf(var4));
      ((TextFieldWidget)var6).setMaxLength(2);
      ((TextFieldWidget)var6).setTextPredicate(var0 -> var0.matches("\\d{0,2}"));
      return (TextFieldWidget)var6;
   }

   private void B(int var1) {
      switch (var1) {
         case 0:
            this.K();
            break;
         case 1:
            AutoBuildClient.F.B();
            this.A();
            break;
         case 2:
            AutoBuildClient.F.C();
            this.A();
            break;
         case 3:
            AutoBuildClient.F.D();
            this.A();
            break;
         case 4:
            this.G();
            break;
         case 5:
            this.C();
      }
   }

   private void A(int var1) {
      switch (var1) {
         case 0:
            this.J();
            break;
         case 1:
            this.L();
            break;
         case 2:
            this.E();
            break;
         case 3:
            BlockSelection.B();
            this.A();
            break;
         case 4:
            BlockSelection.A();
            this.A();
            break;
         case 5:
            this.H();
            break;
         case 6:
            this.N();
            break;
         case 7:
            this.F();
      }
   }

   private void K() {
      try {
         Path var2 = Files.createDirectories(AutoBuildClient.F.C);
         Util.getOperatingSystem().open(AutoBuildClient.F.C);
      } catch (Exception var3) {
         MaterialTotals.A("Could not open folder: " + var3);
      }
   }

   private String A(Item var1) {
      return var1.getDefaultStack().getName().getString();
   }

   private void G() {
      MaterialPalette var2 = AutoBuildClient.F.D;
      if (AutoBuildClient.F.D == null) {
         MaterialTotals.A("No schematic selected.");
      } else {
         MinecraftClient var3 = MinecraftClient.getInstance();
         SchematicMaterialsScreen var1 = new SchematicMaterialsScreen(this, var2);
         var3.setScreen(var1);
      }
   }

   private void J() {
      MaterialPalette var1 = AutoBuildClient.F.D;
      if (AutoBuildClient.F.D == null) {
         MaterialTotals.A("No schematic selected to preview.");
      } else {
         MaterialTotals.A(LitematicaPreview.B(var1, BlockSelection.E()));
         this.A();
      }
   }

   private void L() {
      AuctionBuyController.B(AutoBuildClient.F.D);
   }

   private void E() {
      AuctionBuyController.A(AutoBuildClient.F.D);
   }

   private void N() {
      PriceCollectionController.B(AutoBuildClient.F.D);
   }

   private void C() {
      MaterialPalette var1 = AutoBuildClient.F.D;
      if (AutoBuildClient.F.D == null) {
         MaterialTotals.A("No schematic selected.");
      } else {
         MaterialTotals.A("Fetching prices from donut.auction...");
         Thread var2 = new Thread(() -> {
            if (!DonutAuctionPrices.E()) {
               boolean var3 = DonutAuctionPrices.G();
            }

            CurrencyFormatter.MaterialCostSummary var2x = CurrencyFormatter.estimateMaterialCosts(var1);
            MinecraftClient.getInstance().execute(() -> {
               if (!var2x.pricesLoaded) {
                  String var24;
                  if (DonutAuctionPrices.D() == null) {
                     var24 = "unknown error";
                  } else {
                     var24 = DonutAuctionPrices.D();
                  }

                  MaterialTotals.A("No price data from donut.auction: " + var24);
               }

               List var2xx = var2x.materials.stream().sorted(Comparator.<CurrencyFormatter.MaterialCost>comparingDouble(var0 -> {
                  double var1xxx;
                  if (var0.unitPrice == null) {
                     var1xxx = -1.0;
                  } else {
                     var1xxx = var0.totalCost;
                  }

                  return var1xxx;
               }).reversed()).toList();
               StringBuilder var3x = new StringBuilder();
               StringBuilder var6 = var3x.append("Estimate: ");
               int var4 = 0;
               Iterator var5 = var2xx.iterator();

               while (true) {
                  boolean var7 = var5.hasNext();
                  if (!var7) {
                     if (var3x.length() > 2) {
                        MaterialTotals.A(var3x.toString());
                     }

                     int var23 = var2x.pricedMaterialCount;
                     int var34 = var2x.materials.size();
                     String var37;
                     if (var2x.unpricedMaterialCount > 0) {
                        var37 = " (press " + A(AutoBuildClient.C) + " to measure the rest in-game)";
                     } else {
                        var37 = "";
                     }

                     MaterialTotals.A("Priced: " + var23 + "/" + var34 + var37);
                     if (var2x.pricedMaterialCount > 0) {
                        MaterialTotals.A("Total estimated cost: " + CurrencyFormatter.formatCurrency(var2x.totalCost));
                     }

                     return;
                  }

                  Object var8 = var5.next();
                  if (var4 > 0) {
                     StringBuilder var9 = var3x.append(", ");
                  }

                  Double var10 = ((CurrencyFormatter.MaterialCost)var8).unitPrice;
                  if (var10 == null) {
                     Item var35 = ((CurrencyFormatter.MaterialCost)var8).item;
                     String var25 = this.A(var35);
                     StringBuilder var11 = var3x.append(var25);
                     StringBuilder var12 = var11.append(" x");
                     long var26 = ((CurrencyFormatter.MaterialCost)var8).quantity;
                     StringBuilder var13 = var12.append(var26);
                     StringBuilder var14 = var13.append(" (no data)");
                  } else {
                     Item var36 = ((CurrencyFormatter.MaterialCost)var8).item;
                     String var28 = this.A(var36);
                     StringBuilder var18 = var3x.append(var28);
                     StringBuilder var19 = var18.append(" x");
                     long var29 = ((CurrencyFormatter.MaterialCost)var8).quantity;
                     StringBuilder var20 = var19.append(var29);
                     StringBuilder var21 = var20.append(" = ");
                     double var31 = ((CurrencyFormatter.MaterialCost)var8).totalCost;
                     String var33 = CurrencyFormatter.formatCurrency(var31);
                     StringBuilder var22 = var21.append(var33);
                  }

                  int var15 = ++var4 % 4;
                  if (var15 == 0) {
                     String var16 = var3x.toString();
                     MaterialTotals.A(var16);
                     var3x.setLength(0);
                     StringBuilder var17 = var3x.append("  ");
                  }
               }
            });
         }, "AutoBuild-Cost");
         var2.start();
      }
   }

   private static String A(KeyBinding var0) {
      String var1;
      if (var0 == null) {
         var1 = "the collect-prices key";
      } else {
         var1 = var0.getBoundKeyLocalizedText().getString();
      }

      return var1;
   }

   private void H() {
      if (AutoBuildController.E()) {
         AutoBuildController.f();
         MaterialTotals.A("Auto-build stopped.");
         this.A();
      } else {
         if (AutoMineController.C()) {
            AutoMineController.A();
         }

         BlockPos var2 = LitematicaPreview.B(AutoBuildClient.F.D);
         BlockPos var1 = var2;
         if (var2 == null) {
            var1 = BlockSelection.E();
         }

         MaterialTotals.A(AutoBuildController.A(AutoBuildClient.F.D, var1));
         this.A();
         if (AutoBuildController.E()) {
            MinecraftClient.getInstance().setScreen(null);
         }
      }
   }

   private void I() {
      AutoMineController.L();
      if (AutoBuildClient.D != null) {
         AutoBuildClient.D.P = AutoMineController.N().name();
         AutoBuildClient.D.B();
      }

      if (this.R != null) {
         this.R.setMessage(Text.literal(AutoMineController.D()));
      }

      MaterialTotals.A("Mine tool: " + AutoMineController.D());
   }

   private void B() {
      int var1 = A(this.A, 5);
      int var2 = A(this.E, 3);
      int var3 = A(this.H, 3);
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

      MaterialTotals.A(AutoMineController.B(var1, var2, var3));
      MinecraftClient.getInstance().setScreen(null);
   }

   private void F() {
      if (AutoBuildController.E()) {
         AutoBuildController.f();
         MaterialTotals.A("Auto-build stopped.");
      }

      if (AutoMineController.C()) {
         AutoMineController.A();
         MaterialTotals.A("Auto-mine stopped.");
      }

      if (BaritoneBridge.A()) {
         String var1 = BaritoneBridge.D();
         if (var1 != null) {
            MaterialTotals.A(var1);
         }
      }
   }

    private static int A(TextFieldWidget textFieldWidget, int n) {
        try {
            int n2 = Integer.parseInt(textFieldWidget.getText().trim());
            if (n2 <= 0) return n;
            return n2;
        }
        catch (NumberFormatException numberFormatException) {
            return n;
        }
    }

   private void A() {
      MaterialPalette var2 = AutoBuildClient.F.D;
      BlockPos var3 = LitematicaPreview.B(AutoBuildClient.F.D);
      String var4;
      if (var3 != null) {
         var4 = var3.toShortString() + " (preview pinned)";
      } else if (BlockSelection.B) {
         var4 = BlockSelection.A.toShortString();
      } else {
         var4 = "unset (uses player pos)";
      }

      String var6;
      if (var2 == null) {
         var6 = AutoBuildClient.F.A();
      } else {
         var6 = var2.B + " - " + var2.B();
      }

      this.N = var6 + "  |  Origin: " + var4;
      String var5;
      if (AutoBuildController.E()) {
         var5 = "RUNNING";
      } else {
         var5 = "idle";
      }

      String var7;
      if (AutoMineController.C()) {
         var7 = "RUNNING";
      } else {
         var7 = "idle";
      }

      String var1 = AutoMineController.D();
      String var8;
      if (AuctionBuyController.A()) {
         var8 = "on";
      } else {
         var8 = "off";
      }

      String var9;
      if (PriceCollectionController.B()) {
         var9 = "on";
      } else {
         var9 = "off";
      }

      this.O = "Build: " + var5 + "  |  Mine: " + var7 + " [" + var1 + "]  |  buy: " + var8 + "  |  prices: " + var9;
   }

   public void tick() {
      super.tick();
      this.A();
      if (this.C != null) {
         ButtonWidget var2 = this.C;
         String var10;
         if (AuctionBuyController.A() && !AuctionBuyController.C()) {
            var10 = "Stop";
         } else {
            var10 = "Buy";
         }

         var2.setMessage(Text.literal(var10));
      }

      if (this.P != null) {
         ButtonWidget var3 = this.P;
         String var11;
         if (AuctionBuyController.A() && AuctionBuyController.C()) {
            var11 = "Auto: ON";
         } else {
            var11 = "Auto";
         }

         var3.setMessage(Text.literal(var11));
      }

      if (this.G != null) {
         ButtonWidget var4 = this.G;
         String var17;
         if (LitematicaPreview.A()) {
            var17 = "Hide";
         } else {
            var17 = "Preview";
         }

         var4.setMessage(Text.literal(var17));
      }

      if (this.K != null) {
         ButtonWidget var5 = this.K;
         String var16;
         if (PriceCollectionController.B()) {
            var16 = "Stop";
         } else {
            var16 = "Prices";
         }

         var5.setMessage(Text.literal(var16));
      }

      if (this.Q != null) {
         boolean var1 = AutoBuildController.E();
         ButtonWidget var6 = this.Q;
         boolean var15;
         if (!var1 && !AutoBuildClient.F.E()) {
            var15 = false;
         } else {
            var15 = true;
         }

         var6.active = var15;
         String var12;
         if (var1) {
            var12 = "ON";
         } else {
            var12 = "OFF";
         }

         this.Q.setMessage(Text.literal(var12));
      }

      if (this.D != null) {
         ButtonWidget var7 = this.D;
         String var13;
         if (AutoMineController.C()) {
            var13 = "Stop Mine";
         } else {
            var13 = "Start Mine";
         }

         var7.setMessage(Text.literal(var13));
         this.D.active = true;
      }

      if (this.M != null) {
         ButtonWidget var8 = this.M;
         String var14;
         if (PreviewBounds.A()) {
            var14 = "Hide Mine Box";
         } else {
            var14 = "Preview Mine";
         }

         var8.setMessage(Text.literal(var14));
      }

      if (this.R != null) {
         this.R.setMessage(Text.literal(AutoMineController.D()));
         ButtonWidget var9 = this.R;
         boolean var18;
         if (AutoMineController.C()) {
            var18 = false;
         } else {
            var18 = true;
         }

         var9.active = var18;
      }
   }

   public void render(DrawContext var1, int var2, int var3, float var4) {
      int var5 = Math.min(440, this.width - 28);
      int var6 = Math.min(388, this.height - 24);
      int var7 = (this.width - var5) / 2;
      int var8 = (this.height - var6) / 2;
      A(var1, var7 - 2, var8 + 3, var7 + var5 + 2, var8 + var6 + 5, 1711276032);
      A(var1, var7, var8, var7 + var5, var8 + var6, -217247465);
      var1.fill(var7 + 16, var8 + 40, var7 + var5 - 16, var8 + 41, -14012359);
      var1.drawText(this.textRenderer, "Auto Builder", var7 + 18, var8 + 13, -854793, true);
      var1.drawText(this.textRenderer, "Keybind: " + A(AutoBuildClient.G), var7 + 18, var8 + 27, -8024679, false);
      String[] var9 = new String[]{
         "Open Folder",
         "Refresh",
         "Previous Schematic",
         "Next Schematic",
         "Show Materials",
         "Preview Schematic",
         "Buy Materials",
         "Estimate Cost",
         "Origin: Player",
         "Origin: Looking",
         "Stop All"
      };

      for (int var10 = 0; var10 < var9.length; var10++) {
         int var12 = var8 + 52;
         int var13 = var10 * 23;
         int var11 = var12 + var13;
         TextRenderer var14 = this.textRenderer;
         String var15 = var9[var10];
         int var16 = var7 + 22;
         int var17 = var11 + 5;
         var1.drawText(var14, var15, var16, var17, -2499100, false);
      }

      int var18 = var8 + 326;
      var1.fill(var7 + 16, var18, var7 + var5 - 16, var18 + 1, -14012359);
      var1.drawText(this.textRenderer, "Auto Mine", var7 + 18, var18 + 10, -1644050, true);
      super.render(var1, var2, var3, var4);
   }

   private static void A(DrawContext var0, int var1, int var2, int var3, int var4, int var5) {
      var0.fill(var1 + 6, var2, var3 - 6, var4, var5);
      var0.fill(var1 + 3, var2 + 1, var3 - 3, var4 - 1, var5);
      var0.fill(var1 + 1, var2 + 3, var3 - 1, var4 - 3, var5);
      var0.fill(var1, var2 + 6, var3, var4 - 6, var5);
   }

   public boolean shouldPause() {
      return false;
   }
}
