package dev.sober.model;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.Arrays;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;

public final class ModelIcon {
   public static final int SIZE = 64;
   private static final int SAMPLES = 3;
   private static final Identifier ID = Identifier.of("sober", "dynamic/model_icon");
   private static int lastKey;
   private static boolean registered;

   private ModelIcon() {
   }

   public static Identifier get(ModelMesh mesh, Supplier<int[]> colors, boolean flip, int key) {
      if (!registered || key != lastKey) {
         NativeImage image = render(mesh, colors.get(), flip);
         TextureManager manager = MinecraftClient.getInstance().getTextureManager();
         if (registered) {
            manager.destroyTexture(ID);
         }

         manager.registerTexture(ID, new ModelIcon.LinearTexture(image));
         registered = true;
         lastKey = key;
      }

      return ID;
   }

   private static NativeImage render(ModelMesh mesh, int[] colors, boolean flip) {
      int big = 192;
      float[] p = mesh.positions;
      float minX = Float.MAX_VALUE;
      float minY = Float.MAX_VALUE;
      float maxX = -Float.MAX_VALUE;
      float maxY = -Float.MAX_VALUE;

      for (int v = 0; v < mesh.triangles * 3; v++) {
         if (!(mesh.along[v] < 0.3F)) {
            float x = flip ? 1.0F - p[v * 3] : p[v * 3];
            minX = Math.min(minX, x);
            maxX = Math.max(maxX, x);
            minY = Math.min(minY, p[v * 3 + 1]);
            maxY = Math.max(maxY, p[v * 3 + 1]);
         }
      }

      float extent = Math.max(maxX - minX, maxY - minY);
      float margin = big * 0.04F;
      float scale = (big - margin * 2.0F) / Math.max(1.0E-6F, extent);
      float offX = margin + (big - margin * 2.0F - (maxX - minX) * scale) / 2.0F;
      float offY = margin + (big - margin * 2.0F - (maxY - minY) * scale) / 2.0F;
      float[] depth = new float[big * big];
      Arrays.fill(depth, -Float.MAX_VALUE);
      int[] pixels = new int[big * big];
      float lx = 0.35F;
      float ly = 0.55F;
      float lz = 0.76F;
      float[] sx = new float[3];
      float[] sy = new float[3];
      float[] sz = new float[3];

      for (int t = 0; t < mesh.triangles; t++) {
         for (int k = 0; k < 3; k++) {
            int v = t * 3 + k;
            float x = flip ? 1.0F - p[v * 3] : p[v * 3];
            sx[k] = (x - minX) * scale + offX;
            sy[k] = big - ((p[v * 3 + 1] - minY) * scale + offY);
            sz[k] = p[v * 3 + 2];
         }

         float nx = mesh.normals[t * 3] * (flip ? -1 : 1);
         float ny = mesh.normals[t * 3 + 1];
         float nz = mesh.normals[t * 3 + 2];
         float shade = 0.5F + 0.5F * Math.abs(nx * lx + ny * ly + nz * lz);
         int base = colors[t * 3];
         int r = Math.min(255, Math.round((base >> 16 & 0xFF) * shade));
         int g = Math.min(255, Math.round((base >> 8 & 0xFF) * shade));
         int b = Math.min(255, Math.round((base & 0xFF) * shade));
         int argb = 0xFF000000 | r << 16 | g << 8 | b;
         float area = (sx[1] - sx[0]) * (sy[2] - sy[0]) - (sx[2] - sx[0]) * (sy[1] - sy[0]);
         if (!(Math.abs(area) < 1.0E-6F)) {
            int x0 = Math.max(0, (int)Math.floor(Math.min(sx[0], Math.min(sx[1], sx[2]))));
            int x1 = Math.min(big - 1, (int)Math.ceil(Math.max(sx[0], Math.max(sx[1], sx[2]))));
            int y0 = Math.max(0, (int)Math.floor(Math.min(sy[0], Math.min(sy[1], sy[2]))));
            int y1 = Math.min(big - 1, (int)Math.ceil(Math.max(sy[0], Math.max(sy[1], sy[2]))));

            for (int y = y0; y <= y1; y++) {
               for (int x = x0; x <= x1; x++) {
                  float px = x + 0.5F;
                  float py = y + 0.5F;
                  float w0 = ((sx[1] - px) * (sy[2] - py) - (sx[2] - px) * (sy[1] - py)) / area;
                  float w1 = ((sx[2] - px) * (sy[0] - py) - (sx[0] - px) * (sy[2] - py)) / area;
                  float w2 = 1.0F - w0 - w1;
                  if (!(w0 < 0.0F) && !(w1 < 0.0F) && !(w2 < 0.0F)) {
                     float z = w0 * sz[0] + w1 * sz[1] + w2 * sz[2];
                     int index = y * big + x;
                     if (!(z <= depth[index])) {
                        depth[index] = z;
                        pixels[index] = argb;
                     }
                  }
               }
            }
         }
      }

      NativeImage image = new NativeImage(64, 64, false);
      int count = 9;

      for (int y = 0; y < 64; y++) {
         for (int x = 0; x < 64; x++) {
            int a = 0;
            int r = 0;
            int g = 0;
            int b = 0;

            for (int dy = 0; dy < 3; dy++) {
               for (int dx = 0; dx < 3; dx++) {
                  int c = pixels[(y * 3 + dy) * big + x * 3 + dx];
                  int ca = c >>> 24;
                  a += ca;
                  r += (c >> 16 & 0xFF) * ca / 255;
                  g += (c >> 8 & 0xFF) * ca / 255;
                  b += (c & 0xFF) * ca / 255;
               }
            }

            int alpha = a / count;
            if (alpha == 0) {
               image.setColorArgb(x, y, 0);
            } else {
               int sum = Math.max(1, a);
               image.setColorArgb(x, y, alpha << 24 | Math.min(255, r * 255 / sum) << 16 | Math.min(255, g * 255 / sum) << 8 | Math.min(255, b * 255 / sum));
            }
         }
      }

      return image;
   }

   private static final class LinearTexture extends NativeImageBackedTexture {
      LinearTexture(NativeImage image) {
         super(ModelIcon.ID::toString, image);
      }

      public GpuSampler getSampler() {
         return RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
      }
   }
}
