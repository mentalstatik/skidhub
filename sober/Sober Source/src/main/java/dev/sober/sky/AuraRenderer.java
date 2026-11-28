package dev.sober.sky;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.sober.SoberClient;
import dev.sober.gui.Theme;
import dev.sober.modules.BlockOverlay;
import dev.sober.render.Render3D;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.state.OutlineRenderState;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

public final class AuraRenderer {
   private static final RenderPipeline GALAXY_PIPELINE = RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/aura_galaxy"))
      .withVertexShader(Identifier.of("sober", "core/aura_galaxy"))
      .withFragmentShader(Identifier.of("sober", "core/aura_galaxy"))
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(VertexFormats.POSITION, DrawMode.TRIANGLES)
      .build();
   private static final RenderPipeline PALM_PIPELINE = RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/aura_palm"))
      .withVertexShader(Identifier.of("sober", "core/aura_palm"))
      .withFragmentShader(Identifier.of("sober", "core/aura_palm"))
      .withSampler("Sampler0")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(VertexFormats.POSITION_TEXTURE, DrawMode.TRIANGLES)
      .build();
   private static final RenderPipeline HOLOGRAM_PIPELINE = facePipeline("hologram");
   private static final RenderPipeline OPAL_PIPELINE = facePipeline("opal");
   private static final RenderPipeline MOLTEN_PIPELINE = facePipeline("molten");
   private static final int[][] FACE_CORNERS = new int[][]{{0, 0}, {1, 0}, {1, 1}, {0, 1}};
   private static final Identifier PALM_TEXTURE = Identifier.of("sober", "textures/aura/palm.png");
   private static final int[][] FACES = new int[][]{{0, 1, 2, 3}, {5, 4, 7, 6}, {4, 0, 3, 7}, {1, 5, 6, 2}, {3, 2, 6, 7}, {4, 5, 1, 0}};
   private static final int[][] PALM_FACES = new int[][]{{1, 0, 3, 2}, {4, 5, 6, 7}, {0, 4, 7, 3}, {5, 1, 2, 6}, {7, 6, 2, 3}, {0, 1, 5, 4}};
   private static final float[][] UV = new float[][]{{0.0F, 1.0F}, {1.0F, 1.0F}, {1.0F, 0.0F}, {0.0F, 0.0F}};
   private static Framebuffer previewTarget;
   private static Matrix4f previewView;

   private AuraRenderer() {
   }

   public static boolean render(WorldRenderContext context, OutlineRenderState outline) {
      BlockOverlay overlay = SoberClient.MODULES.get(BlockOverlay.class);
      if (overlay.isActive() && overlay.overlay.get()) {
         VoxelShape shape = outline.shape();
         if (shape.isEmpty()) {
            return true;
         }

         Vec3d camera = context.worldState().cameraRenderState.pos;
         BlockPos pos = outline.pos();
         double x = pos.getX() - camera.x;
         double y = pos.getY() - camera.y;
         double z = pos.getZ() - camera.z;
         float seconds = (float)(Util.getMeasuringTimeMs() % 3600000L) / 1000.0F;
         int pulseSpeed = overlay.pulse.get();
         float pulse = pulseSpeed <= 0 ? 1.0F : 0.72F + 0.28F * (float)Math.sin(seconds * 3.0F * pulseSpeed / 100.0F);
         int rgb = overlay.color(seconds);
         int r = rgb >> 16 & 0xFF;
         int g = rgb >> 8 & 0xFF;
         int b = rgb & 0xFF;
         MatrixStack matrices = context.matrices();
         VertexConsumerProvider consumers = context.consumers();
         float baseWidth = MinecraftClient.getInstance().getWindow().getMinimumLineWidth();
         BlockOverlay.Style style = overlay.style.get();
         Camera view = MinecraftClient.getInstance().gameRenderer.getCamera();
         Vec3d look = Vec3d.fromPolar(view.getPitch(), view.getYaw());
         float width = baseWidth * (0.75F + 0.25F * overlay.width.get().intValue());
         if (style == BlockOverlay.Style.Target) {
            PrismOutline.render(consumers, matrices, outline, camera, rgb, Theme.accent(), 2.5 * overlay.width.get().intValue() / 3.0, pulseSpeed / 100.0);
            return false;
         }

         if (style == BlockOverlay.Style.Galaxy) {
            drawGalaxy(shape.getBoundingBoxes(), x, y, z, seconds, rgb);
         } else if (style == BlockOverlay.Style.Palm) {
            drawPalms(shape.getBoundingBoxes(), x, y, z, seconds, rgb);
         } else if (style == BlockOverlay.Style.Hologram) {
            drawFaces(shape.getBoundingBoxes(), x, y, z, seconds, rgb, HOLOGRAM_PIPELINE, "Sober hologram aura");
         } else if (style == BlockOverlay.Style.Opal) {
            drawFaces(shape.getBoundingBoxes(), x, y, z, seconds, rgb, OPAL_PIPELINE, "Sober opal aura");
         } else if (style == BlockOverlay.Style.Molten) {
            drawFaces(shape.getBoundingBoxes(), x, y, z, seconds, rgb, MOLTEN_PIPELINE, "Sober molten aura");
         } else if (overlay.fill.get() > 0) {
            int fillAlpha = Math.round(255 * overlay.fill.get() / 100.0F * pulse);
            VertexConsumer fill = consumers.getBuffer(RenderLayers.debugFilledBox());

            for (Box box : shape.getBoundingBoxes()) {
               drawBox(matrices, fill, box.expand(0.0025).offset(x, y, z), ColorHelper.getArgb(fillAlpha, r, g, b));
            }
         }

         VertexConsumer edge = consumers.getBuffer(Render3D.outlineLayer());
         int color = ColorHelper.getArgb(255, r, g, b);
         shape.forEachEdge((x1, y1, z1, x2, y2, z2) -> Render3D.edge(edge, x1 + x, y1 + y, z1 + z, x2 + x, y2 + y, z2 + z, look, width, color));
         return false;
      } else {
         return true;
      }
   }

   private static float[][] corners(Box box, double x, double y, double z) {
      Box b = box.expand(0.003).offset(x, y, z);
      float x0 = (float)b.minX;
      float y0 = (float)b.minY;
      float z0 = (float)b.minZ;
      float x1 = (float)b.maxX;
      float y1 = (float)b.maxY;
      float z1 = (float)b.maxZ;
      return new float[][]{{x0, y0, z0}, {x1, y0, z0}, {x1, y1, z0}, {x0, y1, z0}, {x0, y0, z1}, {x1, y0, z1}, {x1, y1, z1}, {x0, y1, z1}};
   }

   private static void drawGalaxy(List<Box> boxes, double x, double y, double z, float seconds, int rgb) {
      if (RenderSystem.getDevice().precompilePipeline(GALAXY_PIPELINE).isValid()) {
         int vertices = boxes.size() * 36;
         BufferAllocator bytes = BufferAllocator.fixedSized(vertices * VertexFormats.POSITION.getVertexSize());

         try {
            BufferBuilder builder = new BufferBuilder(bytes, DrawMode.TRIANGLES, VertexFormats.POSITION);

            for (Box box : boxes) {
               float[][] c = corners(box, x, y, z);

               for (int[] f : FACES) {
                  for (int i : new int[]{f[0], f[1], f[2], f[0], f[2], f[3]}) {
                     builder.vertex(c[i][0], c[i][1], c[i][2]);
                  }
               }
            }

            draw(builder, VertexFormats.POSITION, GALAXY_PIPELINE, "Sober galaxy aura", vertices, seconds, rgb, null);
         } catch (Throwable var24) {
            if (bytes != null) {
               try {
                  bytes.close();
               } catch (Throwable var23) {
                  var24.addSuppressed(var23);
               }
            }

            throw var24;
         }

         if (bytes != null) {
            bytes.close();
         }
      }
   }

   private static void drawPalms(List<Box> boxes, double x, double y, double z, float seconds, int rgb) {
      if (RenderSystem.getDevice().precompilePipeline(PALM_PIPELINE).isValid()) {
         GpuTextureView texture = MinecraftClient.getInstance().getTextureManager().getTexture(PALM_TEXTURE).getGlTextureView();
         int vertices = boxes.size() * 36;
         BufferAllocator bytes = BufferAllocator.fixedSized(vertices * VertexFormats.POSITION_TEXTURE.getVertexSize());

         try {
            BufferBuilder builder = new BufferBuilder(bytes, DrawMode.TRIANGLES, VertexFormats.POSITION_TEXTURE);

            for (Box box : boxes) {
               float[][] c = corners(box, x, y, z);

               for (int[] f : PALM_FACES) {
                  for (int k : new int[]{0, 1, 2, 0, 2, 3}) {
                     builder.vertex(c[f[k]][0], c[f[k]][1], c[f[k]][2]).texture(UV[k][0], UV[k][1]);
                  }
               }
            }

            draw(builder, VertexFormats.POSITION_TEXTURE, PALM_PIPELINE, "Sober palm aura", vertices, seconds, rgb, texture);
         } catch (Throwable var25) {
            if (bytes != null) {
               try {
                  bytes.close();
               } catch (Throwable var24) {
                  var25.addSuppressed(var24);
               }
            }

            throw var25;
         }

         if (bytes != null) {
            bytes.close();
         }
      }
   }

   private static RenderPipeline facePipeline(String name) {
      return RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
         .withLocation(Identifier.of("sober", "pipeline/aura_" + name))
         .withVertexShader(Identifier.of("sober", "core/aura_face"))
         .withFragmentShader(Identifier.of("sober", "core/aura_" + name))
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
         .build();
   }

   private static void drawFaces(List<Box> boxes, double x, double y, double z, float seconds, int rgb, RenderPipeline pipeline, String label) {
      if (!boxes.isEmpty() && RenderSystem.getDevice().precompilePipeline(pipeline).isValid()) {
         Box bounds = boxes.get(0);

         for (Box box : boxes) {
            bounds = bounds.union(box);
         }

         double[] low = new double[]{bounds.minX, bounds.minY, bounds.minZ};
         double[] size = new double[]{Math.max(1.0E-4, bounds.getLengthX()), Math.max(1.0E-4, bounds.getLengthY()), Math.max(1.0E-4, bounds.getLengthZ())};
         int vertices = boxes.size() * 36;
         BufferAllocator bytes = BufferAllocator.fixedSized(vertices * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());

         try {
            BufferBuilder builder = new BufferBuilder(bytes, DrawMode.TRIANGLES, VertexFormats.POSITION_TEXTURE_COLOR);

            for (Box box : boxes) {
               Box b = box.expand(0.003);
               double[] min = new double[]{b.minX, b.minY, b.minZ};
               double[] max = new double[]{b.maxX, b.maxY, b.maxZ};

               for (int face = 0; face < 6; face++) {
                  int axis = face < 2 ? 1 : (face < 4 ? 2 : 0);
                  int ua = axis == 0 ? 2 : 0;
                  int va = axis == 1 ? 2 : 1;
                  double[][] corner = new double[4][3];

                  for (int k = 0; k < 4; k++) {
                     corner[k][axis] = face % 2 == 1 ? max[axis] : min[axis];
                     corner[k][ua] = FACE_CORNERS[k][0] == 0 ? min[ua] : max[ua];
                     corner[k][va] = FACE_CORNERS[k][1] == 0 ? min[va] : max[va];
                  }

                  for (int k : new int[]{0, 1, 2, 0, 2, 3}) {
                     double[] p = corner[k];
                     builder.vertex((float)(p[0] + x), (float)(p[1] + y), (float)(p[2] + z))
                        .texture(FACE_CORNERS[k][0], FACE_CORNERS[k][1])
                        .color(unit((p[0] - low[0]) / size[0]), unit((p[1] - low[1]) / size[1]), unit((p[2] - low[2]) / size[2]), face * 51);
                  }
               }
            }

            draw(builder, VertexFormats.POSITION_TEXTURE_COLOR, pipeline, label, vertices, seconds, rgb, null);
         } catch (Throwable var33) {
            if (bytes != null) {
               try {
                  bytes.close();
               } catch (Throwable var32) {
                  var33.addSuppressed(var32);
               }
            }

            throw var33;
         }

         if (bytes != null) {
            bytes.close();
         }
      }
   }

   private static int unit(double value) {
      return (int)Math.round(Math.max(0.0, Math.min(1.0, value)) * 255.0);
   }

   public static void preview(Framebuffer target, Matrix4f view, BlockOverlay.Style style, float seconds, int rgb) {
      previewTarget = target;
      previewView = view;

      try {
         List<Box> boxes = List.of(new Box(-0.5, -0.5, -0.5, 0.5, 0.5, 0.5));
         switch (style) {
            case Galaxy:
               drawGalaxy(boxes, 0.0, 0.0, 0.0, seconds, rgb);
               break;
            case Palm:
               drawPalms(boxes, 0.0, 0.0, 0.0, seconds, rgb);
               break;
            case Hologram:
               drawFaces(boxes, 0.0, 0.0, 0.0, seconds, rgb, HOLOGRAM_PIPELINE, "Sober hologram preview");
               break;
            case Opal:
               drawFaces(boxes, 0.0, 0.0, 0.0, seconds, rgb, OPAL_PIPELINE, "Sober opal preview");
               break;
            case Molten:
               drawFaces(boxes, 0.0, 0.0, 0.0, seconds, rgb, MOLTEN_PIPELINE, "Sober molten preview");
         }
      } finally {
         previewTarget = null;
         previewView = null;
      }
   }

   private static void draw(
      BufferBuilder builder, VertexFormat format, RenderPipeline pipeline, String label, int vertices, float seconds, int rgb, @Nullable GpuTextureView texture
   ) {
      BuiltBuffer mesh = builder.end();

      try {
         GpuBuffer buffer = format.uploadImmediateVertexBuffer(mesh.getBuffer());
         GpuBufferSlice transforms = RenderSystem.getDynamicUniforms()
            .write(
               previewView != null ? previewView : RenderSystem.getModelViewMatrix(),
               new Vector4f(seconds, (rgb >> 16 & 0xFF) / 255.0F, (rgb >> 8 & 0xFF) / 255.0F, (rgb & 0xFF) / 255.0F),
               new Vector3f(),
               new Matrix4f()
            );
         Framebuffer target = previewTarget != null ? previewTarget : MinecraftClient.getInstance().getFramebuffer();
         RenderPass pass = RenderSystem.getDevice()
            .createCommandEncoder()
            .createRenderPass(() -> label, target.getColorAttachmentView(), OptionalInt.empty(), target.getDepthAttachmentView(), OptionalDouble.empty());

         try {
            pass.setPipeline(pipeline);
            RenderSystem.bindDefaultUniforms(pass);
            pass.setUniform("DynamicTransforms", transforms);
            if (texture != null) {
               pass.bindTexture("Sampler0", texture, RenderSystem.getSamplerCache().getRepeated(FilterMode.LINEAR));
            }

            pass.setVertexBuffer(0, buffer);
            pass.draw(0, vertices);
         } catch (Throwable var17) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var16) {
                  var17.addSuppressed(var16);
               }
            }

            throw var17;
         }

         if (pass != null) {
            pass.close();
         }
      } catch (Throwable var18) {
         if (mesh != null) {
            try {
               mesh.close();
            } catch (Throwable var15) {
               var18.addSuppressed(var15);
            }
         }

         throw var18;
      }

      if (mesh != null) {
         mesh.close();
      }
   }

   private static void drawBox(MatrixStack matrices, VertexConsumer consumer, Box box, int color) {
      Entry entry = matrices.peek();
      float x0 = (float)box.minX;
      float y0 = (float)box.minY;
      float z0 = (float)box.minZ;
      float x1 = (float)box.maxX;
      float y1 = (float)box.maxY;
      float z1 = (float)box.maxZ;
      quad(entry, consumer, color, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1);
      quad(entry, consumer, color, x0, y1, z0, x0, y1, z1, x1, y1, z1, x1, y1, z0);
      quad(entry, consumer, color, x0, y0, z0, x0, y1, z0, x1, y1, z0, x1, y0, z0);
      quad(entry, consumer, color, x0, y0, z1, x1, y0, z1, x1, y1, z1, x0, y1, z1);
      quad(entry, consumer, color, x0, y0, z0, x0, y0, z1, x0, y1, z1, x0, y1, z0);
      quad(entry, consumer, color, x1, y0, z0, x1, y1, z0, x1, y1, z1, x1, y0, z1);
   }

   private static void quad(
      Entry entry,
      VertexConsumer consumer,
      int color,
      float ax,
      float ay,
      float az,
      float bx,
      float by,
      float bz,
      float cx,
      float cy,
      float cz,
      float dx,
      float dy,
      float dz
   ) {
      consumer.vertex(entry, ax, ay, az).color(color);
      consumer.vertex(entry, bx, by, bz).color(color);
      consumer.vertex(entry, cx, cy, cz).color(color);
      consumer.vertex(entry, dx, dy, dz).color(color);
   }

   public static int hsvToRgb(float h, float s, float v) {
      float r = channel(5, h, s, v);
      float g = channel(3, h, s, v);
      float b = channel(1, h, s, v);
      return Math.round(r * 255.0F) << 16 | Math.round(g * 255.0F) << 8 | Math.round(b * 255.0F);
   }

   private static float channel(int n, float h, float s, float v) {
      float k = (n + h * 6.0F) % 6.0F;
      return v - v * s * Math.max(0.0F, Math.min(Math.min(k, 4.0F - k), 1.0F));
   }
}
