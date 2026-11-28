package dev.larp.addon.hud;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.util.CellColorMode;
import dev.larp.addon.util.CellColorModeSetting;
import java.util.Arrays;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.renderer.Renderer2D;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;

public class RegionMap extends HudElement {
   public static final HudElementInfo<RegionMap> INFO;
   private static final double RS = 50000.0;
   private static final double WO = 225000.0;
   private static final int[] RI;
   private static final int[] RZ;
   private static final String[] ZN;
   private static final String[] SPN;
   private static final Color[] ZC;
   private static final Color[] SC;
   private static final int[] ST = bs();
   private static final Color P1 = new Color(25, 25, 25, 255);
   private static final Color P2 = new Color(10, 12, 18, 255);
   private static final Color G1 = new Color(15, 15, 15, 255);
   private static final Color G2 = new Color(58, 66, 82, 210);
   private static final Color PL = new Color(255, 50, 50, 255);
   private static final Color LD = new Color(18, 18, 34, 255);
   private static final double LC = 165.0;
   private static final double BC = 35.0;
   private static final double BL = 0.9;
   private static final double BG = 6.0;
   private static final double BW = 12.0;
   private static final double BD = 3.0;
   private final SettingGroup sgGeneral;
   private final SettingGroup sgDisplay;
   private final Setting<CellColorMode> tp;
   private final Setting<Double> scale;
   private final Setting<Double> transparency;
   private final Setting<Boolean> regionLabels;
   private final Setting<Boolean> numbers;
   private final Setting<Boolean> grid;
   private final Setting<Boolean> playerIndicator;
   private final Color tc;

   private static boolean il(Color var0) {
      double var14 = var0.r;
      double var10000 = 0.299 * var14;
      double var27 = var0.g;
      var10000 += 0.587 * var27;
      double var31 = var0.b;
      return var10000 + 0.114 * var31 > 165.0;
   }

   public RegionMap() {
      super(INFO);
      SettingGroup var25 = this.settings.getDefaultGroup();
      this.sgGeneral = var25;
      SettingGroup var28 = this.settings.createGroup("Display");
      this.sgDisplay = var28;
      Setting var31 = this.sgGeneral
         .add(new CellColorModeSetting(this, "type", "colour the cells by datacenter, or mark the basefinding spots", CellColorMode.A, null, null, null));
      this.tp = var31;
      Setting var34 = this.sgGeneral
         .add(
            new Builder()
               .name("scale")
               .description("size of the whole thing, cells and text together")
               .defaultValue(1.0)
               .range(0.5, 2.0)
               .sliderRange(0.5, 2.0)
               .build()
         );
      this.scale = var34;
      Setting var37 = this.sgGeneral
         .add(new Builder().name("transparency").description("how solid the board is").defaultValue(0.75).range(0.1, 1.0).sliderRange(0.1, 1.0).build());
      this.transparency = var37;
      Setting var40 = this.sgDisplay
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("region-labels")
               .description("list what each colour stands for")
               .defaultValue(true)
               .build()
         );
      this.regionLabels = var40;
      Setting var43 = this.sgDisplay
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("numbers")
               .description("write the region id inside each cell")
               .defaultValue(true)
               .build()
         );
      this.numbers = var43;
      Setting var46 = this.sgDisplay
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("grid")
               .description("draw lines between the cells")
               .defaultValue(true)
               .build()
         );
      this.grid = var46;
      Setting var49 = this.sgDisplay
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("player-indicator")
               .description("draw a dot where you are")
               .defaultValue(true)
               .build()
         );
      this.playerIndicator = var49;
      Color var50 = new Color();
      this.tc = var50;
   }

   private Color cp(int var1, boolean var2) {
      if (!var2) {
         int var17 = RZ[var1];
         return ZC[var17];
      } else {
         int var8 = ST[var1];
         return var8 == -1 ? null : SC[var8];
      }
   }

   private static void mk(int[] var0, int var1, double var2, double var4) {
      int var20 = (int)Math.floor((var2 + 225000.0) / 50000.0);
      int var29 = (int)Math.floor((var4 + 225000.0) / 50000.0);
      if (var20 >= 0 && var20 < 9 && var29 >= 0 && var29 < 9) {
         int var36 = var29 * 9 + var20;
         if (var0[var36] != -1) {
            int var47 = var0[var36];
            if (var1 >= var47) {
               return;
            }
         }

         var0[var36] = var1;
      }
   }

   @Override
   public void tick(HudRenderer var1) {
      double var13 = this.scale.get();
      double var15 = 315.0 * var13;
      double var17 = var15;
      double var19 = var15;
      if (this.regionLabels.get()) {
         String[] var47 = this.kn();
         double var22 = 0.0;

         for (String var65 : var47) {
            var22 = Math.max(var22, var1.textWidth(var65, true, var13));
         }

         var17 = var15 + (6.0 * var13 + 12.0 * var13 + 4.0 * var13 + var22);
         var19 = Math.max(var15, this.lrh(var1, var13) * var47.length);
      }

      double var72 = Math.max(var17, 1.0);
      double var97 = Math.max(var19, 1.0);
      this.setSize(var72, var97);
   }

   private static int[] bs() {
      int[] var7 = new int[81];
      Arrays.fill(var7, -1);
      mk(var7, 0, -200000.0, 200000.0);
      mk(var7, 0, -200000.0, 150000.0);
      mk(var7, 0, -100000.0, -200000.0);
      mk(var7, 0, 0.0, -200000.0);
      mk(var7, 0, 50000.0, -200000.0);
      mk(var7, 0, 200000.0, 100000.0);
      mk(var7, 1, 0.0, 0.0);
      mk(var7, 1, 50000.0, 0.0);
      mk(var7, 1, 0.0, 50000.0);
      mk(var7, 1, 50000.0, 150000.0);
      mk(var7, 2, -200000.0, 0.0);
      mk(var7, 2, -200000.0, 100000.0);
      mk(var7, 2, 0.0, -50000.0);
      mk(var7, 2, 50000.0, 50000.0);
      mk(var7, 2, 150000.0, 50000.0);
      mk(var7, 2, -50000.0, 150000.0);
      mk(var7, 2, 0.0, 150000.0);
      mk(var7, 2, 100000.0, 150000.0);
      mk(var7, 2, 150000.0, 150000.0);
      mk(var7, 2, 200000.0, 150000.0);
      mk(var7, 2, -50000.0, 200000.0);
      mk(var7, 2, 100000.0, 200000.0);
      mk(var7, 2, 150000.0, 200000.0);
      mk(var7, 2, 200000.0, 200000.0);
      return var7;
   }

   @Override
   public void render(HudRenderer var1) {
      double var20 = this.scale.get();
      double var22 = 35.0 * var20;
      double var24 = 9.0 * var22;
      double var26 = Math.max(1.0, var20);
      int var72 = (int)(this.transparency.get() * 255.0);
      boolean var76;
      if (this.tp.get() == CellColorMode.B) {
         var76 = true;
      } else {
         var76 = false;
      }

      boolean var29 = var76;
      Color var209;
      if (var76) {
         var209 = P2;
      } else {
         var209 = P1;
      }

      Color var30 = var209;
      this.tc.set(var209);
      this.tc.a = var72;
      double var214 = this.x;
      double var332 = this.y;
      var1.quad(var214, var332, var24, var24, this.tc);

      for (int var31 = 0; var31 < RI.length; var31++) {
         Color var189 = this.cp(var31, var29);
         if (var189 != null) {
            double var478 = this.x + var31 % 9 * var22;
            double var10000 = this.y + var31 / 9 * var22;
            this.tc.set(var189);
            this.tc.a = var72;
            double var251 = var478 + var26;
            double var361 = var10000 + var26;
            double var412 = var22 - var26 * 2.0;
            double var445 = var22 - var26 * 2.0;
            var1.quad(var251, var361, var412, var445, this.tc);
         }
      }

      if (this.grid.get()) {
         Color var187;
         if (var29) {
            var187 = G2;
         } else {
            var187 = G1;
         }

         Color var470 = var187;

         for (int var32 = 0; var32 <= 9; var32++) {
            double var223 = this.x + var32 * var22;
            double var341 = this.y;
            var1.quad(var223, var341, var26, var24, var470);
            double var227 = this.x;
            double var347 = this.y + var32 * var22;
            var1.quad(var227, var347, var24, var26, var470);
         }
      }

      if (this.numbers.get()) {
         double var471 = 0.9 * var20;

         for (int var33 = 0; var33 < RI.length; var33++) {
            String var109 = String.valueOf(RI[var33]);
            Color var111 = this.cp(var33, var29);
            Color var113;
            if (var111 == null) {
               var113 = var30;
            } else {
               var113 = var111;
            }

            boolean var114 = il(var113);
            boolean var330;
            if (!var114) {
               var330 = true;
            } else {
               var330 = false;
            }

            double var37 = var1.textWidth(var109, var330, var471);
            boolean var235;
            if (!var114) {
               var235 = true;
            } else {
               var235 = false;
            }

            double var39 = var1.textHeight(var235, var471);
            double var41 = this.x + var33 % 9 * var22 + (var22 - var37) / 2.0;
            double var373 = this.y + var33 / 9 * var22 + (var22 - var39) / 2.0;
            Color var427;
            if (var114) {
               var427 = LD;
            } else {
               var427 = Color.WHITE;
            }

            boolean var435;
            if (!var114) {
               var435 = true;
            } else {
               var435 = false;
            }

            var1.text(var109, var41, var373, var427, var435, var471);
         }
      }

      if (this.playerIndicator.get() && MeteorClient.mc.player != null) {
         double var416 = MeteorClient.mc.player.getX();
         double var449 = MeteorClient.mc.player.getZ();
         this.dd(var1, var22, var20, var416, var449);
      }

      if (this.regionLabels.get()) {
         String[] var154 = this.kn();
         Color[] var186;
         if (var29) {
            var186 = SC;
         } else {
            var186 = ZC;
         }

         Color[] var474 = var186;
         double var476 = this.lrh(var1, var20);
         double var480 = var1.textHeight(true, var20);
         double var484 = 12.0 * var20;
         double var486 = this.x + var24 + 6.0 * var20;

         for (int var488 = 0; var488 < var154.length; var488++) {
            double var43 = this.y + var488 * var476;
            Color var461 = var474[var488];
            var1.quad(var486, var43, var484, var484, var461);
            String var245 = var154[var488];
            double var315 = var486 + var484 + 4.0 * var20;
            double var389 = var43 + (var484 - var480) / 2.0;
            var1.text(var245, var315, var389, Color.WHITE, true, var20);
         }
      }
   }

   private double lrh(HudRenderer var1, double var2) {
      return Math.max(12.0 * var2, var1.textHeight(true, var2)) + 4.0 * var2;
   }

   private void dd(HudRenderer var1, double var2, double var4, double var6, double var8) {
      double var21 = (var6 + 225000.0) / 50000.0;
      double var23 = (var8 + 225000.0) / 50000.0;
      if (!(var21 < 0.0) && !(var21 >= 9.0) && !(var23 < 0.0) && !(var23 >= 9.0)) {
         double var25 = this.x + var21 * var2;
         double var27 = this.y + var23 * var2;
         double var29 = 3.0 * var4;
         double var17 = var29 + Math.max(1.0, var4);
         Runnable var76 = () -> {
            Renderer2D.COLOR.begin();
            HudDraw.dot(var1, var25, var27, var17, LD);
            HudDraw.dot(var1, var25, var27, var29, PL);
            Renderer2D.COLOR.render();
         };
         var1.post(var76);
      }
   }

   private String[] kn() {
      return this.tp.get() == CellColorMode.B ? SPN : ZN;
   }

   static {
      HudGroup var68 = LarpAddon.HUD_GROUP;
      INFO = new HudElementInfo<>(var68, "region-map", "donutsmp region grid and your place on it", RegionMap::new);
      int[] var26 = new int[]{
         82,
         100,
         101,
         102,
         103,
         104,
         105,
         106,
         91,
         83,
         44,
         75,
         42,
         41,
         40,
         39,
         38,
         92,
         84,
         45,
         14,
         13,
         12,
         11,
         10,
         37,
         93,
         85,
         46,
         74,
         3,
         2,
         1,
         25,
         36,
         94,
         86,
         47,
         72,
         71,
         5,
         4,
         24,
         35,
         95,
         87,
         51,
         17,
         9,
         8,
         7,
         23,
         34,
         96,
         88,
         54,
         18,
         61,
         62,
         21,
         22,
         33,
         97,
         89,
         26,
         27,
         28,
         29,
         30,
         59,
         32,
         98,
         90,
         107,
         108,
         109,
         110,
         111,
         112,
         113,
         99
      };
      RI = var26;
      int[] var28 = new int[]{
         5,
         3,
         3,
         3,
         2,
         2,
         2,
         2,
         2,
         5,
         3,
         3,
         3,
         2,
         2,
         2,
         2,
         2,
         5,
         3,
         3,
         3,
         2,
         2,
         2,
         2,
         2,
         5,
         5,
         5,
         3,
         2,
         2,
         2,
         2,
         2,
         4,
         4,
         4,
         4,
         2,
         2,
         2,
         2,
         2,
         4,
         1,
         1,
         0,
         0,
         0,
         0,
         0,
         2,
         4,
         1,
         1,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         1,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         0,
         1,
         1,
         1,
         1,
         1,
         1,
         1,
         0
      };
      RZ = var28;
      String[] var30 = new String[]{"euce", "euwe", "naea", "nawe", "asia", "ocea"};
      ZN = var30;
      String[] var32 = new String[]{"glitched", "baltop", "bases"};
      SPN = var32;
      Color[] var34 = new Color[6];
      Color var441 = new Color(235, 238, 250, 255);
      var34[0] = var441;
      Color var442 = new Color(186, 190, 235, 255);
      var34[1] = var442;
      Color var443 = new Color(120, 150, 225, 255);
      var34[2] = var443;
      Color var444 = new Color(58, 92, 190, 255);
      var34[3] = var444;
      Color var445 = new Color(128, 78, 200, 255);
      var34[4] = var445;
      Color var446 = new Color(78, 44, 130, 255);
      var34[5] = var446;
      ZC = var34;
      Color[] var36 = new Color[3];
      Color var447 = new Color(186, 110, 255, 255);
      var36[0] = var447;
      Color var448 = new Color(64, 140, 255, 255);
      var36[1] = var448;
      Color var449 = new Color(176, 188, 208, 255);
      var36[2] = var449;
      SC = var36;
   }
}
