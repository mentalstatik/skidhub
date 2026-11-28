package com.nexonclient.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4fc;

public final class EspBoxRenderer {
   public static void fill(VertexConsumer buffer, Matrix4fc matrix, double x1, double y1, double z1, double x2, double y2, double z2, int color) {
      color = fillColor(color);
      float ax = (float)x1;
      float ay = (float)y1;
      float az = (float)z1;
      float bx = (float)x2;
      float by = (float)y2;
      float bz = (float)z2;
      quad(buffer, matrix, color, ax, ay, bz, bx, ay, bz, bx, by, bz, ax, by, bz);
      quad(buffer, matrix, color, bx, ay, az, ax, ay, az, ax, by, az, bx, by, az);
      quad(buffer, matrix, color, ax, ay, az, ax, ay, bz, ax, by, bz, ax, by, az);
      quad(buffer, matrix, color, bx, ay, bz, bx, ay, az, bx, by, az, bx, by, bz);
      quad(buffer, matrix, color, ax, by, bz, bx, by, bz, bx, by, az, ax, by, az);
      quad(buffer, matrix, color, ax, ay, az, bx, ay, az, bx, ay, bz, ax, ay, bz);
   }

   public static void fillSolid(VertexConsumer buffer, Matrix4fc matrix, double x1, double y1, double z1, double x2, double y2, double z2, int color) {
      Vec3d cam = MinecraftClient.getInstance().gameRenderer.getCamera().getCameraPos();
      float ax = (float)x1;
      float ay = (float)y1;
      float az = (float)z1;
      float bx = (float)x2;
      float by = (float)y2;
      float bz = (float)z2;
      if (cam.z > z2) {
         quad(buffer, matrix, color, ax, ay, bz, bx, ay, bz, bx, by, bz, ax, by, bz);
      }

      if (cam.z < z1) {
         quad(buffer, matrix, color, bx, ay, az, ax, ay, az, ax, by, az, bx, by, az);
      }

      if (cam.x < x1) {
         quad(buffer, matrix, color, ax, ay, az, ax, ay, bz, ax, by, bz, ax, by, az);
      }

      if (cam.x > x2) {
         quad(buffer, matrix, color, bx, ay, bz, bx, ay, az, bx, by, az, bx, by, bz);
      }

      if (cam.y > y2) {
         quad(buffer, matrix, color, ax, by, bz, bx, by, bz, bx, by, az, ax, by, az);
      }

      if (cam.y < y1) {
         quad(buffer, matrix, color, ax, ay, az, bx, ay, az, bx, ay, bz, ax, ay, bz);
      }
   }

   public static void outline(
      VertexConsumer buffer, Matrix4fc matrix, double x1, double y1, double z1, double x2, double y2, double z2, int color, float lineWidth
   ) {
      float ax = (float)x1;
      float ay = (float)y1;
      float az = (float)z1;
      float bx = (float)x2;
      float by = (float)y2;
      float bz = (float)z2;
      line(buffer, matrix, ax, ay, az, bx, ay, az, color, lineWidth);
      line(buffer, matrix, bx, ay, az, bx, ay, bz, color, lineWidth);
      line(buffer, matrix, bx, ay, bz, ax, ay, bz, color, lineWidth);
      line(buffer, matrix, ax, ay, bz, ax, ay, az, color, lineWidth);
      line(buffer, matrix, ax, by, az, bx, by, az, color, lineWidth);
      line(buffer, matrix, bx, by, az, bx, by, bz, color, lineWidth);
      line(buffer, matrix, bx, by, bz, ax, by, bz, color, lineWidth);
      line(buffer, matrix, ax, by, bz, ax, by, az, color, lineWidth);
      line(buffer, matrix, ax, ay, az, ax, by, az, color, lineWidth);
      line(buffer, matrix, bx, ay, az, bx, by, az, color, lineWidth);
      line(buffer, matrix, bx, ay, bz, bx, by, bz, color, lineWidth);
      line(buffer, matrix, ax, ay, bz, ax, by, bz, color, lineWidth);
   }

   public static void tracer(
      VertexConsumer buffer, Matrix4fc matrix, double sx, double sy, double sz, double ex, double ey, double ez, int color, float lineWidth
   ) {
      line(buffer, matrix, (float)sx, (float)sy, (float)sz, (float)ex, (float)ey, (float)ez, color, lineWidth);
   }

   public static void tracerFromEye(VertexConsumer buffer, Matrix4fc matrix, double ex, double ey, double ez, int color, float lineWidth) {
      Vec3d start = Esp3D.tracerStart();
      if (Esp3D.isCameraMatrix(matrix)) {
         Vec3d cam = Esp3D.cameraPos();
         line(
            buffer,
            Esp3D.pose(),
            (float)(start.x - cam.x),
            (float)(start.y - cam.y),
            (float)(start.z - cam.z),
            (float)(ex - cam.x),
            (float)(ey - cam.y),
            (float)(ez - cam.z),
            color,
            lineWidth * 0.55F
         );
      } else {
         tracer(buffer, matrix, start.x, start.y, start.z, ex, ey, ez, color, lineWidth * 0.55F);
      }
   }

   static int fillColor(int color) {
      int a = color >>> 24;
      if (a >= 240) {
         a = 64;
      }

      return a << 24 | color & 16777215;
   }

   private static void line(VertexConsumer buffer, Matrix4fc matrix, float x1, float y1, float z1, float x2, float y2, float z2, int color, float width) {
      float dx = x2 - x1;
      float dy = y2 - y1;
      float dz = z2 - z1;
      float lenSq = dx * dx + dy * dy + dz * dz;
      if (lenSq > 1.0E-9F) {
         float inv = 1.0F / (float)Math.sqrt(lenSq);
         dx *= inv;
         dy *= inv;
         dz *= inv;
      } else {
         dy = 1.0F;
      }

      buffer.vertex(matrix, x1, y1, z1).color(color).normal(dx, dy, dz).lineWidth(width);
      buffer.vertex(matrix, x2, y2, z2).color(color).normal(dx, dy, dz).lineWidth(width);
   }

   private static void quad(
      VertexConsumer buffer,
      Matrix4fc matrix,
      int color,
      float x1,
      float y1,
      float z1,
      float x2,
      float y2,
      float z2,
      float x3,
      float y3,
      float z3,
      float x4,
      float y4,
      float z4
   ) {
      buffer.vertex(matrix, x1, y1, z1).color(color);
      buffer.vertex(matrix, x2, y2, z2).color(color);
      buffer.vertex(matrix, x3, y3, z3).color(color);
      buffer.vertex(matrix, x4, y4, z4).color(color);
   }
}
