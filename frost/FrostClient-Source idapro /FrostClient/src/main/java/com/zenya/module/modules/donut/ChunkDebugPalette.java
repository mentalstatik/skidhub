package com.zenya.module.modules.donut;

import java.awt.Color;

public final class ChunkDebugPalette {
  private ChunkDebugPalette() {}

  public static Color shade(Color base, double u, double v, double time, float opacity) {
    float[] hsv = Color.RGBtoHSB(base.getRed(), base.getGreen(), base.getBlue(), null);
    double wave = .5 + .5 * Math.sin(u * 5.4 - v * 3.8 + time * .55);
    double second = .5 + .5 * Math.sin(v * 6.2 + u * 2.7 - time * .37);
    float hue = (float) (hsv[0] + .035 * Math.sin((u + v) * 4 - time * .3));
    float brightness = (float) Math.min(1, hsv[2] * (.42 + .40 * wave + .18 * second));
    Color c =
        Color.getHSBColor(hue, Math.min(1, hsv[1] * (float) (.85 + .15 * second)), brightness);
    return new Color(
        c.getRed(),
        c.getGreen(),
        c.getBlue(),
        Math.max(0, Math.min(255, Math.round(opacity * 255))));
  }
}
