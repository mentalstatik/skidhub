package dev.sober.sky;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.sober.SoberClient;
import dev.sober.mixin.GameRendererAccessor;
import dev.sober.modules.FpsBooster;
import java.util.EnumMap;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

public final class SkyRenderer {
   private static final float TIME_WRAP = 7200.0F;
   private static final int CUBE_VERTICES = 36;
   private static final Map<SkyType, RenderPipeline> PIPELINES = new EnumMap<>(SkyType.class);
   private static final Map<SkyType, Boolean> REPORTED_INVALID = new EnumMap<>(SkyType.class);
   private static final long REFRESH_NANOS = 33333333L;
   private static final RenderPipeline UPSCALE = RenderPipeline.builder(new Snippet[0])
      .withLocation(Identifier.of("sober", "pipeline/sky_upscale"))
      .withVertexShader("core/screenquad")
      .withFragmentShader("core/blit_screen")
      .withSampler("InSampler")
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
      .build();
   private static @Nullable GpuBuffer cube;
   private static float time = 20.0F;
   private static long lastNanos = -1L;
   private static boolean drawnThisFrame;
   private static @Nullable SimpleFramebuffer lowRes;
   private static final Matrix4f lastView = new Matrix4f();
   private static float lastFov = -1.0F;
   private static double lastX;
   private static double lastY;
   private static double lastZ;
   private static long lastDrawn;
   private static @Nullable SkyType lastType;

   private SkyRenderer() {
   }

   private static RenderPipeline pipeline(SkyType type) {
      return PIPELINES.computeIfAbsent(
         type,
         t -> {
            Builder builder = RenderPipeline.builder(new Snippet[]{RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET})
               .withLocation(Identifier.of("sober", "pipeline/sky_" + t.id()))
               .withVertexShader(Identifier.of("sober", "core/sky"))
               .withFragmentShader(Identifier.of("sober", "core/sky_" + t.id()))
               .withDepthWrite(false)
               .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
               .withCull(false)
               .withVertexFormat(VertexFormats.POSITION, DrawMode.TRIANGLES);
            if (t.texture() != null) {
               builder.withSampler("Sampler0");
            }

            return builder.build();
         }
      );
   }

   public static boolean isCustomSkySelected() {
      ClientWorld world = MinecraftClient.getInstance().world;
      return SkySettings.sky.isCustom() && world != null && world.getRegistryKey() == World.OVERWORLD;
   }

   public static boolean drewThisFrame() {
      return drawnThisFrame;
   }

   public static float @Nullable [] fogColor() {
      if (SkySettings.matchFog && isCustomSkySelected()) {
         float[] fog = SkySettings.sky.fogColor();
         if (fog == null) {
            return null;
         }

         float brightness = SkySettings.brightness / 100.0F;
         return new float[]{Math.min(fog[0] * brightness, 1.0F), Math.min(fog[1] * brightness, 1.0F), Math.min(fog[2] * brightness, 1.0F)};
      } else {
         return null;
      }
   }

   public static boolean renderSky() {
      drawnThisFrame = false;
      if (FpsBooster.lowEnd()) {
         return false;
      }

      advanceClock();
      SkyType type = SkySettings.sky;
      if (!type.isCustom()) {
         return false;
      }

      RenderPipeline pipeline = pipeline(type);
      if (!RenderSystem.getDevice().precompilePipeline(pipeline).isValid()) {
         if (REPORTED_INVALID.put(type, Boolean.TRUE) == null) {
            SoberClient.LOG.error("Sky shader '{}' failed to compile, falling back to the vanilla sky", type.id());
         }

         return false;
      } else {
         Framebuffer target = MinecraftClient.getInstance().getFramebuffer();
         GpuTextureView texture = null;
         if (type.texture() != null) {
            try {
               texture = MinecraftClient.getInstance().getTextureManager().getTexture(type.texture()).getGlTextureView();
            } catch (RuntimeException e) {
               if (REPORTED_INVALID.put(type, Boolean.TRUE) == null) {
                  SoberClient.LOG.error("Sky texture '{}' could not be loaded", type.texture(), e);
               }

               return false;
            }

            if (texture == null) {
               return false;
            }
         }

         int quality = SkySettings.quality;
         if (quality < 100 && RenderSystem.getDevice().precompilePipeline(UPSCALE).isValid()) {
            int width = Math.max(1, target.textureWidth * quality / 100);
            int height = Math.max(1, target.textureHeight * quality / 100);
            boolean resized = lowRes == null || lowRes.textureWidth != width || lowRes.textureHeight != height;
            if (lowRes == null) {
               lowRes = new SimpleFramebuffer("Sober sky", width, height, false);
            } else if (resized) {
               lowRes.resize(width, height);
            }

            long now = Util.getMeasuringTimeNano();
            boolean steady = steady();
            if (resized || type != lastType || !steady || now - lastDrawn >= 33333333L) {
               draw(pipeline, texture, lowRes.getColorAttachmentView(), null);
               lastDrawn = now;
               lastType = type;
            }

            RenderPass pass = RenderSystem.getDevice()
               .createCommandEncoder()
               .createRenderPass(() -> "Sober sky upscale", target.getColorAttachmentView(), OptionalInt.empty());

            try {
               pass.setPipeline(UPSCALE);
               RenderSystem.bindDefaultUniforms(pass);
               pass.bindTexture(
                  "InSampler",
                  lowRes.getColorAttachmentView(),
                  RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false)
               );
               pass.draw(0, 3);
            } catch (Throwable var15) {
               if (pass != null) {
                  try {
                     pass.close();
                  } catch (Throwable var14) {
                     var15.addSuppressed(var14);
                  }
               }

               throw var15;
            }

            if (pass != null) {
               pass.close();
            }
         } else {
            draw(pipeline, texture, target.getColorAttachmentView(), target.getDepthAttachmentView());
         }

         drawnThisFrame = true;
         return true;
      }
   }

   private static void draw(RenderPipeline pipeline, @Nullable GpuTextureView texture, GpuTextureView color, @Nullable GpuTextureView depth) {
      int tint = SkySettings.auroraColor;
      GpuBufferSlice transforms = RenderSystem.getDynamicUniforms()
         .write(
            RenderSystem.getModelViewMatrix(),
            new Vector4f(time, SkySettings.brightness / 100.0F, SkySettings.auroraPalette, 0.0F),
            new Vector3f((tint >> 16 & 0xFF) / 255.0F, (tint >> 8 & 0xFF) / 255.0F, (tint & 0xFF) / 255.0F),
            new Matrix4f()
         );
      CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
      RenderPass pass = depth == null
         ? encoder.createRenderPass(() -> "Sober sky", color, OptionalInt.empty())
         : encoder.createRenderPass(() -> "Sober sky", color, OptionalInt.empty(), depth, OptionalDouble.empty());

      try {
         pass.setPipeline(pipeline);
         RenderSystem.bindDefaultUniforms(pass);
         pass.setUniform("DynamicTransforms", transforms);
         if (texture != null) {
            pass.bindTexture("Sampler0", texture, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
         }

         pass.setVertexBuffer(0, cube());
         pass.draw(0, 36);
      } catch (Throwable var11) {
         if (pass != null) {
            try {
               pass.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (pass != null) {
         pass.close();
      }
   }

   private static boolean steady() {
      MinecraftClient mc = MinecraftClient.getInstance();
      Camera camera = mc.gameRenderer.getCamera();
      float tickProgress = mc.getRenderTickCounter().getTickProgress(true);
      float fov = ((GameRendererAccessor)mc.gameRenderer).sober$getFov(camera, tickProgress, true);
      Vec3d pos = camera.getCameraPos();
      Matrix4f view = RenderSystem.getModelViewMatrix();
      ClientPlayerEntity player = mc.player;
      boolean calm = player == null
         || player.hurtTime <= 0
            && player.nauseaIntensity <= 0.0F
            && !player.hasStatusEffect(StatusEffects.NAUSEA)
            && (!(Boolean)mc.options.getBobView().getValue() || !(player.getState().lerpMovement(tickProgress) > 1.0E-4F));
      boolean same = calm && fov == lastFov && view.equals(lastView, 1.0E-6F) && pos.x == lastX && pos.y == lastY && pos.z == lastZ;
      lastFov = fov;
      lastView.set(view);
      lastX = pos.x;
      lastY = pos.y;
      lastZ = pos.z;
      return same;
   }

   public static boolean renderPreview(SkyType type, GpuTextureView target, Matrix4f view, float seconds, float brightness, int palette, int color) {
      if (type != null && type.isCustom()) {
         RenderPipeline pipeline = pipeline(type);
         if (!RenderSystem.getDevice().precompilePipeline(pipeline).isValid()) {
            return false;
         }

         GpuTextureView texture = null;
         if (type.texture() != null) {
            texture = MinecraftClient.getInstance().getTextureManager().getTexture(type.texture()).getGlTextureView();
            if (texture == null) {
               return false;
            }
         }

         GpuBufferSlice transforms = RenderSystem.getDynamicUniforms()
            .write(
               view,
               new Vector4f(seconds, brightness, palette, 0.0F),
               new Vector3f((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F),
               new Matrix4f()
            );
         RenderPass pass = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> "Sober sky preview", target, OptionalInt.of(-16777216));

         try {
            pass.setPipeline(pipeline);
            RenderSystem.bindDefaultUniforms(pass);
            pass.setUniform("DynamicTransforms", transforms);
            if (texture != null) {
               pass.bindTexture("Sampler0", texture, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            }

            pass.setVertexBuffer(0, cube());
            pass.draw(0, 36);
         } catch (Throwable var14) {
            if (pass != null) {
               try {
                  pass.close();
               } catch (Throwable var13) {
                  var14.addSuppressed(var13);
               }
            }

            throw var14;
         }

         if (pass != null) {
            pass.close();
         }

         return true;
      } else {
         return false;
      }
   }

   private static void advanceClock() {
      long now = Util.getMeasuringTimeNano();
      if (lastNanos >= 0L) {
         float dt = Math.min((float)(now - lastNanos) / 1.0E9F, 0.25F);
         time = (time + dt * SkySettings.speed / 100.0F) % 7200.0F;
      }

      lastNanos = now;
   }

   private static GpuBuffer cube() {
      if (cube == null || cube.isClosed()) {
         float s = 10.0F;
         float[][] corners = new float[][]{{-s, -s, -s}, {s, -s, -s}, {s, s, -s}, {-s, s, -s}, {-s, -s, s}, {s, -s, s}, {s, s, s}, {-s, s, s}};
         int[][] faces = new int[][]{{0, 1, 2, 3}, {5, 4, 7, 6}, {4, 0, 3, 7}, {1, 5, 6, 2}, {3, 2, 6, 7}, {4, 5, 1, 0}};
         BufferAllocator bytes = BufferAllocator.fixedSized(36 * VertexFormats.POSITION.getVertexSize());

         try {
            BufferBuilder builder = new BufferBuilder(bytes, DrawMode.TRIANGLES, VertexFormats.POSITION);

            for (int[] face : faces) {
               for (int index : new int[]{face[0], face[1], face[2], face[0], face[2], face[3]}) {
                  float[] c = corners[index];
                  builder.vertex(c[0], c[1], c[2]);
               }
            }

            BuiltBuffer mesh = builder.end();

            try {
               cube = RenderSystem.getDevice().createBuffer(() -> "Sober sky cube", 32, mesh.getBuffer());
            } catch (Throwable var16) {
               if (mesh != null) {
                  try {
                     mesh.close();
                  } catch (Throwable var15) {
                     var16.addSuppressed(var15);
                  }
               }

               throw var16;
            }

            if (mesh != null) {
               mesh.close();
            }
         } catch (Throwable var17) {
            if (bytes != null) {
               try {
                  bytes.close();
               } catch (Throwable var14) {
                  var17.addSuppressed(var14);
               }
            }

            throw var17;
         }

         if (bytes != null) {
            bytes.close();
         }
      }

      return cube;
   }
}
