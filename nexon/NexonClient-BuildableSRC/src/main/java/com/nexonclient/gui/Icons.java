package com.nexonclient.gui;

import java.awt.BasicStroke;
import java.awt.Graphics2D;
import java.awt.geom.Area;
import java.awt.geom.Path2D.Double;
import java.util.Locale;
import net.minecraft.client.gui.DrawContext;

public final class Icons {
   private Icons() {
   }

   public static void draw(DrawContext ctx, Icons.Type type, float x, float y, float size, int color) {
      draw(ctx, type, x, y, size, 0.0F, color);
   }

   public static void draw(DrawContext ctx, Icons.Type type, float x, float y, float size, float rotationDeg, int color) {
      Gfx.icon(ctx, type.name().toLowerCase(Locale.ROOT), x, y, size, rotationDeg, color, g -> paint(g, type));
   }

   private static Double eye() {
      Double eye = new Double();
      eye.moveTo(3.0, 16.0);
      eye.curveTo(7.5, 8.0, 24.5, 8.0, 29.0, 16.0);
      eye.curveTo(24.5, 24.0, 7.5, 24.0, 3.0, 16.0);
      eye.closePath();
      return eye;
   }

   private static void stroke(Graphics2D g, float width) {
      g.setStroke(new BasicStroke(width, 1, 1));
   }

   private static Double path(double... xy) {
      Double p = new Double();
      p.moveTo(xy[0], xy[1]);

      for (int i = 2; i < xy.length; i += 2) {
         p.lineTo(xy[i], xy[i + 1]);
      }

      return p;
   }

   private static void line(Graphics2D g, double x1, double y1, double x2, double y2) {
      g.draw(new java.awt.geom.Line2D.Double(x1, y1, x2, y2));
   }

   private static void paint(Graphics2D g, Icons.Type type) {
      switch (type) {
         case HOME:
            stroke(g, 2.4F);
            g.draw(path(3.5, 15.0, 16.0, 4.5, 28.5, 15.0));
            g.draw(path(7.5, 12.5, 7.5, 27.5, 24.5, 27.5, 24.5, 12.5));
            g.draw(path(13.0, 27.5, 13.0, 20.0, 19.0, 20.0, 19.0, 27.5));
            break;
         case SEARCH:
            stroke(g, 2.6F);
            g.draw(new java.awt.geom.Ellipse2D.Double(5.0, 5.0, 18.0, 18.0));
            stroke(g, 3.0F);
            line(g, 20.5, 20.5, 27.5, 27.5);
            break;
         case VISUALS:
            stroke(g, 2.4F);
            g.draw(path(3.5, 10.5, 3.5, 3.5, 10.5, 3.5));
            g.draw(path(21.5, 3.5, 28.5, 3.5, 28.5, 10.5));
            g.draw(path(3.5, 21.5, 3.5, 28.5, 10.5, 28.5));
            g.draw(path(21.5, 28.5, 28.5, 28.5, 28.5, 21.5));
            Double eye = new Double();
            eye.moveTo(6.0, 16.0);
            eye.quadTo(16.0, 5.5, 26.0, 16.0);
            eye.quadTo(16.0, 26.5, 6.0, 16.0);
            eye.closePath();
            stroke(g, 2.2F);
            g.draw(eye);
            g.fill(new java.awt.geom.Ellipse2D.Double(12.8, 12.8, 6.4, 6.4));
            break;
         case GLOBE:
            stroke(g, 2.3F);
            g.draw(new java.awt.geom.Ellipse2D.Double(3.5, 3.5, 25.0, 25.0));
            g.draw(new java.awt.geom.Ellipse2D.Double(10.5, 3.5, 11.0, 25.0));
            line(g, 4.0, 16.0, 28.0, 16.0);
            break;
         case SPARKLE: {
            stroke(g, 2.3F);
            double cx = 13.5;
            double cy = 18.5;
            double r = 11.0;
            Double star = new Double();
            star.moveTo(cx, cy - r);
            star.quadTo(cx + 1.5, cy - 1.5, cx + r, cy);
            star.quadTo(cx + 1.5, cy + 1.5, cx, cy + r);
            star.quadTo(cx - 1.5, cy + 1.5, cx - r, cy);
            star.quadTo(cx - 1.5, cy - 1.5, cx, cy - r);
            star.closePath();
            g.draw(star);
            stroke(g, 2.1F);
            line(g, 25.5, 3.5, 25.5, 10.5);
            line(g, 22.0, 7.0, 29.0, 7.0);
            break;
         }
         case MONITOR:
            stroke(g, 2.4F);
            g.draw(new java.awt.geom.RoundRectangle2D.Double(3.5, 5.0, 25.0, 17.0, 6.0, 6.0));
            line(g, 16.0, 22.5, 16.0, 26.5);
            line(g, 10.5, 27.5, 21.5, 27.5);
            break;
         case HEXAGON:
            stroke(g, 2.4F);
            Double hex = new Double();

            for (int ixx = 0; ixx < 6; ixx++) {
               double a = Math.toRadians(-90 + ixx * 60);
               double px = 16.0 + 12.5 * Math.cos(a);
               double py = 16.0 + 12.5 * Math.sin(a);
               if (ixx == 0) {
                  hex.moveTo(px, py);
               } else {
                  hex.lineTo(px, py);
               }
            }

            hex.closePath();
            g.draw(hex);
            break;
         case GRID:
            stroke(g, 2.2F);
            g.draw(new java.awt.geom.RoundRectangle2D.Double(4.0, 4.0, 10.0, 12.0, 4.0, 4.0));
            g.draw(new java.awt.geom.RoundRectangle2D.Double(18.0, 4.0, 10.0, 8.0, 4.0, 4.0));
            g.draw(new java.awt.geom.RoundRectangle2D.Double(4.0, 20.0, 10.0, 8.0, 4.0, 4.0));
            g.draw(new java.awt.geom.RoundRectangle2D.Double(18.0, 16.0, 10.0, 12.0, 4.0, 4.0));
            break;
         case TROPHY:
            stroke(g, 2.3F);
            g.draw(new java.awt.geom.Arc2D.Double(3.5, 6.0, 9.0, 9.0, 90.0, 180.0, 0));
            g.draw(new java.awt.geom.Arc2D.Double(19.5, 6.0, 9.0, 9.0, 90.0, -180.0, 0));
            Double cup = new Double();
            cup.moveTo(8.5, 4.0);
            cup.lineTo(23.5, 4.0);
            cup.lineTo(23.5, 10.0);
            cup.quadTo(23.5, 19.5, 16.0, 19.5);
            cup.quadTo(8.5, 19.5, 8.5, 10.0);
            cup.closePath();
            g.fill(cup);
            g.fill(new java.awt.geom.RoundRectangle2D.Double(14.0, 18.0, 4.0, 6.0, 1.0, 1.0));
            g.fill(new java.awt.geom.RoundRectangle2D.Double(9.0, 23.0, 14.0, 5.0, 3.0, 3.0));
            break;
         case CHEVRON_UP:
            stroke(g, 3.0F);
            g.draw(path(8.0, 20.0, 16.0, 12.0, 24.0, 20.0));
            break;
         case CHEVRON_DOWN:
            stroke(g, 3.0F);
            g.draw(path(8.0, 12.0, 16.0, 20.0, 24.0, 12.0));
            break;
         case CHECK:
            stroke(g, 3.6F);
            g.draw(path(7.0, 16.5, 13.0, 22.5, 25.0, 10.0));
            break;
         case LOCK:
            stroke(g, 2.6F);
            g.draw(new java.awt.geom.Arc2D.Double(10.5, 5.0, 11.0, 12.0, 0.0, 180.0, 0));
            line(g, 10.5, 11.0, 10.5, 15.0);
            line(g, 21.5, 11.0, 21.5, 15.0);
            g.fill(new java.awt.geom.RoundRectangle2D.Double(6.5, 14.0, 19.0, 14.5, 6.0, 6.0));
            break;
         case KEY:
            stroke(g, 2.6F);
            g.draw(new java.awt.geom.Ellipse2D.Double(4.0, 10.0, 12.0, 12.0));
            g.draw(path(16.0, 16.0, 28.0, 16.0));
            line(g, 24.0, 16.0, 24.0, 21.0);
            line(g, 28.0, 16.0, 28.0, 20.0);
            break;
         case PLUS:
            stroke(g, 3.0F);
            line(g, 16.0, 6.0, 16.0, 26.0);
            line(g, 6.0, 16.0, 26.0, 16.0);
            break;
         case TRASH:
            stroke(g, 2.4F);
            line(g, 5.0, 8.0, 27.0, 8.0);
            line(g, 12.5, 4.5, 19.5, 4.5);
            g.draw(path(8.5, 8.0, 10.0, 27.5, 22.0, 27.5, 23.5, 8.0));
            stroke(g, 2.1F);
            line(g, 14.0, 13.0, 14.0, 22.5);
            line(g, 18.0, 13.0, 18.0, 22.5);
            break;
         case CLOSE:
            stroke(g, 3.0F);
            line(g, 8.0, 8.0, 24.0, 24.0);
            line(g, 24.0, 8.0, 8.0, 24.0);
            break;
         case SAVE:
            stroke(g, 2.3F);
            g.draw(new java.awt.geom.RoundRectangle2D.Double(4.0, 4.0, 24.0, 24.0, 6.0, 6.0));
            g.fill(new java.awt.geom.RoundRectangle2D.Double(10.0, 5.0, 11.0, 7.0, 2.0, 2.0));
            g.draw(new java.awt.geom.RoundRectangle2D.Double(9.0, 17.0, 14.0, 9.0, 2.0, 2.0));
            break;
         case POWER:
            stroke(g, 2.6F);
            g.draw(new java.awt.geom.Arc2D.Double(5.5, 7.0, 21.0, 21.0, 125.0, -250.0, 0));
            line(g, 16.0, 3.5, 16.0, 15.0);
            break;
         case SPINNER:
            stroke(g, 3.0F);
            g.draw(new java.awt.geom.Arc2D.Double(5.0, 5.0, 22.0, 22.0, 90.0, -270.0, 0));
            break;
         case EYE:
            stroke(g, 2.4F);
            g.draw(eye());
            g.draw(new java.awt.geom.Ellipse2D.Double(11.5, 11.5, 9.0, 9.0));
            g.fill(new java.awt.geom.Ellipse2D.Double(14.0, 14.0, 4.0, 4.0));
            break;
         case EYE_OFF:
            stroke(g, 2.4F);
            g.draw(eye());
            g.draw(new java.awt.geom.Ellipse2D.Double(11.5, 11.5, 9.0, 9.0));
            stroke(g, 2.8F);
            line(g, 5.0, 5.0, 27.0, 27.0);
            break;
         case CUBE:
            stroke(g, 2.3F);
            g.draw(path(16.0, 3.5, 27.5, 9.5, 27.5, 22.5, 16.0, 28.5, 4.5, 22.5, 4.5, 9.5, 16.0, 3.5));
            g.draw(path(4.5, 9.5, 16.0, 15.5, 27.5, 9.5));
            line(g, 16.0, 15.5, 16.0, 28.5);
            break;
         case SWORDS:
            stroke(g, 2.6F);
            g.draw(path(4.5, 4.5, 4.5, 8.0, 20.0, 23.5));
            g.draw(path(4.5, 4.5, 8.0, 4.5, 23.5, 20.0));
            g.draw(path(27.5, 4.5, 27.5, 8.0, 12.0, 23.5));
            g.draw(path(27.5, 4.5, 24.0, 4.5, 8.5, 20.0));
            stroke(g, 2.8F);
            line(g, 16.5, 25.5, 25.5, 16.5);
            line(g, 6.5, 16.5, 15.5, 25.5);
            line(g, 23.0, 23.0, 26.5, 26.5);
            line(g, 9.0, 23.0, 5.5, 26.5);
            break;
         case USER:
            stroke(g, 2.4F);
            g.draw(new java.awt.geom.Ellipse2D.Double(10.5, 4.0, 11.0, 11.0));
            Double body = new Double();
            body.moveTo(5.0, 28.0);
            body.curveTo(5.0, 20.5, 10.0, 18.0, 16.0, 18.0);
            body.curveTo(22.0, 18.0, 27.0, 20.5, 27.0, 28.0);
            g.draw(body);
            break;
         case WRENCH:
            stroke(g, 2.4F);
            Double w = new Double();
            w.moveTo(19.5, 4.5);
            w.curveTo(15.0, 5.0, 12.5, 9.5, 14.0, 13.5);
            w.lineTo(5.0, 22.5);
            w.curveTo(3.5, 24.0, 3.5, 26.5, 5.0, 27.0);
            w.curveTo(5.5, 28.5, 8.0, 28.5, 9.5, 27.0);
            w.lineTo(18.5, 18.0);
            w.curveTo(22.5, 19.5, 27.0, 17.0, 27.5, 12.5);
            w.lineTo(23.0, 15.0);
            w.lineTo(19.0, 13.0);
            w.lineTo(17.0, 9.0);
            w.closePath();
            g.draw(w);
            break;
         case DONUT:
            stroke(g, 2.5F);
            g.draw(new java.awt.geom.Ellipse2D.Double(3.5, 3.5, 25.0, 25.0));
            g.draw(new java.awt.geom.Ellipse2D.Double(12.0, 12.0, 8.0, 8.0));
            stroke(g, 2.3F);
            line(g, 8.5, 10.5, 10.5, 9.0);
            line(g, 21.0, 8.0, 23.0, 9.5);
            line(g, 23.5, 19.5, 22.0, 21.5);
            line(g, 9.0, 21.0, 11.0, 22.5);
            line(g, 15.5, 6.5, 17.0, 7.0);
            line(g, 25.0, 14.5, 25.5, 16.0);
            break;
         case FOLDER:
            stroke(g, 2.4F);
            Double f = new Double();
            f.moveTo(4.0, 9.0);
            f.quadTo(4.0, 6.0, 7.0, 6.0);
            f.lineTo(12.5, 6.0);
            f.lineTo(15.5, 9.5);
            f.lineTo(25.0, 9.5);
            f.quadTo(28.0, 9.5, 28.0, 12.5);
            f.lineTo(28.0, 24.0);
            f.quadTo(28.0, 27.0, 25.0, 27.0);
            f.lineTo(7.0, 27.0);
            f.quadTo(4.0, 27.0, 4.0, 24.0);
            f.closePath();
            g.draw(f);
            line(g, 4.0, 13.5, 28.0, 13.5);
            break;
         case PALETTE:
            stroke(g, 2.4F);
            Double pal = new Double();
            pal.moveTo(16.0, 3.5);
            pal.curveTo(8.5, 3.5, 3.5, 9.0, 3.5, 16.0);
            pal.curveTo(3.5, 23.0, 9.0, 28.5, 15.5, 28.5);
            pal.curveTo(18.0, 28.5, 18.5, 26.5, 17.5, 24.5);
            pal.curveTo(16.5, 22.5, 17.5, 20.5, 20.0, 20.5);
            pal.lineTo(23.0, 20.5);
            pal.curveTo(26.5, 20.5, 28.5, 18.0, 28.5, 15.0);
            pal.curveTo(28.5, 8.5, 23.0, 3.5, 16.0, 3.5);
            pal.closePath();
            g.draw(pal);
            g.fill(new java.awt.geom.Ellipse2D.Double(8.5, 13.0, 4.0, 4.0));
            g.fill(new java.awt.geom.Ellipse2D.Double(12.0, 7.5, 4.0, 4.0));
            g.fill(new java.awt.geom.Ellipse2D.Double(18.5, 8.0, 4.0, 4.0));
            break;
         case GEAR:
            stroke(g, 2.3F);
            Double gear = new Double();
            int teeth = 8;

            for (int ix = 0; ix < teeth * 4; ix++) {
               double a = (double)ix / (teeth * 4) * Math.PI * 2.0;
               double rx = ix % 4 != 1 && ix % 4 != 2 ? 10.0 : 13.0;
               double px = 16.0 + Math.cos(a) * rx;
               double py = 16.0 + Math.sin(a) * rx;
               if (ix == 0) {
                  gear.moveTo(px, py);
               } else {
                  gear.lineTo(px, py);
               }
            }

            gear.closePath();
            g.draw(gear);
            g.draw(new java.awt.geom.Ellipse2D.Double(11.5, 11.5, 9.0, 9.0));
            break;
         case INFO:
            stroke(g, 2.4F);
            g.draw(new java.awt.geom.Ellipse2D.Double(3.5, 3.5, 25.0, 25.0));
            stroke(g, 2.8F);
            line(g, 16.0, 14.5, 16.0, 22.5);
            g.fill(new java.awt.geom.Ellipse2D.Double(14.3, 8.3, 3.4, 3.4));
            break;
         case STAR:
         case STAR_FILLED: {
            stroke(g, 2.3F);
            Double star = new Double();

            for (int i = 0; i < 10; i++) {
               double a = Math.toRadians(-90 + i * 36);
               double rx = i % 2 == 0 ? 12.5 : 5.6;
               double px = 16.0 + Math.cos(a) * rx;
               double py = 17.0 + Math.sin(a) * rx;
               if (i == 0) {
                  star.moveTo(px, py);
               } else {
                  star.lineTo(px, py);
               }
            }

            star.closePath();
            if (type == Icons.Type.STAR_FILLED) {
               g.fill(star);
            }

            g.draw(star);
            break;
         }
         case COPY:
            stroke(g, 2.3F);
            g.draw(new java.awt.geom.RoundRectangle2D.Double(10.5, 10.5, 17.0, 17.0, 5.0, 5.0));
            g.draw(path(21.5, 6.0, 21.5, 5.5, 20.0, 4.5, 6.5, 4.5, 4.5, 6.5, 4.5, 20.0, 5.5, 21.5, 6.0, 21.5));
            break;
         case CLOUD_RAIN:
            stroke(g, 2.3F);
            Area cloud = new Area(new java.awt.geom.Ellipse2D.Double(4.5, 9.0, 11.0, 10.0));
            cloud.add(new Area(new java.awt.geom.Ellipse2D.Double(9.5, 3.5, 13.0, 13.0)));
            cloud.add(new Area(new java.awt.geom.Ellipse2D.Double(16.5, 8.0, 11.0, 11.0)));
            cloud.add(new Area(new java.awt.geom.RoundRectangle2D.Double(9.0, 12.0, 14.0, 7.0, 2.0, 2.0)));
            g.draw(cloud);
            line(g, 11.0, 23.0, 9.5, 28.0);
            line(g, 16.5, 23.0, 15.0, 28.0);
            line(g, 22.0, 23.0, 20.5, 28.0);
            break;
         case SUN:
            stroke(g, 2.3F);
            g.draw(new java.awt.geom.Ellipse2D.Double(10.5, 10.5, 11.0, 11.0));

            for (int ix = 0; ix < 8; ix++) {
               double a = (Math.PI / 4) * ix;
               line(g, 16.0 + Math.cos(a) * 9.0, 16.0 + Math.sin(a) * 9.0, 16.0 + Math.cos(a) * 12.5, 16.0 + Math.sin(a) * 12.5);
            }
            break;
         case SHIELD:
            stroke(g, 2.3F);
            g.draw(path(16.0, 3.5, 26.5, 7.5, 26.5, 15.0, 25.0, 21.5, 16.0, 28.5, 7.0, 21.5, 5.5, 15.0, 5.5, 7.5, 16.0, 3.5));
            line(g, 16.0, 9.0, 16.0, 22.0);
            break;
         case SKULL:
            stroke(g, 2.3F);
            g.draw(path(8.0, 22.0, 5.5, 17.0, 5.5, 13.0, 8.0, 7.0, 16.0, 4.0, 24.0, 7.0, 26.5, 13.0, 26.5, 17.0, 24.0, 22.0, 24.0, 27.5, 8.0, 27.5, 8.0, 22.0));
            g.fill(new java.awt.geom.Ellipse2D.Double(9.5, 13.0, 5.0, 5.0));
            g.fill(new java.awt.geom.Ellipse2D.Double(17.5, 13.0, 5.0, 5.0));
            line(g, 13.5, 24.0, 13.5, 27.5);
            line(g, 18.5, 24.0, 18.5, 27.5);
            break;
         case MAP_PIN:
            stroke(g, 2.3F);
            g.draw(path(16.0, 28.5, 8.5, 18.5, 6.5, 13.0, 8.5, 7.0, 16.0, 3.5, 23.5, 7.0, 25.5, 13.0, 23.5, 18.5, 16.0, 28.5));
            g.draw(new java.awt.geom.Ellipse2D.Double(12.5, 9.5, 7.0, 7.0));
            break;
         case BELL:
            stroke(g, 2.3F);
            g.draw(path(6.0, 23.0, 8.5, 19.0, 8.5, 13.0, 11.0, 7.5, 16.0, 5.5, 21.0, 7.5, 23.5, 13.0, 23.5, 19.0, 26.0, 23.0, 6.0, 23.0));
            g.draw(new java.awt.geom.Arc2D.Double(12.5, 23.0, 7.0, 6.0, 180.0, 180.0, 0));
            break;
         case VOLUME:
            stroke(g, 2.3F);
            g.draw(path(5.0, 12.5, 10.0, 12.5, 16.5, 6.5, 16.5, 25.5, 10.0, 19.5, 5.0, 19.5, 5.0, 12.5));
            g.draw(new java.awt.geom.Arc2D.Double(15.0, 10.0, 9.0, 12.0, 60.0, -120.0, 0));
            g.draw(new java.awt.geom.Arc2D.Double(14.0, 6.0, 14.0, 20.0, 60.0, -120.0, 0));
            break;
         case PLAY:
            g.fill(path(10.0, 6.0, 26.0, 16.0, 10.0, 26.0, 10.0, 6.0));
            break;
         case PAUSE:
            g.fill(new java.awt.geom.RoundRectangle2D.Double(8.0, 6.0, 6.0, 20.0, 2.5, 2.5));
            g.fill(new java.awt.geom.RoundRectangle2D.Double(18.0, 6.0, 6.0, 20.0, 2.5, 2.5));
            break;
         case SKIP_NEXT:
            g.fill(path(6.0, 7.0, 20.0, 16.0, 6.0, 25.0, 6.0, 7.0));
            g.fill(new java.awt.geom.RoundRectangle2D.Double(21.0, 7.0, 4.5, 18.0, 2.0, 2.0));
            break;
         case SKIP_PREV:
            g.fill(path(26.0, 7.0, 12.0, 16.0, 26.0, 25.0, 26.0, 7.0));
            g.fill(new java.awt.geom.RoundRectangle2D.Double(6.5, 7.0, 4.5, 18.0, 2.0, 2.0));
            break;
         case VOL_UP:
         case VOL_DOWN:
            stroke(g, 2.3F);
            g.draw(path(4.0, 12.5, 9.0, 12.5, 15.0, 7.0, 15.0, 25.0, 9.0, 19.5, 4.0, 19.5, 4.0, 12.5));
            line(g, 19.0, 16.0, 28.0, 16.0);
            if (type == Icons.Type.VOL_UP) {
               line(g, 23.5, 11.5, 23.5, 20.5);
            }
            break;
         case MUSIC:
            stroke(g, 2.3F);
            g.draw(path(12.0, 23.0, 12.0, 7.0, 26.0, 4.5, 26.0, 20.0));
            g.fill(new java.awt.geom.Ellipse2D.Double(5.0, 19.5, 8.5, 7.0));
            g.fill(new java.awt.geom.Ellipse2D.Double(19.0, 16.5, 8.5, 7.0));
            break;
         case LYRICS:
            stroke(g, 2.3F);
            g.draw(new java.awt.geom.RoundRectangle2D.Double(4.5, 6.0, 23.0, 17.0, 5.0, 5.0));
            g.draw(path(10.0, 23.0, 9.0, 28.0, 15.0, 23.0));
            line(g, 9.5, 12.0, 22.5, 12.0);
            line(g, 9.5, 17.0, 18.0, 17.0);
      }
   }

   public static enum Type {
      HOME,
      SEARCH,
      VISUALS,
      GLOBE,
      SPARKLE,
      MONITOR,
      HEXAGON,
      GRID,
      TROPHY,
      CHEVRON_UP,
      CHEVRON_DOWN,
      CHECK,
      LOCK,
      KEY,
      PLUS,
      TRASH,
      CLOSE,
      SAVE,
      POWER,
      SPINNER,
      EYE,
      EYE_OFF,
      CUBE,
      SWORDS,
      USER,
      WRENCH,
      DONUT,
      FOLDER,
      PALETTE,
      GEAR,
      INFO,
      STAR,
      STAR_FILLED,
      COPY,
      CLOUD_RAIN,
      SUN,
      SHIELD,
      SKULL,
      MAP_PIN,
      BELL,
      VOLUME,
      PLAY,
      PAUSE,
      SKIP_NEXT,
      SKIP_PREV,
      VOL_UP,
      VOL_DOWN,
      MUSIC,
      LYRICS;
   }
}
