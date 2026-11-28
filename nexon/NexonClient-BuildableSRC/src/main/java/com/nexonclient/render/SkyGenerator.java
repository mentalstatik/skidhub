package com.nexonclient.render;

import java.util.Random;
import java.util.stream.IntStream;

public final class SkyGenerator {
   private static final double[] PLANET_DIR = norm(0.62, 0.34, 0.71);
   private static final double[] LIGHT = norm(-0.55, 0.35, 0.76);

   private SkyGenerator() {
   }

   public static int[] generate(SkyGenerator.Profile p, int w, int h) {
      int[] px = new int[w * h];
      IntStream.range(0, h).parallel().forEach(j -> {
         double lat = (Math.PI / 2) - (j + 0.5) / h * Math.PI;
         double cl = Math.cos(lat);
         double sl = Math.sin(lat);
         double[] c = new double[3];

         for (int i = 0; i < w; i++) {
            double lon = (i + 0.5) / w * Math.PI * 2.0 - Math.PI;
            double dx = Math.sin(lon) * cl;
            double dz = Math.cos(lon) * cl;
            c[0] = c[1] = c[2] = 0.0;
            switch (p) {
               case NEBULA:
                  nebula(dx, sl, dz, c);
                  break;
               case AURORA:
                  aurora(dx, sl, dz, lat, lon, c);
                  break;
               case SUNSET:
                  sunset(dx, sl, dz, lat, lon, c);
                  break;
               case GALAXY:
                  galaxy(dx, sl, dz, c);
                  break;
               case PLANET:
                  planet(dx, sl, dz, c);
            }

            px[j * w + i] = pack(c);
         }
      });
      stars(p, px, w, h);
      return px;
   }

   private static void nebula(double x, double y, double z, double[] c) {
      mix3(c, 0.012, 0.016, 0.045, 0.03, 0.04, 0.1, 0.5 + 0.5 * y);
      double wx = fbm(x * 1.1 + 3.1, y * 1.1, z * 1.1, 4) * 1.8 - 0.9;
      double wy = fbm(x * 1.1, y * 1.1 + 7.3, z * 1.1, 4) * 1.8 - 0.9;
      double wz = fbm(x * 1.1, y * 1.1, z * 1.1 + 11.7, 4) * 1.8 - 0.9;
      double n = fbm(x * 1.6 + wx, y * 1.6 + wy, z * 1.6 + wz, 6);
      double dens = smooth(0.4, 0.88, n);
      double tint = fbm(x * 2.3 + 5.0, y * 2.3, z * 2.3, 4);
      double blue = fbm(x * 0.9 - 4.0, y * 0.9, z * 0.9, 3);
      double r = lerp(0.48, 0.92, tint);
      double g = lerp(0.16, 0.22, tint);
      double b = lerp(0.82, 0.52, tint);
      r = lerp(r, 0.16, smooth(0.5, 0.75, blue));
      g = lerp(g, 0.38, smooth(0.5, 0.75, blue));
      b = lerp(b, 0.95, smooth(0.5, 0.75, blue));
      double dust = smooth(0.55, 0.8, fbm(x * 5.0 + 2.0, y * 5.0, z * 5.0, 4));
      double glow = Math.pow(dens, 1.6) * 1.5 * (1.0 - 0.55 * dust);
      c[0] += r * glow + Math.pow(dens, 5.0) * 0.6;
      c[1] += g * glow + Math.pow(dens, 5.0) * 0.5;
      c[2] += b * glow + Math.pow(dens, 5.0) * 0.6;
   }

   private static void aurora(double x, double y, double z, double lat, double lon, double[] c) {
      if (lat < 0.0) {
         double t = Math.min(1.0, -lat / 0.5);
         mix3(c, 0.03, 0.06, 0.08, 0.008, 0.012, 0.018, t);
      } else {
         mix3(c, 0.035, 0.08, 0.16, 0.006, 0.014, 0.05, Math.min(1.0, lat / 1.0));
         double ca = Math.cos(lon);
         double sa = Math.sin(lon);

         for (int k = 0; k < 2; k++) {
            double e0 = 0.34 + k * 0.24 + 0.1 * Math.sin(lon * 2.0 + 0.7 + k * 2.1) + 0.12 * (fbm(ca * 1.4 + k * 9.0, sa * 1.4, 0.3, 3) - 0.5);
            double below = lat - e0;
            double ribbon = below < 0.0 ? Math.exp(-(below * below) / 0.0012250000000000002) : Math.exp(-below / 0.32);
            double rays = 0.45 + 0.75 * fbm(ca * 22.0, sa * 22.0, lat * 1.5 + k * 3.0, 3);
            double fade = 0.55 + 0.45 * fbm(ca * 2.5 + 4.0 + k, sa * 2.5, 1.0, 3);
            double it = ribbon * rays * fade * (k == 0 ? 1.25 : 0.7) * smooth(0.0, 0.08, lat);
            double up = Math.max(0.0, Math.min(1.0, below / 0.4));
            c[0] += it * lerp(0.15, 0.62, up * up);
            c[1] += it * lerp(1.05, 0.3, up);
            c[2] += it * lerp(0.55, 0.85, up);
         }
      }
   }

   private static void sunset(double x, double y, double z, double lat, double lon, double[] c) {
      double sdx = 0.0;
      double sdy = Math.sin(0.045);
      double sdz = Math.cos(0.045);
      double ang = Math.acos(Math.max(-1.0, Math.min(1.0, x * sdx + y * sdy + z * sdz)));
      if (lat < 0.0) {
         double t = Math.min(1.0, -lat / 0.4);
         mix3(c, 0.32, 0.15, 0.2, 0.05, 0.03, 0.08, t);
      } else {
         double t = lat / 1.35;
         if (t < 0.07) {
            mix3(c, 1.05, 0.55, 0.26, 0.98, 0.42, 0.42, t / 0.07);
         } else if (t < 0.3) {
            mix3(c, 0.98, 0.42, 0.42, 0.5, 0.26, 0.55, (t - 0.07) / 0.23);
         } else {
            mix3(c, 0.5, 0.26, 0.55, 0.07, 0.09, 0.27, Math.min(1.0, (t - 0.3) / 0.7));
         }
      }

      double halo = Math.exp(-ang * 2.6) * 0.75 + Math.exp(-ang * 14.0) * 1.2 + (ang < 0.022 ? 3.0 : 0.0);
      c[0] += halo * 1.0;
      c[1] += halo * 0.7;
      c[2] += halo * 0.42;
      double ca = Math.cos(lon);
      double sa = Math.sin(lon);
      double band = smooth(0.01, 0.06, lat) * (1.0 - smooth(0.35, 0.6, lat));
      double wx = fbm(ca * 1.3, sa * 1.3, lat * 3.0 + 2.0, 3);
      double cl = smooth(0.52, 0.78, fbm(ca * 2.2 + wx, sa * 2.2, lat * 9.0, 5)) * band;
      double lit = Math.exp(-ang * 1.4);
      c[0] = lerp(c[0], lerp(0.28, 1.2, lit), cl * 0.92);
      c[1] = lerp(c[1], lerp(0.16, 0.58, lit), cl * 0.92);
      c[2] = lerp(c[2], lerp(0.3, 0.45, lit), cl * 0.92);
   }

   private static void galaxy(double x, double y, double z, double[] c) {
      mix3(c, 0.006, 0.008, 0.02, 0.012, 0.015, 0.035, 0.5 + 0.5 * y);
      double nx = 0.3;
      double ny = 0.86;
      double nz = 0.41;
      double b = x * nx + y * ny + z * nz;
      double band = Math.exp(-(b * b) / 0.028900000000000006);
      double core = Math.exp(-dist2(x, y, z, 0.87, -0.35, 0.34) / 0.12);
      double wisp = fbm(x * 3.0, y * 3.0, z * 3.0, 5);
      double dust = smooth(0.48, 0.74, fbm(x * 7.0 + 1.0, y * 7.0, z * 7.0, 5)) * smooth(0.2, 0.9, band);
      double glow = band * (0.35 + 0.65 * wisp);
      double keep = 1.0 - 0.8 * dust;
      c[0] += (glow * 0.4 + core * 1.05) * keep + band * smooth(0.6, 0.85, wisp) * 0.35;
      c[1] += (glow * 0.45 + core * 0.82) * keep + band * smooth(0.6, 0.85, wisp) * 0.12;
      c[2] += (glow * 0.7 + core * 0.55) * keep + band * smooth(0.6, 0.85, wisp) * 0.3;
   }

   private static void planet(double x, double y, double z, double[] c) {
      mix3(c, 0.008, 0.012, 0.03, 0.02, 0.035, 0.07, 0.5 + 0.5 * y);
      double w = smooth(0.55, 0.85, fbm(x * 1.7 + 8.0, y * 1.7, z * 1.7, 5));
      c[0] += w * 0.05;
      c[1] += w * 0.22;
      c[2] += w * 0.3;
      double[] t1 = norm(PLANET_DIR[2], 0.0, -PLANET_DIR[0]);
      double[] t2 = cross(PLANET_DIR, t1);
      double fwd = x * PLANET_DIR[0] + y * PLANET_DIR[1] + z * PLANET_DIR[2];
      if (!(fwd <= 0.0)) {
         double px = (x * t1[0] + y * t1[1] + z * t1[2]) / fwd;
         double py = (x * t2[0] + y * t2[1] + z * t2[2]) / fwd;
         double r = 0.24;
         double rr = Math.sqrt(px * px + py * py);
         double ry = (py - px * 0.18) / 0.3;
         double ring = Math.sqrt(px * px + ry * ry) / r;
         boolean behind = ry > 0.0 && rr < r;
         if (ring > 1.32 && ring < 2.25 && !behind) {
            double bands = 0.55 + 0.45 * Math.sin(ring * 38.0) * Math.sin(ring * 9.0);
            double a = smooth(1.32, 1.42, ring) * (1.0 - smooth(2.1, 2.25, ring)) * bands * 0.85;
            c[0] = lerp(c[0], 0.88, a);
            c[1] = lerp(c[1], 0.8, a);
            c[2] = lerp(c[2], 0.68, a);
         }

         if (rr < r) {
            double nx = px / r;
            double ny = py / r;
            double nz = Math.sqrt(Math.max(0.0, 1.0 - nx * nx - ny * ny));
            double shade = Math.max(0.0, nx * LIGHT[0] * -1.0 + ny * LIGHT[1] + nz * LIGHT[2]);
            double stripes = 0.5 + 0.5 * Math.sin(ny * 14.0 + fbm(nx * 3.0, ny * 6.0, 0.5, 3) * 3.0);
            double ar = lerp(0.62, 0.92, stripes);
            double ag = lerp(0.4, 0.72, stripes);
            double ab = lerp(0.3, 0.52, stripes);
            double light = 0.04 + 1.05 * shade;
            double rim = Math.pow(1.0 - nz, 3.0) * shade;
            double edge = 1.0 - smooth(0.97, 1.0, rr / r);
            c[0] = lerp(c[0], ar * light + rim * 0.35, edge);
            c[1] = lerp(c[1], ag * light + rim * 0.55, edge);
            c[2] = lerp(c[2], ab * light + rim * 0.95, edge);
         }
      }
   }

   private static void stars(SkyGenerator.Profile p, int[] px, int w, int h) {
      Random rng = new Random(p.ordinal() * 7919L + 17L);

      int count = switch (p) {
         case NEBULA -> 20000;
         case AURORA -> 15000;
         case SUNSET -> 2000;
         case GALAXY -> 16000;
         case PLANET -> 18000;
      };

      for (int s = 0; s < count + (p == SkyGenerator.Profile.GALAXY ? 32000 : 0); s++) {
         double dx;
         double dy;
         double dz;
         if (s >= count) {
            double[] v = randomDir(rng);
            double b = v[0] * 0.3 + v[1] * 0.86 + v[2] * 0.41;
            if (Math.abs(b) > 0.25 && rng.nextDouble() > 0.15) {
               continue;
            }

            dx = v[0];
            dy = v[1];
            dz = v[2];
         } else {
            double[] v = randomDir(rng);
            dx = v[0];
            dy = v[1];
            dz = v[2];
         }

         double lat = Math.asin(dy);
         if (p != SkyGenerator.Profile.PLANET || !planetCovers(dx, dy, dz)) {
            double mag = Math.pow(rng.nextDouble(), 9.0);
            double bright = 0.05 + 1.5 * mag + 0.12 * Math.pow(rng.nextDouble(), 3.0);
            if (p == SkyGenerator.Profile.AURORA || p == SkyGenerator.Profile.SUNSET) {
               if (lat < 0.03) {
                  continue;
               }

               bright *= p == SkyGenerator.Profile.SUNSET ? smooth(0.55, 1.2, lat) * 0.7 : smooth(0.03, 0.4, lat);
            }

            if (!(bright < 0.03)) {
               double temp = rng.nextDouble();
               double cr = lerp(0.75, 1.0, temp);
               double cg = lerp(0.85, 0.92, temp);
               double cb = lerp(1.0, 0.72, temp);
               double lon = Math.atan2(dx, dz);
               double u = (lon + Math.PI) / (Math.PI * 2) * w;
               double v = ((Math.PI / 2) - lat) / Math.PI * h;
               double rad = 0.45 + 1.15 * mag;
               double stretch = 1.0 / Math.max(Math.cos(lat), 0.06);
               int ry = (int)Math.ceil(rad * 2.0);
               int rx = (int)Math.ceil(rad * 2.0 * stretch);

               for (int oy = -ry; oy <= ry; oy++) {
                  int yy = (int)Math.floor(v) + oy;
                  if (yy >= 0 && yy < h) {
                     for (int ox = -rx; ox <= rx; ox++) {
                        int xx = Math.floorMod((int)Math.floor(u) + ox, w);
                        double ddx = xx + 0.5 - u;
                        if (ddx > w / 2.0) {
                           ddx -= w;
                        }

                        if (ddx < -w / 2.0) {
                           ddx += w;
                        }

                        ddx /= stretch;
                        double ddy = yy + 0.5 - v;
                        double wgt = Math.exp(-(ddx * ddx + ddy * ddy) / (rad * rad * 0.55)) * bright;
                        if (!(wgt < 0.004)) {
                           int i = yy * w + xx;
                           px[i] = add(px[i], cr * wgt, cg * wgt, cb * wgt);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean planetCovers(double x, double y, double z) {
      double fwd = x * PLANET_DIR[0] + y * PLANET_DIR[1] + z * PLANET_DIR[2];
      if (fwd <= 0.0) {
         return false;
      } else {
         double[] t1 = norm(PLANET_DIR[2], 0.0, -PLANET_DIR[0]);
         double[] t2 = cross(PLANET_DIR, t1);
         double px = (x * t1[0] + y * t1[1] + z * t1[2]) / fwd;
         double py = (x * t2[0] + y * t2[1] + z * t2[2]) / fwd;
         double r = 0.24;
         if (Math.sqrt(px * px + py * py) < r * 1.03) {
            return true;
         } else {
            double ry = (py - px * 0.18) / 0.3;
            double ring = Math.sqrt(px * px + ry * ry) / r;
            return ring > 1.3 && ring < 2.27;
         }
      }
   }

   private static double[] randomDir(Random rng) {
      double zz = rng.nextDouble() * 2.0 - 1.0;
      double a = rng.nextDouble() * Math.PI * 2.0;
      double r = Math.sqrt(1.0 - zz * zz);
      return new double[]{r * Math.cos(a), zz, r * Math.sin(a)};
   }

   private static int pack(double[] c) {
      int r = tone(c[0]);
      int g = tone(c[1]);
      int b = tone(c[2]);
      return 0xFF000000 | r << 16 | g << 8 | b;
   }

   private static int tone(double v) {
      double t = 1.0 - Math.exp(-Math.max(0.0, v) * 1.35);
      return (int)Math.round(Math.min(1.0, Math.pow(t, 0.9090909090909091)) * 255.0);
   }

   private static int add(int argb, double r, double g, double b) {
      int rr = Math.min(255, (argb >> 16 & 0xFF) + (int)(r * 255.0));
      int gg = Math.min(255, (argb >> 8 & 0xFF) + (int)(g * 255.0));
      int bb = Math.min(255, (argb & 0xFF) + (int)(b * 255.0));
      return 0xFF000000 | rr << 16 | gg << 8 | bb;
   }

   private static void mix3(double[] c, double r0, double g0, double b0, double r1, double g1, double b1, double t) {
      t = Math.max(0.0, Math.min(1.0, t));
      c[0] = r0 + (r1 - r0) * t;
      c[1] = g0 + (g1 - g0) * t;
      c[2] = b0 + (b1 - b0) * t;
   }

   private static double lerp(double a, double b, double t) {
      return a + (b - a) * t;
   }

   private static double smooth(double e0, double e1, double v) {
      double t = Math.max(0.0, Math.min(1.0, (v - e0) / (e1 - e0)));
      return t * t * (3.0 - 2.0 * t);
   }

   private static double dist2(double x, double y, double z, double a, double b, double c) {
      double[] n = norm(a, b, c);
      double dot = Math.max(-1.0, Math.min(1.0, x * n[0] + y * n[1] + z * n[2]));
      double ang = Math.acos(dot);
      return ang * ang;
   }

   private static double[] norm(double x, double y, double z) {
      double l = Math.sqrt(x * x + y * y + z * z);
      return new double[]{x / l, y / l, z / l};
   }

   private static double[] cross(double[] a, double[] b) {
      return new double[]{a[1] * b[2] - a[2] * b[1], a[2] * b[0] - a[0] * b[2], a[0] * b[1] - a[1] * b[0]};
   }

   private static double fbm(double x, double y, double z, int octaves) {
      double sum = 0.0;
      double amp = 0.5;
      double norm = 0.0;

      for (int o = 0; o < octaves; o++) {
         sum += amp * noise(x, y, z);
         norm += amp;
         x = x * 2.03 + 17.1;
         y = y * 2.03 - 9.4;
         z = z * 2.03 + 4.7;
         amp *= 0.5;
      }

      return sum / norm;
   }

   private static double noise(double x, double y, double z) {
      int xi = (int)Math.floor(x);
      int yi = (int)Math.floor(y);
      int zi = (int)Math.floor(z);
      double xf = x - xi;
      double yf = y - yi;
      double zf = z - zi;
      double u = fade(xf);
      double v = fade(yf);
      double w = fade(zf);
      double a = lerp(lerp(hash(xi, yi, zi), hash(xi + 1, yi, zi), u), lerp(hash(xi, yi + 1, zi), hash(xi + 1, yi + 1, zi), u), v);
      double b = lerp(lerp(hash(xi, yi, zi + 1), hash(xi + 1, yi, zi + 1), u), lerp(hash(xi, yi + 1, zi + 1), hash(xi + 1, yi + 1, zi + 1), u), v);
      return lerp(a, b, w);
   }

   private static double fade(double t) {
      return t * t * t * (t * (t * 6.0 - 15.0) + 10.0);
   }

   private static double hash(int x, int y, int z) {
      int h = x * 374761393 + y * 668265263 + z * 1442695041;
      h = (h ^ h >>> 13) * 1274126177;
      h ^= h >>> 16;
      return (h & 16777215) / 1.6777215E7;
   }

   public static enum Profile {
      NEBULA,
      AURORA,
      SUNSET,
      GALAXY,
      PLANET;
   }
}
