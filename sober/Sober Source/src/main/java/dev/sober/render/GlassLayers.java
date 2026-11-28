package dev.sober.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Identifier;

public final class GlassLayers {
   private static final int SCALE = 8;
   private static final RenderPipeline PLAYER = RenderPipeline.builder(new Snippet[]{RenderPipelines.ENTITY_SNIPPET, RenderPipelines.GLOBALS_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/glass_player"))
      .withVertexShader(Identifier.of("sober", "core/glass_entity"))
      .withFragmentShader(Identifier.of("sober", "core/glass_entity"))
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static final RenderPipeline ITEM = RenderPipeline.builder(new Snippet[]{RenderPipelines.ENTITY_SNIPPET, RenderPipelines.GLOBALS_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/glass_item"))
      .withVertexShader(Identifier.of("sober", "core/glass_entity"))
      .withFragmentShader(Identifier.of("sober", "core/glass_entity"))
      .withShaderDefine("ITEM")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static final RenderPipeline GUI = RenderPipeline.builder(new Snippet[]{RenderPipelines.ENTITY_SNIPPET, RenderPipelines.GLOBALS_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/glass_gui"))
      .withVertexShader(Identifier.of("sober", "core/glass_entity"))
      .withFragmentShader(Identifier.of("sober", "core/glass_entity"))
      .withShaderDefine("ITEM")
      .withShaderDefine("GUI")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withCull(false)
      .build();
   private static final Identifier WIDE = Identifier.of("sober", "glass/wide");
   private static final Identifier SLIM = Identifier.of("sober", "glass/slim");
   private static final Map<Identifier, RenderLayer> TEXTURED = new HashMap<>();
   private static RenderLayer wide;
   private static RenderLayer slim;
   private static RenderLayer items;
   private static RenderLayer blocks;
   private static RenderLayer guiItems;
   private static RenderLayer guiBlocks;

   private GlassLayers() {
   }

   public static RenderLayer player(boolean slimArms) {
      if (wide == null) {
         register(WIDE, false);
         register(SLIM, true);
         wide = RenderLayer.of("sober_glass_wide", RenderSetup.builder(PLAYER).texture("Sampler0", WIDE).useLightmap().translucent().build());
         slim = RenderLayer.of("sober_glass_slim", RenderSetup.builder(PLAYER).texture("Sampler0", SLIM).useLightmap().translucent().build());
      }

      return slimArms ? slim : wide;
   }

   public static RenderLayer item(boolean blockAtlas, boolean gui) {
      if (items == null) {
         items = RenderLayer.of(
            "sober_glass_items", RenderSetup.builder(ITEM).texture("Sampler0", SpriteAtlasTexture.ITEMS_ATLAS_TEXTURE).useLightmap().translucent().build()
         );
         blocks = RenderLayer.of(
            "sober_glass_blocks", RenderSetup.builder(ITEM).texture("Sampler0", SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE).useLightmap().translucent().build()
         );
         guiItems = RenderLayer.of(
            "sober_glass_gui_items", RenderSetup.builder(GUI).texture("Sampler0", SpriteAtlasTexture.ITEMS_ATLAS_TEXTURE).useLightmap().translucent().build()
         );
         guiBlocks = RenderLayer.of(
            "sober_glass_gui_blocks", RenderSetup.builder(GUI).texture("Sampler0", SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE).useLightmap().translucent().build()
         );
      }

      if (gui) {
         return blockAtlas ? guiBlocks : guiItems;
      } else {
         return blockAtlas ? blocks : items;
      }
   }

   public static RenderLayer textured(Identifier texture) {
      return TEXTURED.computeIfAbsent(
         texture,
         id -> RenderLayer.of(
            "sober_glass_" + id.getNamespace() + "_" + id.getPath().replace('/', '_').replace('.', '_'),
            RenderSetup.builder(ITEM).texture("Sampler0", id).useLightmap().translucent().build()
         )
      );
   }

   private static void register(Identifier id, boolean slimArms) {
      NativeImage image = new NativeImage(512, 512, true);
      image.fillRect(0, 0, image.getWidth(), image.getHeight(), 0);
      int arm = slimArms ? 3 : 4;
      cuboid(image, 0, 0, 8, 8, 8);
      cuboid(image, 16, 16, 8, 12, 4);
      cuboid(image, 40, 16, arm, 12, 4);
      cuboid(image, 32, 48, arm, 12, 4);
      cuboid(image, 0, 16, 4, 12, 4);
      cuboid(image, 16, 48, 4, 12, 4);
      MinecraftClient.getInstance().getTextureManager().registerTexture(id, new GlassLayers.Texture(id, image));
   }

   private static void cuboid(NativeImage image, int u, int v, int w, int h, int d) {
      face(image, u + d, v, w, d);
      face(image, u + d + w, v, w, d);
      face(image, u, v + d, d, h);
      face(image, u + d, v + d, w, h);
      face(image, u + d + w, v + d, d, h);
      face(image, u + d + w + d, v + d, w, h);
   }

   private static void face(NativeImage image, int u, int v, int w, int h) {
      int x0 = u * 8;
      int y0 = v * 8;
      int pw = w * 8;
      int ph = h * 8;

      for (int y = 0; y < ph; y++) {
         for (int x = 0; x < pw; x++) {
            double dx = Math.min(x + 0.5, pw - x - 0.5);
            double dy = Math.min(y + 0.5, ph - y - 0.5);
            double edge = Math.min(dx, dy) / 8.0;
            double glow = Math.exp(-edge / 0.09) + 0.22 * Math.exp(-edge / 0.7);
            int r = (int)Math.round(Math.min(1.0, glow) * 255.0);
            image.setColorArgb(x0 + x, y0 + y, 0xFF000000 | r << 16 | 0xFF00 | 0xFF);
         }
      }
   }

   private static final class Texture extends NativeImageBackedTexture {
      Texture(Identifier id, NativeImage image) {
         super(id::toString, image);
      }

      public GpuSampler getSampler() {
         return RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
      }
   }
}
