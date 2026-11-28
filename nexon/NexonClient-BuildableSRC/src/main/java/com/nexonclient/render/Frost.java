package com.nexonclient.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.nexonclient.gui.Gfx;
import com.nexonclient.gui.UiSettings;
import com.nexonclient.util.Colors;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

public final class Frost {
   private static final Identifier ID = Identifier.of("nexonclient", "frost_copy");
   private static RenderPipeline pipeline;
   private static Frost.Tex tex;
   private static boolean failed;
   private static long capturedAt;
   private static int texW;
   private static int texH;

   private Frost() {
   }

   public static boolean available() {
      return !failed;
   }

   private static RenderPipeline pipeline() {
      if (pipeline == null) {
         pipeline = RenderPipelines.register(
            RenderPipeline.builder()
               .withLocation(Identifier.of("nexonclient", "pipeline/frosted"))
               .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
               .withUniform("Projection", UniformType.UNIFORM_BUFFER)
               .withVertexShader("core/position_tex_color")
               .withFragmentShader(Identifier.of("nexonclient", "core/frosted"))
               .withSampler("Sampler0")
               .withBlend(BlendFunction.TRANSLUCENT)
               .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
               .withCull(false)
               .withDepthWrite(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .build()
         );
      }

      return pipeline;
   }

   private static boolean capture() {
      if (failed) {
         return false;
      } else {
         long now = System.nanoTime();
         if (now - capturedAt < 2000000L && tex != null) {
            return true;
         } else {
            try {
               MinecraftClient mc = MinecraftClient.getInstance();
               Framebuffer fb = mc.getFramebuffer();
               GpuTexture src = fb.getColorAttachment();
               if (src == null) {
                  return false;
               } else {
                  int w = src.getWidth(0);
                  int h = src.getHeight(0);
                  GpuDevice device = RenderSystem.getDevice();
                  if (tex == null) {
                     tex = new Frost.Tex();
                     mc.getTextureManager().registerTexture(ID, tex);
                  }

                  if (w != texW || h != texH || tex.getGlTexture() == null) {
                     tex.set(device.createTexture(() -> "nexonclient frost", 5, TextureFormat.RGBA8, w, h, 1, 1));
                     texW = w;
                     texH = h;
                  }

                  device.createCommandEncoder().copyTextureToTexture(src, tex.getGlTexture(), 0, 0, 0, 0, 0, w, h);
                  pipeline();
                  capturedAt = now;
                  return true;
               }
            } catch (Throwable var8) {
               failed = true;
               System.out.println("[Nexon Client] Frosted glass is off (plain glass instead): " + var8);
               return false;
            }
         }
      }
   }

   public static boolean behind(DrawContext ctx, float x, float y, float w, float h, float r, float alpha) {
      if (UiSettings.frostedGlass && !(alpha < 0.02F) && capture()) {
         try {
            float gs = Math.max(1.0F, Gfx.scale());
            int X = Math.round(x * gs);
            int Y = Math.round(y * gs);
            int W = Math.round(w * gs);
            int H = Math.round(h * gs);
            if (W > 0 && H > 0) {
               int R = Math.max(0, Math.min(Math.round(r * gs), Math.min(W, H) / 2));
               int color = Colors.withAlpha(-1, Math.max(0.0F, Math.min(1.0F, alpha * Gfx.alpha)));
               Matrix3x2fStack m = ctx.getMatrices();
               m.pushMatrix();
               m.scale(1.0F / gs, 1.0F / gs);
               strip(ctx, X, Y + R, W, H - 2 * R, color);

               for (int i = 0; i < R; i++) {
                  double dy = R - i - 0.5;
                  int in = (int)Math.ceil(R - Math.sqrt(Math.max(0.0, (double)R * R - dy * dy)));
                  strip(ctx, X + in, Y + i, W - 2 * in, 1, color);
                  strip(ctx, X + in, Y + H - 1 - i, W - 2 * in, 1, color);
               }

               m.popMatrix();
               return true;
            } else {
               return true;
            }
         } catch (Throwable var19) {
            failed = true;
            System.out.println("[Nexon Client] Frosted glass is off (plain glass instead): " + var19);
            return false;
         }
      } else {
         return false;
      }
   }

   private static void strip(DrawContext ctx, int x, int y, int w, int h, int color) {
      if (w > 0 && h > 0) {
         ctx.drawTexture(pipeline, ID, x, y, x, y, w, h, texW, texH, color);
      }
   }

   private static final class Tex extends AbstractTexture {
      void set(GpuTexture t) {
         if (this.glTexture != null && this.glTexture != t) {
            this.glTexture.close();
         }

         this.glTexture = t;
         this.glTextureView = RenderSystem.getDevice().createTextureView(t);
         this.sampler = RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false);
      }
   }
}
