package com.nexonclient.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class Glow {
   private Glow() {
   }

   public static Vector3f[] billboardAxes() {
      Camera cam = MinecraftClient.getInstance().gameRenderer.getCamera();
      Vector3f up = new Vector3f(cam.getVerticalPlane());
      Vector3f right = new Vector3f(cam.getDiagonalPlane()).negate();
      return new Vector3f[]{right, up};
   }

   static int alpha(int color, float a) {
      int base = color >>> 24;
      int na = Math.max(0, Math.min(255, Math.round(base * a)));
      return na << 24 | color & 16777215;
   }

   private static void v(VertexConsumer b, Matrix4f m, double x, double y, double z, int c) {
      b.vertex(m, (float)x, (float)y, (float)z).color(c);
   }

   public static void groundRing(VertexConsumer b, Matrix4f m, double cx, double y, double cz, double radius, double width, int color, int segments) {
      double inner = Math.max(0.0, radius - width / 2.0);
      double outer = radius + width / 2.0;
      int clear = color & 16777215;

      for (int i = 0; i < segments; i++) {
         double a0 = (Math.PI * 2) * i / segments;
         double a1 = (Math.PI * 2) * (i + 1) / segments;
         double c0 = Math.cos(a0);
         double s0 = Math.sin(a0);
         double c1 = Math.cos(a1);
         double s1 = Math.sin(a1);
         v(b, m, cx + c0 * inner, y, cz + s0 * inner, clear);
         v(b, m, cx + c1 * inner, y, cz + s1 * inner, clear);
         v(b, m, cx + c1 * radius, y, cz + s1 * radius, color);
         v(b, m, cx + c0 * radius, y, cz + s0 * radius, color);
         v(b, m, cx + c0 * radius, y, cz + s0 * radius, color);
         v(b, m, cx + c1 * radius, y, cz + s1 * radius, color);
         v(b, m, cx + c1 * outer, y, cz + s1 * outer, clear);
         v(b, m, cx + c0 * outer, y, cz + s0 * outer, clear);
      }
   }

   private static double[] corner(double cx, double cz, double radius, int sides, double rot, double k) {
      double a = rot + (Math.PI * 2) * k / sides;
      return new double[]{cx + Math.cos(a) * radius, cz + Math.sin(a) * radius};
   }

   private static double[] polyPoint(double cx, double cz, double radius, int sides, double rot, double t) {
      double f = t * sides;
      int k = (int)Math.floor(f);
      double frac = f - k;
      double[] a = corner(cx, cz, radius, sides, rot, k);
      double[] c = corner(cx, cz, radius, sides, rot, k + 1);
      return new double[]{a[0] + (c[0] - a[0]) * frac, a[1] + (c[1] - a[1]) * frac};
   }

   public static void groundPoly(
      VertexConsumer b, Matrix4f m, double cx, double y, double cz, double radius, double width, int sides, double rot, Glow.Shade shade, float alpha
   ) {
      int steps = sides * 6;
      double in = Math.max(0.0, radius - width / 2.0) / radius;
      double out = (radius + width / 2.0) / radius;

      for (int i = 0; i < steps; i++) {
         double t0 = (double)i / steps;
         double t1 = (double)(i + 1) / steps;
         double[] p0 = polyPoint(cx, cz, radius, sides, rot, t0);
         double[] p1 = polyPoint(cx, cz, radius, sides, rot, t1);
         int c0 = NexonPaint.alpha(shade.at(t0), alpha);
         int c1 = NexonPaint.alpha(shade.at(t1), alpha);
         int k0 = c0 & 16777215;
         int k1 = c1 & 16777215;
         v(b, m, cx + (p0[0] - cx) * in, y, cz + (p0[1] - cz) * in, k0);
         v(b, m, cx + (p1[0] - cx) * in, y, cz + (p1[1] - cz) * in, k1);
         v(b, m, p1[0], y, p1[1], c1);
         v(b, m, p0[0], y, p0[1], c0);
         v(b, m, p0[0], y, p0[1], c0);
         v(b, m, p1[0], y, p1[1], c1);
         v(b, m, cx + (p1[0] - cx) * out, y, cz + (p1[1] - cz) * out, k1);
         v(b, m, cx + (p0[0] - cx) * out, y, cz + (p0[1] - cz) * out, k0);
      }
   }

   public static void groundBrackets(
      VertexConsumer b,
      Matrix4f m,
      double cx,
      double y,
      double cz,
      double radius,
      double width,
      int sides,
      double rot,
      double frac,
      Glow.Shade shade,
      float alpha
   ) {
      double half = width / 2.0 / radius;

      for (int k = 0; k < sides; k++) {
         int c = NexonPaint.alpha(shade.at((double)k / sides), alpha);

         for (int dir = -1; dir <= 1; dir += 2) {
            double t0 = (double)k / sides;
            double t1 = t0 + dir * frac / sides;
            double[] p0 = polyPoint(cx, cz, radius, sides, rot, (t0 + 1.0) % 1.0);
            double[] p1 = polyPoint(cx, cz, radius, sides, rot, (t1 + 1.0) % 1.0);
            v(b, m, cx + (p0[0] - cx) * (1.0 - half), y, cz + (p0[1] - cz) * (1.0 - half), c);
            v(b, m, cx + (p1[0] - cx) * (1.0 - half), y, cz + (p1[1] - cz) * (1.0 - half), c);
            v(b, m, cx + (p1[0] - cx) * (1.0 + half), y, cz + (p1[1] - cz) * (1.0 + half), c);
            v(b, m, cx + (p0[0] - cx) * (1.0 + half), y, cz + (p0[1] - cz) * (1.0 + half), c);
         }
      }
   }

   public static void groundTicks(
      VertexConsumer b, Matrix4f m, double cx, double y, double cz, double r0, double r1, double width, int count, double rot, Glow.Shade shade, float alpha
   ) {
      for (int i = 0; i < count; i++) {
         double a = rot + (Math.PI * 2) * i / count;
         double dx = Math.cos(a);
         double dz = Math.sin(a);
         double px = -dz * width / 2.0;
         double pz = dx * width / 2.0;
         int c = NexonPaint.alpha(shade.at((double)i / count), alpha);
         int clear = c & 16777215;
         v(b, m, cx + dx * r0 - px, y, cz + dz * r0 - pz, c);
         v(b, m, cx + dx * r0 + px, y, cz + dz * r0 + pz, c);
         v(b, m, cx + dx * r1 + px, y, cz + dz * r1 + pz, clear);
         v(b, m, cx + dx * r1 - px, y, cz + dz * r1 - pz, clear);
      }
   }

   public static void groundDashes(
      VertexConsumer b, Matrix4f m, double cx, double y, double cz, double radius, double width, int color, int dashes, double fill, double phase
   ) {
      int steps = 4;

      for (int d = 0; d < dashes; d++) {
         double start = phase + (Math.PI * 2) * d / dashes;
         double len = (Math.PI * 2) / dashes * fill;

         for (int k = 0; k < steps; k++) {
            double a0 = start + len * k / steps;
            double a1 = start + len * (k + 1) / steps;
            double r0 = radius - width / 2.0;
            double r1 = radius + width / 2.0;
            v(b, m, cx + Math.cos(a0) * r0, y, cz + Math.sin(a0) * r0, color);
            v(b, m, cx + Math.cos(a1) * r0, y, cz + Math.sin(a1) * r0, color);
            v(b, m, cx + Math.cos(a1) * r1, y, cz + Math.sin(a1) * r1, color);
            v(b, m, cx + Math.cos(a0) * r1, y, cz + Math.sin(a0) * r1, color);
         }
      }
   }

   public static void groundDisc(VertexConsumer b, Matrix4f m, double cx, double y, double cz, double radius, int color, int segments) {
      int clear = color & 16777215;

      for (int i = 0; i < segments; i++) {
         double a0 = (Math.PI * 2) * i / segments;
         double a1 = (Math.PI * 2) * (i + 1) / segments;
         double am = (a0 + a1) / 2.0;
         v(b, m, cx, y, cz, color);
         v(b, m, cx + Math.cos(a0) * radius, y, cz + Math.sin(a0) * radius, clear);
         v(b, m, cx + Math.cos(am) * radius, y, cz + Math.sin(am) * radius, clear);
         v(b, m, cx + Math.cos(a1) * radius, y, cz + Math.sin(a1) * radius, clear);
      }
   }

   public static void orb(VertexConsumer b, Matrix4f m, double x, double y, double z, double size, int color, Vector3f[] axes) {
      Vector3f r = axes[0];
      Vector3f u = axes[1];
      int clear = color & 16777215;
      int seg = 8;

      for (int i = 0; i < seg; i++) {
         double a0 = (Math.PI * 2) * i / seg;
         double a1 = (Math.PI * 2) * (i + 1) / seg;
         double am = (a0 + a1) / 2.0;
         v(b, m, x, y, z, color);
         edge(b, m, x, y, z, r, u, a0, size, clear);
         edge(b, m, x, y, z, r, u, am, size, clear);
         edge(b, m, x, y, z, r, u, a1, size, clear);
      }
   }

   private static void edge(VertexConsumer b, Matrix4f m, double x, double y, double z, Vector3f r, Vector3f u, double a, double size, int c) {
      double cx = Math.cos(a) * size;
      double cy = Math.sin(a) * size;
      v(b, m, x + r.x * cx + u.x * cy, y + r.y * cx + u.y * cy, z + r.z * cx + u.z * cy, c);
   }

   public static void star(VertexConsumer b, Matrix4f m, double x, double y, double z, double size, double spin, int color, Vector3f[] axes) {
      Vector3f r = axes[0];
      Vector3f u = axes[1];
      int clear = color & 16777215;
      double thin = size * 0.18;

      for (int k = 0; k < 2; k++) {
         double a = spin + (Math.PI / 2) * k;
         double dx = Math.cos(a);
         double dy = Math.sin(a);
         double px = -dy;
         v(b, m, x + (r.x * dx + u.x * dy) * size, y + (r.y * dx + u.y * dy) * size, z + (r.z * dx + u.z * dy) * size, clear);
         v(b, m, x + (r.x * px + u.x * dx) * thin, y + (r.y * px + u.y * dx) * thin, z + (r.z * px + u.z * dx) * thin, color);
         v(b, m, x - (r.x * dx + u.x * dy) * size, y - (r.y * dx + u.y * dy) * size, z - (r.z * dx + u.z * dy) * size, clear);
         v(b, m, x - (r.x * px + u.x * dx) * thin, y - (r.y * px + u.y * dx) * thin, z - (r.z * px + u.z * dx) * thin, color);
      }

      orb(b, m, x, y, z, size * 0.45, color, axes);
   }

   public static void streak(
      VertexConsumer b, Matrix4f m, double ax, double ay, double az, double bx, double by, double bz, double half, int color, Vector3f[] axes
   ) {
      Vector3f view = new Vector3f(axes[0]).cross(axes[1]);
      double dx = bx - ax;
      double dy = by - ay;
      double dz = bz - az;
      double sx = dy * view.z - dz * view.y;
      double sy = dz * view.x - dx * view.z;
      double sz = dx * view.y - dy * view.x;
      double len = Math.sqrt(sx * sx + sy * sy + sz * sz);
      if (!(len < 1.0E-6)) {
         sx = sx / len * half;
         sy = sy / len * half;
         sz = sz / len * half;
         int clear = color & 16777215;
         v(b, m, ax + sx, ay + sy, az + sz, clear);
         v(b, m, ax - sx, ay - sy, az - sz, clear);
         v(b, m, bx - sx, by - sy, bz - sz, color);
         v(b, m, bx + sx, by + sy, bz + sz, color);
      }
   }

   public static void ring(VertexConsumer b, Matrix4f m, double x, double y, double z, double radius, double width, int color, Vector3f[] axes) {
      Vector3f r = axes[0];
      Vector3f u = axes[1];
      int clear = color & 16777215;
      int seg = 28;

      for (int i = 0; i < seg; i++) {
         double a0 = (Math.PI * 2) * i / seg;
         double a1 = (Math.PI * 2) * (i + 1) / seg;
         double in = Math.max(0.0, radius - width);
         double out = radius + width;
         edge(b, m, x, y, z, r, u, a0, in, clear);
         edge(b, m, x, y, z, r, u, a1, in, clear);
         edge(b, m, x, y, z, r, u, a1, radius, color);
         edge(b, m, x, y, z, r, u, a0, radius, color);
         edge(b, m, x, y, z, r, u, a0, radius, color);
         edge(b, m, x, y, z, r, u, a1, radius, color);
         edge(b, m, x, y, z, r, u, a1, out, clear);
         edge(b, m, x, y, z, r, u, a0, out, clear);
      }
   }

   public interface Shade {
      int at(double var1);
   }
}
