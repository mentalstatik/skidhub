package dev.sober.sky;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.sober.SoberClient;
import dev.sober.modules.CustomGlint;
import dev.sober.modules.FpsBooster;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.jspecify.annotations.Nullable;

public final class ItemAuraRenderer {
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(Identifier.of("sober", "pipeline/item_aura"))
      .withVertexShader("core/screenquad")
      .withFragmentShader(Identifier.of("sober", "core/item_aura"))
      .withSampler("InSampler")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
      .build();
   private static final RenderPipeline COMPOSITE = RenderPipeline.builder(new Snippet[0])
      .withLocation(Identifier.of("sober", "pipeline/item_aura_composite"))
      .withVertexShader("core/screenquad")
      .withFragmentShader("core/blit_screen")
      .withSampler("InSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withColorWrite(true, false)
      .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
      .build();
   private static boolean handSubmitted;
   private static boolean reportedInvalid;
   private static @Nullable SimpleFramebuffer half;

   private ItemAuraRenderer() {
   }

   private static boolean shouldRender(@Nullable ClientPlayerEntity player) {
      return SoberClient.MODULES.get(CustomGlint.class).itemAura.get()
         && player != null
         && (!player.getMainHandStack().isEmpty() || !player.getOffHandStack().isEmpty());
   }

   public static void onHandSubmitted(@Nullable ClientPlayerEntity player) {
      handSubmitted = !FpsBooster.lowEnd() && shouldRender(player);
   }

   public static void afterFeatures() {
      if (handSubmitted) {
         handSubmitted = false;
         MinecraftClient mc = MinecraftClient.getInstance();
         mc.getBufferBuilders().getEntityVertexConsumers().draw();
         if (RenderSystem.getDevice().precompilePipeline(PIPELINE).isValid() && RenderSystem.getDevice().precompilePipeline(COMPOSITE).isValid()) {
            Framebuffer main = mc.getFramebuffer();
            if (main.getDepthAttachmentView() != null) {
               float seconds = (float)(Util.getMeasuringTimeMs() % 3600000L) / 1000.0F;
               CustomGlint glint = SoberClient.MODULES.get(CustomGlint.class);
               int rgb = glint.itemAuraColor(seconds);
               float scale = Math.max(1.0F, main.textureHeight / 540.0F);
               GpuBufferSlice transforms = RenderSystem.getDynamicUniforms()
                  .write(
                     new Matrix4f(),
                     new Vector4f((rgb >> 16 & 0xFF) / 255.0F, (rgb >> 8 & 0xFF) / 255.0F, (rgb & 0xFF) / 255.0F, 1.0F),
                     new Vector3f(glint.itemWidth.get().intValue() * scale, glint.itemGlow.get().intValue() * 2.0F * scale, seconds),
                     new Matrix4f()
                  );
               int width = Math.max(1, main.textureWidth / 2);
               int height = Math.max(1, main.textureHeight / 2);
               if (half == null) {
                  half = new SimpleFramebuffer("Sober item aura", width, height, false);
               } else if (half.textureWidth != width || half.textureHeight != height) {
                  half.resize(width, height);
               }

               CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
               RenderPass pass = encoder.createRenderPass(() -> "Sober item aura", half.getColorAttachmentView(), OptionalInt.of(0));

               try {
                  pass.setPipeline(PIPELINE);
                  RenderSystem.bindDefaultUniforms(pass);
                  pass.setUniform("DynamicTransforms", transforms);
                  pass.bindTexture("InSampler", main.getDepthAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                  pass.draw(0, 3);
               } catch (Throwable var16) {
                  if (pass != null) {
                     try {
                        pass.close();
                     } catch (Throwable var14) {
                        var16.addSuppressed(var14);
                     }
                  }

                  throw var16;
               }

               if (pass != null) {
                  pass.close();
               }

               pass = encoder.createRenderPass(() -> "Sober item aura composite", main.getColorAttachmentView(), OptionalInt.empty());

               try {
                  pass.setPipeline(COMPOSITE);
                  RenderSystem.bindDefaultUniforms(pass);
                  pass.bindTexture(
                     "InSampler",
                     half.getColorAttachmentView(),
                     RenderSystem.getSamplerCache().get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, false)
                  );
                  pass.draw(0, 3);
               } catch (Throwable var15) {
                  if (pass != null) {
                     try {
                        pass.close();
                     } catch (Throwable var13) {
                        var15.addSuppressed(var13);
                     }
                  }

                  throw var15;
               }

               if (pass != null) {
                  pass.close();
               }
            }
         } else {
            if (!reportedInvalid) {
               reportedInvalid = true;
               SoberClient.LOG.error("Item aura shader failed to compile, item aura disabled");
            }
         }
      }
   }
}
