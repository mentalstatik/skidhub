package dev.sober.sky;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.sober.SoberClient;
import dev.sober.mixin.DualConsumerAccessor;
import dev.sober.mixin.OverlayConsumerAccessor;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Util;
import org.joml.Matrix4f;

public final class GlintManager {
   private static final float ITEM_SCALE = 8.0F;
   private static final float ENTITY_SCALE = 0.5F;
   private static final float ARMOR_SCALE = 0.16F;
   private static final float REFERENCE_ATLAS = 1024.0F;
   private static final float SPRITE_PIXELS = 16.0F;
   private static final float ARMOR_WIDTH = 64.0F;
   private static final float ARMOR_HEIGHT = 32.0F;
   private static final float REPEATS_PER_SCALE = 0.6666667F;
   private static GlintType current = GlintType.VANILLA;
   private static boolean fitted;
   private static GpuTexture cachedAtlas;
   private static float cachedWidth = 1024.0F;

   private GlintManager() {
   }

   public static GlintType current() {
      return current;
   }

   public static VertexConsumer fit(VertexConsumer consumer) {
      if (current != GlintType.VANILLA && consumer instanceof DualConsumerAccessor dual) {
         try {
            VertexConsumer glint = dual.sober$first();
            if (glint instanceof OverlayConsumerAccessor overlay) {
               glint = overlay.sober$delegate();
            }

            VertexConsumer base = dual.sober$second();
            if (glint != null && base != null) {
               fitted = true;
               return new GlintFit(glint, base);
            } else {
               return consumer;
            }
         } catch (RuntimeException e) {
            return consumer;
         }
      } else {
         return consumer;
      }
   }

   public static Matrix4f transform(float vanilla) {
      if (current != GlintType.VANILLA && current.shader() == null) {
         try {
            float repeats = current.scale() * 0.6666667F;
            float u;
            float v;
            if (vanilla == 8.0F) {
               u = v = fitted ? repeats : repeats * atlasWidth() / 16.0F;
            } else if (vanilla == 0.16F) {
               u = repeats * 64.0F / 16.0F;
               v = repeats * 32.0F / 16.0F;
            } else {
               if (vanilla != 0.5F) {
                  return null;
               }

               u = v = repeats * 64.0F / 16.0F;
            }

            long time = (long)(Util.getMeasuringTimeMs() * (Double)MinecraftClient.getInstance().options.getGlintSpeed().getValue() * 8.0);
            float x = (float)(time % 110000L) / 110000.0F;
            float y = (float)(time % 30000L) / 30000.0F;
            return new Matrix4f().translation(-x, y, 0.0F).rotateZ((float) (Math.PI / 18)).scale(u, v, 1.0F);
         } catch (RuntimeException e) {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void ensure() {
      if (current.texture() != null) {
         TextureManager textures = MinecraftClient.getInstance().getTextureManager();
         if (textures != null) {
            if (!(textures.getTexture(ItemRenderer.ITEM_ENCHANTMENT_GLINT) instanceof GlintManager.GlintTexture)
               || !(textures.getTexture(ItemRenderer.ENTITY_ENCHANTMENT_GLINT) instanceof GlintManager.GlintTexture)) {
               GlintType wanted = current;
               current = GlintType.VANILLA;

               try {
                  apply(wanted);
               } catch (RuntimeException e) {
                  SoberClient.LOG.warn("Could not restore glint {}", wanted, e);
               }
            }
         }
      }
   }

   public static float atlasWidth() {
      AbstractTexture atlas = MinecraftClient.getInstance().getTextureManager().getTexture(SpriteAtlasTexture.ITEMS_ATLAS_TEXTURE);

      try {
         GpuTexture texture = atlas.getGlTexture();
         if (texture != cachedAtlas) {
            cachedAtlas = texture;
            cachedWidth = texture.getWidth(0);
         }
      } catch (IllegalStateException e) {
         cachedAtlas = null;
         cachedWidth = 1024.0F;
      }

      return cachedWidth;
   }

   public static void apply(GlintType wanted) {
      MinecraftClient mc = MinecraftClient.getInstance();
      TextureManager textures = mc.getTextureManager();
      if (textures != null) {
         if (wanted.texture() == null) {
            if (current.texture() != null) {
               textures.destroyTexture(ItemRenderer.ITEM_ENCHANTMENT_GLINT);
               textures.destroyTexture(ItemRenderer.ENTITY_ENCHANTMENT_GLINT);
            }

            current = wanted;
         } else {
            NativeImage item = load(wanted);
            NativeImage armor = load(wanted);
            if (item != null && armor != null) {
               textures.registerTexture(ItemRenderer.ITEM_ENCHANTMENT_GLINT, new GlintManager.GlintTexture(item));
               textures.registerTexture(ItemRenderer.ENTITY_ENCHANTMENT_GLINT, new GlintManager.GlintTexture(armor));
               current = wanted;
            } else {
               if (item != null) {
                  item.close();
               }

               if (armor != null) {
                  armor.close();
               }
            }
         }
      }
   }

   private static NativeImage load(GlintType type) {
      Optional<Path> path = FabricLoader.getInstance()
         .getModContainer("soberclient")
         .flatMap(mod -> mod.findPath("assets/sober/textures/glint/" + type.texture() + ".png"));
      if (path.isEmpty()) {
         return null;
      }

      try (InputStream in = Files.newInputStream(path.get())) {
         return NativeImage.read(in);
      } catch (Exception e) {
         SoberClient.LOG.warn("Could not load glint {}", type, e);
         return null;
      }
   }

   private static final class GlintTexture extends AbstractTexture {
      GlintTexture(NativeImage image) {
         int levels = Math.max(1, 31 - Integer.numberOfLeadingZeros(Math.min(image.getWidth(), image.getHeight())) - 2);
         GpuDevice device = RenderSystem.getDevice();
         this.glTexture = device.createTexture(() -> "sober_glint", 5, TextureFormat.RGBA8, image.getWidth(), image.getHeight(), 1, levels);
         this.glTextureView = device.createTextureView(this.glTexture);
         this.sampler = RenderSystem.getSamplerCache().get(AddressMode.REPEAT, AddressMode.REPEAT, FilterMode.LINEAR, FilterMode.LINEAR, true);
         CommandEncoder encoder = device.createCommandEncoder();
         NativeImage level = image;

         for (int i = 0; i < levels; i++) {
            encoder.writeToTexture(this.glTexture, level, i, 0, 0, 0, level.getWidth(), level.getHeight(), 0, 0);
            if (i + 1 < levels) {
               NativeImage next = half(level);
               level.close();
               level = next;
            }
         }

         level.close();
      }

      private static NativeImage half(NativeImage src) {
         int w = Math.max(1, src.getWidth() / 2);
         int h = Math.max(1, src.getHeight() / 2);
         NativeImage out = new NativeImage(w, h, false);

         for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
               int a = src.getColorArgb(x * 2, y * 2);
               int b = src.getColorArgb(x * 2 + 1, y * 2);
               int c = src.getColorArgb(x * 2, y * 2 + 1);
               int d = src.getColorArgb(x * 2 + 1, y * 2 + 1);
               int color = 0;

               for (int shift = 0; shift <= 24; shift += 8) {
                  int sum = (a >>> shift & 0xFF) + (b >>> shift & 0xFF) + (c >>> shift & 0xFF) + (d >>> shift & 0xFF);
                  color |= (sum + 2) / 4 << shift;
               }

               out.setColorArgb(x, y, color);
            }
         }

         return out;
      }
   }
}
