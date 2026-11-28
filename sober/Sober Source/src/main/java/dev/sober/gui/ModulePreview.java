package dev.sober.gui;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.sober.SoberClient;
import dev.sober.module.Module;
import dev.sober.modules.BlockOverlay;
import dev.sober.modules.CustomAccessories;
import dev.sober.modules.CustomGlint;
import dev.sober.modules.Sky;
import dev.sober.sky.AuraRenderer;
import dev.sober.sky.SkyRenderer;
import java.util.HashMap;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.RawProjectionMatrix;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class ModulePreview {
   private static final RenderPipeline ROUNDED = RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/rounded_texture"))
      .withFragmentShader(Identifier.of("sober", "core/rounded_texture"))
      .build();
   private static final RenderPipeline BLOCK = RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/preview_block"))
      .withVertexShader(Identifier.ofVanilla("core/position_tex_color"))
      .withFragmentShader(Identifier.ofVanilla("core/position_tex_color"))
      .withSampler("Sampler0")
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
      .build();
   private static final Identifier STONE = Identifier.ofVanilla("textures/block/stone.png");
   private static final RawProjectionMatrix SKY_PROJECTION = new RawProjectionMatrix("Sober sky preview");
   private static final RawProjectionMatrix BLOCK_PROJECTION = new RawProjectionMatrix("Sober overlay preview");
   private static final Map<String, ModulePreview.Target> TARGETS = new HashMap<>();
   private static final GuiBatch BATCH = new GuiBatch();
   private static final float BLOCK_FOV = (float)Math.toRadians(38.0);
   private static final Vector3f EYE = new Vector3f(2.15F, 1.55F, 2.45F);
   private static ItemStack sword;
   private static boolean broken;

   private ModulePreview() {
   }

   public static boolean supports(Module module) {
      return !(module instanceof Sky) && !(module instanceof BlockOverlay) && !(module instanceof CustomGlint)
         ? module instanceof CustomAccessories && MinecraftClient.getInstance().player != null
         : true;
   }

   public static String subtitle(Module module) {
      if (module instanceof Sky sky) {
         return sky.previewName();
      } else if (module instanceof BlockOverlay overlay) {
         return overlay.style.get().title;
      } else if (module instanceof CustomGlint glint) {
         return String.valueOf(glint.glint.get());
      } else {
         return module instanceof CustomAccessories ? "Wings and crown" : "";
      }
   }

   private static int alpha(int color, float alpha) {
      return Math.round(Math.max(0.0F, Math.min(1.0F, alpha)) * 255.0F) << 24 | color & 16777215;
   }

   private static float seconds() {
      return (float)(System.nanoTime() / 1000000L % 3600000L) / 1000.0F;
   }

   public static void draw(DrawContext context, Module module, float x, float y, float w, float h, float opacity) {
      if (!(opacity <= 0.01F) && !(w < 8.0F) && !(h < 8.0F)) {
         int radius = Math.max(4, Math.round(Math.min(w, h) * 0.08F));
         int accent = 0xFF000000 | Theme.accent();
         Matrix3x2fStack matrices = context.getMatrices();
         matrices.pushMatrix();
         matrices.translate(x, y);
         int iw = Math.round(w);
         int ih = Math.round(h);
         Smooth.rect(context, 0, 0, iw, ih, radius, alpha(920086, 0.92F * opacity));

         try {
            if (module instanceof Sky sky) {
               sky(context, sky, iw, ih, radius, opacity);
            } else if (module instanceof BlockOverlay overlay) {
               overlay(context, overlay, iw, ih, radius, opacity, accent);
            } else if (module instanceof CustomGlint) {
               glint(context, iw, ih, opacity, accent);
            } else if (module instanceof CustomAccessories) {
               accessories(context, x, y, iw, ih, opacity, accent);
            }
         } catch (RuntimeException e) {
            if (!broken) {
               SoberClient.LOG.warn("Module preview failed", e);
            }

            broken = true;
         }

         Smooth.outline(context, 0, 0, iw, ih, radius, alpha(16777215, 0.14F * opacity));
         matrices.popMatrix();
      }
   }

   private static ModulePreview.Target target(String name) {
      return TARGETS.computeIfAbsent(name, ModulePreview.Target::new);
   }

   private static int[] pixels(DrawContext context, int w, int h) {
      float ppu = Math.max(1.0F, Smooth.pixelsPerUnit(context));
      return new int[]{Math.max(8, Math.min(1024, Math.round(w * ppu))), Math.max(8, Math.min(1024, Math.round(h * ppu))), Math.round(ppu)};
   }

   private static void show(DrawContext context, ModulePreview.Target target, int w, int h, int radius, float opacity, float ppu) {
      float r = (float)Math.floor(radius * ppu);
      GuiBatch batch = BATCH.reset();
      batch.quad(0, 0, w, h, r * 4.0F + 1.5F, 5.5F, r * 4.0F + 2.5F, 6.5F);
      batch.submitTextured(context, ROUNDED, target.id, alpha(16777215, opacity));
   }

   private static void sky(DrawContext context, Sky sky, int w, int h, int radius, float opacity) {
      if (RenderSystem.getDevice().precompilePipeline(ROUNDED).isValid()) {
         int[] px = pixels(context, w, h);
         ModulePreview.Target target = target("sky");
         target.ensure(px[0], px[1], false);
         float time = seconds() * sky.previewSpeed();
         Matrix4f view = new Matrix4f().rotateX((float)Math.toRadians(-14.0)).rotateY(time * 0.06F);
         Matrix4f projection = new Matrix4f().perspective((float)Math.toRadians(75.0), (float)px[0] / px[1], 0.05F, 100.0F);
         RenderSystem.backupProjectionMatrix();

         try {
            RenderSystem.setProjectionMatrix(SKY_PROJECTION.set(projection), ProjectionType.PERSPECTIVE);
            if (!SkyRenderer.renderPreview(
               sky.previewType(),
               target.framebuffer.getColorAttachmentView(),
               view,
               time % 7200.0F,
               sky.previewBrightness(),
               sky.previewPalette(),
               sky.previewAuroraColor()
            )) {
               RenderSystem.getDevice().createCommandEncoder().clearColorTexture(target.framebuffer.getColorAttachment(), -14998464);
            }
         } finally {
            RenderSystem.restoreProjectionMatrix();
         }

         show(context, target, w, h, radius, opacity, Smooth.pixelsPerUnit(context));
      }
   }

   private static Matrix4f blockView() {
      return new Matrix4f().lookAt(EYE, new Vector3f(0.0F, -0.05F, 0.0F), new Vector3f(0.0F, 1.0F, 0.0F));
   }

   private static Matrix4f blockProjection(float aspect) {
      return new Matrix4f().perspective(BLOCK_FOV, aspect, 0.05F, 100.0F);
   }

   private static void overlay(DrawContext context, BlockOverlay overlay, int w, int h, int radius, float opacity, int accent) {
      if (RenderSystem.getDevice().precompilePipeline(ROUNDED).isValid() && RenderSystem.getDevice().precompilePipeline(BLOCK).isValid()) {
         int[] px = pixels(context, w, h);
         ModulePreview.Target target = target("overlay");
         target.ensure(px[0], px[1], true);
         float time = seconds();
         int rgb = overlay.color(time);
         Matrix4f view = blockView();
         Matrix4f projection = blockProjection((float)px[0] / px[1]);
         RenderSystem.backupProjectionMatrix();

         try {
            RenderSystem.setProjectionMatrix(BLOCK_PROJECTION.set(projection), ProjectionType.PERSPECTIVE);
            stone(target, view);
            BlockOverlay.Style style = overlay.style.get();
            if (overlay.overlay.get() && style != BlockOverlay.Style.Classic && style != BlockOverlay.Style.Target) {
               AuraRenderer.preview(target.framebuffer, view, style, time, rgb);
            }
         } finally {
            RenderSystem.restoreProjectionMatrix();
         }

         show(context, target, w, h, radius, opacity, Smooth.pixelsPerUnit(context));
         if (overlay.overlay.get()) {
            Matrix4f mvp = new Matrix4f(projection).mul(view);
            BlockOverlay.Style style = overlay.style.get();
            if (style == BlockOverlay.Style.Target) {
               target2d(context, mvp, w, h, time, rgb, accent, opacity);
            } else {
               classic2d(
                  context,
                  mvp,
                  w,
                  h,
                  rgb,
                  style == BlockOverlay.Style.Classic ? overlay.fill.get().intValue() / 100.0F : 0.0F,
                  opacity,
                  overlay.pulse.get(),
                  time
               );
            }
         }
      }
   }

   private static void stone(ModulePreview.Target target, Matrix4f view) {
      GpuTextureView stone = MinecraftClient.getInstance().getTextureManager().getTexture(STONE).getGlTextureView();
      float[][][] faces = new float[][][]{
         {{-0.5F, 0.5F, -0.5F}, {-0.5F, 0.5F, 0.5F}, {0.5F, 0.5F, 0.5F}, {0.5F, 0.5F, -0.5F}},
         {{-0.5F, -0.5F, 0.5F}, {0.5F, -0.5F, 0.5F}, {0.5F, 0.5F, 0.5F}, {-0.5F, 0.5F, 0.5F}},
         {{0.5F, -0.5F, 0.5F}, {0.5F, -0.5F, -0.5F}, {0.5F, 0.5F, -0.5F}, {0.5F, 0.5F, 0.5F}}
      };
      int[] shade = new int[]{-1, -3355444, -6645094};
      float[][] uv = new float[][]{{0.0F, 1.0F}, {1.0F, 1.0F}, {1.0F, 0.0F}, {0.0F, 0.0F}};
      int vertices = faces.length * 6;
      BufferAllocator bytes = BufferAllocator.fixedSized(vertices * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());

      try {
         BufferBuilder builder = new BufferBuilder(bytes, DrawMode.TRIANGLES, VertexFormats.POSITION_TEXTURE_COLOR);

         for (int f = 0; f < faces.length; f++) {
            for (int k : new int[]{0, 1, 2, 0, 2, 3}) {
               float[] p = faces[f][k];
               builder.vertex(p[0], p[1], p[2]).texture(uv[k][0], uv[k][1]).color(shade[f]);
            }
         }

         BuiltBuffer mesh = builder.end();

         try {
            GpuBuffer buffer = VertexFormats.POSITION_TEXTURE_COLOR.uploadImmediateVertexBuffer(mesh.getBuffer());
            GpuBufferSlice transforms = RenderSystem.getDynamicUniforms().write(view, new Vector4f(1.0F, 1.0F, 1.0F, 1.0F), new Vector3f(), new Matrix4f());
            SimpleFramebuffer fb = target.framebuffer;
            RenderPass pass = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(
                  () -> "Sober overlay preview block",
                  fb.getColorAttachmentView(),
                  OptionalInt.of(-15396578),
                  fb.getDepthAttachmentView(),
                  OptionalDouble.of(1.0)
               );

            try {
               pass.setPipeline(BLOCK);
               RenderSystem.bindDefaultUniforms(pass);
               pass.setUniform("DynamicTransforms", transforms);
               pass.bindTexture("Sampler0", stone, RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
               pass.setVertexBuffer(0, buffer);
               pass.draw(0, vertices);
            } catch (Throwable var19) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var18) {
                     var19.addSuppressed(var18);
                  }
               }

               throw var19;
            }

            if (pass != null) {
               pass.close();
            }
         } catch (Throwable var20) {
            if (mesh != null) {
               try {
                  mesh.close();
               } catch (Throwable var17) {
                  var20.addSuppressed(var17);
               }
            }

            throw var20;
         }

         if (mesh != null) {
            mesh.close();
         }
      } catch (Throwable var21) {
         if (bytes != null) {
            try {
               bytes.close();
            } catch (Throwable var16) {
               var21.addSuppressed(var16);
            }
         }

         throw var21;
      }

      if (bytes != null) {
         bytes.close();
      }
   }

   private static float[] project(Matrix4f mvp, float x, float y, float z, int w, int h) {
      Vector4f v = mvp.transform(new Vector4f(x, y, z, 1.0F));
      float nx = v.x / v.w;
      float ny = v.y / v.w;
      return new float[]{(nx * 0.5F + 0.5F) * w, (1.0F - (ny * 0.5F + 0.5F)) * h};
   }

   private static void line(DrawContext context, float[] a, float[] b, float width, int c0, int c1) {
      Smooth.polyline(context, new float[]{a[0], b[0]}, new float[]{a[1], b[1]}, new float[]{width, width}, new int[]{c0, c1}, 2);
   }

   private static void classic2d(DrawContext context, Matrix4f mvp, int w, int h, int rgb, float fill, float opacity, int pulseSpeed, float time) {
      float e = 0.503F;
      float[][] c = new float[8][];

      for (int i = 0; i < 8; i++) {
         c[i] = project(mvp, (i & 1) == 0 ? -e : e, (i & 2) == 0 ? -e : e, (i & 4) == 0 ? -e : e, w, h);
      }

      float pulse = pulseSpeed <= 0 ? 1.0F : 0.72F + 0.28F * (float)Math.sin(time * 3.0F * pulseSpeed / 100.0F);
      if (fill > 0.0F) {
         int color = alpha(rgb, fill * pulse * opacity);
         Smooth.polygon(context, new float[]{c[2][0], c[2][1], c[6][0], c[6][1], c[7][0], c[7][1], c[3][0], c[3][1]}, color);
         Smooth.polygon(context, new float[]{c[4][0], c[4][1], c[5][0], c[5][1], c[7][0], c[7][1], c[6][0], c[6][1]}, color);
         Smooth.polygon(context, new float[]{c[1][0], c[1][1], c[5][0], c[5][1], c[7][0], c[7][1], c[3][0], c[3][1]}, color);
      }

      int edge = alpha(rgb, opacity);
      int[][] edges = new int[][]{{1, 3}, {2, 3}, {4, 5}, {4, 6}, {1, 5}, {2, 6}, {3, 7}, {5, 7}, {6, 7}};

      for (int[] pair : edges) {
         line(context, c[pair[0]], c[pair[1]], 1.2F, edge, edge);
      }
   }

   private static void target2d(DrawContext context, Matrix4f mvp, int w, int h, float time, int rgb, int accent, float opacity) {
      float spread = 0.13F + 0.012F * (float)Math.sin(time * 3.2F);
      float e = 0.5F + spread;
      float len = 0.3F;
      int top = alpha(rgb, opacity);
      int bottom = alpha(accent, opacity);

      for (int i = 0; i < 8; i++) {
         if (i != 0) {
            float x = (i & 1) == 0 ? -e : e;
            float y = (i & 2) == 0 ? -e : e;
            float z = (i & 4) == 0 ? -e : e;
            int color = y > 0.0F ? top : bottom;
            float[] p = project(mvp, x, y, z, w, h);
            line(context, p, project(mvp, x - Math.signum(x) * len, y, z, w, h), 1.3F, color, color);
            line(context, p, project(mvp, x, y - Math.signum(y) * len, z, w, h), 1.3F, color, color);
            line(context, p, project(mvp, x, y, z - Math.signum(z) * len, w, h), 1.3F, color, color);
         }
      }

      float spin = time * 1.1F;
      ring(context, mvp, w, h, 0.86F, spin, 0.28F, bottom, 1.2F);
      ring(context, mvp, w, h, 0.72F, -spin * 1.35F, -0.42F, top, 0.9F);
   }

   private static void ring(DrawContext context, Matrix4f mvp, int w, int h, float radius, float spin, float tilt, int color, float width) {
      for (int arc = 0; arc < 2; arc++) {
         int steps = 26;
         float[] xs = new float[steps + 1];
         float[] ys = new float[steps + 1];
         float[] ws = new float[steps + 1];
         int[] cs = new int[steps + 1];

         for (int s = 0; s <= steps; s++) {
            float t = spin + arc * (float) Math.PI + 2.261947F * s / steps;
            float vx = radius * (float)Math.cos(t);
            float vz = radius * (float)Math.sin(t);
            float vy = vz * (float)Math.sin(tilt);
            vz *= (float)Math.cos(tilt);
            float[] p = project(mvp, vx, vy, vz, w, h);
            xs[s] = p[0];
            ys[s] = p[1];
            ws[s] = width;
            float fade = (float)Math.sin(Math.PI * s / steps);
            cs[s] = alpha(color, (color >>> 24) / 255.0F * (0.2F + 0.8F * fade));
         }

         Smooth.polyline(context, xs, ys, ws, cs, steps + 1);
      }
   }

   private static void glint(DrawContext context, int w, int h, float opacity, int accent) {
      Smooth.glow(context, w / 2, h / 2, Math.round(Math.min(w, h) * 0.55F), alpha(accent, 0.22F * opacity));
      if (sword == null) {
         sword = new ItemStack(Items.NETHERITE_SWORD);
         sword.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
      }

      float scale = Math.min(w, h) * 0.78F / 16.0F;
      Matrix3x2fStack matrices = context.getMatrices();
      matrices.pushMatrix();
      matrices.translate(w / 2.0F - 8.0F * scale, h / 2.0F - 8.0F * scale);
      matrices.scale(scale, scale);
      context.drawItem(sword, 0, 0);
      matrices.popMatrix();
   }

   private static void accessories(DrawContext context, float x, float y, int w, int h, float opacity, int accent) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         Smooth.glow(context, w / 2, Math.round(h * 0.45F), Math.round(Math.min(w, h) * 0.6F), alpha(accent, 0.22F * opacity));
         float time = seconds();
         Matrix3x2fStack matrices = context.getMatrices();
         Vector2f origin = matrices.transformPosition(0.0F, 0.0F, new Vector2f());
         Vector2f corner = matrices.transformPosition(w, h, new Vector2f());
         int x1 = Math.round(origin.x);
         int y1 = Math.round(origin.y);
         int x2 = Math.round(corner.x);
         int y2 = Math.round(corner.y);
         int size = Math.max(10, Math.round((y2 - y1) * 0.36F));
         float lookX = (x1 + x2) / 2.0F + (float)Math.sin(time * 0.7F) * (x2 - x1) * 0.9F;
         float lookY = y1 + (y2 - y1) * 0.35F;
         matrices.pushMatrix();
         matrices.identity();
         InventoryScreen.drawEntity(context, x1, y1, x2, y2, size, 0.0625F, lookX, lookY, mc.player);
         matrices.popMatrix();
      }
   }

   private static final class Target {
      final Identifier id;
      final ModulePreview.Texture texture = new ModulePreview.Texture();
      SimpleFramebuffer framebuffer;

      Target(String name) {
         this.id = Identifier.of("sober", "dynamic/preview_" + name);
      }

      void ensure(int width, int height, boolean depth) {
         if (this.framebuffer == null) {
            this.framebuffer = new SimpleFramebuffer("Sober preview " + this.id.getPath(), width, height, depth);
            this.texture.use(this.framebuffer.getColorAttachment(), this.framebuffer.getColorAttachmentView());
            MinecraftClient.getInstance().getTextureManager().registerTexture(this.id, this.texture);
         } else if (this.framebuffer.textureWidth != width || this.framebuffer.textureHeight != height) {
            this.framebuffer.resize(width, height);
         }

         this.texture.use(this.framebuffer.getColorAttachment(), this.framebuffer.getColorAttachmentView());
      }
   }

   private static final class Texture extends AbstractTexture {
      void use(GpuTexture gpu, GpuTextureView view) {
         this.glTexture = gpu;
         this.glTextureView = view;
         this.sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
      }

      public void close() {
      }
   }
}
