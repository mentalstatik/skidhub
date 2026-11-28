package com.zenya.module.modules.render;

import com.zenya.utils.RenderUtils;
import java.awt.Color;
import net.minecraft.util.math.Vec3d;

public final class VisualGeometry {
  private VisualGeometry() {}

  public static void ring(RenderUtils.WorldBatch b, Vec3d p, double r, Color c, float width) {
    for (int i = 0; i < 48; i++) {
      double a = i * Math.PI / 24, d = (i + 1) * Math.PI / 24;
      b.renderLine(
          c,
          p.add(Math.cos(a) * r, 0, Math.sin(a) * r),
          p.add(Math.cos(d) * r, 0, Math.sin(d) * r),
          width);
    }
  }

  public static void emissiveRing(RenderUtils.WorldBatch b, Vec3d p, double r, Color c, float width) {
    for (int i = 0; i < 64; i++) {
      double a = i * Math.PI / 32, d = (i + 1) * Math.PI / 32;
      b.renderEmissiveLine(c, p.add(Math.cos(a) * r, 0, Math.sin(a) * r),
          p.add(Math.cos(d) * r, 0, Math.sin(d) * r), width);
    }
  }

  public static void band(RenderUtils.WorldBatch b, Vec3d p, double r, double thickness, Color c) {
    for (int i = 0; i < 48; i++) {
      double a = i * Math.PI / 24, d = (i + 1) * Math.PI / 24;
      double inner = Math.max(0, r - thickness);
      b.renderQuad(
          p.add(Math.cos(a) * r, 0, Math.sin(a) * r),
          p.add(Math.cos(d) * r, 0, Math.sin(d) * r),
          p.add(Math.cos(d) * inner, 0, Math.sin(d) * inner),
          p.add(Math.cos(a) * inner, 0, Math.sin(a) * inner),
          c);
    }
  }

  public static void diamond(RenderUtils.WorldBatch b, Vec3d p, double size, Color c) {
    Vec3d top = p.add(0, size, 0), bottom = p.add(0, -size, 0);
    for (int i = 0; i < 4; i++) {
      double a = i * Math.PI / 2, d = (i + 1) * Math.PI / 2;
      Vec3d v = p.add(Math.cos(a) * size * .6, 0, Math.sin(a) * size * .6),
          w = p.add(Math.cos(d) * size * .6, 0, Math.sin(d) * size * .6);
      b.renderLine(c, v, w, 1.4f);
      b.renderLine(c, top, v, 1.4f);
      b.renderLine(c, bottom, v, 1.4f);
    }
  }

  public static void emissiveDiamond(RenderUtils.WorldBatch b, Vec3d p, double size, Color c, float width) {
    Vec3d top = p.add(0, size, 0), bottom = p.add(0, -size, 0);
    for (int i = 0; i < 4; i++) {
      double a = i * Math.PI / 2, d = (i + 1) * Math.PI / 2;
      Vec3d v = p.add(Math.cos(a) * size * .6, 0, Math.sin(a) * size * .6);
      Vec3d w = p.add(Math.cos(d) * size * .6, 0, Math.sin(d) * size * .6);
      b.renderEmissiveLine(c, v, w, width);
      b.renderEmissiveLine(c, top, v, width);
      b.renderEmissiveLine(c, bottom, v, width);
    }
  }

  public static void glow(RenderUtils.WorldBatch b, Vec3d p, double size, Color c) {
    Vec3d right = b.getViewRight(), up = b.getViewUp();
    for (int layer = 3; layer >= 1; layer--) {
      double s = size * layer;
      Color tint =
          new Color(
              c.getRed(),
              c.getGreen(),
              c.getBlue(),
              Math.max(1, c.getAlpha() / (layer * layer * 2)));
      b.renderQuad(
          p.subtract(right.multiply(s)),
          p.add(up.multiply(s)),
          p.add(right.multiply(s)),
          p.subtract(up.multiply(s)),
          tint);
    }
  }
}
