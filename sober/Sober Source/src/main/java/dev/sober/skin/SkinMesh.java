package dev.sober.skin;

import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

public final class SkinMesh {
   private static final Identifier WHITE = Identifier.of("sober", "skin/white");
   private static boolean whiteReady;
   private static int counter;
   public final List<SkinMesh.Part> parts;
   float neckHint = Float.NaN;
   float headHint = Float.NaN;
   private boolean uploaded;

   SkinMesh(List<SkinMesh.Part> parts) {
      this.parts = parts;
   }

   public int triangleCount() {
      int sum = 0;

      for (SkinMesh.Part part : this.parts) {
         sum += part.triangleCount();
      }

      return sum;
   }

   public void upload() {
      if (!this.uploaded) {
         this.uploaded = true;
         MinecraftClient mc = MinecraftClient.getInstance();

         for (SkinMesh.Part part : this.parts) {
            if (part.image == null) {
               if (!whiteReady) {
                  NativeImage white = new NativeImage(1, 1, false);
                  white.setColorArgb(0, 0, -1);
                  mc.getTextureManager().registerTexture(WHITE, new NativeImageBackedTexture(() -> "sober skin white", white));
                  whiteReady = true;
               }

               part.texture = WHITE;
            } else {
               Identifier id = Identifier.of("sober", "skin/texture_" + counter++);
               NativeImage image = part.image;
               part.image = null;
               mc.getTextureManager().registerTexture(id, new NativeImageBackedTexture(() -> "sober skin " + id, image));
               part.texture = id;
            }
         }
      }
   }

   public void release() {
      MinecraftClient mc = MinecraftClient.getInstance();

      for (SkinMesh.Part part : this.parts) {
         if (part.image != null) {
            part.image.close();
            part.image = null;
         }

         if (part.texture != null && !part.texture.equals(WHITE)) {
            mc.getTextureManager().destroyTexture(part.texture);
         }
      }
   }

   public static final class Part {
      public final float[] positions;
      public final float[] uvs;
      public final float[] normals;
      public final int[] colors;
      public final int[] triangles;
      private NativeImage image;
      private Identifier texture;

      Part(float[] positions, float[] uvs, float[] normals, int[] colors, int[] triangles, NativeImage image) {
         this.positions = positions;
         this.uvs = uvs;
         this.normals = normals;
         this.colors = colors;
         this.triangles = triangles;
         this.image = image;
      }

      public Identifier texture() {
         return this.texture;
      }

      public int triangleCount() {
         return this.triangles.length / 3;
      }
   }
}
