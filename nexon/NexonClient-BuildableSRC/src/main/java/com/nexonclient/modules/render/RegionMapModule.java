package com.nexonclient.modules.render;

import com.nexonclient.gui.Gfx;
import com.nexonclient.gui.HudStyle;
import com.nexonclient.gui.HudWidget;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Colors;
import com.nexonclient.util.Keys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import org.joml.Matrix3x2fStack;

public class RegionMapModule extends Module implements HudWidget {
   private static final int SIZE = 9;
   private static final int FINE = 18;
   private static final int CELL = 50000;
   private static final int FINE_CELL = 25000;
   private static final int MIN = -225000;
   private static final int[][] IDS = new int[][]{
      {82, 100, 101, 102, 103, 104, 105, 106, 91},
      {83, 44, 75, 42, 41, 40, 39, 38, 92},
      {84, 45, 14, 13, 12, 11, 10, 37, 93},
      {85, 46, 74, 3, 2, 1, 25, 36, 94},
      {86, 47, 72, 71, -5, 4, 24, 35, 95},
      {87, 51, 17, 9, 8, 7, 23, 34, 96},
      {88, 54, 18, 61, 62, 21, 22, 33, 97},
      {89, 26, 27, 28, 29, 30, 59, 32, 98},
      {90, 107, 108, 109, 110, 111, 112, 113, 99}
   };
   private static final String[] SERVERS = new String[]{
      "OONNNNNNEEEEEEEEEE",
      "OONNNNNNEEEEEEEEEE",
      "OONNNNNNEEEEEEEEEE",
      "OONNNNNNEEEEEEEEEE",
      "OONNNNNNEEEEEEEEEE",
      "OONNNNNNEEEEEEEEEE",
      "OOOOOONNEEEEEEEEEE",
      "OOOOOONNEEEEEEEEEE",
      "AAAAAAAAEEEEEEEEEE",
      "AAAAAAAAEEEEEEEEEE",
      "AAWWWWCCCCCCCCCCEE",
      "AAWWWWCCCCCCCCCCEE",
      "AAWWWWCCCCCCCCCCEE",
      "AAWWWWCCCCCCCCCCEE",
      "CCWWCCCCCCCCCCCCCC",
      "CCWWCCWCCCCCCCCCCC",
      "CCWWWWWWWWWWWWCCCC",
      "CCWWWWWWWWWWWWCCCC"
   };
   private static final int[][] RTPS = new int[][]{
      {8942, 1460, 3186, 3169, 2964, 2366, 3160, 2245, 594, 527, 433, 865, 104, 89, 688, 565, 853, 102},
      {5597, 1473, 3343, 3139, 2987, 2517, 3113, 2188, 594, 632, 371, 915, 97, 89, 649, 546, 790, 97},
      {5988, 1834, 4104, 2951, 5021, 6773, 3730, 2044, 6137, 4063, 6085, 3437, 4580, 1864, 5381, 4559, 805, 581},
      {10154, 1937, 4231, 3247, 5096, 6315, 3804, 1909, 3833, 4008, 4043, 4440, 4015, 1854, 4341, 4974, 860, 595},
      {10368, 2302, 4178, 4128, 4501, 4044, 5603, 4386, 1229, 788, 182, 191, 1096, 1630, 915, 737, 794, 602},
      {17339, 2263, 4262, 4313, 4496, 3822, 5389, 4632, 1218, 871, 159, 180, 1150, 1639, 935, 811, 811, 566},
      {12869, 1563, 4444, 5407, 3307, 2413, 3836, 2197, 810, 950, 246, 218, 1576, 1049, 1149, 1028, 734, 1177},
      {18196, 1647, 4722, 5619, 3404, 2341, 3918, 2210, 844, 998, 220, 218, 1520, 979, 1068, 1035, 660, 1252},
      {979, 948, 4954, 3045, 12264, 12491, 16449, 15753, 36, 37, 1053, 4003, 111, 86, 955, 1157, 669, 1229},
      {1033, 975, 4996, 3197, 13566, 13212, 3260, 6741, 22, 28, 1038, 4189, 127, 86, 922, 1127, 654, 1206},
      {3215, 2294, 2805, 3117, 1613, 3142, 1543, 1492, 1319, 729, 1127, 3326, 0, 598, 443, 3075, 1018, 848},
      {2982, 2249, 2878, 3070, 1811, 3027, 1613, 1473, 1260, 794, 1075, 3550, 15433, 575, 449, 2, 939, 902},
      {425, 1383, 4196, 2201, 2978, 2386, 1576, 881, 1025, 1087, 1616, 900, 853, 821, 1833, 976, 627, 611},
      {405, 1542, 4315, 2215, 3019, 2371, 1467, 829, 881, 1052, 1652, 887, 785, 4120, 4, 968, 602, 734},
      {2639, 2633, 2098, 1042, 3562, 458, 3957, 3996, 2980, 3031, 3350, 2232, 4333, 427, 3126, 2484, 1895, 1},
      {2531, 2538, 2149, 1185, 7, 439, 4, 3, 3071, 2787, 1, 3410, 2984, 439, 1, 2, 2297, 3474},
      {2420, 0, 1074, 8254, 4405, 13751, 9721, 1601, 1237, 9403, 807, 1957, 2780, 1720, 355, 0, 350, 0},
      {181, 164, 1090, 10516, 9625, 10319, 9203, 1521, 1143, 8676, 858, 2046, 2717, 1790, 321, 2114, 342, 1799}
   };
   private static final Set<Integer> GLITCHED = Set.of(89, 90, 97, 101, 103, 104);
   private static final Set<Integer> BALTOP = Set.of(4, 5, 8, 30);
   private static final Set<Integer> OTHER_BASES = Set.of(2, 7, 28, 29, 32, 34, 59, 86, 88, 98, 99, 109, 112, 113);
   private static final RegionMapModule.Rating[][] RATINGS = rate();
   public final ModeSetting mode = this.addSetting(new ModeSetting("Map mode", new String[]{"Bases", "Servers", "Regions"}, "Bases"));
   public final KeybindSetting switchKey = this.addSetting(new KeybindSetting("Switch view key", "Cycles Bases, Servers and Regions.", -1));
   public final BooleanSetting numbers = this.addSetting(new BooleanSetting("Region numbers", true));
   public final BooleanSetting tags = this.addSetting(
      new BooleanSetting("Map tags", "Glitched, baltop and other-bases regions from the DonutSMP region map.", true)
   );
   public final BooleanSetting nearby = this.addSetting(new BooleanSetting("Best nearby", "Where the closest Best-for-bases area is from you.", true));
   public final BooleanSetting legend = this.addSetting(new BooleanSetting("Colour key", true));
   public final BooleanSetting coords = this.addSetting(new BooleanSetting("Show coordinates", true));
   public final ModeSetting font = this.addSetting(
      new ModeSetting(
         "Text style",
         "Sharp is the game's own pixel font and stays crisp and readable even on a small map. Smooth is the Nexon font.",
         new String[]{"Sharp", "Smooth"},
         "Sharp"
      )
   );
   public final SliderSetting textSize = this.addSetting(
      new SliderSetting("Text size", "Makes the words bigger without making the map bigger.", 0.8F, 2.0F, 1.0F, 0.05F, "x")
   );
   public final SliderSetting opacity = this.addSetting(new SliderSetting("Background opacity", 0.1F, 1.0F, 0.7F, 0.05F));
   private final SliderSetting xPercent = this.addSetting(new SliderSetting("Map X", 0.0F, 100.0F, 100.0F, 0.5F));
   private final SliderSetting yPercent = this.addSetting(new SliderSetting("Map Y", 0.0F, 100.0F, 2.0F, 0.5F));
   private final SliderSetting size = this.addSetting(new SliderSetting("Map size", 0.5F, 2.5F, 1.0F, 0.05F));
   private final float[] bounds = new float[4];
   private boolean keyWas;
   private float gui = 1.0F;
   private boolean sharp = true;

   private static RegionMapModule.Rating[][] rate() {
      int max = 0;

      for (int[] r : RTPS) {
         for (int v : r) {
            max = Math.max(max, v);
         }
      }

      double[][] score = new double[18][18];
      List<Double> live = new ArrayList<>();

      for (int z = 0; z < 18; z++) {
         for (int x = 0; x < 18; x++) {
            double cx = -225000.0 + (x + 0.5) * 25000.0;
            double cz = -225000.0 + (z + 0.5) * 25000.0;
            double r = Math.max(Math.abs(cx), Math.abs(cz)) / 225000.0;
            if (r < 0.12) {
               score[z][x] = -2.0;
            } else if (RTPS[z][x] < 40) {
               score[z][x] = -1.0;
            } else {
               double far = Math.max(0.0, Math.min(1.0, (r - 0.08) / 0.86));
               double busy = Math.log1p(RTPS[z][x]) / Math.log1p(max);
               score[z][x] = Math.pow(far, 1.2) * (0.25 + 0.75 * busy);
               live.add(score[z][x]);
            }
         }
      }

      Collections.sort(live);
      double best = live.get((int)(live.size() * 0.85));
      double good = live.get((int)(live.size() * 0.6));
      double ok = live.get((int)(live.size() * 0.3));
      RegionMapModule.Rating[][] out = new RegionMapModule.Rating[18][18];

      for (int z = 0; z < 18; z++) {
         for (int xx = 0; xx < 18; xx++) {
            double s = score[z][xx];
            out[z][xx] = s == -2.0
               ? RegionMapModule.Rating.SPAWN
               : (
                  s == -1.0
                     ? RegionMapModule.Rating.NO_RTP
                     : (
                        s >= best
                           ? RegionMapModule.Rating.BEST
                           : (s >= good ? RegionMapModule.Rating.GOOD : (s >= ok ? RegionMapModule.Rating.OK : RegionMapModule.Rating.PICKED))
                     )
               );
         }
      }

      return out;
   }

   public RegionMapModule() {
      super("Region Map", "DONUT", "DonutSMP region map: the best areas to find bases, and which server you're on.");
      this.xPercent.visibleWhen(() -> false);
      this.yPercent.visibleWhen(() -> false);
      this.size.visibleWhen(() -> false);
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   private void tick(MinecraftClient mc) {
      int k = this.switchKey.getValue();
      boolean down = this.isEnabled() && mc.currentScreen == null && k > 0 && Keys.isDown(mc.getWindow().getHandle(), k);
      if (down && !this.keyWas) {
         String next = this.mode.is("Bases") ? "Servers" : (this.mode.is("Servers") ? "Regions" : "Bases");
         this.mode.setValue(next);
         if (mc.player != null) {
            mc.player.sendMessage(Text.literal("§8[§fNexon§8] §7Region Map: §f" + next), true);
         }
      }

      this.keyWas = down;
   }

   private static int regionRgb(int id) {
      float h = Math.abs(id) * 0.618034F % 1.0F * 6.0F;
      float sat = 0.6F;
      float v = 0.92F;
      int i = (int)h;
      float f = h - i;
      float p = v * (1.0F - sat);
      float q = v * (1.0F - sat * f);
      float u = v * (1.0F - sat * (1.0F - f));
      float r;
      float g;
      float b;
      switch (i % 6) {
         case 0:
            r = v;
            g = u;
            b = p;
            break;
         case 1:
            r = q;
            g = v;
            b = p;
            break;
         case 2:
            r = p;
            g = v;
            b = u;
            break;
         case 3:
            r = p;
            g = q;
            b = v;
            break;
         case 4:
            r = u;
            g = p;
            b = v;
            break;
         default:
            r = v;
            g = p;
            b = q;
      }

      return (int)(r * 255.0F) << 16 | (int)(g * 255.0F) << 8 | (int)(b * 255.0F);
   }

   private static int axis(double v, int cell, int count) {
      int i = (int)Math.floor((v - -225000.0) / cell);
      return !(v < -225000.0) && i < count ? i : -1;
   }

   private static int argb(int rgb, float alpha) {
      return Colors.withAlpha(0xFF000000 | rgb, alpha);
   }

   private static Text pixel(String s, boolean bold) {
      return Text.literal(s);
   }

   private Text make(String s, boolean bold) {
      return (Text)(this.sharp ? pixel(s, bold) : (bold ? Ui.bold(s) : Ui.t(s)));
   }

   private static float rawWidth(Text t) {
      return Ui.font().getWidth(t);
   }

   private float scaleFor(float design) {
      float want = design * this.size.getFloat() * this.textSize.getFloat();
      return this.sharp ? Math.max(1.0F, (float)Math.round(want * this.gui * 1.25F)) / this.gui : Math.max(want, 1.15F / this.gui);
   }

   private float floorScale() {
      return this.sharp ? 1.0F / this.gui : 1.15F / this.gui;
   }

   private RegionMapModule.Fit fit(String s, boolean bold, float design, float maxW) {
      float sc = this.scaleFor(design);
      Text t = this.make(s, bold);
      float w = rawWidth(t) * sc;
      float min = this.floorScale();

      for (float step = this.sharp ? 1.0F / this.gui : sc * 0.1F; w > maxW && sc - step >= min - 1.0E-4F; w = rawWidth(t) * sc) {
         sc -= step;
      }

      if (w > maxW) {
         String cut = s;

         while (cut.length() > 1 && rawWidth(this.make(cut + "..", bold)) * sc > maxW) {
            cut = cut.substring(0, cut.length() - 1);
         }

         t = this.make(cut.trim() + "..", bold);
         w = rawWidth(t) * sc;
      }

      return new RegionMapModule.Fit(t, sc, w);
   }

   private void put(DrawContext ctx, RegionMapModule.Fit f, float x, float cy, int color, int align) {
      float tx = align == 1 ? x - f.width : (align == 2 ? x - f.width / 2.0F : x);
      float ty = cy - (this.sharp ? 3.5F : 4.5F) * f.scale;
      this.drawRaw(ctx, f.text, tx, ty, f.scale, color);
   }

   private void drawRaw(DrawContext ctx, Text t, float x, float y, float scale, int color) {
      int c = Gfx.fade(color);
      if (c >>> 24 >= 8) {
         if (this.sharp) {
            x = Math.round(x * this.gui) / this.gui;
            y = Math.round(y * this.gui) / this.gui;
         }

         Matrix3x2fStack m = ctx.getMatrices();
         m.pushMatrix();
         m.translate(x, y);
         m.scale(scale, scale);
         ctx.drawText(Ui.font(), t, 0, 0, c, false);
         m.popMatrix();
      }
   }

   private void text(DrawContext ctx, String s, boolean bold, float x, float cy, float design, int color, float maxW, int align) {
      this.put(ctx, this.fit(s, bold, design, maxW), x, cy, color, align);
   }

   public void render(DrawContext ctx) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && !mc.options.hudHidden) {
         HudStyle.frame();
         this.gui = Math.max(1.0F, (float)mc.getWindow().getFramebufferWidth() / Math.max(1, ctx.getScaledWindowWidth()));
         this.sharp = this.font.is("Sharp");
         boolean bases = this.mode.is("Bases");
         boolean regions = this.mode.is("Regions");
         float s = this.size.getFloat();
         float pad = 7.0F * s;
         float headH = 18.0F * s;
         float cell = 10.0F * s;
         float half = cell / 2.0F;
         float grid = cell * 9.0F;
         double px = mc.player.getX();
         double pz = mc.player.getZ();
         int col = axis(px, 50000, 9);
         int row = axis(pz, 50000, 9);
         int fcol = axis(px, 25000, 18);
         int frow = axis(pz, 25000, 18);
         boolean onMap = col >= 0 && row >= 0;
         RegionMapModule.Server here = onMap ? RegionMapModule.Server.of(SERVERS[frow].charAt(fcol)) : null;
         RegionMapModule.Rating rating = onMap ? RATINGS[frow][fcol] : null;
         String toward = bases && this.nearby.get() && onMap && rating != RegionMapModule.Rating.BEST ? bestNearby(px, pz) : null;
         float lineH = Math.max(10.0F * s, 8.0F * this.scaleFor(0.72F) * 1.2F);
         List<Object[]> keys = new ArrayList<>();
         if (this.legend.get()) {
            if (bases) {
               for (RegionMapModule.Rating r : new RegionMapModule.Rating[]{
                  RegionMapModule.Rating.BEST,
                  RegionMapModule.Rating.GOOD,
                  RegionMapModule.Rating.OK,
                  RegionMapModule.Rating.PICKED,
                  RegionMapModule.Rating.NO_RTP
               }) {
                  keys.add(new Object[]{r.label, r.rgb, r == rating, false});
               }

               if (this.tags.get()) {
                  keys.add(new Object[]{"Glitched (tag)", 11558143, false, true});
                  keys.add(new Object[]{"Baltop bases", 4891647, false, true});
                  keys.add(new Object[]{"Other bases", 14212323, false, true});
               }
            } else if (regions) {
               if (onMap) {
                  String[] dirs = new String[]{"NW", "N", "NE", "W", "Here", "E", "SW", "S", "SE"};

                  for (int dz = -1; dz <= 1; dz++) {
                     for (int dx = -1; dx <= 1; dx++) {
                        int rr = row + dz;
                        int cc = col + dx;
                        if (rr >= 0 && cc >= 0 && rr < 9 && cc < 9) {
                           int rid = Math.abs(IDS[rr][cc]);
                           keys.add(new Object[]{"#" + rid + "  " + dirs[(dz + 1) * 3 + dx + 1], regionRgb(rid), dz == 0 && dx == 0, false});
                        }
                     }
                  }
               }
            } else {
               for (RegionMapModule.Server sv : RegionMapModule.Server.values()) {
                  keys.add(new Object[]{sv.label, sv.rgb, sv == here, false});
               }
            }
         }

         float keySc = this.scaleFor(0.55F);
         float widestKey = 0.0F;

         for (Object[] k : keys) {
            widestKey = Math.max(widestKey, rawWidth(this.make((String)k[0], true)) * keySc);
         }

         int keyCols = widestKey <= grid / 2.0F - 9.5F * s ? 2 : 1;
         int keyRows = (keys.size() + keyCols - 1) / keyCols;
         float keyRow = Math.max(7.5F * s, 8.0F * keySc * 1.25F);
         float keyH = keyRows > 0 ? keyRow * keyRows + 4.0F * s : 0.0F;
         float infoH = 4.0F * s + lineH + (toward != null ? lineH : 0.0F);
         float coordH = this.coords.get() ? Math.max(11.0F * s, 8.0F * this.scaleFor(0.72F) * 1.3F) : 0.0F;
         float w = grid + pad * 2.0F;
         float h = pad + headH + grid + infoH + keyH + coordH + pad;
         float sw = ctx.getScaledWindowWidth();
         float sh = ctx.getScaledWindowHeight();
         float x = HudStyle.clamp(this.xPercent.getFloat() / 100.0F * (sw - w), w, sw);
         float y = HudStyle.clamp(this.yPercent.getFloat() / 100.0F * (sh - h), h, sh);
         this.bounds[0] = x;
         this.bounds[1] = y;
         this.bounds[2] = w;
         this.bounds[3] = h;
         int accent = HudStyle.accent() | 0xFF000000;
         HudStyle.panel(ctx, x, y, w, h, 8.0F * s, this.opacity.getFloat());
         Icons.draw(ctx, Icons.Type.MAP_PIN, x + pad, y + pad - 1.0F * s, 10.0F * s, here != null ? argb(here.rgb, 1.0F) : accent);
         int id = onMap ? IDS[row][col] : 0;
         RegionMapModule.Fit badge = this.fit(!onMap ? "Off map" : (id < 0 ? "#" + -id + " Spawn" : "#" + id), true, 0.8F, w * 0.5F);
         float bw = badge.width + 10.0F * s;
         int badgeColor = here != null ? argb(here.rgb, 0.9F) : argb(16733525, 0.9F);
         Ui.round(ctx, x + w - pad - bw, y + pad - 2.0F * s, bw, 12.0F * s, 6.0F * s, badgeColor);
         this.put(ctx, badge, x + w - pad - bw + 5.0F * s, y + pad + 4.0F * s, -15592681, 0);
         this.text(ctx, "Region", true, x + pad + 14.0F * s, y + pad + 4.0F * s, 1.0F, -1447444, x + w - pad - bw - (x + pad + 14.0F * s) - 4.0F * s, 0);
         float gx = x + pad;
         float gy = y + pad + headH;
         Ui.round(ctx, gx - 1.0F * s, gy - 1.0F * s, grid + 2.0F * s, grid + 2.0F * s, 3.0F * s, 1073741824);

         for (int fz = 0; fz < 18; fz++) {
            for (int fx = 0; fx < 18; fx++) {
               float cx = gx + fx * half;
               float cy = gy + fz * half;
               boolean mine = fz == frow && fx == fcol;
               int rgb = regions ? regionRgb(IDS[fz / 2][fx / 2]) : (bases ? RATINGS[fz][fx].rgb : RegionMapModule.Server.of(SERVERS[fz].charAt(fx)).rgb);
               float l = fx % 2 == 0 ? 0.6F : 0.0F;
               float t = fz % 2 == 0 ? 0.6F : 0.0F;
               float r = fx % 2 == 1 ? 0.6F : 0.0F;
               float b = fz % 2 == 1 ? 0.6F : 0.0F;
               Gfx.fill(ctx, cx + l, cy + t, cx + half - r, cy + half - b, argb(rgb, mine ? 0.95F : (regions ? 0.75F : 0.55F)));
            }
         }

         float numSc = this.scaleFor(0.42F);
         boolean numbersFit = this.numbers.get() && rawWidth(this.make("88", false)) * numSc <= cell - 1.0F * s && 8.0F * numSc <= cell;

         for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
               float cx = gx + c * cell;
               float cy = gy + r * cell;
               if (numbersFit) {
                  Text t = this.make(String.valueOf(Math.abs(IDS[r][c])), false);
                  float tw = rawWidth(t) * numSc;
                  float tx = cx + (cell - tw) / 2.0F;
                  float ty = cy + cell / 2.0F - (this.sharp ? 3.5F : 4.5F) * numSc;
                  this.drawRaw(ctx, t, tx + 1.0F / this.gui, ty + 1.0F / this.gui, numSc, -1610612736);
                  this.drawRaw(ctx, t, tx, ty, numSc, -218103809);
               }

               if (bases && this.tags.get()) {
                  int tag = tagColor(Math.abs(IDS[r][c]));
                  if (tag != 0) {
                     Gfx.circle(ctx, cx + cell - 2.0F * s, cy + 2.0F * s, 1.7F * s, -1073741824);
                     Gfx.circle(ctx, cx + cell - 2.0F * s, cy + 2.0F * s, 1.2F * s, 0xFF000000 | tag);
                  }
               }
            }
         }

         if (onMap) {
            Ui.outline(ctx, gx + col * cell - 0.5F * s, gy + row * cell - 0.5F * s, cell + 1.0F * s, cell + 1.0F * s, 1.5F * s, -1);
         }

         float mx = gx + (float)Math.max(0.0, Math.min((double)grid, (px - -225000.0) / 50000.0 * cell));
         float mz = gy + (float)Math.max(0.0, Math.min((double)grid, (pz - -225000.0) / 50000.0 * cell));
         double yaw = Math.toRadians(mc.player.getYaw());
         float dxx = (float)(-Math.sin(yaw));
         float dz = (float)Math.cos(yaw);

         for (int k = 3; k >= 1; k--) {
            float d = (1.8F + k * 1.7F) * s;
            Gfx.circle(ctx, mx + dxx * d, mz + dz * d, (1.2F - k * 0.2F) * s, Colors.withAlpha(-1, 1.0F - k * 0.22F));
         }

         Gfx.circle(ctx, mx, mz, 3.0F * s, -1728053248);
         Gfx.circle(ctx, mx, mz, 1.9F * s, -1);
         float iy = gy + grid + 4.0F * s;
         float lineMid = lineH * 0.34F;
         if (onMap) {
            Gfx.circle(ctx, gx + 2.5F * s, iy + lineMid, 2.5F * s, argb(here.rgb, 1.0F));
            float labelMax = grid - 7.5F * s;
            if (bases) {
               RegionMapModule.Fit rt = this.fit(rating.label, true, 0.72F, grid * 0.5F);
               this.put(ctx, rt, gx + grid, iy + lineMid, argb(rating.rgb, 1.0F), 1);
               labelMax -= rt.width + 3.0F * s;
            }

            this.text(ctx, here.label, true, gx + 7.5F * s, iy + lineMid, 0.72F, -1447444, labelMax, 0);
         } else {
            this.text(ctx, "Outside the region map", false, gx, iy + lineMid, 0.72F, -6644573, grid, 0);
         }

         iy += lineH;
         if (toward != null) {
            this.text(ctx, toward, false, gx, iy + lineMid, 0.68F, argb(RegionMapModule.Rating.BEST.rgb, 0.95F), grid, 0);
            iy += lineH;
         }

         float by = iy + 1.0F * s;
         if (!keys.isEmpty()) {
            float colW = grid / keyCols;
            float swatch = 5.0F * s;

            for (int i = 0; i < keys.size(); i++) {
               Object[] k = keys.get(i);
               float kx = gx + i % keyCols * colW;
               float ky = by + i / keyCols * keyRow;
               float mid = ky + keyRow * 0.4F;
               boolean cur = (Boolean)k[2];
               boolean dot = (Boolean)k[3];
               if (dot) {
                  Gfx.circle(ctx, kx + 2.5F * s, mid, 1.8F * s, 0xFF000000 | (Integer)k[1]);
               } else {
                  Ui.round(ctx, kx, mid - swatch / 2.0F, swatch, swatch, 1.5F * s, argb((Integer)k[1], cur ? 1.0F : 0.8F));
               }

               this.text(ctx, (String)k[0], cur, kx + 8.0F * s, mid, 0.55F, cur ? -1447444 : -6644573, colW - 8.0F * s - 1.5F * s, 0);
            }

            by += keyRow * keyRows + 4.0F * s;
         }

         if (this.coords.get()) {
            this.text(ctx, "X " + (int)Math.floor(px) + "   Z " + (int)Math.floor(pz), false, gx, by + coordH * 0.4F, 0.72F, -6644573, grid, 0);
         }
      }
   }

   private static int tagColor(int id) {
      if (GLITCHED.contains(id)) {
         return 11558143;
      } else if (BALTOP.contains(id)) {
         return 4891647;
      } else {
         return OTHER_BASES.contains(id) ? 14212323 : 0;
      }
   }

   private static String bestNearby(double px, double pz) {
      double bestD = Double.MAX_VALUE;
      double tx = 0.0;
      double tz = 0.0;

      for (int z = 0; z < 18; z++) {
         for (int x = 0; x < 18; x++) {
            if (RATINGS[z][x] == RegionMapModule.Rating.BEST) {
               double x0 = -225000.0 + x * 25000.0;
               double z0 = -225000.0 + z * 25000.0;
               double nx = Math.max(x0, Math.min(x0 + 25000.0, px));
               double nz = Math.max(z0, Math.min(z0 + 25000.0, pz));
               double d = Math.hypot(nx - px, nz - pz);
               if (d < bestD) {
                  bestD = d;
                  tx = x0 + 12500.0;
                  tz = z0 + 12500.0;
               }
            }
         }
      }

      if (bestD == Double.MAX_VALUE) {
         return null;
      } else {
         double ang = Math.toDegrees(Math.atan2(tx - px, -(tz - pz)));
         String[] dirs = new String[]{"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
         String dir = dirs[(int)Math.floor((ang + 360.0 + 22.5) % 360.0 / 45.0)];
         long k = Math.max(1L, Math.round(bestD / 1000.0));
         return "Best area: " + k + "k blocks " + dir;
      }
   }

   @Override
   public String widgetName() {
      return "Region Map";
   }

   @Override
   public boolean widgetVisible() {
      return this.isEnabled() && this.bounds[2] > 0.0F;
   }

   @Override
   public float[] widgetBounds() {
      return this.bounds;
   }

   @Override
   public void widgetMoveTo(float x, float y, float sw, float sh) {
      float w = this.bounds[2];
      float h = this.bounds[3];
      this.xPercent.setValue(Math.max(0.0F, Math.min(100.0F, x / Math.max(1.0F, sw - w) * 100.0F)));
      this.yPercent.setValue(Math.max(0.0F, Math.min(100.0F, y / Math.max(1.0F, sh - h) * 100.0F)));
   }

   @Override
   public void widgetScale(float amount) {
      this.size.setValue(Math.max(0.5F, Math.min(2.5F, Math.round((this.size.getFloat() + amount) * 100.0F) / 100.0F)));
   }

   private record Fit(Text text, float scale, float width) {
   }

   private static enum Rating {
      BEST("Best for bases", 4054148),
      GOOD("Good", 10213450),
      OK("OK", 15124554),
      PICKED("Picked over", 14708794),
      NO_RTP("No RTP spots", 10181072),
      SPAWN("Spawn", 5922665);

      final String label;
      final int rgb;

      private Rating(String label, int rgb) {
         this.label = label;
         this.rgb = rgb;
      }
   }

   private static enum Server {
      EU_CENTRAL("EU Central", 'C', 3438804),
      EU_WEST("EU West", 'W', 4171341),
      NA_EAST("NA East", 'E', 14179108),
      NA_WEST("NA West", 'N', 14526770),
      ASIA("Asia", 'A', 7686104),
      OCEANIA("Oceania", 'O', 13394523);

      final String label;
      final char letter;
      final int rgb;

      private Server(String label, char letter, int rgb) {
         this.label = label;
         this.letter = letter;
         this.rgb = rgb;
      }

      static RegionMapModule.Server of(char c) {
         for (RegionMapModule.Server s : values()) {
            if (s.letter == c) {
               return s;
            }
         }

         return EU_CENTRAL;
      }
   }
}
