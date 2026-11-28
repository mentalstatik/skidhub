package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;

public final class HealthFocusCapture {
  private static final Identifier hpfocusSceneIdentifier =
      Identifier.of("waterclient", "hpfocus_scene");
  private static final Identifier pipelinePostHpfocusCopyIdentifier =
      Identifier.of("waterclient", "pipeline/post/hpfocus/copy");
  private static final Identifier postHpfocusCopyIdentifier =
      Identifier.of("waterclient", "post/hpfocus/copy");
  private static RenderPipeline pipeline;
  private static GpuTexture gpuTexture;
  private static GpuTextureView gpuTextureView;
  private static SimpleFramebuffer simpleFramebuffer;
  private static int width;
  private static int height;
  private static boolean enabled;
  private static boolean primaryEnabled;
  private static boolean secondaryEnabled;

  private HealthFocusCapture() {}

  private static boolean canBuilder() {
    if (pipeline != null) {
      return true;
    }
    try {
      RenderPipeline pipeline2 =
          RenderPipeline.builder()
              .withLocation(pipelinePostHpfocusCopyIdentifier)
              .withVertexShader(postHpfocusCopyIdentifier)
              .withFragmentShader(postHpfocusCopyIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("Sampler0")
              .withoutBlend()
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      pipeline = RenderPipelines.register(pipeline2);
      return true;
    } catch (Throwable failure) {
      secondaryEnabled = true;
      Object value = null;
      pipeline = (RenderPipeline) value;
      ClientLog.logger.error("[HPFocus] failed to initialise copy pipeline", failure);
      return false;
    }
  }

  public static void resetEnabled() {
    if (!secondaryEnabled) {
      enabled = true;
    }
  }

  public static boolean matchesState() {
    return primaryEnabled && !secondaryEnabled;
  }

  public static void captureIfRequested() {
    if (enabled) {
      enabled = false;
      if (!secondaryEnabled) {
        MinecraftClient instance = MinecraftClient.getInstance();
        Framebuffer framebuffer = instance.getFramebuffer();
        if (framebuffer != null && framebuffer.getColorAttachment() != null) {
          int textureWidth = framebuffer.textureWidth;
          int textureHeight = framebuffer.textureHeight;
          if (textureWidth > 0 && textureHeight > 0 && canBuilder()) {
            try {
              ensureResources(textureWidth, textureHeight);
              CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
              commandEncoder.copyTextureToTexture(
                  framebuffer.getColorAttachment(),
                  gpuTexture,
                  0,
                  0,
                  0,
                  0,
                  0,
                  textureWidth,
                  textureHeight);
              try (RenderPass renderPass =
                  commandEncoder.createRenderPass(
                      () -> "waterclient:hpfocus_copy",
                      simpleFramebuffer.getColorAttachmentView(),
                      OptionalInt.empty())) {
                renderPass.setPipeline(pipeline);
                renderPass.bindTexture(
                    "Sampler0", gpuTextureView, GuiSamplers.getDeviceForGpuSampler());
                renderPass.draw(0, 6);
              }
              primaryEnabled = true;
            } catch (Throwable failure) {
              secondaryEnabled = true;
              primaryEnabled = false;
              resetGpuTextureView();
              ClientLog.logger.error("[HPFocus] scene capture failed, disabling", failure);
            }
          }
        }
      }
    }
  }

  private static void ensureResources(int width2, int height2) {
    if (gpuTexture == null || simpleFramebuffer == null || width2 != width || height2 != height) {
      resetGpuTextureView();
      gpuTexture =
          RenderSystem.getDevice()
              .createTexture(
                  () -> "waterclient:hpfocus_scene_copy",
                  5,
                  TextureFormat.RGBA8,
                  width2,
                  height2,
                  1,
                  1);
      gpuTextureView = RenderSystem.getDevice().createTextureView(gpuTexture);
      simpleFramebuffer =
          new SimpleFramebuffer("waterclient:hpfocus_scene", width2, height2, false);
      MinecraftClient.getInstance()
          .getTextureManager()
          .registerTexture(
              hpfocusSceneIdentifier,
              new HealthFocusCapture.CapturedTexture(
                  simpleFramebuffer.getColorAttachment(),
                  simpleFramebuffer.getColorAttachmentView()));
      width = width2;
      height = height2;
    }
  }

  private static void resetGpuTextureView() {
    if (gpuTextureView != null) {
      gpuTextureView.close();
      Object value = null;
      gpuTextureView = (GpuTextureView) value;
    }
    if (gpuTexture != null) {
      gpuTexture.close();
      Object value2 = null;
      gpuTexture = (GpuTexture) value2;
    }
    if (simpleFramebuffer != null) {
      simpleFramebuffer.delete();
      Object value3 = null;
      simpleFramebuffer = (SimpleFramebuffer) value3;
    }
    width = -1;
    height = -1;
  }

  public static final class CapturedTexture extends AbstractTexture {
    private final GpuTexture glTexture;
    private final GpuTextureView glTextureView;

    public CapturedTexture(GpuTexture glTexture2, GpuTextureView glTextureView2) {
      this.glTexture = glTexture2;
      this.glTextureView = glTextureView2;
    }

    @Override
    public GpuTextureView getGlTextureView() {
      return this.glTextureView;
    }

    @Override
    public GpuTexture getGlTexture() {
      return this.glTexture;
    }
  }
}
