package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.ColoredQuadGuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;
import water.client.module.features.WaterModule;

public final class SharedGuiCompositor {
  private static final Identifier pipelinePostGuilayerblurGaussianIdentifier;
  private static final Identifier pipelinePostGuilayerblurCompositeIdentifier;
  private static final Identifier pipelinePostGuilayerblurCompositeWorldIdentifier;
  private static final Identifier pipelinePostGuilayerblurWorldBackdropIdentifier;
  private static final Identifier pipelinePostGuilayerblurWorldBackdropSlotsIdentifier;
  private static final Identifier pipelinePostGuilayerblurSlotBlitIdentifier;
  private static final Identifier postGuilayerblurSlotBlitIdentifier;
  private static final Identifier postGuilayerblurFullscreenIdentifier;
  private static final Identifier pipelinePostGuilayerblurShardIdentifier;
  private static final Identifier postGuilayerblurShardIdentifier;
  private static final Identifier pipelinePostGuilayerblurShardOccludedIdentifier;
  private static final Identifier postGuilayerblurShardOccludedIdentifier;
  private static final Identifier postGuilayerblurWorldQuadIdentifier;
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("Color", VertexFormatElement.COLOR)
          .build();
  private static final Identifier postGuilayerblurWorldBackdropIdentifier;
  private static final Identifier postGuilayerblurWorldBackdropSlotsIdentifier;
  private static final Identifier postGuilayerblurGaussianIdentifier;
  private static final Identifier postGuilayerblurCompositeIdentifier;
  private static final Identifier postGuilayerblurCompositeWorldOccludedIdentifier;
  private static final Identifier pipelinePostGuilayerblurCompositeWorldOccludedIdentifier;
  private static final RenderPipeline pipelinePostGuilayerblurPanelBoundaryRenderPipeline;
  private static final ColoredQuadGuiElementRenderState state;
  private static final RenderPipeline pipelinePostGuilayerblurPopupBoundaryRenderPipeline;
  private static final ColoredQuadGuiElementRenderState stateColoredQuadGuiElementRenderState;
  private static final RenderPipeline pipelinePostGuilayerblurRemoteBeginRenderPipeline;
  private static final ColoredQuadGuiElementRenderState primaryState;
  private static final RenderPipeline pipelinePostGuilayerblurRemoteEndRenderPipeline;
  private static final ColoredQuadGuiElementRenderState secondaryState;
  private static final RenderPipeline remoteCardBeginRenderPipeline;
  private static final ColoredQuadGuiElementRenderState tertiaryState;
  private static final RenderPipeline remoteCardEndRenderPipeline;
  private static final ColoredQuadGuiElementRenderState quaternaryState;
  private static RenderPipeline uInputRenderPipeline;
  private static RenderPipeline uGuiRenderPipeline;
  private static RenderPipeline primaryUGuiRenderPipeline;
  private static RenderPipeline guiWorldVisibleRenderPipeline;
  private static RenderPipeline secondaryUGuiRenderPipeline;
  private static RenderPipeline tertiaryUGuiRenderPipeline;
  private static RenderPipeline quaternaryUGuiRenderPipeline;
  private static RenderPipeline quinaryUGuiRenderPipeline;
  private static RenderPipeline senaryUGuiRenderPipeline;
  private static RenderPipeline septenaryUGuiRenderPipeline;
  private static GpuBuffer buffer;
  private static GpuBuffer bufferGpuBuffer;
  private static GpuBuffer primaryBuffer;
  private static GpuBuffer secondaryBuffer;
  private static GpuBuffer tertiaryBuffer;
  private static GpuBuffer quaternaryBuffer;
  private static ByteBuffer source;
  private static final Matrix4f MATRIX4_F = new Matrix4f();
  private static SimpleFramebuffer worldSnapshotWithPanelsSimpleFramebuffer;
  private static SimpleFramebuffer primaryWorldSnapshotWithPanels;
  private static SimpleFramebuffer secondaryWorldSnapshotWithPanels;
  private static int width = -1;
  private static int height = -1;
  private static SimpleFramebuffer worldSnapshotWithPanels;
  private static boolean enabled;
  private static boolean primaryEnabled;
  private static boolean secondaryEnabled;
  private static SimpleFramebuffer tertiaryWorldSnapshotWithPanels;
  private static boolean tertiaryEnabled;
  private static boolean quaternaryEnabled;
  private static GpuTexture gpuTexture;
  private static GpuTextureView gpuTextureView;
  private static boolean quinaryEnabled;
  private static boolean senaryEnabled;
  private static GpuTexture primaryGpuTexture;
  private static GpuTextureView primaryGpuTextureView;
  private static boolean septenaryEnabled;
  private static boolean octonaryEnabled;
  private static GpuTexture secondaryGpuTexture;
  private static GpuTextureView secondaryGpuTextureView;
  private static boolean nonaryEnabled;

  private SharedGuiCompositor() {}

  public static void computeSimpleFramebuffer() {
    enabled = false;
    computeSimpleFramebufferAndResetQuinaryEnabled();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  private static SimpleFramebuffer computeSimpleFramebuffer(
      SimpleFramebuffer worldSnapshotWithPanels2) {
    if (worldSnapshotWithPanels2 != null) {
      worldSnapshotWithPanels2.delete();
    }
    return null;
  }

  public static boolean matchesState() {
    return !secondaryEnabled;
  }

  private static float max(float floatValue) {
    return Math.max(0.0F, Math.min(1.0F, floatValue));
  }

  private static boolean drawShards(
      CommandEncoder commandEncoder,
      GpuTextureView gpuTextureView2,
      float floatValue,
      float floatValue2,
      boolean flag) {
    if (quaternaryUGuiRenderPipeline != null
        && quaternaryBuffer != null
        && source != null
        && primaryWorldSnapshotWithPanels != null) {
      ByteBuffer byteBuffer = source;
      int clear = GuiShatterEffect.getClear(byteBuffer, floatValue, floatValue2, flag);
      if (clear > 0 && source.remaining() > 0) {
        commandEncoder.writeToBuffer(quaternaryBuffer.slice(0L, source.remaining()), source);
        try (RenderPass renderPass =
            commandEncoder.createRenderPass(
                () -> "waterclient:gui_capture_shards",
                primaryWorldSnapshotWithPanels.getColorAttachmentView(),
                OptionalInt.of(0))) {
          renderPass.setPipeline(quaternaryUGuiRenderPipeline);
          renderPass.setVertexBuffer(0, quaternaryBuffer);
          renderPass.bindTexture("uGui", gpuTextureView2, GuiSamplers.getDeviceForGpuSampler());
          renderPass.setUniform("WorldQuadData", primaryBuffer);
          renderPass.draw(0, clear);
        }
        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  public static boolean matchesRenderPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == remoteCardEndRenderPipeline;
  }

  public static Framebuffer getFramebuffer() {
    return enabled && primaryEnabled && worldSnapshotWithPanelsSimpleFramebuffer != null
        ? worldSnapshotWithPanelsSimpleFramebuffer
        : null;
  }

  public static void beginCapture(boolean flag, boolean flag2) {
    enabled = false;
    primaryEnabled = false;
    tertiaryEnabled = false;
    quaternaryEnabled = false;
    WorldGuiRenderer.resetCommandSuggestionScroll();
    if ((flag || flag2) && !secondaryEnabled) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer != null
          && framebuffer.getColorAttachmentView() != null
          && framebuffer.textureWidth > 0
          && framebuffer.textureHeight > 0) {
        try {
          if (ensurePipelines()) {
            int textureHeight = framebuffer.textureHeight;
            int textureWidth = framebuffer.textureWidth;
            if (canComputeSimpleFramebuffer(textureWidth, textureHeight)) {
              CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
              if (flag) {
                RenderPass renderPass =
                    commandEncoder.createRenderPass(
                        () -> "waterclient:gui_capture_clear",
                        worldSnapshotWithPanelsSimpleFramebuffer.getColorAttachmentView(),
                        OptionalInt.of(0),
                        worldSnapshotWithPanelsSimpleFramebuffer.getDepthAttachmentView(),
                        OptionalDouble.of(1.0));
                if (renderPass != null) {
                  renderPass.close();
                }
                enabled = true;
              }
              if (flag2) {
                int textureHeight2 = framebuffer.textureHeight;
                int textureWidth2 = framebuffer.textureWidth;
                if (canColorAttachmentView(textureWidth2, textureHeight2)) {
                  RenderPass renderPass2 =
                      commandEncoder.createRenderPass(
                          () -> "waterclient:gui_share_clear",
                          tertiaryWorldSnapshotWithPanels.getColorAttachmentView(),
                          OptionalInt.of(0),
                          tertiaryWorldSnapshotWithPanels.getDepthAttachmentView(),
                          OptionalDouble.of(1.0));
                  if (renderPass2 != null) {
                    renderPass2.close();
                  }
                  tertiaryEnabled = true;
                  return;
                }
              }
              return;
            }
          }
        } catch (Throwable failure) {
          computeSimpleFramebuffer(failure);
        }
      }
    }
  }

  public static void setQuaternaryEnabled(boolean quaternaryEnabled2) {
    quaternaryEnabled = quaternaryEnabled2;
  }

  public static boolean isQuaternaryEnabled() {
    return quaternaryEnabled;
  }

  public static boolean matchesRenderPipelineWithRenderPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == remoteCardBeginRenderPipeline;
  }

  public static boolean matchesRenderPipelineForSharedGuiCompositor(RenderPipeline renderPipeline) {
    return renderPipeline == pipelinePostGuilayerblurPopupBoundaryRenderPipeline;
  }

  public static Framebuffer getFramebufferForTertiaryWorldSnapshotWithPanels() {
    return tertiaryEnabled && tertiaryWorldSnapshotWithPanels != null
        ? tertiaryWorldSnapshotWithPanels
        : null;
  }

  public static boolean primaryMatchesRenderPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipelinePostGuilayerblurPanelBoundaryRenderPipeline;
  }

  public static void resetPrimaryEnabled() {
    if (enabled) {
      primaryEnabled = true;
    }
  }

  public static boolean secondaryMatchesRenderPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipelinePostGuilayerblurRemoteEndRenderPipeline;
  }

  public static boolean tertiaryMatchesRenderPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipelinePostGuilayerblurRemoteBeginRenderPipeline;
  }

  public static void composite() {
    if (enabled && worldSnapshotWithPanelsSimpleFramebuffer != null && !secondaryEnabled) {
      enabled = false;
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer != null
          && framebuffer.getColorAttachmentView() != null
          && uGuiRenderPipeline != null) {
        int textureWidth = framebuffer.textureWidth;
        int textureHeight = framebuffer.textureHeight;
        if (textureWidth == width && textureHeight == height) {
          try {
            CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
            GuiCaptureHooks.getAmount();
            boolean flag =
                GuiShatterEffect.isPrimaryEnabled()
                    && false
                    && primaryWorldSnapshotWithPanels != null
                    && secondaryWorldSnapshotWithPanels != null;
            Matrix4f captureWorldMatrix =
                GuiCaptureHooks.getCaptureWorldMatrix(textureWidth, textureHeight);
            boolean flag2 = captureWorldMatrix != null;
            boolean flag3 = flag2 || WorldProjection.isPrimaryEnabled();
            Matrix4f matrix4f = flag2 ? captureWorldMatrix : MATRIX4_F;
            if (flag3
                && !flag2
                && (matrix4f = WorldProjection.computeAmount(textureWidth, textureHeight))
                    == null) {
              return;
            }
            if (flag) {
              float floatValue = flag3 ? WorldProjection.getAmountForTertiaryAmount() : 1.0F;
              float floatValue2 = flag3 ? WorldProjection.getAmount() : 1.0F;
              float intensity = textureWidth;
              float intensity2 = textureHeight;
              CommandEncoder commandEncoder2 = commandEncoder;
              writeToBuffer(commandEncoder, matrix4f, intensity, intensity2, (flag3 ? 1.0F : 0.0F));
              GpuTextureView colorAttachmentView =
                  worldSnapshotWithPanelsSimpleFramebuffer.getColorAttachmentView();
              commandEncoder2 = commandEncoder;
              CommandEncoder commandEncoder4 = commandEncoder;
              if (!drawShards(
                  commandEncoder4, colorAttachmentView, floatValue2, floatValue, flag3)) {
                return;
              }
              if (false) {
                GpuTextureView colorAttachmentView2 =
                    primaryWorldSnapshotWithPanels.getColorAttachmentView();
                float intensity3 = 0.0F / textureWidth;
                SimpleFramebuffer simpleFramebuffer = secondaryWorldSnapshotWithPanels;
                commandEncoder2 = commandEncoder;
                gaussianPass(
                    commandEncoder, colorAttachmentView2, simpleFramebuffer, intensity3, 0.0F);
                GpuTextureView colorAttachmentView3 =
                    secondaryWorldSnapshotWithPanels.getColorAttachmentView();
                float intensity4 = 0.0F / textureHeight;
                SimpleFramebuffer simpleFramebuffer2 = primaryWorldSnapshotWithPanels;
                commandEncoder2 = commandEncoder;
                gaussianPass(
                    commandEncoder, colorAttachmentView3, simpleFramebuffer2, 0.0F, intensity4);
              }
              writeToBuffer(commandEncoder, 1.0F, 1.0F);
              try (RenderPass renderPass =
                  commandEncoder.createRenderPass(
                      () -> "waterclient:gui_capture_shard_composite",
                      framebuffer.getColorAttachmentView(),
                      OptionalInt.empty())) {
                renderPass.setPipeline(uGuiRenderPipeline);
                renderPass.bindTexture(
                    "uGui",
                    primaryWorldSnapshotWithPanels.getColorAttachmentView(),
                    GuiSamplers.getDeviceForGpuSampler());
                renderPass.setUniform("CompositeData", bufferGpuBuffer);
                renderPass.draw(0, 6);
              }
              return;
            }
            GpuTextureView colorAttachmentView4 =
                worldSnapshotWithPanelsSimpleFramebuffer.getColorAttachmentView();
            if (false
                && primaryWorldSnapshotWithPanels != null
                && secondaryWorldSnapshotWithPanels != null) {
              GpuTextureView colorAttachmentView5 =
                  worldSnapshotWithPanelsSimpleFramebuffer.getColorAttachmentView();
              float intensity5 = 0.0F / textureWidth;
              SimpleFramebuffer simpleFramebuffer3 = primaryWorldSnapshotWithPanels;
              CommandEncoder commandEncoder7 = commandEncoder;
              SimpleFramebuffer simpleFramebuffer4 = simpleFramebuffer3;
              gaussianPass(
                  commandEncoder, colorAttachmentView5, simpleFramebuffer3, intensity5, 0.0F);
              colorAttachmentView5 = primaryWorldSnapshotWithPanels.getColorAttachmentView();
              float intensity6 = 0.0F / textureHeight;
              SimpleFramebuffer simpleFramebuffer6 = secondaryWorldSnapshotWithPanels;
              commandEncoder7 = commandEncoder;
              simpleFramebuffer4 = simpleFramebuffer6;
              gaussianPass(
                  commandEncoder, colorAttachmentView5, simpleFramebuffer6, 0.0F, intensity6);
              colorAttachmentView4 = secondaryWorldSnapshotWithPanels.getColorAttachmentView();
            }
            if (flag3) {
              float floatValue3 = flag2 ? 1.0F : WorldProjection.getAmountForTertiaryAmount();
              float intensity7 = floatValue3 > 1.0E-4F ? 1.0F / floatValue3 : 1.0F;
              float intensity8 = flag2 ? 1.0F : WorldProjection.getAmount();
              CommandEncoder commandEncoder10 = commandEncoder;
              writeToBuffer(commandEncoder, intensity7, intensity8);
              float floatValue4 = textureWidth;
              float intensity9 = textureHeight;
              commandEncoder10 = commandEncoder;
              writeToBuffer(commandEncoder, matrix4f, floatValue4, intensity9, 1.0F);
              try (RenderPass renderPass2 =
                  commandEncoder.createRenderPass(
                      () -> "waterclient:gui_capture_composite_world",
                      framebuffer.getColorAttachmentView(),
                      OptionalInt.empty(),
                      framebuffer.getDepthAttachmentView(),
                      OptionalDouble.empty())) {
                boolean flag4 = flag2 && WaterModule.matchesStateForThroughWallsSetting();
                boolean flag5 =
                    !flag4 && flag2 && quinaryEnabled && gpuTextureView != null && septenaryEnabled;
                renderPass2.setPipeline(
                    flag4
                        ? guiWorldVisibleRenderPipeline
                        : (flag5 ? secondaryUGuiRenderPipeline : primaryUGuiRenderPipeline));
                renderPass2.bindTexture(
                    "uGui", colorAttachmentView4, GuiSamplers.getDeviceForGpuSampler());
                if (flag5) {
                  renderPass2.bindTexture("uDepth", gpuTextureView, GuiSamplers.getDevice());
                  renderPass2.bindTexture(
                      "uHandDepth", getGpuTextureView(), GuiSamplers.getDevice());
                }
                renderPass2.setUniform("CompositeData", bufferGpuBuffer);
                renderPass2.setUniform("WorldQuadData", primaryBuffer);
                renderPass2.draw(0, 6);
              }
              if (flag2) {
                floatValue4 = (float) getWindow();
                commandEncoder10 = commandEncoder;
                writeToBuffer(commandEncoder, -1.0F, floatValue4);
                try (RenderPass renderPass3 =
                    commandEncoder.createRenderPass(
                        () -> "waterclient:3d_gui_crosshair",
                        framebuffer.getColorAttachmentView(),
                        OptionalInt.empty())) {
                  renderPass3.setPipeline(uGuiRenderPipeline);
                  renderPass3.bindTexture(
                      "uGui", colorAttachmentView4, GuiSamplers.getDeviceForGpuSampler());
                  renderPass3.setUniform("CompositeData", bufferGpuBuffer);
                  renderPass3.draw(0, 6);
                }
              }
              return;
            }
            if (true) {
            } else {
            }
            writeToBuffer(commandEncoder, 1.0F, 1.0F);
            try (RenderPass renderPass4 =
                commandEncoder.createRenderPass(
                    () -> "waterclient:gui_capture_composite",
                    framebuffer.getColorAttachmentView(),
                    OptionalInt.empty())) {
              renderPass4.setPipeline(uGuiRenderPipeline);
              renderPass4.bindTexture(
                  "uGui", colorAttachmentView4, GuiSamplers.getDeviceForGpuSampler());
              renderPass4.setUniform("CompositeData", bufferGpuBuffer);
              renderPass4.draw(0, 6);
            }
          } catch (Throwable failure) {
            computeSimpleFramebuffer(failure);
          }
        }
      }
    } else {
      enabled = false;
    }
  }

  public static void snapshotWorldDepth() {
    if (!secondaryEnabled
        && (WorldGuiRenderer.isPrimaryEnabled()
            || MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen clickGuiScreen
                && clickGuiScreen.captureActive())) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer != null
          && framebuffer.getDepthAttachment() != null
          && framebuffer.textureWidth > 0
          && framebuffer.textureHeight > 0) {
        try {
          if (gpuTexture != null
              && (gpuTexture.getWidth(0) != framebuffer.textureWidth
                  || gpuTexture.getHeight(0) != framebuffer.textureHeight)) {
            resetQuinaryEnabled();
          }
          if (gpuTexture == null) {
            GpuDevice device = RenderSystem.getDevice();
            gpuTexture =
                device.createTexture(
                    () -> "waterclient:gui_share_world_depth",
                    5,
                    TextureFormat.DEPTH32,
                    framebuffer.textureWidth,
                    framebuffer.textureHeight,
                    1,
                    1);
            gpuTextureView = device.createTextureView(gpuTexture);
          }
          RenderSystem.getDevice()
              .createCommandEncoder()
              .copyTextureToTexture(
                  framebuffer.getDepthAttachment(),
                  gpuTexture,
                  0,
                  0,
                  0,
                  0,
                  0,
                  framebuffer.textureWidth,
                  framebuffer.textureHeight);
          quinaryEnabled = true;
          septenaryEnabled = false;
          nonaryEnabled = false;
        } catch (Throwable failure) {
          resetQuinaryEnabled();
          if (!senaryEnabled) {
            senaryEnabled = true;
            ClientLog.logger.warn("[GuiShare] world depth snapshot failed", failure);
          }
        }
      } else {
        quinaryEnabled = false;
      }
    }
  }

  public static boolean matchesStateForSharedGuiCompositor() {
    return enabled && worldSnapshotWithPanelsSimpleFramebuffer != null;
  }

  public static void getClear() {
    var clear = WorldGuiRenderer.getClear();
    if (!clear.isEmpty() && tertiaryWorldSnapshotWithPanels != null && !secondaryEnabled) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer != null && framebuffer.getColorAttachmentView() != null) {
        if (framebuffer.textureWidth == width && framebuffer.textureHeight == height) {
          try {
            if (!ensurePipelines()) {
              return;
            }
            capturePreCompositeColor(framebuffer);
            CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
            boolean flag =
                quinaryEnabled && gpuTextureView != null && secondaryUGuiRenderPipeline != null;
            for (WorldGuiRenderer.WorldPanel worldPanel :
                (java.lang.Iterable<WorldGuiRenderer.WorldPanel>) (java.lang.Iterable<?>) clear) {
              Matrix4f amount = WorldGuiRenderer.getAmount(worldPanel);
              if (amount == null) {
                amount = worldPanel.matrix();
              }
              if (worldPanel.shatter() != null) {
                Matrix4f matrix4f = amount;
                if (drawRemoteShards(commandEncoder, framebuffer, worldPanel, matrix4f)) {
                  continue;
                }
              }
              float floatValue = worldPanel.opacity();
              float floatValue2 = max(floatValue);
              CommandEncoder commandEncoder2 = commandEncoder;
              writeToBuffer(commandEncoder, 1.0F, floatValue2);
              floatValue2 = worldPanel.width();
              float intensity2 = worldPanel.height();
              float intensity3 = worldPanel.u() / width;
              float intensity4 = 1.0F - worldPanel.v() / height;
              float intensity5 = (worldPanel.u() + worldPanel.uWidth()) / width;
              float intensity6 = 1.0F - (worldPanel.v() + worldPanel.vHeight()) / height;
              commandEncoder2 = commandEncoder;
              writeToBuffer(
                  commandEncoder,
                  amount,
                  floatValue2,
                  intensity2,
                  1.0F,
                  intensity3,
                  intensity4,
                  intensity5,
                  intensity6);
              commandEncoder2 = commandEncoder;
              drawRemoteQuad(commandEncoder, framebuffer, flag);
            }
          } catch (Throwable failure) {
            computeSimpleFramebuffer(failure);
          }
        }
      }
    }
  }

  public static void snapshotHandDepth() {
    if (!secondaryEnabled && quinaryEnabled) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer != null
          && framebuffer.getDepthAttachment() != null
          && framebuffer.textureWidth > 0
          && framebuffer.textureHeight > 0) {
        try {
          if (primaryGpuTexture != null
              && (primaryGpuTexture.getWidth(0) != framebuffer.textureWidth
                  || primaryGpuTexture.getHeight(0) != framebuffer.textureHeight)) {
            resetSeptenaryEnabled();
          }
          if (primaryGpuTexture == null) {
            GpuDevice device = RenderSystem.getDevice();
            primaryGpuTexture =
                device.createTexture(
                    () -> "waterclient:gui_share_hand_depth",
                    5,
                    TextureFormat.DEPTH32,
                    framebuffer.textureWidth,
                    framebuffer.textureHeight,
                    1,
                    1);
            primaryGpuTextureView = device.createTextureView(primaryGpuTexture);
          }
          RenderSystem.getDevice()
              .createCommandEncoder()
              .copyTextureToTexture(
                  framebuffer.getDepthAttachment(),
                  primaryGpuTexture,
                  0,
                  0,
                  0,
                  0,
                  0,
                  framebuffer.textureWidth,
                  framebuffer.textureHeight);
          septenaryEnabled = true;
        } catch (Throwable failure) {
          resetSeptenaryEnabled();
          if (!octonaryEnabled) {
            octonaryEnabled = true;
            ClientLog.logger.warn("[GuiShare] hand depth snapshot failed", failure);
          }
        }
      } else {
        septenaryEnabled = false;
      }
    } else {
      septenaryEnabled = false;
    }
  }

  public static Framebuffer worldBackdropSource(Framebuffer framebuffer) {
    if (framebuffer != null && !secondaryEnabled && framebuffer.getColorAttachmentView() != null) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance == null) {
        return framebuffer;
      }
      List list = WorldGuiRenderer.isEnabled() ? WorldGuiRenderer.getWORLD_PANELS() : List.of();
      Matrix4f matrix4f = null;
      if (WorldProjection.isPrimaryEnabled() && instance.currentScreen == null) {
        matrix4f =
            WorldProjection.computeAmount(framebuffer.textureWidth, framebuffer.textureHeight);
      }
      if (list.isEmpty() && matrix4f == null) {
        return framebuffer;
      }
      try {
        if (!ensurePipelines()) {
          return framebuffer;
        }
        int textureHeight = framebuffer.textureHeight;
        int textureWidth = framebuffer.textureWidth;
        computeSimpleFramebuffer(textureWidth, textureHeight);
        if (worldSnapshotWithPanels == null) {
          return framebuffer;
        }
        CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
        if (list.isEmpty()) {
          float textureWidth2 = framebuffer.textureWidth;
          float textureHeight2 = framebuffer.textureHeight;
          writeToBuffer(commandEncoder, matrix4f, textureWidth2, textureHeight2, 1.0F);
          try (RenderPass renderPass =
              commandEncoder.createRenderPass(
                  () -> "waterclient:world_backdrop_warp",
                  worldSnapshotWithPanels.getColorAttachmentView(),
                  OptionalInt.of(0))) {
            renderPass.setPipeline(tertiaryUGuiRenderPipeline);
            renderPass.bindTexture(
                "uGui", getColorAttachmentView(framebuffer), GuiSamplers.getDeviceForGpuSampler());
            renderPass.setUniform("WorldQuadData", primaryBuffer);
            renderPass.draw(0, 6);
          }
          return worldSnapshotWithPanels;
        } else {
          float textureWidth3 = framebuffer.textureWidth;
          float textureHeight3 = framebuffer.textureHeight;
          writeToBuffer(commandEncoder, list, matrix4f, textureWidth3, textureHeight3);
          try (RenderPass renderPass2 =
              commandEncoder.createRenderPass(
                  () -> "waterclient:world_backdrop_warp_slots",
                  worldSnapshotWithPanels.getColorAttachmentView(),
                  OptionalInt.of(0))) {
            renderPass2.setPipeline(senaryUGuiRenderPipeline);
            renderPass2.bindTexture(
                "uGui", getColorAttachmentView(framebuffer), GuiSamplers.getDeviceForGpuSampler());
            renderPass2.setUniform("WorldWarpData", secondaryBuffer);
            renderPass2.draw(0, 6);
          }
          return worldSnapshotWithPanels;
        }
      } catch (Throwable failure) {
        computeSimpleFramebuffer(failure);
        return framebuffer;
      }
    } else {
      return framebuffer;
    }
  }

  public static Framebuffer worldSnapshotWithPanels() {
    if (!secondaryEnabled
        && tertiaryWorldSnapshotWithPanels != null
        && tertiaryWorldSnapshotWithPanels.getColorAttachmentView() != null) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance != null ? instance.getFramebuffer() : null;
      if (framebuffer != null && framebuffer.getColorAttachmentView() != null) {
        Framebuffer framebuffer2 = worldBackdropSource(framebuffer);
        if (framebuffer2 == worldSnapshotWithPanels
            && worldSnapshotWithPanels != null
            && worldSnapshotWithPanels.getColorAttachmentView() != null) {
          try {
            if (!ensurePipelines()) {
              return null;
            }
            CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
            writeToBuffer(commandEncoder, 1.0F, 1.0F);
            try (RenderPass renderPass =
                commandEncoder.createRenderPass(
                    () -> "waterclient:gui_share_popup_backdrop",
                    worldSnapshotWithPanels.getColorAttachmentView(),
                    OptionalInt.empty())) {
              renderPass.setPipeline(uGuiRenderPipeline);
              renderPass.bindTexture(
                  "uGui",
                  tertiaryWorldSnapshotWithPanels.getColorAttachmentView(),
                  GuiSamplers.getDeviceForGpuSampler());
              renderPass.setUniform("CompositeData", bufferGpuBuffer);
              renderPass.draw(0, 6);
            }
            blitPanelsIntoPopupSlots(commandEncoder);
            return worldSnapshotWithPanels;
          } catch (Throwable failure) {
            computeSimpleFramebuffer(failure);
            return null;
          }
        } else {
          return framebuffer2;
        }
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  public static void createNewRootLayer(DrawContext drawContext) {
    if (drawContext != null && GuiCaptureHooks.canCaptureActive()) {
      GuiCaptureHooks.matchesState();
      GuiRenderState guiRenderState =
          ((DrawContextMixin) drawContext).waterclient_getGuiRenderState();
      guiRenderState.createNewRootLayer();
      guiRenderState.addSimpleElement(state);
      guiRenderState.createNewRootLayer();
    }
  }

  public static void createNewRootLayerWithDrawContext(DrawContext drawContext) {
    if (drawContext != null) {
      GuiRenderState guiRenderState =
          ((DrawContextMixin) drawContext).waterclient_getGuiRenderState();
      guiRenderState.createNewRootLayer();
      guiRenderState.addSimpleElement(stateColoredQuadGuiElementRenderState);
      guiRenderState.createNewRootLayer();
    }
  }

  private static void resetSeptenaryEnabled() {
    septenaryEnabled = false;
    if (primaryGpuTextureView != null) {
      primaryGpuTextureView.close();
      Object value = null;
      primaryGpuTextureView = (GpuTextureView) value;
    }
    if (primaryGpuTexture != null) {
      primaryGpuTexture.close();
      Object value2 = null;
      primaryGpuTexture = (GpuTexture) value2;
    }
  }

  private static void writeToBuffer(
      CommandEncoder commandEncoder,
      List list,
      Matrix4f matrix4f,
      float intensity,
      float intensity2) {
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer buffer2 = memoryStack.calloc(512);
      int index = 0;
      for (WorldGuiRenderer.WorldPanel worldPanel :
          (java.lang.Iterable<WorldGuiRenderer.WorldPanel>) (java.lang.Iterable<?>) list) {
        if (index >= 4) {
          break;
        }
        worldPanel.matrix().get(16 + index * 64, buffer2);
        int intValue = 336 + index * 16;
        buffer2.putFloat(intValue, worldPanel.u());
        buffer2.putFloat(intValue + 4, worldPanel.v());
        buffer2.putFloat(intValue + 8, worldPanel.uWidth());
        buffer2.putFloat(intValue + 12, worldPanel.vHeight());
        int intValue2 = 416 + index * 16;
        buffer2.putFloat(intValue2, worldPanel.width() / Math.max(worldPanel.uWidth(), 1.0F));
        buffer2.putFloat(intValue2 + 4, worldPanel.height() / Math.max(worldPanel.vHeight(), 1.0F));
        index++;
      }
      if (matrix4f != null && index < 5) {
        matrix4f.get(16 + index * 64, buffer2);
        int intValue3 = 336 + index * 16;
        buffer2.putFloat(intValue3 + 8, intensity);
        buffer2.putFloat(intValue3 + 12, intensity2);
        int intValue4 = 416 + index * 16;
        buffer2.putFloat(intValue4, 1.0F);
        buffer2.putFloat(intValue4 + 4, 1.0F);
        index++;
      }
      buffer2.putFloat(0, index);
      buffer2.putFloat(4, intensity);
      buffer2.putFloat(8, intensity2);
      buffer2.position(0);
      commandEncoder.writeToBuffer(secondaryBuffer.slice(0L, 512L), buffer2);
    }
  }

  private static void computeSimpleFramebufferAndResetQuinaryEnabled() {
    SimpleFramebuffer worldSnapshotWithPanels2 = worldSnapshotWithPanelsSimpleFramebuffer;
    worldSnapshotWithPanelsSimpleFramebuffer = computeSimpleFramebuffer(worldSnapshotWithPanels2);
    SimpleFramebuffer worldSnapshotWithPanels3 = primaryWorldSnapshotWithPanels;
    primaryWorldSnapshotWithPanels = computeSimpleFramebuffer(worldSnapshotWithPanels3);
    SimpleFramebuffer worldSnapshotWithPanels4 = secondaryWorldSnapshotWithPanels;
    secondaryWorldSnapshotWithPanels = computeSimpleFramebuffer(worldSnapshotWithPanels4);
    SimpleFramebuffer worldSnapshotWithPanels5 = worldSnapshotWithPanels;
    worldSnapshotWithPanels = computeSimpleFramebuffer(worldSnapshotWithPanels5);
    SimpleFramebuffer worldSnapshotWithPanels7 = tertiaryWorldSnapshotWithPanels;
    tertiaryWorldSnapshotWithPanels = computeSimpleFramebuffer(worldSnapshotWithPanels7);
    resetQuinaryEnabled();
    resetSeptenaryEnabled();
    resetNonaryEnabled();
    width = -1;
    height = -1;
  }

  private static void resetQuinaryEnabled() {
    quinaryEnabled = false;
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
  }

  private static RenderPipeline build(String text) {
    Builder builder = RenderPipeline.builder();
    String path = "pipeline/post/guilayerblur/" + text;
    return builder
        .withLocation(of(path))
        .withVertexShader("core/position_color")
        .withFragmentShader("core/position_color")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withColorWrite(false)
        .withCull(false)
        .build();
  }

  private static GpuTextureView getGpuTextureViewForGpuTextureView() {
    return quinaryEnabled && gpuTextureView != null ? gpuTextureView : null;
  }

  private static void computeSimpleFramebuffer(int width2, int height2) {
    if (worldSnapshotWithPanels == null
        || worldSnapshotWithPanels.textureWidth != width2
        || worldSnapshotWithPanels.textureHeight != height2) {
      SimpleFramebuffer worldSnapshotWithPanels2 = worldSnapshotWithPanels;
      worldSnapshotWithPanels = computeSimpleFramebuffer(worldSnapshotWithPanels2);
      try {
        worldSnapshotWithPanels =
            new SimpleFramebuffer("waterclient_world_backdrop_snapshot", width2, height2, false);
      } catch (Throwable failure) {
        Object value = null;
        worldSnapshotWithPanels = (SimpleFramebuffer) value;
      }
    }
  }

  private static void gaussianPass(
      CommandEncoder commandEncoder,
      GpuTextureView gpuTextureView2,
      SimpleFramebuffer simpleFramebuffer,
      float intensity,
      float intensity2) {
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source2 = memoryStack.calloc(16);
      source2.putFloat(0, intensity);
      source2.putFloat(4, intensity2);
      source2.position(0);
      commandEncoder.writeToBuffer(buffer.slice(0L, 16L), source2);
    }
    try (RenderPass renderPass =
        commandEncoder.createRenderPass(
            () -> "waterclient:gui_capture_gaussian",
            simpleFramebuffer.getColorAttachmentView(),
            OptionalInt.of(0))) {
      renderPass.setPipeline(uInputRenderPipeline);
      renderPass.bindTexture("uInput", gpuTextureView2, GuiSamplers.getDeviceForGpuSampler());
      renderPass.setUniform("BlurData", buffer);
      renderPass.draw(0, 6);
    }
  }

  private static void blitPanelsIntoPopupSlots(CommandEncoder commandEncoder) {
    if (septenaryUGuiRenderPipeline != null
        && tertiaryBuffer != null
        && worldSnapshotWithPanels != null) {
      var worlD_PANELS = WorldGuiRenderer.getWORLD_PANELS();
      if (!worlD_PANELS.isEmpty()) {
        float textureWidth = worldSnapshotWithPanels.textureWidth;
        float textureHeight = worldSnapshotWithPanels.textureHeight;
        for (WorldGuiRenderer.WorldPanel worldPanel :
            (java.lang.Iterable<WorldGuiRenderer.WorldPanel>)
                (java.lang.Iterable<?>) worlD_PANELS) {
          WorldGuiRenderer.BlitRegion blitRegion = worldPanel.blit();
          if (blitRegion != null
              && !(worldPanel.uWidth() < 1.0F)
              && !(worldPanel.vHeight() < 1.0F)
              && !(blitRegion.srcW() < 1.0F)
              && !(blitRegion.srcH() < 1.0F)) {
            try (MemoryStack memoryStack = MemoryStack.stackPush()) {
              ByteBuffer source2 = memoryStack.calloc(64);
              source2.putFloat(0, worldPanel.u());
              source2.putFloat(4, worldPanel.v());
              source2.putFloat(8, worldPanel.uWidth());
              source2.putFloat(12, worldPanel.vHeight());
              source2.putFloat(16, blitRegion.srcX());
              source2.putFloat(20, blitRegion.srcY());
              source2.putFloat(24, blitRegion.srcW());
              source2.putFloat(28, blitRegion.srcH());
              source2.putFloat(32, blitRegion.clipX());
              source2.putFloat(36, blitRegion.clipY());
              source2.putFloat(40, blitRegion.clipW());
              source2.putFloat(44, blitRegion.clipH());
              source2.putFloat(48, textureWidth);
              source2.putFloat(52, textureHeight);
              source2.position(0);
              commandEncoder.writeToBuffer(tertiaryBuffer.slice(0L, 64L), source2);
            }
            try (RenderPass renderPass =
                commandEncoder.createRenderPass(
                    () -> "waterclient:gui_share_popup_slot_blit",
                    worldSnapshotWithPanels.getColorAttachmentView(),
                    OptionalInt.empty())) {
              renderPass.setPipeline(septenaryUGuiRenderPipeline);
              renderPass.bindTexture(
                  "uGui",
                  tertiaryWorldSnapshotWithPanels.getColorAttachmentView(),
                  GuiSamplers.getDeviceForGpuSampler());
              renderPass.setUniform("SlotBlitData", tertiaryBuffer);
              renderPass.draw(0, 6);
            }
          }
        }
      }
    }
  }

  private static boolean canComputeSimpleFramebuffer(int width2, int height2) {
    GpuDevice gpuDevice = RenderSystem.tryGetDevice();
    if (gpuDevice == null || width2 <= 0 || height2 <= 0) {
      return false;
    }
    if (worldSnapshotWithPanelsSimpleFramebuffer != null
        && primaryWorldSnapshotWithPanels != null
        && secondaryWorldSnapshotWithPanels != null
        && width2 == width
        && height2 == height) {
      return true;
    }
    computeSimpleFramebufferAndResetQuinaryEnabled();
    worldSnapshotWithPanelsSimpleFramebuffer =
        new SimpleFramebuffer("waterclient_gui_capture", width2, height2, true);
    primaryWorldSnapshotWithPanels =
        new SimpleFramebuffer("waterclient_gui_capture_h", width2, height2, false);
    secondaryWorldSnapshotWithPanels =
        new SimpleFramebuffer("waterclient_gui_capture_v", width2, height2, false);
    width = width2;
    height = height2;
    return true;
  }

  private static GpuTextureView getColorAttachmentView(Framebuffer framebuffer) {
    return nonaryEnabled && secondaryGpuTextureView != null
        ? secondaryGpuTextureView
        : framebuffer.getColorAttachmentView();
  }

  private static double getWindow() {
    return MinecraftClient.getInstance().getWindow().getScaleFactor();
  }

  private static void writeToBuffer(
      CommandEncoder commandEncoder, float intensity, float intensity2) {
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer source2 = memoryStack.calloc(16);
      source2.putFloat(0, intensity);
      source2.putFloat(4, intensity2);
      source2.position(0);
      commandEncoder.writeToBuffer(bufferGpuBuffer.slice(0L, 16L), source2);
    }
  }

  private static void capturePreCompositeColor(Framebuffer framebuffer) {
    if (framebuffer.getColorAttachment() == null) {
      nonaryEnabled = false;
    } else {
      try {
        if (secondaryGpuTexture != null
            && (secondaryGpuTexture.getWidth(0) != framebuffer.textureWidth
                || secondaryGpuTexture.getHeight(0) != framebuffer.textureHeight)) {
          resetNonaryEnabled();
        }
        if (secondaryGpuTexture == null) {
          GpuDevice device = RenderSystem.getDevice();
          secondaryGpuTexture =
              device.createTexture(
                  () -> "waterclient:gui_share_scene_before",
                  5,
                  TextureFormat.RGBA8,
                  framebuffer.textureWidth,
                  framebuffer.textureHeight,
                  1,
                  1);
          secondaryGpuTextureView = device.createTextureView(secondaryGpuTexture);
        }
        RenderSystem.getDevice()
            .createCommandEncoder()
            .copyTextureToTexture(
                framebuffer.getColorAttachment(),
                secondaryGpuTexture,
                0,
                0,
                0,
                0,
                0,
                framebuffer.textureWidth,
                framebuffer.textureHeight);
        nonaryEnabled = true;
      } catch (Throwable failure) {
        resetNonaryEnabled();
      }
    }
  }

  private static boolean canColorAttachmentView(int width2, int height2) {
    if (tertiaryWorldSnapshotWithPanels != null
        && tertiaryWorldSnapshotWithPanels.textureWidth == width2
        && tertiaryWorldSnapshotWithPanels.textureHeight == height2) {
      return tertiaryWorldSnapshotWithPanels.getColorAttachmentView() != null;
    }
    if (tertiaryWorldSnapshotWithPanels != null) {
      tertiaryWorldSnapshotWithPanels.delete();
      Object value = null;
      tertiaryWorldSnapshotWithPanels = (SimpleFramebuffer) value;
    }
    SimpleFramebuffer tertiaryWorldSnapshotWithPanels2;
    SimpleFramebuffer simpleFramebuffer =
        tertiaryWorldSnapshotWithPanels2 =
            new SimpleFramebuffer("waterclient_gui_share_capture", width2, height2, true);
    tertiaryWorldSnapshotWithPanels = tertiaryWorldSnapshotWithPanels2;
    return simpleFramebuffer.getColorAttachmentView() != null;
  }

  private static GpuTextureView getGpuTextureView() {
    return septenaryEnabled && primaryGpuTextureView != null
        ? primaryGpuTextureView
        : getGpuTextureViewForGpuTextureView();
  }

  private static void writeToBuffer(
      CommandEncoder commandEncoder,
      Matrix4f matrix4f,
      float intensity,
      float intensity2,
      float intensity3,
      float intensity4,
      float intensity5,
      float intensity6,
      float intensity7) {
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      ByteBuffer buffer2 = memoryStack.calloc(96);
      matrix4f.get(0, buffer2);
      buffer2.putFloat(64, intensity);
      buffer2.putFloat(68, intensity2);
      buffer2.putFloat(72, intensity3);
      buffer2.putFloat(80, intensity4);
      buffer2.putFloat(84, intensity5);
      buffer2.putFloat(88, intensity6);
      buffer2.putFloat(92, intensity7);
      buffer2.position(0);
      commandEncoder.writeToBuffer(primaryBuffer.slice(0L, 96L), buffer2);
    }
  }

  private static void writeToBuffer(
      CommandEncoder commandEncoder,
      Matrix4f matrix4f,
      float intensity,
      float intensity2,
      float intensity3) {
    writeToBuffer(
        commandEncoder, matrix4f, intensity, intensity2, intensity3, 0.0F, 1.0F, 1.0F, 0.0F);
  }

  private static void drawRemoteQuad(
      CommandEncoder commandEncoder, Framebuffer framebuffer, boolean flag) {
    if (flag) {
      try (RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "waterclient:gui_share_composite",
              framebuffer.getColorAttachmentView(),
              OptionalInt.empty())) {
        renderPass.setPipeline(secondaryUGuiRenderPipeline);
        renderPass.bindTexture(
            "uGui",
            tertiaryWorldSnapshotWithPanels.getColorAttachmentView(),
            GuiSamplers.getDeviceForGpuSampler());
        renderPass.bindTexture("uDepth", gpuTextureView, GuiSamplers.getDevice());
        renderPass.bindTexture("uHandDepth", getGpuTextureView(), GuiSamplers.getDevice());
        renderPass.setUniform("CompositeData", bufferGpuBuffer);
        renderPass.setUniform("WorldQuadData", primaryBuffer);
        renderPass.draw(0, 6);
      }
    }
    try (RenderPass renderPass2 =
        commandEncoder.createRenderPass(
            () -> "waterclient:gui_share_composite",
            framebuffer.getColorAttachmentView(),
            OptionalInt.empty(),
            framebuffer.getDepthAttachmentView(),
            OptionalDouble.empty())) {
      renderPass2.setPipeline(primaryUGuiRenderPipeline);
      renderPass2.bindTexture(
          "uGui",
          tertiaryWorldSnapshotWithPanels.getColorAttachmentView(),
          GuiSamplers.getDeviceForGpuSampler());
      renderPass2.setUniform("CompositeData", bufferGpuBuffer);
      renderPass2.setUniform("WorldQuadData", primaryBuffer);
      renderPass2.draw(0, 6);
    }
  }

  private static void resetNonaryEnabled() {
    nonaryEnabled = false;
    if (secondaryGpuTextureView != null) {
      secondaryGpuTextureView.close();
      Object value = null;
      secondaryGpuTextureView = (GpuTextureView) value;
    }
    if (secondaryGpuTexture != null) {
      secondaryGpuTexture.close();
      Object value2 = null;
      secondaryGpuTexture = (GpuTexture) value2;
    }
  }

  private static void createNewRootLayer(
      DrawContext drawContext, ColoredQuadGuiElementRenderState state2) {
    if (drawContext != null) {
      GuiRenderState guiRenderState =
          ((DrawContextMixin) drawContext).waterclient_getGuiRenderState();
      guiRenderState.createNewRootLayer();
      guiRenderState.addSimpleElement(state2);
      guiRenderState.createNewRootLayer();
    }
  }

  private static boolean ensurePipelines() {
    if (guiWorldVisibleRenderPipeline == null) {
      RenderPipeline pipeline =
          RenderPipeline.builder()
              .withLocation(Identifier.of("waterclient", "gui_world_visible"))
              .withVertexShader(postGuilayerblurWorldQuadIdentifier)
              .withFragmentShader(postGuilayerblurCompositeIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("uGui")
              .withUniform("CompositeData", UniformType.UNIFORM_BUFFER)
              .withUniform("WorldQuadData", UniformType.UNIFORM_BUFFER)
              .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      guiWorldVisibleRenderPipeline = RenderPipelines.register(pipeline);
    }
    if (uInputRenderPipeline != null
        && uGuiRenderPipeline != null
        && primaryUGuiRenderPipeline != null
        && tertiaryUGuiRenderPipeline != null
        && quaternaryUGuiRenderPipeline != null
        && senaryUGuiRenderPipeline != null
        && septenaryUGuiRenderPipeline != null
        && buffer != null
        && bufferGpuBuffer != null
        && primaryBuffer != null
        && quaternaryBuffer != null
        && secondaryBuffer != null
        && tertiaryBuffer != null) {
      return true;
    }
    if (uInputRenderPipeline == null) {
      RenderPipeline pipeline2 =
          RenderPipeline.builder()
              .withLocation(pipelinePostGuilayerblurGaussianIdentifier)
              .withVertexShader(postGuilayerblurFullscreenIdentifier)
              .withFragmentShader(postGuilayerblurGaussianIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("uInput")
              .withUniform("BlurData", UniformType.UNIFORM_BUFFER)
              .withoutBlend()
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      uInputRenderPipeline = RenderPipelines.register(pipeline2);
    }
    if (uGuiRenderPipeline == null) {
      RenderPipeline pipeline3 =
          RenderPipeline.builder()
              .withLocation(pipelinePostGuilayerblurCompositeIdentifier)
              .withVertexShader(postGuilayerblurFullscreenIdentifier)
              .withFragmentShader(postGuilayerblurCompositeIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("uGui")
              .withUniform("CompositeData", UniformType.UNIFORM_BUFFER)
              .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      uGuiRenderPipeline = RenderPipelines.register(pipeline3);
    }
    if (primaryUGuiRenderPipeline == null) {
      RenderPipeline pipeline4 =
          RenderPipeline.builder()
              .withLocation(pipelinePostGuilayerblurCompositeWorldIdentifier)
              .withVertexShader(postGuilayerblurWorldQuadIdentifier)
              .withFragmentShader(postGuilayerblurCompositeIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("uGui")
              .withUniform("CompositeData", UniformType.UNIFORM_BUFFER)
              .withUniform("WorldQuadData", UniformType.UNIFORM_BUFFER)
              .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
              .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      primaryUGuiRenderPipeline = RenderPipelines.register(pipeline4);
    }
    if (secondaryUGuiRenderPipeline == null) {
      RenderPipeline pipeline5 =
          RenderPipeline.builder()
              .withLocation(pipelinePostGuilayerblurCompositeWorldOccludedIdentifier)
              .withVertexShader(postGuilayerblurWorldQuadIdentifier)
              .withFragmentShader(postGuilayerblurCompositeWorldOccludedIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("uGui")
              .withSampler("uDepth")
              .withSampler("uHandDepth")
              .withUniform("CompositeData", UniformType.UNIFORM_BUFFER)
              .withUniform("WorldQuadData", UniformType.UNIFORM_BUFFER)
              .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      secondaryUGuiRenderPipeline = RenderPipelines.register(pipeline5);
    }
    if (tertiaryUGuiRenderPipeline == null) {
      RenderPipeline pipeline6 =
          RenderPipeline.builder()
              .withLocation(pipelinePostGuilayerblurWorldBackdropIdentifier)
              .withVertexShader(postGuilayerblurFullscreenIdentifier)
              .withFragmentShader(postGuilayerblurWorldBackdropIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("uGui")
              .withUniform("WorldQuadData", UniformType.UNIFORM_BUFFER)
              .withoutBlend()
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      tertiaryUGuiRenderPipeline = RenderPipelines.register(pipeline6);
    }
    if (quaternaryUGuiRenderPipeline == null) {
      RenderPipeline pipeline7 =
          RenderPipeline.builder()
              .withLocation(pipelinePostGuilayerblurShardIdentifier)
              .withVertexShader(postGuilayerblurShardIdentifier)
              .withFragmentShader(postGuilayerblurShardIdentifier)
              .withVertexFormat(vertexFormat, DrawMode.TRIANGLES)
              .withSampler("uGui")
              .withUniform("WorldQuadData", UniformType.UNIFORM_BUFFER)
              .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      quaternaryUGuiRenderPipeline = RenderPipelines.register(pipeline7);
    }
    if (quinaryUGuiRenderPipeline == null) {
      RenderPipeline pipeline8 =
          RenderPipeline.builder()
              .withLocation(pipelinePostGuilayerblurShardOccludedIdentifier)
              .withVertexShader(postGuilayerblurShardIdentifier)
              .withFragmentShader(postGuilayerblurShardOccludedIdentifier)
              .withVertexFormat(vertexFormat, DrawMode.TRIANGLES)
              .withSampler("uGui")
              .withSampler("uDepth")
              .withSampler("uHandDepth")
              .withUniform("WorldQuadData", UniformType.UNIFORM_BUFFER)
              .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      quinaryUGuiRenderPipeline = RenderPipelines.register(pipeline8);
    }
    if (senaryUGuiRenderPipeline == null) {
      RenderPipeline pipeline9 =
          RenderPipeline.builder()
              .withLocation(pipelinePostGuilayerblurWorldBackdropSlotsIdentifier)
              .withVertexShader(postGuilayerblurFullscreenIdentifier)
              .withFragmentShader(postGuilayerblurWorldBackdropSlotsIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("uGui")
              .withUniform("WorldWarpData", UniformType.UNIFORM_BUFFER)
              .withoutBlend()
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      senaryUGuiRenderPipeline = RenderPipelines.register(pipeline9);
    }
    if (septenaryUGuiRenderPipeline == null) {
      RenderPipeline pipeline10 =
          RenderPipeline.builder()
              .withLocation(pipelinePostGuilayerblurSlotBlitIdentifier)
              .withVertexShader(postGuilayerblurFullscreenIdentifier)
              .withFragmentShader(postGuilayerblurSlotBlitIdentifier)
              .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
              .withSampler("uGui")
              .withUniform("SlotBlitData", UniformType.UNIFORM_BUFFER)
              .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_ALPHA))
              .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
              .withDepthWrite(false)
              .withCull(false)
              .build();
      septenaryUGuiRenderPipeline = RenderPipelines.register(pipeline10);
    }
    if (quaternaryBuffer == null) {
      quaternaryBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient:guilayerblur_shard_vertices", 40, 497664L);
    }
    if (source == null) {
      source = ByteBuffer.allocateDirect(497664).order(ByteOrder.nativeOrder());
    }
    if (buffer == null) {
      buffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient:guilayerblur_blur_uniform", 136, 16L);
    }
    if (bufferGpuBuffer == null) {
      bufferGpuBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient:guilayerblur_composite_uniform", 136, 16L);
    }
    if (primaryBuffer == null) {
      primaryBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient:guilayerblur_world_quad_uniform", 136, 96L);
    }
    if (secondaryBuffer == null) {
      secondaryBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient:guilayerblur_world_warp_uniform", 136, 512L);
    }
    if (tertiaryBuffer == null) {
      tertiaryBuffer =
          RenderSystem.getDevice()
              .createBuffer(() -> "waterclient:guilayerblur_slot_blit_uniform", 136, 64L);
    }
    return uInputRenderPipeline != null
        && uGuiRenderPipeline != null
        && primaryUGuiRenderPipeline != null
        && tertiaryUGuiRenderPipeline != null
        && quaternaryUGuiRenderPipeline != null
        && senaryUGuiRenderPipeline != null
        && septenaryUGuiRenderPipeline != null
        && buffer != null
        && bufferGpuBuffer != null
        && primaryBuffer != null
        && quaternaryBuffer != null
        && source != null
        && secondaryBuffer != null
        && tertiaryBuffer != null;
  }

  private static boolean drawRemoteShards(
      CommandEncoder commandEncoder,
      Framebuffer framebuffer,
      WorldGuiRenderer.WorldPanel worldPanel,
      Matrix4f matrix4f) {
    WorldGuiRenderer.ShatterState shatterState = worldPanel.shatter();
    if (shatterState != null && quaternaryBuffer != null && source != null) {
      boolean flag = quinaryEnabled && gpuTextureView != null && quinaryUGuiRenderPipeline != null;
      if (!flag && quaternaryUGuiRenderPipeline == null) {
        return false;
      }
      float uvScaleX = worldPanel.uWidth() / width * shatterState.width();
      float uvOffsetX = worldPanel.u() / width + worldPanel.uWidth() / width * shatterState.x();
      float uvScaleY = worldPanel.vHeight() / height * shatterState.height();
      float uvOffsetY =
          1.0F
              - worldPanel.v() / height
              - worldPanel.vHeight() / height * (shatterState.y() + shatterState.height());
      GuiShatterEffect.FragmentTransform fragmentTransform =
          new GuiShatterEffect.FragmentTransform(
              shatterState.x(),
              shatterState.y(),
              shatterState.width(),
              shatterState.height(),
              uvOffsetX,
              uvOffsetY,
              uvScaleX,
              uvScaleY);
      int clear =
          ((GuiShatterEffect.ShatterState) shatterState.state())
              .getClear(
                  source,
                  shatterState.progress(),
                  shatterState.alpha(),
                  1.0F,
                  true,
                  fragmentTransform);
      if (clear > 0 && source.remaining() > 0) {
        Matrix4f matrix4f2 = matrix4f != null ? matrix4f : worldPanel.matrix();
        float intensity = worldPanel.width();
        float intensity2 = worldPanel.height();
        writeToBuffer(commandEncoder, matrix4f2, intensity, intensity2, 1.0F);
        commandEncoder.writeToBuffer(quaternaryBuffer.slice(0L, source.remaining()), source);
        try (RenderPass renderPass =
            commandEncoder.createRenderPass(
                () -> "waterclient:gui_share_shards",
                framebuffer.getColorAttachmentView(),
                OptionalInt.empty())) {
          renderPass.setPipeline(flag ? quinaryUGuiRenderPipeline : quaternaryUGuiRenderPipeline);
          renderPass.setVertexBuffer(0, quaternaryBuffer);
          renderPass.bindTexture(
              "uGui",
              tertiaryWorldSnapshotWithPanels.getColorAttachmentView(),
              GuiSamplers.getDeviceForGpuSampler());
          if (flag) {
            renderPass.bindTexture("uDepth", gpuTextureView, GuiSamplers.getDevice());
            renderPass.bindTexture("uHandDepth", getGpuTextureView(), GuiSamplers.getDevice());
          }
          renderPass.setUniform("WorldQuadData", primaryBuffer);
          renderPass.draw(0, clear);
        }
        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static void computeSimpleFramebuffer(Throwable throwable) {
    secondaryEnabled = true;
    enabled = false;
    computeSimpleFramebufferAndResetQuinaryEnabled();
    ClientLog.logger.error("[GuiLayerBlur] disabled after error", throwable);
  }

  private static ColoredQuadGuiElementRenderState computeColoredQuadGuiElementRenderState(
      RenderPipeline pipeline) {
    return new ColoredQuadGuiElementRenderState(
        pipeline, TextureSetup.empty(), new Matrix3x2f(), 0, 0, 1, 1, 0, 0, null);
  }

  public static void createNewRootLayerAndWaterclient_getGuiRenderState(DrawContext drawContext) {
    if (drawContext != null) {
      GuiRenderState guiRenderState =
          ((DrawContextMixin) drawContext).waterclient_getGuiRenderState();
      guiRenderState.createNewRootLayer();
      guiRenderState.addSimpleElement(primaryState);
      guiRenderState.createNewRootLayer();
    }
  }

  public static void createNewRootLayerForSharedGuiCompositor(DrawContext drawContext) {
    ColoredQuadGuiElementRenderState state2 = tertiaryState;
    createNewRootLayer(drawContext, state2);
  }

  public static void primaryCreateNewRootLayer(DrawContext drawContext) {
    ColoredQuadGuiElementRenderState state2 = quaternaryState;
    createNewRootLayer(drawContext, state2);
  }

  public static void createNewRootLayerAndAddSimpleElement(DrawContext drawContext) {
    if (drawContext != null) {
      GuiRenderState guiRenderState =
          ((DrawContextMixin) drawContext).waterclient_getGuiRenderState();
      guiRenderState.createNewRootLayer();
      guiRenderState.addSimpleElement(secondaryState);
      guiRenderState.createNewRootLayer();
    }
  }

  static {
    pipelinePostGuilayerblurGaussianIdentifier = of("pipeline/post/guilayerblur/gaussian");
    pipelinePostGuilayerblurCompositeIdentifier = of("pipeline/post/guilayerblur/composite");
    pipelinePostGuilayerblurCompositeWorldIdentifier =
        of("pipeline/post/guilayerblur/composite_world");
    pipelinePostGuilayerblurWorldBackdropIdentifier =
        of("pipeline/post/guilayerblur/world_backdrop");
    pipelinePostGuilayerblurWorldBackdropSlotsIdentifier =
        of("pipeline/post/guilayerblur/world_backdrop_slots");
    pipelinePostGuilayerblurSlotBlitIdentifier = of("pipeline/post/guilayerblur/slot_blit");
    postGuilayerblurSlotBlitIdentifier = of("post/guilayerblur/slot_blit");
    postGuilayerblurFullscreenIdentifier = of("post/guilayerblur/fullscreen");
    pipelinePostGuilayerblurShardIdentifier = of("pipeline/post/guilayerblur/shard");
    postGuilayerblurShardIdentifier = of("post/guilayerblur/shard");
    pipelinePostGuilayerblurShardOccludedIdentifier =
        of("pipeline/post/guilayerblur/shard_occluded");
    postGuilayerblurShardOccludedIdentifier = of("post/guilayerblur/shard_occluded");
    postGuilayerblurWorldQuadIdentifier = of("post/guilayerblur/world_quad");
    postGuilayerblurWorldBackdropIdentifier = of("post/guilayerblur/world_backdrop");
    postGuilayerblurWorldBackdropSlotsIdentifier = of("post/guilayerblur/world_backdrop_slots");
    postGuilayerblurGaussianIdentifier = of("post/guilayerblur/gaussian");
    postGuilayerblurCompositeIdentifier = of("post/guilayerblur/composite");
    postGuilayerblurCompositeWorldOccludedIdentifier =
        of("post/guilayerblur/composite_world_occluded");
    pipelinePostGuilayerblurCompositeWorldOccludedIdentifier =
        of("pipeline/post/guilayerblur/composite_world_occluded");
    Builder builder = RenderPipeline.builder();
    pipelinePostGuilayerblurPanelBoundaryRenderPipeline =
        builder
            .withLocation(of("pipeline/post/guilayerblur/panel_boundary"))
            .withVertexShader("core/position_color")
            .withFragmentShader("core/position_color")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withColorWrite(false)
            .withCull(false)
            .build();
    state =
        new ColoredQuadGuiElementRenderState(
            pipelinePostGuilayerblurPanelBoundaryRenderPipeline,
            TextureSetup.empty(),
            new Matrix3x2f(),
            0,
            0,
            1,
            1,
            0,
            0,
            null);
    builder = RenderPipeline.builder();
    pipelinePostGuilayerblurPopupBoundaryRenderPipeline =
        builder
            .withLocation(of("pipeline/post/guilayerblur/popup_boundary"))
            .withVertexShader("core/position_color")
            .withFragmentShader("core/position_color")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withColorWrite(false)
            .withCull(false)
            .build();
    stateColoredQuadGuiElementRenderState =
        new ColoredQuadGuiElementRenderState(
            pipelinePostGuilayerblurPopupBoundaryRenderPipeline,
            TextureSetup.empty(),
            new Matrix3x2f(),
            0,
            0,
            1,
            1,
            0,
            0,
            null);
    builder = RenderPipeline.builder();
    pipelinePostGuilayerblurRemoteBeginRenderPipeline =
        builder
            .withLocation(of("pipeline/post/guilayerblur/remote_begin"))
            .withVertexShader("core/position_color")
            .withFragmentShader("core/position_color")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withColorWrite(false)
            .withCull(false)
            .build();
    primaryState =
        new ColoredQuadGuiElementRenderState(
            pipelinePostGuilayerblurRemoteBeginRenderPipeline,
            TextureSetup.empty(),
            new Matrix3x2f(),
            0,
            0,
            1,
            1,
            0,
            0,
            null);
    builder = RenderPipeline.builder();
    pipelinePostGuilayerblurRemoteEndRenderPipeline =
        builder
            .withLocation(of("pipeline/post/guilayerblur/remote_end"))
            .withVertexShader("core/position_color")
            .withFragmentShader("core/position_color")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withColorWrite(false)
            .withCull(false)
            .build();
    secondaryState =
        new ColoredQuadGuiElementRenderState(
            pipelinePostGuilayerblurRemoteEndRenderPipeline,
            TextureSetup.empty(),
            new Matrix3x2f(),
            0,
            0,
            1,
            1,
            0,
            0,
            null);
    remoteCardBeginRenderPipeline = build("remote_card_begin");
    RenderPipeline renderPipeline = remoteCardBeginRenderPipeline;
    tertiaryState = computeColoredQuadGuiElementRenderState(renderPipeline);
    remoteCardEndRenderPipeline = build("remote_card_end");
    RenderPipeline renderPipeline2 = remoteCardEndRenderPipeline;
    quaternaryState = computeColoredQuadGuiElementRenderState(renderPipeline2);
  }

  public static void ensureInitialized() {}
}
