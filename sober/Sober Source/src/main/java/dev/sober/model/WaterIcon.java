package dev.sober.model;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;

public final class WaterIcon {
   private static final Map<WaterModels.Kind, Integer> COLORS = new EnumMap<>(WaterModels.Kind.class);

   private WaterIcon() {
   }

   private static Identifier id(WaterModels.Kind kind) {
      return Identifier.of("sober", "dynamic/watery_icon_" + kind.name().toLowerCase());
   }

   public static Identifier get(WaterModels.Kind kind, int rgb) {
      WaterMesh mesh = WaterModels.mesh(kind);
      if (mesh == null) {
         return null;
      }

      Identifier id = id(kind);
      Integer cached = COLORS.get(kind);
      if (cached == null || cached != rgb) {
         int size = 64;
         int[] pixels = WaterIconRaster.render(mesh, rgb, size);
         NativeImage image = new NativeImage(size, size, false);

         for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
               image.setColorArgb(x, y, pixels[y * size + x]);
            }
         }

         TextureManager manager = MinecraftClient.getInstance().getTextureManager();
         if (cached != null) {
            manager.destroyTexture(id);
         }

         manager.registerTexture(id, new WaterIcon.LinearTexture(id, image));
         COLORS.put(kind, rgb);
      }

      return id;
   }

   private static final class LinearTexture extends NativeImageBackedTexture {
      LinearTexture(Identifier id, NativeImage image) {
         super(id::toString, image);
      }

      public GpuSampler getSampler() {
         return RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
      }
   }
}
