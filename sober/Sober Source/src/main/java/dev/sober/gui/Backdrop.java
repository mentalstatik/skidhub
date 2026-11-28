package dev.sober.gui;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.sober.SoberClient;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Vector2f;

public final class Backdrop {
   private static final Identifier ID = Identifier.of("sober", "dynamic/backdrop");
   private static final float LENS = 0.94F;
   private static final int DOWN_STEPS = 2;
   private static final int UP_STEPS = 1;
   private static final RenderPipeline GLASS = RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/liquid_glass"))
      .withFragmentShader(Identifier.of("sober", "core/liquid_glass"))
      .build();
   private static final RenderPipeline GLASS_DENSE = RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_TEX_COLOR_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/liquid_glass_dense"))
      .withFragmentShader(Identifier.of("sober", "core/liquid_glass"))
      .withShaderDefine("YS_DENSE")
      .build();
   private static int glassState;
   private static final SimpleFramebuffer[] down = new SimpleFramebuffer[2];
   private static final SimpleFramebuffer[] up = new SimpleFramebuffer[1];
   private static final GuiBatch BATCH = new GuiBatch();
   private static Backdrop.Texture texture;
   private static boolean ready;
   private static boolean wanted;
   private static boolean broken;
   private static boolean menuRequested;
   private static int menuMisses;

   private Backdrop() {
   }

   public static void capture(MinecraftClient mc) {
      ready = false;
      wanted = !broken && Theme.liquidGlass() && mc.world != null && !mc.options.hudHidden;
   }

   private static boolean ensure() {
      if (!ready && wanted) {
         wanted = false;
         ready = chain(MinecraftClient.getInstance());
      }

      return ready;
   }

   public static boolean requestMenu(MinecraftClient mc) {
      if (!broken && menuMisses <= 5 && mc.world == null && Theme.liquidGlass() && glassReady()) {
         if (menuRequested) {
            menuMisses++;
         }

         if (texture == null && !chain(mc)) {
            return false;
         }

         menuRequested = true;
         return true;
      } else {
         return false;
      }
   }

   public static boolean menuActive() {
      return menuRequested;
   }

   public static boolean captureMenu() {
      if (!menuRequested) {
         return false;
      }

      menuRequested = false;
      menuMisses = 0;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null) {
         return false;
      }

      chain(mc);
      return true;
   }

   private static boolean chain(MinecraftClient mc) {
      try {
         Framebuffer main = mc.getFramebuffer();
         if (main != null && main.getColorAttachmentView() != null) {
            GpuTextureView source = main.getColorAttachmentView();

            for (int i = 0; i < 2; i++) {
               int shift = i + 1;
               down[i] = sized(down[i], "Sober backdrop down " + shift, Math.max(1, main.textureWidth >> shift), Math.max(1, main.textureHeight >> shift));
               blit(source, down[i].getColorAttachmentView());
               source = down[i].getColorAttachmentView();
            }

            SimpleFramebuffer result = down[1];

            for (int i = 0; i < 1; i++) {
               int shift = 1 - i;
               up[i] = sized(up[i], "Sober backdrop up " + shift, Math.max(1, main.textureWidth >> shift), Math.max(1, main.textureHeight >> shift));
               blit(source, up[i].getColorAttachmentView());
               source = up[i].getColorAttachmentView();
               result = up[i];
            }

            if (texture == null) {
               texture = new Backdrop.Texture();
               texture.use(result.getColorAttachment(), result.getColorAttachmentView());
               mc.getTextureManager().registerTexture(ID, texture);
            }

            texture.use(result.getColorAttachment(), result.getColorAttachmentView());
            return true;
         } else {
            return false;
         }
      } catch (RuntimeException e) {
         broken = true;
         SoberClient.LOG.warn("Liquid Glass backdrop is not available on this system, the glass stays plain", e);
         return false;
      }
   }

   private static SimpleFramebuffer sized(SimpleFramebuffer framebuffer, String name, int width, int height) {
      if (framebuffer == null) {
         return new SimpleFramebuffer(name, width, height, false);
      }

      if (framebuffer.textureWidth != width || framebuffer.textureHeight != height) {
         framebuffer.resize(width, height);
      }

      return framebuffer;
   }

   private static void blit(GpuTextureView from, GpuTextureView to) {
      RenderPass pass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Sober backdrop", to, OptionalInt.empty());

      try {
         pass.setPipeline(RenderPipelines.TRACY_BLIT);
         RenderSystem.bindDefaultUniforms(pass);
         pass.bindTexture("InSampler", from, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
         pass.draw(0, 3);
      } catch (Throwable var6) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private static boolean glassReady() {
      if (glassState == 0) {
         try {
            glassState = RenderSystem.getDevice().precompilePipeline(GLASS).isValid() && RenderSystem.getDevice().precompilePipeline(GLASS_DENSE).isValid()
               ? 1
               : -1;
         } catch (RuntimeException e) {
            glassState = -1;
         }

         if (glassState < 0) {
            SoberClient.LOG.warn("Liquid Glass shader is not available, using the classic glass");
         }
      }

      return glassState > 0;
   }

   public static boolean glass(DrawContext context, int x, int y, int w, int h, int r, float opacity, float bend, int tint) {
      return glass(context, x, y, w, h, r, opacity, bend, tint, false);
   }

   public static boolean glass(DrawContext context, int x, int y, int w, int h, int r, float opacity, float bend, int tint, boolean dense) {
      boolean menu = MinecraftClient.getInstance().world == null;
      if (w > 0 && h > 0 && (menu ? menuRequested : ensure()) && texture != null && glassReady()) {
         int alpha = Math.round(255.0F * Math.max(0.0F, Math.min(1.0F, opacity)));
         if (alpha <= 0) {
            return true;
         }

         MinecraftClient mc = MinecraftClient.getInstance();
         float pixel = (float)mc.getWindow().getFramebufferWidth() / Math.max(1, context.getScaledWindowWidth());
         Matrix3x2f matrix = context.getMatrices();
         Vector2f start = matrix.transformPosition(x, y, new Vector2f());
         Vector2f end = matrix.transformPosition(x + w, y, new Vector2f());
         float scale = Math.abs(end.x - start.x) * pixel / w;
         if (scale <= 0.0F) {
            return true;
         }

         float radius = (float)Math.floor(Math.min(1000.0F, Math.max(0, r) * scale * 1.35F));
         float band = (float)Math.floor(Math.min(1000.0F, Math.max(1.0F, bend * scale * 2.5F)));
         GuiBatch batch = BATCH.reset();
         batch.quad(x, y, x + w, y + h, radius * 4.0F + 1.5F, band * 4.0F + 1.5F, radius * 4.0F + 2.5F, band * 4.0F + 2.5F);
         batch.submitTextured(context, dense ? GLASS_DENSE : GLASS, ID, alpha << 24 | tint & 16777215);
         return true;
      } else {
         return false;
      }
   }

   public static boolean draw(DrawContext context, int x, int y, int w, int h, int r, float opacity) {
      return draw(context, x, y, w, h, r, opacity, 0.0F);
   }

   public static boolean draw(DrawContext context, int x, int y, int w, int h, int r, float opacity, float bend) {
      if (w > 0 && h > 0 && ensure() && texture != null) {
         MinecraftClient mc = MinecraftClient.getInstance();
         int frameWidth = mc.getWindow().getFramebufferWidth();
         int frameHeight = mc.getWindow().getFramebufferHeight();
         float pixelX = (float)frameWidth / Math.max(1, context.getScaledWindowWidth());
         float pixelY = (float)frameHeight / Math.max(1, context.getScaledWindowHeight());
         Matrix3x2f matrix = context.getMatrices();
         Vector2f topLeft = matrix.transformPosition(x, y, new Vector2f());
         Vector2f bottomRight = matrix.transformPosition(x + w, y + h, new Vector2f());
         float left = topLeft.x * pixelX;
         float top = topLeft.y * pixelY;
         float spanX = (bottomRight.x - topLeft.x) * pixelX;
         float spanY = (bottomRight.y - topLeft.y) * pixelY;
         if (!(spanX < 1.0F) && !(spanY < 1.0F)) {
            int width = Math.max(1, Math.round(spanX));
            int height = Math.max(1, Math.round(spanY));
            float lensX = left + spanX * 0.060000002F / 2.0F;
            float lensY = top + spanY * 0.060000002F / 2.0F;
            float perX = spanX * 0.94F / width;
            float perY = spanY * 0.94F / height;
            int alpha = Math.round(255.0F * Math.max(0.0F, Math.min(1.0F, opacity)));
            if (alpha <= 0) {
               return false;
            }

            int color = alpha << 24 | 12763842;
            float radius = Math.max(0.0F, Math.min(Math.max(0, r) * spanX / w, Math.min(width, height) / 2.0F));
            float band = Math.max(0.0F, Math.min(bend * spanX / w, Math.min(width, height) * 0.3F));
            Backdrop.Mapping map = new Backdrop.Mapping(
               lensX, lensY, perX, perY, frameWidth, frameHeight, width, height, band, Math.max(1, Math.round(band / 6.0F))
            );
            GuiBatch batch = BATCH.reset();
            float zone = Math.max(radius, band);
            int middleTop = -1;

            for (int row = 0; row < height; row++) {
               float center = row + 0.5F;
               if (center >= zone && center <= height - zone) {
                  if (middleTop < 0) {
                     middleTop = row;
                  }
               } else {
                  if (middleTop >= 0) {
                     map.span(batch, 0, width, middleTop, row, 0);
                     middleTop = -1;
                  }

                  float dy = center < radius ? radius - center : (center > height - radius ? center - (height - radius) : 0.0F);
                  int start = 0;

                  for (int half = (width + 1) / 2; dy > 0.0F && start < half; start++) {
                     float dx = Math.max(0.0F, radius - (start + 0.5F));
                     float coverage = Math.max(0.0F, Math.min(1.0F, radius - (float)Math.sqrt(dx * dx + dy * dy) + 0.5F));
                     if (coverage >= 0.996F) {
                        break;
                     }

                     int edge = Math.round(alpha * coverage);
                     if (edge > 0) {
                        int tint = edge << 24 | 12763842;
                        map.span(batch, start, start + 1, row, row + 1, tint);
                        if (width - 1 - start != start) {
                           map.span(batch, width - 1 - start, width - start, row, row + 1, tint);
                        }
                     }
                  }

                  if (width - start * 2 > 0) {
                     map.span(batch, start, width - start, row, row + 1, 0);
                  }
               }
            }

            if (middleTop >= 0) {
               map.span(batch, 0, width, middleTop, height, 0);
            }

            Matrix3x2fStack matrices = context.getMatrices();
            matrices.pushMatrix();
            matrices.translate(x, y);
            matrices.scale(w / spanX, h / spanY);
            batch.submitTextured(context, RenderPipelines.GUI_TEXTURED, ID, color);
            matrices.popMatrix();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private record Mapping(float lensX, float lensY, float perX, float perY, int frameWidth, int frameHeight, int width, int height, float band, int step) {
      private static final float STRENGTH = 0.42F;

      private float bent(float distance) {
         if (distance >= this.band) {
            return distance;
         }

         float t = 1.0F - distance / this.band;
         return distance + 0.42F * this.band * t * t;
      }

      private float u(float px) {
         float mapped = this.band <= 0.5F
            ? px
            : (px < this.band ? this.bent(px) : (px > this.width - this.band ? this.width - this.bent(this.width - px) : px));
         return (this.lensX + mapped * this.perX) / this.frameWidth;
      }

      private float v(float py) {
         float mapped = this.band <= 0.5F
            ? py
            : (py < this.band ? this.bent(py) : (py > this.height - this.band ? this.height - this.bent(this.height - py) : py));
         return (this.frameHeight - (this.lensY + mapped * this.perY)) / this.frameHeight;
      }

      void span(GuiBatch batch, int x1, int x2, int y1, int y2, int tint) {
         float v1 = this.v(y1);
         float v2 = this.v(y2);
         int cursor = x1;
         int inner = (int)Math.ceil(this.band);
         int outer = (int)Math.floor(this.width - this.band);

         while (cursor < x2) {
            int next;
            if (this.band > 0.5F && cursor < inner) {
               next = Math.min(Math.min(x2, inner), cursor + this.step);
            } else if (this.band > 0.5F && cursor >= outer) {
               next = Math.min(x2, cursor + this.step);
            } else {
               next = this.band > 0.5F ? Math.min(x2, Math.max(cursor + 1, outer)) : x2;
            }

            batch.quad(cursor, y1, next, y2, this.u(cursor), v1, this.u(next), v2, tint);
            cursor = next;
         }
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
