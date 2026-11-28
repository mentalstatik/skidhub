package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import water.client.legacy.module.AmbienceModule;

public final class WorldFinishRenderer {
  private static RenderPipeline worldFinishRenderPipeline;
  private static SimpleFramebuffer simpleFramebuffer;
  private static SimpleFramebuffer primarySimpleFramebuffer;
  private static GpuBuffer buffer;
  private static boolean enabled;
  private static ClientWorld clientWorld;

  public static void resetEnabled() {
    enabled = false;
  }

  private WorldFinishRenderer() {}

  public static void capture(
      AmbienceModule ambienceModule, Camera camera, Matrix4f right, Matrix4f mat) {
    Immediate2D.ensureInitialized();
    enabled = false;
    if (ambienceModule != null && ambienceModule.isEnabledForWetWorldSetting()) {
      Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
      if (framebuffer != null
          && framebuffer.getColorAttachment() != null
          && framebuffer.getDepthAttachment() != null) {
        if (worldFinishRenderPipeline == null) {
          worldFinishRenderPipeline =
              RenderPipeline.builder()
                  .withLocation(Identifier.of("water", "world_finish"))
                  .withVertexShader(Identifier.of("waterclient", "world_finish"))
                  .withFragmentShader(Identifier.of("waterclient", "world_finish"))
                  .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
                  .withUniform("Finish", UniformType.UNIFORM_BUFFER)
                  .withSampler("Scene")
                  .withSampler("Depth")
                  .withSampler("CurrentDepth")
                  .withSampler("CurrentScene")
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withCull(false)
                  .build();
        }
        if (buffer == null) {
          buffer = RenderSystem.getDevice().createBuffer(() -> "Water world finish", 136, 192L);
        }
        if (simpleFramebuffer == null
            || simpleFramebuffer.textureWidth != framebuffer.textureWidth
            || simpleFramebuffer.textureHeight != framebuffer.textureHeight) {
          if (simpleFramebuffer != null) {
            simpleFramebuffer.delete();
          }
          if (primarySimpleFramebuffer != null) {
            primarySimpleFramebuffer.delete();
          }
          primarySimpleFramebuffer =
              new SimpleFramebuffer(
                  "Water foreground scene",
                  framebuffer.textureWidth,
                  framebuffer.textureHeight,
                  false);
          simpleFramebuffer =
              new SimpleFramebuffer(
                  "Water wet world scene",
                  framebuffer.textureWidth,
                  framebuffer.textureHeight,
                  true);
        }
        Matrix4f mat2 = new Matrix4f(mat).mul(right);
        if (Float.isFinite(mat2.determinant()) && !(Math.abs(mat2.determinant()) < 1.0E-8F)) {
          CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
          commandEncoder.copyTextureToTexture(
              framebuffer.getColorAttachment(),
              simpleFramebuffer.getColorAttachment(),
              0,
              0,
              0,
              0,
              0,
              framebuffer.textureWidth,
              framebuffer.textureHeight);
          commandEncoder.copyTextureToTexture(
              framebuffer.getDepthAttachment(),
              simpleFramebuffer.getDepthAttachment(),
              0,
              0,
              0,
              0,
              0,
              framebuffer.textureWidth,
              framebuffer.textureHeight);
          try (MemoryStack memoryStack = MemoryStack.stackPush()) {
            ByteBuffer buffer2 = memoryStack.calloc(192);
            mat2.get(0, buffer2);
            new Matrix4f(mat2).invert().get(64, buffer2);
            Vec3d cameraPos = camera.getCameraPos();
            buffer2
                .putFloat(128, (float) (cameraPos.x % 4096.0))
                .putFloat(132, (float) (cameraPos.y % 4096.0))
                .putFloat(136, (float) (cameraPos.z % 4096.0))
                .putFloat(140, (float) (System.nanoTime() % 600000000000L) / 1.0E9F);
            buffer2
                .putFloat(144, ambienceModule.getFloatForWetWorldSetting())
                .putFloat(148, ambienceModule.getFloatForPuddleCoverageSetting())
                .putFloat(152, ambienceModule.getFloatForClaritySetting())
                .putFloat(156, ambienceModule.getFloatForSoftBloomSetting());
            buffer2
                .putFloat(160, ambienceModule.getFloatForWorldReflectionsSetting())
                .putFloat(164, 1.0F / framebuffer.textureWidth)
                .putFloat(168, 1.0F / framebuffer.textureHeight)
                .putFloat(172, ambienceModule.getFloat());
            buffer2
                .putFloat(176, ambienceModule.getFloatForCleanLookSetting())
                .putFloat(180, ambienceModule.getFloatForWarmthSetting())
                .putFloat(184, ambienceModule.getFloatForShadowLiftSetting())
                .putFloat(188, ambienceModule.getFloatForExposureSetting());
            commandEncoder.writeToBuffer(buffer.slice(), buffer2);
          }
          clientWorld = MinecraftClient.getInstance().world;
          enabled = true;
          composite();
        }
      }
    } else {
      resetEnabledForSimpleFramebuffer();
    }
  }

  public static void composite() {
    Immediate2D.ensureInitialized();
    if (enabled) {
      enabled = false;
      MinecraftClient instance = MinecraftClient.getInstance();
      AmbienceModule instance2 = AmbienceModule.isInstance();
      if (instance.world == clientWorld
          && instance2 != null
          && instance2.isEnabledForWetWorldSetting()) {
        Framebuffer framebuffer = instance.getFramebuffer();
        if (simpleFramebuffer != null
            && framebuffer.getDepthAttachmentView() != null
            && simpleFramebuffer.textureWidth == framebuffer.textureWidth
            && simpleFramebuffer.textureHeight == framebuffer.textureHeight) {
          CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
          commandEncoder.copyTextureToTexture(
              framebuffer.getColorAttachment(),
              primarySimpleFramebuffer.getColorAttachment(),
              0,
              0,
              0,
              0,
              0,
              framebuffer.textureWidth,
              framebuffer.textureHeight);
          try (RenderPass renderPass =
              commandEncoder.createRenderPass(
                  () -> "Water wet world and clean look",
                  framebuffer.getColorAttachmentView(),
                  OptionalInt.empty())) {
            renderPass.setPipeline(worldFinishRenderPipeline);
            renderPass.setUniform("Finish", buffer);
            renderPass.bindTexture(
                "Scene",
                simpleFramebuffer.getColorAttachmentView(),
                RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
            renderPass.bindTexture(
                "Depth",
                simpleFramebuffer.getDepthAttachmentView(),
                RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
            renderPass.bindTexture(
                "CurrentDepth",
                framebuffer.getDepthAttachmentView(),
                RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
            renderPass.bindTexture(
                "CurrentScene",
                primarySimpleFramebuffer.getColorAttachmentView(),
                RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
            renderPass.draw(0, 3);
          }
        }
      }
    }
  }

  public static void resetEnabledForSimpleFramebuffer() {
    enabled = false;
    Immediate2D.ensureInitialized();
    clientWorld = null;
    if (simpleFramebuffer != null) {
      simpleFramebuffer.delete();
      simpleFramebuffer = null;
    }
    if (buffer != null) {
      buffer.close();
      buffer = null;
    }
    if (primarySimpleFramebuffer != null) {
      primarySimpleFramebuffer.delete();
      primarySimpleFramebuffer = null;
    }
  }
}
