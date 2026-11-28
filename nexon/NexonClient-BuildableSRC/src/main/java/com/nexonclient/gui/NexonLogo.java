package com.nexonclient.gui;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.geom.Path2D.Double;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import javax.imageio.ImageIO;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

public final class NexonLogo {
   private static Shape shape;
   private static Identifier worldTexture;
   private static BufferedImage logo;
   private static boolean logoLoaded;

   private static Shape shape() {
      if (shape == null) {
         Double n = slanted(
            165.0, 0.0, 663.0, 0.0, 325.0, 78.0, 325.0, 168.0, 515.0, 168.0, 325.0, 246.0, 325.0, 246.0, 663.0, 168.0, 663.0, 78.0, 473.0, 78.0, 663.0
         );
         Double c = slanted(165.0, 296.0, 383.0, 336.0, 325.0, 566.0, 325.0, 548.0, 401.0, 384.0, 401.0, 384.0, 587.0, 548.0, 587.0, 530.0, 663.0, 296.0, 663.0);
         Area a = new Area(n);
         a.add(new Area(c));
         shape = a;
      }

      return shape;
   }

   private static Double slanted(double x0, double... xy) {
      Double p = new Double();

      for (int i = 0; i < xy.length; i += 2) {
         double x = x0 + xy[i] + (663.0 - xy[i + 1]) * 0.47;
         if (i == 0) {
            p.moveTo(x, xy[i + 1]);
         } else {
            p.lineTo(x, xy[i + 1]);
         }
      }

      p.closePath();
      return p;
   }

   private static BufferedImage logo() {
      if (!logoLoaded) {
         logoLoaded = true;

         try (InputStream in = NexonLogo.class.getResourceAsStream("/assets/nexonclient/icon.png")) {
            logo = in == null ? null : ImageIO.read(in);
         } catch (Exception var5) {
            logo = null;
         }
      }

      return logo;
   }

   public static Identifier worldTexture() {
      if (worldTexture == null) {
         int size = 256;
         BufferedImage img = new BufferedImage(size, size, 2);
         Graphics2D g = img.createGraphics();
         g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         paintShape(g, size, size, 16777215, 1.6F);
         g.dispose();
         NativeImage image = new NativeImage(size, size, false);

         for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
               image.setColorArgb(x, y, img.getRGB(x, y) >>> 24 << 24 | 16777215);
            }
         }

         worldTexture = Identifier.of("nexonclient", "nc_mark_world");
         MinecraftClient.getInstance().getTextureManager().registerTexture(worldTexture, new NativeImageBackedTexture(() -> "nexonclient_nc_mark", image));
      }

      return worldTexture;
   }

   public static void draw(DrawContext ctx, float x, float y, float size, int glowColor, float glowStrength) {
      int glow = glowColor & 16777215;
      int strength = Math.round(Math.max(0.0F, Math.min(1.0F, glowStrength)) * 100.0F);
      Gfx.image(ctx, "nc_logo_" + Integer.toHexString(glow) + "_" + strength, x, y, size, size, -1, (g, w, h) -> paint(g, w, h, glow, strength / 100.0F));
   }

   private static void paint(Graphics2D g, int w, int h, int glow, float strength) {
      BufferedImage img = logo();
      if (img == null) {
         paintShape(g, w, h, glow, strength);
      } else {
         g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         g.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
         g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
         double inset = w * 0.08;
         double side = w - inset * 2.0;
         double arc = side * 0.36;
         RoundRectangle2D tile = new java.awt.geom.RoundRectangle2D.Double(inset, inset, side, side, arc, arc);
         if (strength > 0.0F) {
            g.setColor(new Color(glow));
            float[] widths = new float[]{0.12F, 0.08F, 0.05F, 0.025F};
            float[] alphas = new float[]{0.06F, 0.09F, 0.13F, 0.2F};

            for (int i = 0; i < widths.length; i++) {
               g.setComposite(AlphaComposite.getInstance(3, Math.min(1.0F, alphas[i] * strength)));
               g.setStroke(new BasicStroke(w * widths[i], 1, 1));
               g.draw(tile);
            }
         }

         g.setComposite(AlphaComposite.SrcOver);
         int iw = img.getWidth();
         int ih = img.getHeight();
         int m = Math.round(iw * 0.075F);
         g.setClip(tile);
         g.drawImage(
            img, (int)Math.round(inset), (int)Math.round(inset), (int)Math.round(inset + side), (int)Math.round(inset + side), m, m, iw - m, ih - m, null
         );
         g.setClip(null);
      }
   }

   private static void paintShape(Graphics2D g, int w, int h, int glow, float strength) {
      Shape base = shape();
      Rectangle2D b = base.getBounds2D();
      double scale = Math.min(w * 0.72 / b.getWidth(), h * 0.72 / b.getHeight());
      AffineTransform at = new AffineTransform();
      at.translate(w / 2.0, h / 2.0);
      at.scale(scale, scale);
      at.translate(-b.getCenterX(), -b.getCenterY());
      Shape mark = at.createTransformedShape(base);
      if (strength > 0.0F) {
         Color c = new Color(glow);
         float[] widths = new float[]{0.16F, 0.11F, 0.07F, 0.04F};
         float[] alphas = new float[]{0.05F, 0.08F, 0.12F, 0.18F};
         g.setColor(c);

         for (int i = 0; i < widths.length; i++) {
            g.setComposite(AlphaComposite.getInstance(3, Math.min(1.0F, alphas[i] * strength)));
            g.setStroke(new BasicStroke(h * widths[i], 1, 1));
            g.draw(mark);
         }
      }

      g.setComposite(AlphaComposite.SrcOver);
      Rectangle2D mb = mark.getBounds2D();
      g.setPaint(new GradientPaint(0.0F, (float)mb.getMinY(), new Color(13224916), 0.0F, (float)mb.getMaxY(), new Color(7238268)));
      g.fill(mark);
      g.setPaint(new GradientPaint(0.0F, (float)mb.getMinY(), new Color(255, 255, 255, 235), 0.0F, (float)mb.getMaxY(), new Color(200, 204, 214, 150)));
      g.setStroke(new BasicStroke((float)Math.max(1.0, h * 0.012), 1, 0));
      g.draw(mark);
   }
}
