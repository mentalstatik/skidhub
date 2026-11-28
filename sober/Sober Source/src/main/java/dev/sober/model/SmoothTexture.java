package dev.sober.model;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.function.Supplier;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;

final class SmoothTexture extends NativeImageBackedTexture {
   SmoothTexture(Supplier<String> name, NativeImage image) {
      super(name, image);
      this.sampler = linear();
   }

   private static GpuSampler linear() {
      return RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
   }

   public GpuSampler getSampler() {
      return linear();
   }
}
