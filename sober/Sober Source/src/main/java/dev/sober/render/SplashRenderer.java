package dev.sober.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.LinkedHashMap;
import java.util.SequencedMap;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;

public final class SplashRenderer {
   private static final RenderPipeline DOME_PIPELINE = RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/splash_dome"))
      .withCull(false)
      .withDepthWrite(false)
      .build();
   public static final RenderLayer PUDDLE = layer("PUDDLE", BlendFunction.TRANSLUCENT);
   public static final RenderLayer RING = layer("RING", BlendFunction.TRANSLUCENT);
   public static final RenderLayer DOME = RenderLayer.of("sober_splash_dome", RenderSetup.builder(DOME_PIPELINE).translucent().build());
   public static final RenderLayer DROP = layer("DROP", BlendFunction.TRANSLUCENT);
   public static final RenderLayer BUBBLE = layer("BUBBLE", BlendFunction.TRANSLUCENT);
   public static final RenderLayer MIST = layer("MIST", BlendFunction.LIGHTNING);
   public static final RenderLayer FLASH = layer("FLASH", BlendFunction.LIGHTNING);
   public static final RenderLayer SPARKLE = layer("SPARKLE", BlendFunction.LIGHTNING);
   private static final int RINGS = 14;
   private static final int SEGMENTS = 22;
   private static final float[][] SPHERE = new float[345][];
   private final Immediate immediate;
   private double camX;
   private double camY;
   private double camZ;
   private double rx;
   private double ry;
   private double rz;
   private double ux;
   private double uy;
   private double uz;

   private static RenderLayer layer(String define, BlendFunction blend) {
      String name = define.toLowerCase();
      RenderPipeline pipeline = RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET, RenderPipelines.GLOBALS_SNIPPET})
         .withLocation(Identifier.of("sober", "pipeline/splash_" + name))
         .withVertexShader(Identifier.of("sober", "core/splash_fx"))
         .withFragmentShader(Identifier.of("sober", "core/splash_fx"))
         .withShaderDefine(define)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withBlend(blend)
         .withDepthWrite(false)
         .withCull(false)
         .build();
      return RenderLayer.of("sober_splash_" + name, RenderSetup.builder(pipeline).translucent().build());
   }

   public SplashRenderer() {
      SequencedMap<RenderLayer, BufferAllocator> buffers = new LinkedHashMap<>();
      buffers.put(PUDDLE, new BufferAllocator(16384));
      buffers.put(RING, new BufferAllocator(8192));
      buffers.put(DOME, new BufferAllocator(65536));
      buffers.put(DROP, new BufferAllocator(131072));
      buffers.put(BUBBLE, new BufferAllocator(8192));
      buffers.put(MIST, new BufferAllocator(8192));
      buffers.put(FLASH, new BufferAllocator(4096));
      buffers.put(SPARKLE, new BufferAllocator(16384));
      this.immediate = VertexConsumerProvider.immediate(buffers, new BufferAllocator(4096));
   }

   public void begin(Vec3d camera, float pitch, float yaw) {
      this.camX = camera.x;
      this.camY = camera.y;
      this.camZ = camera.z;
      Vec3d forward = Vec3d.fromPolar(pitch, yaw);
      double fx = forward.x;
      double fy = forward.y;
      double fz = forward.z;
      this.rx = -fz;
      this.ry = 0.0;
      this.rz = fx;
      double length = Math.sqrt(this.rx * this.rx + this.rz * this.rz);
      if (length < 1.0E-6) {
         this.rx = 1.0;
         this.rz = 0.0;
         length = 1.0;
      }

      this.rx /= length;
      this.rz /= length;
      this.ux = this.ry * fz - this.rz * fy;
      this.uy = this.rz * fx - this.rx * fz;
      this.uz = this.rx * fy - this.ry * fx;
   }

   public void end() {
      this.immediate.draw();
   }

   public void billboard(
      RenderLayer layer, double x, double y, double z, double vx, double vy, double vz, double size, double stretch, double rotation, int argb
   ) {
      if (argb >>> 24 != 0 && !(size <= 0.0)) {
         double px = x - this.camX;
         double py = y - this.camY;
         double pz = z - this.camZ;
         double distance = Math.sqrt(px * px + py * py + pz * pz);
         if (!(distance < 0.08)) {
            double wx = px / distance;
            double wy = py / distance;
            double wz = pz / distance;
            double dot = vx * wx + vy * wy + vz * wz;
            double ax = vx - dot * wx;
            double ay = vy - dot * wy;
            double az = vz - dot * wz;
            double speed = Math.sqrt(ax * ax + ay * ay + az * az);
            double scale = 1.0;
            if (stretch > 0.0 && speed > 5.0E-4) {
               ax /= speed;
               ay /= speed;
               az /= speed;
               scale = 1.0 + Math.min(speed * stretch, 1.8);
            } else {
               double up = this.ux * wx + this.uy * wy + this.uz * wz;
               ax = this.ux - up * wx;
               ay = this.uy - up * wy;
               az = this.uz - up * wz;
               double length = Math.sqrt(ax * ax + ay * ay + az * az);
               if (length < 1.0E-6) {
                  return;
               }

               ax /= length;
               ay /= length;
               az /= length;
               if (rotation != 0.0) {
                  double cx = ay * wz - az * wy;
                  double cy = az * wx - ax * wz;
                  double cz = ax * wy - ay * wx;
                  double cos = Math.cos(rotation);
                  double sin = Math.sin(rotation);
                  ax = ax * cos + cx * sin;
                  ay = ay * cos + cy * sin;
                  az = az * cos + cz * sin;
               }
            }

            double bx = ay * wz - az * wy;
            double by = az * wx - ax * wz;
            double bz = ax * wy - ay * wx;
            double bl = Math.sqrt(bx * bx + by * by + bz * bz);
            if (!(bl < 1.0E-6)) {
               bx /= bl;
               by /= bl;
               bz /= bl;
               float sxr = (float)(bx * this.rx + by * this.ry + bz * this.rz);
               float sxu = (float)(bx * this.ux + by * this.uy + bz * this.uz);
               float syr = (float)(ax * this.rx + ay * this.ry + az * this.rz);
               float syu = (float)(ax * this.ux + ay * this.uy + az * this.uz);
               double along = size * scale;
               VertexConsumer buffer = this.immediate.getBuffer(layer);
               corner(buffer, px, py, pz, ax, ay, az, bx, by, bz, -1, -1, along, size, sxr, sxu, syr, syu, argb);
               corner(buffer, px, py, pz, ax, ay, az, bx, by, bz, 1, -1, along, size, sxr, sxu, syr, syu, argb);
               corner(buffer, px, py, pz, ax, ay, az, bx, by, bz, 1, 1, along, size, sxr, sxu, syr, syu, argb);
               corner(buffer, px, py, pz, ax, ay, az, bx, by, bz, -1, 1, along, size, sxr, sxu, syr, syu, argb);
            }
         }
      }
   }

   private static void corner(
      VertexConsumer buffer,
      double px,
      double py,
      double pz,
      double ax,
      double ay,
      double az,
      double bx,
      double by,
      double bz,
      int cx,
      int cy,
      double along,
      double across,
      float sxr,
      float sxu,
      float syr,
      float syu,
      int argb
   ) {
      buffer.vertex(
            (float)(px + ax * cy * along + bx * cx * across),
            (float)(py + ay * cy * along + by * cx * across),
            (float)(pz + az * cy * along + bz * cx * across)
         )
         .texture(cx * sxr + cy * syr, cx * sxu + cy * syu)
         .color(argb);
   }

   public void ground(RenderLayer layer, double x, double y, double z, double half, double rotation, int argb) {
      if (argb >>> 24 != 0 && !(half <= 0.0)) {
         VertexConsumer buffer = this.immediate.getBuffer(layer);
         double cos = Math.cos(rotation) * half;
         double sin = Math.sin(rotation) * half;
         float py = (float)(y - this.camY);
         int[][] corners = new int[][]{{-1, -1}, {1, -1}, {1, 1}, {-1, 1}};

         for (int[] c : corners) {
            double ox = c[0] * cos - c[1] * sin;
            double oz = c[0] * sin + c[1] * cos;
            buffer.vertex((float)(x + ox - this.camX), py, (float)(z + oz - this.camZ)).texture(c[0], c[1]).color(argb);
         }
      }
   }

   public void dome(double x, double y, double z, double radius, double age, double fade, int rgb) {
      if (!(fade <= 0.0) && !(radius <= 0.0)) {
         VertexConsumer buffer = this.immediate.getBuffer(DOME);
         float br = (rgb >> 16 & 0xFF) / 255.0F;
         float bg = (rgb >> 8 & 0xFF) / 255.0F;
         float bb = (rgb & 0xFF) / 255.0F;
         int[] colors = new int[SPHERE.length];
         float[][] points = new float[SPHERE.length][];
         double lx = -0.4;
         double ly = 0.8;
         double lz = 0.4;
         double ll = Math.sqrt(lx * lx + ly * ly + lz * lz);
         lx /= ll;
         ly /= ll;
         lz /= ll;

         for (int i = 0; i < SPHERE.length; i++) {
            float[] n = SPHERE[i];
            double wobble = 1.0 + 0.1 * Math.sin(n[0] * 9.0F + age * 1.3) * Math.sin(n[1] * 7.0F - age) + 0.06 * Math.sin(n[2] * 11.0F + age * 2.0);
            double px = x + n[0] * radius * wobble;
            double py = y + n[1] * radius * wobble;
            double pz = z + n[2] * radius * wobble;
            double vx = this.camX - px;
            double vy = this.camY - py;
            double vz = this.camZ - pz;
            double vl = Math.sqrt(vx * vx + vy * vy + vz * vz);
            vx /= vl;
            vy /= vl;
            vz /= vl;
            double ndv = Math.abs(n[0] * vx + n[1] * vy + n[2] * vz);
            double rim = Math.pow(1.0 - ndv, 2.2);
            double hx = lx + vx;
            double hy = ly + vy;
            double hz = lz + vz;
            double hl = Math.sqrt(hx * hx + hy * hy + hz * hz);
            double spec = Math.pow(Math.max(0.0, (n[0] * hx + n[1] * hy + n[2] * hz) / hl), 40.0);
            double mix = rim * 0.85 + 0.15;
            double r = Math.min(1.0, br + (1.0F - br) * mix + spec);
            double g = Math.min(1.0, bg + (1.0F - bg) * mix + spec);
            double b = Math.min(1.0, bb + (1.0F - bb) * mix + spec);
            double a = Math.min(1.0, (0.08 + 0.85 * rim + spec) * fade);
            colors[i] = (int)(a * 255.0) << 24 | (int)(r * 255.0) << 16 | (int)(g * 255.0) << 8 | (int)(b * 255.0);
            points[i] = new float[]{(float)(px - this.camX), (float)(py - this.camY), (float)(pz - this.camZ)};
         }

         for (int i = 0; i < 14; i++) {
            for (int j = 0; j < 22; j++) {
               int a = i * 23 + j;
               int b = a + 1;
               int c = a + 22 + 2;
               int d = a + 22 + 1;
               buffer.vertex(points[a][0], points[a][1], points[a][2]).color(colors[a]);
               buffer.vertex(points[b][0], points[b][1], points[b][2]).color(colors[b]);
               buffer.vertex(points[c][0], points[c][1], points[c][2]).color(colors[c]);
               buffer.vertex(points[d][0], points[d][1], points[d][2]).color(colors[d]);
            }
         }
      }
   }

   static {
      for (int i = 0; i <= 14; i++) {
         double theta = Math.PI * i / 14.0;

         for (int j = 0; j <= 22; j++) {
            double phi = (Math.PI * 2) * j / 22.0;
            SPHERE[i * 23 + j] = new float[]{(float)(Math.sin(theta) * Math.cos(phi)), (float)Math.cos(theta), (float)(Math.sin(theta) * Math.sin(phi))};
         }
      }
   }
}
