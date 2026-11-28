package com.nexonclient.render;

import com.nexonclient.gui.ThemeColors;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import java.awt.Color;

public final class NexonPaint {
   public static final int STEEL_LIGHT = -1643531;
   public static final int STEEL_DARK = -8549466;
   public final ModeSetting mode;
   public final ColorSetting primary;
   public final ColorSetting secondary;
   public final SliderSetting flow;

   public NexonPaint(Module module, int defaultPrimary, int defaultSecondary) {
      this.mode = module.addSetting(new ModeSetting("Colors", new String[]{"Nexon", "Custom", "Gradient", "Rainbow"}, "Nexon"));
      this.primary = module.addSetting(new ColorSetting("Primary", defaultPrimary));
      this.secondary = module.addSetting(new ColorSetting("Secondary", defaultSecondary));
      this.flow = module.addSetting(new SliderSetting("Color speed", 0.0F, 3.0F, 1.0F, 0.1F, "x"));
      this.primary.visibleWhen(() -> this.mode.is("Custom") || this.mode.is("Gradient"));
      this.secondary.visibleWhen(() -> this.mode.is("Gradient"));
      this.flow.visibleWhen(() -> !this.mode.is("Custom"));
   }

   private double time() {
      return System.currentTimeMillis() / 1000.0 * this.flow.getFloat();
   }

   public int at(double t) {
      double wave = 0.5 + 0.5 * Math.sin((t + this.time() * 0.35) * Math.PI * 2.0);
      String var5 = this.mode.get();

      return switch (var5) {
         case "Custom" -> this.primary.get() | 0xFF000000;
         case "Gradient" -> lerp(this.primary.get(), this.secondary.get(), (float)wave);
         case "Rainbow" -> Color.HSBtoRGB((float)((t + this.time() * 0.15) % 1.0 + 1.0) % 1.0F, 0.6F, 1.0F) | 0xFF000000;
         default -> lerp(ThemeColors.steelLight(), ThemeColors.steelDark(), (float)wave);
      };
   }

   public int main() {
      String var1 = this.mode.get();

      return switch (var1) {
         case "Custom", "Gradient" -> this.primary.get() | 0xFF000000;
         case "Rainbow" -> this.at(0.0);
         default -> ThemeColors.steelLight();
      };
   }

   public static int alpha(int color, float a) {
      int na = Math.max(0, Math.min(255, Math.round(255.0F * a)));
      return na << 24 | color & 16777215;
   }

   public static int lerp(int a, int b, float t) {
      t = Math.max(0.0F, Math.min(1.0F, t));
      int ar = a >> 16 & 0xFF;
      int ag = a >> 8 & 0xFF;
      int ab = a & 0xFF;
      int br = b >> 16 & 0xFF;
      int bg = b >> 8 & 0xFF;
      int bb = b & 0xFF;
      return 0xFF000000 | Math.round(ar + (br - ar) * t) << 16 | Math.round(ag + (bg - ag) * t) << 8 | Math.round(ab + (bb - ab) * t);
   }
}
