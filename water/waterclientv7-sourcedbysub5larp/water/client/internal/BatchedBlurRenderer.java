package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.Window;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;

public final class BatchedBlurRenderer implements AutoCloseable {
  private static volatile BatchedBlurRenderer INSTANCE;
  private static float intensity = 0.55F;
  private static float intensityAmount = 0.65F;
  private static float primaryIntensity = 0.78F;
  public static final RenderPipeline pipeline;
  public static final RenderPipeline pipelineKawaseDownRenderPipeline;
  public static final RenderPipeline pipelineKawaseUpRenderPipeline;
  private static boolean enabled;
  private final List<BatchedBlurRenderer.QueuedBlur> queuedBlurs = new ArrayList<>(32);
  private final List<BatchedBlurRenderer.BlurCapture> blurCaptures = new ArrayList<>(32);
  private DrawContext drawContext;
  private final List<SimpleFramebuffer> simpleFramebuffers = new ArrayList<>(64);
  private SimpleFramebuffer blurGlobalSimpleFramebuffer;
  private boolean primaryEnabled;
  private float amount;
  private SimpleFramebuffer blurGlobalWorldSimpleFramebuffer;
  private boolean secondaryEnabled;
  private float primaryAmount;

  private BatchedBlurRenderer.CaptureBounds primaryCaptureBounds;
  private final List<SimpleFramebuffer[]> simpleFramebuffersList = new ArrayList<>(64);
  private final List<SimpleFramebuffer[]> primarySimpleFramebuffers = new ArrayList<>(64);
  private GpuBuffer gpuBuffer;
  private GpuBuffer primaryGpuBuffer;
  private GpuBuffer secondaryGpuBuffer;
  private boolean tertiaryEnabled;
  private boolean quaternaryEnabled;
  private int count;

  private BatchedBlurRenderer() {
    this.quaternaryEnabled = true;
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  public static BatchedBlurRenderer getBatchedBlurRenderer() {
    BatchedBlurRenderer batchedBlurRenderer = INSTANCE;
    if (batchedBlurRenderer != null) {
      return batchedBlurRenderer;
    }
    synchronized (BatchedBlurRenderer.class) {
      batchedBlurRenderer = INSTANCE;
      if (batchedBlurRenderer != null) {
        return batchedBlurRenderer;
      }
      INSTANCE = (batchedBlurRenderer = new BatchedBlurRenderer());
      return batchedBlurRenderer;
    }
  }

  @Override
  public void close() {
    this.queuedBlurs.clear();
    this.blurCaptures.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.tertiaryEnabled = false;
    this.resetPrimaryGpuBuffer();
    this.resetSecondaryGpuBuffer();
    for (SimpleFramebuffer simpleFramebuffer : this.simpleFramebuffers) {
      if (simpleFramebuffer != null) {
        simpleFramebuffer.delete();
      }
    }
    this.simpleFramebuffers.clear();
    if (this.blurGlobalSimpleFramebuffer != null) {
      this.blurGlobalSimpleFramebuffer.delete();
      Object value2 = null;
      this.blurGlobalSimpleFramebuffer = (SimpleFramebuffer) value2;
    }
    this.primaryEnabled = false;
    if (this.blurGlobalWorldSimpleFramebuffer != null) {
      this.blurGlobalWorldSimpleFramebuffer.delete();
      Object value3 = null;
      this.blurGlobalWorldSimpleFramebuffer = (SimpleFramebuffer) value3;
    }
    this.secondaryEnabled = false;
    Object value4 = null;
    this.primaryCaptureBounds = (BatchedBlurRenderer.CaptureBounds) value4;
    var simpleFramebuffersList2 = this.simpleFramebuffersList;
    clear(simpleFramebuffersList2);
    var primarySimpleFramebuffers2 = this.primarySimpleFramebuffers;
    clear(primarySimpleFramebuffers2);
    if (this.gpuBuffer != null) {
      this.gpuBuffer.close();
      Object value5 = null;
      this.gpuBuffer = (GpuBuffer) value5;
    }
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(BlurCommand blurCommand2) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, blurCommand2);
  }

  private void getMatrices(DrawContext drawContext2, BlurCommand blurCommand2) {
    if (blurCommand2 != null && blurCommand2.visible()) {
      if (drawContext2 != null) {
        try {
          BlurCommand blurCommand3 = this.computeBlurCommand(blurCommand2);
          Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
          ScreenRect scissorArea = ScissorStack.peek();
          BlurVertexLayout capture2 = new BlurVertexLayout();
          this.queuedBlurs.add(
              new BatchedBlurRenderer.QueuedBlur(
                  blurCommand3, matrices, scissorArea, capture2, false, enabled));
          ((DrawContextMixin) drawContext2)
              .waterclient_getGuiRenderState()
              .addSimpleElement(new BlurRenderState(matrices, blurCommand3, scissorArea, capture2));
        } catch (RuntimeException failure) {
        }
      }
    }
  }

  private BlurCommand computeBlurCommand(BlurCommand blurCommand2) {
    float floatValue = Math.max(0.0F, Math.min(blurCommand2.width(), blurCommand2.height()) * 0.5F);
    float floatValue2 = blurCommand2.radiusTopLeft();
    float radiusTopLeft = max(floatValue2, 0.0F, floatValue);
    floatValue2 = blurCommand2.radiusTopRight();
    float radiusTopRight = max(floatValue2, 0.0F, floatValue);
    floatValue2 = blurCommand2.radiusBottomRight();
    float radiusBottomRight = max(floatValue2, 0.0F, floatValue);
    floatValue2 = blurCommand2.radiusBottomLeft();
    float radiusBottomLeft = max(floatValue2, 0.0F, floatValue);
    float smoothness = Math.max(0.0F, blurCommand2.smoothness());
    float blurRadius = Math.max(0.0F, blurCommand2.blurRadius());
    return radiusTopLeft == blurCommand2.radiusTopLeft()
            && radiusTopRight == blurCommand2.radiusTopRight()
            && radiusBottomRight == blurCommand2.radiusBottomRight()
            && radiusBottomLeft == blurCommand2.radiusBottomLeft()
            && smoothness == blurCommand2.smoothness()
            && blurRadius == blurCommand2.blurRadius()
        ? blurCommand2
        : new BlurCommand(
            blurCommand2.x(),
            blurCommand2.y(),
            blurCommand2.width(),
            blurCommand2.height(),
            radiusTopLeft,
            radiusTopRight,
            radiusBottomRight,
            radiusBottomLeft,
            smoothness,
            blurRadius,
            blurCommand2.colorTopLeft(),
            blurCommand2.colorTopRight(),
            blurCommand2.colorBottomRight(),
            blurCommand2.colorBottomLeft());
  }

  private static BatchedBlurRenderer.CaptureBounds computeCaptureBounds(
      BatchedBlurRenderer.CaptureBounds captureBounds2,
      BatchedBlurRenderer.CaptureBounds captureBounds3) {
    if (captureBounds2 == null) {
      return captureBounds3;
    }
    if (captureBounds3 == null) {
      return captureBounds2;
    }
    int x2 = Math.min(captureBounds2.x(), captureBounds3.x());
    int y2 = Math.min(captureBounds2.y(), captureBounds3.y());
    int intValue =
        Math.max(
            captureBounds2.x() + captureBounds2.width(),
            captureBounds3.x() + captureBounds3.width());
    int intValue2 =
        Math.max(
            captureBounds2.y() + captureBounds2.height(),
            captureBounds3.y() + captureBounds3.height());
    return new BatchedBlurRenderer.CaptureBounds(x2, y2, intValue - x2, intValue2 - y2);
  }

  int reserve(BlurCommand blur2, BlurVertexLayout capture2) {
    int size = this.blurCaptures.size();
    if (size == 512) {
      return -1;
    }
    this.blurCaptures.add(new BatchedBlurRenderer.BlurCapture(blur2, capture2));
    this.quaternaryEnabled = true;
    return size;
  }

  public void requestCapture(
      DrawContext drawContext2, BlurCommand blurCommand2, BlurVertexLayout blurVertexLayout2) {
    if (drawContext2 != null
        && blurCommand2 != null
        && blurVertexLayout2 != null
        && blurCommand2.visible()) {
      try {
        BlurCommand blurCommand3 = this.computeBlurCommand(blurCommand2);
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        this.queuedBlurs.add(
            new BatchedBlurRenderer.QueuedBlur(
                blurCommand3, matrices, ScissorStack.peek(), blurVertexLayout2, true, enabled));
      } catch (RuntimeException failure) {
      }
    }
  }

  public static void resetINSTANCE() {
    BatchedBlurRenderer batchedBlurRenderer = INSTANCE;
    if (batchedBlurRenderer != null) {
      batchedBlurRenderer.close();
      Object value = null;
      INSTANCE = (BatchedBlurRenderer) value;
    }
  }

  public boolean isBlurPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void beginGuiFrame() {
    this.blurCaptures.clear();
    this.tertiaryEnabled = false;
    this.quaternaryEnabled = false;
    this.count = 0;
  }

  public void preparePending() {
    if (!this.queuedBlurs.isEmpty()) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance == null ? null : instance.getFramebuffer();
      if (framebuffer != null && framebuffer.getColorAttachment() != null) {
        this.getCount();
        this.count = 2;
        GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        this.primaryEnabled = false;
        this.secondaryEnabled = false;
        Object value = null;
        this.primaryCaptureBounds = (BatchedBlurRenderer.CaptureBounds) value;
        float floatValue = -1.0F;
        float floatValue2 = -1.0F;
        BatchedBlurRenderer.CaptureBounds captureBounds2 = null;
        for (BatchedBlurRenderer.QueuedBlur queuedBlur : this.queuedBlurs) {
          if (queuedBlur.isEnabled()) {
            if (queuedBlur.isPrimaryEnabled()) {
              if (floatValue2 < 0.0F) {
                floatValue2 = queuedBlur.getBlurCommand().blurRadius();
              }
              BatchedBlurRenderer.CaptureBounds window =
                  this.getWindow(queuedBlur, instance, framebuffer);
              captureBounds2 = computeCaptureBounds(captureBounds2, window);
            } else if (floatValue < 0.0F) {
              floatValue = queuedBlur.getBlurCommand().blurRadius();
            }
          }
        }
        if (floatValue >= 0.0F) {
          this.getAmount();
          int width2 = Math.max(Math.round(framebuffer.textureWidth * 0.5F), 1);
          int height2 = Math.max(Math.round(framebuffer.textureHeight * 0.5F), 1);
          SimpleFramebuffer blurGlobalSimpleFramebuffer2 = this.blurGlobalSimpleFramebuffer;
          this.blurGlobalSimpleFramebuffer =
              this.computeSimpleFramebuffer(
                  blurGlobalSimpleFramebuffer2, "waterclient_blur_global", width2, height2);
          if (this.blurGlobalSimpleFramebuffer != null) {
            if (this.blurGlobalSimpleFramebuffer.getColorAttachmentView() != null) {
              this.primaryEnabled = true;
              this.amount = floatValue;
              TextureSetup textureSetup =
                  TextureSetup.of(
                      this.blurGlobalSimpleFramebuffer.getColorAttachmentView(), sampler);
              for (BatchedBlurRenderer.QueuedBlur queuedBlur2 : this.queuedBlurs) {
                if (queuedBlur2.isEnabled() && !queuedBlur2.isPrimaryEnabled()) {
                  BlurVertexLayout blurVertexLayout2 = queuedBlur2.getBlurVertexLayout();
                  blurVertexLayout2.intensity = 0.0F;
                  blurVertexLayout2.intensityAmount = 0.0F;
                  blurVertexLayout2.primaryIntensity = framebuffer.textureWidth;
                  blurVertexLayout2.secondaryIntensity = framebuffer.textureHeight;
                  blurVertexLayout2.textureSetup = textureSetup;
                }
              }
              this.tertiaryEnabled = true;
            }
          }
        }
        if (floatValue2 >= 0.0F && captureBounds2 != null) {
          captureBounds2.width();
          captureBounds2.height();
          this.getAmount();
          int width3 = Math.max(Math.round(captureBounds2.width() * 0.5F), 1);
          int height3 = Math.max(Math.round(captureBounds2.height() * 0.5F), 1);
          SimpleFramebuffer blurGlobalWorldSimpleFramebuffer2 =
              this.blurGlobalWorldSimpleFramebuffer;
          this.blurGlobalWorldSimpleFramebuffer =
              this.computeSimpleFramebuffer(
                  blurGlobalWorldSimpleFramebuffer2,
                  "waterclient_blur_global_world",
                  width3,
                  height3);
          if (this.blurGlobalWorldSimpleFramebuffer != null) {
            if (this.blurGlobalWorldSimpleFramebuffer.getColorAttachmentView() != null) {
              this.secondaryEnabled = true;
              this.primaryAmount = floatValue2;
              this.primaryCaptureBounds = captureBounds2;
              TextureSetup textureSetup2 =
                  TextureSetup.of(
                      this.blurGlobalWorldSimpleFramebuffer.getColorAttachmentView(), sampler);
              for (BatchedBlurRenderer.QueuedBlur queuedBlur3 : this.queuedBlurs) {
                if (queuedBlur3.isEnabled() && queuedBlur3.isPrimaryEnabled()) {
                  BlurVertexLayout blurVertexLayout3 = queuedBlur3.getBlurVertexLayout();
                  blurVertexLayout3.intensity = captureBounds2.x();
                  blurVertexLayout3.intensityAmount = captureBounds2.y();
                  blurVertexLayout3.primaryIntensity = captureBounds2.width();
                  blurVertexLayout3.secondaryIntensity = captureBounds2.height();
                  blurVertexLayout3.textureSetup = textureSetup2;
                }
              }
              this.tertiaryEnabled = true;
            }
          }
        }
        int index = 0;
        while (true) {
          if (index >= this.queuedBlurs.size() || index >= 64) {
            return;
          }
          BatchedBlurRenderer.QueuedBlur queuedBlur4 = this.queuedBlurs.get(index);
          if (!queuedBlur4.isEnabled()) {
            BlurVertexLayout blurVertexLayout4 = queuedBlur4.getBlurVertexLayout();
            BatchedBlurRenderer batchedBlurRenderer = this;
            BatchedBlurRenderer.CaptureBounds window2 =
                this.getWindow(queuedBlur4, instance, framebuffer);
            if (window2 != null) {
              queuedBlur4.getBlurCommand().blurRadius();
              window2.width();
              window2.height();
              this.getAmount();
              int width4 = Math.max(Math.round(window2.width() * 0.5F), 1);
              int height4 = Math.max(Math.round(window2.height() * 0.5F), 1);
              batchedBlurRenderer = this;
              SimpleFramebuffer set = this.getSet(index, width4, height4);
              if (set != null && set.getColorAttachmentView() != null) {
                queuedBlur4.setCaptureBounds(window2);
                blurVertexLayout4.intensity = window2.x();
                blurVertexLayout4.intensityAmount = window2.y();
                blurVertexLayout4.primaryIntensity = window2.width();
                blurVertexLayout4.secondaryIntensity = window2.height();
                blurVertexLayout4.textureSetup =
                    TextureSetup.of(set.getColorAttachmentView(), sampler);
                this.tertiaryEnabled = true;
              }
            }
          }
          index++;
        }
      } else {
        this.queuedBlurs.clear();
      }
    }
  }

  public void prepareGuiDraw() {
    if (!this.tertiaryEnabled) {
      this.queuedBlurs.clear();
    } else {
      MinecraftClient instance = MinecraftClient.getInstance();
      Framebuffer framebuffer = instance == null ? null : instance.getFramebuffer();
      if (framebuffer != null && framebuffer.getColorAttachmentView() != null) {
        Framebuffer framebuffer2 = SharedGuiCompositor.worldBackdropSource(framebuffer);
        if (this.primaryEnabled) {
          if (this.blurGlobalSimpleFramebuffer != null) {
            SimpleFramebuffer blurGlobalSimpleFramebuffer2 = this.blurGlobalSimpleFramebuffer;
            BatchedBlurRenderer.CaptureBounds captureBounds2 =
                new BatchedBlurRenderer.CaptureBounds(
                    0, 0, framebuffer.textureWidth, framebuffer.textureHeight);
            float amount2 = this.amount;
            this.getColorAttachmentView(
                64, framebuffer, blurGlobalSimpleFramebuffer2, captureBounds2, amount2);
          }
        }
        if (this.secondaryEnabled) {
          if (this.blurGlobalWorldSimpleFramebuffer != null) {
            if (this.primaryCaptureBounds != null) {
              float primaryAmount2 = this.primaryAmount;
              BatchedBlurRenderer.CaptureBounds primaryCaptureBounds2 = this.primaryCaptureBounds;
              SimpleFramebuffer blurGlobalWorldSimpleFramebuffer2 =
                  this.blurGlobalWorldSimpleFramebuffer;
              this.getColorAttachmentView(
                  65,
                  framebuffer2,
                  blurGlobalWorldSimpleFramebuffer2,
                  primaryCaptureBounds2,
                  primaryAmount2);
            }
          }
        }
        int index = 0;
        while (true) {
          if (index >= this.queuedBlurs.size() || index >= 64) {
            this.queuedBlurs.clear();
            return;
          }
          BatchedBlurRenderer.QueuedBlur queuedBlur = this.queuedBlurs.get(index);
          if (!queuedBlur.isEnabled()) {
            BatchedBlurRenderer.CaptureBounds captureBounds5 = queuedBlur.getCaptureBounds();
            SimpleFramebuffer simpleFramebuffer3;
            if (index < this.simpleFramebuffers.size()) {
              simpleFramebuffer3 = this.simpleFramebuffers.get(index);
            } else {
              simpleFramebuffer3 = null;
            }
            SimpleFramebuffer simpleFramebuffer4 = simpleFramebuffer3;
            if (captureBounds5 != null && simpleFramebuffer4 != null) {
              Framebuffer framebuffer3 = queuedBlur.isPrimaryEnabled() ? framebuffer2 : framebuffer;
              float floatValue = queuedBlur.getBlurCommand().blurRadius();
              this.getColorAttachmentView(
                  index, framebuffer3, simpleFramebuffer4, captureBounds5, floatValue);
            }
          }
          index++;
        }
      } else {
        this.queuedBlurs.clear();
      }
    }
  }

  public void recaptureWorldBackdrop() {
    if (this.secondaryEnabled) {
      if (this.blurGlobalWorldSimpleFramebuffer != null) {
        if (this.primaryCaptureBounds != null) {
          if (this.blurGlobalWorldSimpleFramebuffer.getColorAttachmentView() != null) {
            Framebuffer framebuffer = SharedGuiCompositor.worldSnapshotWithPanels();
            if (framebuffer != null && framebuffer.getColorAttachmentView() != null) {
              float primaryAmount2 = this.primaryAmount;
              BatchedBlurRenderer.CaptureBounds primaryCaptureBounds2 = this.primaryCaptureBounds;
              SimpleFramebuffer blurGlobalWorldSimpleFramebuffer2 =
                  this.blurGlobalWorldSimpleFramebuffer;
              this.getColorAttachmentView(
                  65,
                  framebuffer,
                  blurGlobalWorldSimpleFramebuffer2,
                  primaryCaptureBounds2,
                  primaryAmount2);
              return;
            }
            return;
          }
        }
      }
    }
  }

  public void recaptureBackdrop() {
    if (this.primaryEnabled) {
      if (this.blurGlobalSimpleFramebuffer != null) {
        if (this.blurGlobalSimpleFramebuffer.getColorAttachmentView() != null) {
          MinecraftClient instance = MinecraftClient.getInstance();
          Framebuffer framebuffer = instance == null ? null : instance.getFramebuffer();
          if (framebuffer != null && framebuffer.getColorAttachmentView() != null) {
            SimpleFramebuffer blurGlobalSimpleFramebuffer2 = this.blurGlobalSimpleFramebuffer;
            BatchedBlurRenderer.CaptureBounds captureBounds2 =
                new BatchedBlurRenderer.CaptureBounds(
                    0, 0, framebuffer.textureWidth, framebuffer.textureHeight);
            float amount2 = this.amount;
            this.getColorAttachmentView(
                64, framebuffer, blurGlobalSimpleFramebuffer2, captureBounds2, amount2);
            return;
          }
          return;
        }
      }
    }
  }

  public void prepareBuffers() {
    if (!this.blurCaptures.isEmpty()) {
      if (this.quaternaryEnabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var blurCaptures2 = this.blurCaptures;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, blurCaptures2);
          RenderSystem.getDevice()
              .createCommandEncoder()
              .writeToBuffer(gpuBuffer2.slice(0L, source.remaining()), source);
          this.quaternaryEnabled = false;
        } catch (RuntimeException failure) {
          this.quaternaryEnabled = true;
        }
        return;
      }
    }
  }

  public void bindBlurParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.blurCaptures.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("BlurParamsArray", buffer);
        }
        return;
      }
    }
  }

  public void beginFrame(DrawContext drawContext2) {
    this.drawContext = drawContext2;
  }

  public void draw(DrawContext drawContext2, BlurCommand blurCommand2) {
    this.beginFrame(drawContext2);
    this.enqueue(blurCommand2);
    this.flush();
  }

  public static void isFinite(float floatValue, float floatValue2, float floatValue3) {
    if (Float.isFinite(floatValue) && Float.isFinite(floatValue2) && Float.isFinite(floatValue3)) {
      intensity = max(floatValue, 0.0F, 1.0F);
      intensityAmount = max(floatValue2, 0.0F, 1.0F);
      primaryIntensity = max(floatValue3, 0.0F, 1.0F);
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.primaryGpuBuffer != null) {
      if (!this.primaryGpuBuffer.isClosed()) {
        if (this.primaryGpuBuffer.size() >= 24576L) {
          return this.primaryGpuBuffer;
        }
      }
    }
    this.resetPrimaryGpuBuffer();
    try {
      this.primaryGpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_blur_params", 136, 24576L);
      return this.primaryGpuBuffer;
    } catch (RuntimeException failure) {
      return null;
    }
  }

  private int getCount() {
    return 2;
  }

  private float getAmount() {
    return 0.5F;
  }

  private BuiltBuffer end(BufferAllocator allocator) {
    BufferBuilder bufferBuilder =
        new BufferBuilder(allocator, DrawMode.QUADS, VertexFormats.POSITION);
    bufferBuilder.vertex(-1.0F, -1.0F, 0.0F);
    bufferBuilder.vertex(-1.0F, 1.0F, 0.0F);
    bufferBuilder.vertex(1.0F, 1.0F, 0.0F);
    bufferBuilder.vertex(1.0F, -1.0F, 0.0F);
    return bufferBuilder.end();
  }

  private GpuBuffer ensureKawaseParamsBuffer() {
    label13:
    {
      if (this.secondaryGpuBuffer != null) {
        if (!this.secondaryGpuBuffer.isClosed()) {
          if (this.secondaryGpuBuffer.size() >= 48L) {
            break label13;
          }
        }
      }
      this.resetSecondaryGpuBuffer();
      this.secondaryGpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_kawase_params", 136, 48L);
    }
    return this.secondaryGpuBuffer;
  }

  private void computeSimpleFramebuffer(
      int commandSuggestionScroll, int intValue, int intValue2, int intValue3) {
    while (true) {
      if (this.simpleFramebuffersList.size() > commandSuggestionScroll) {
        SimpleFramebuffer[] simpleFramebufferArray =
            this.simpleFramebuffersList.get(commandSuggestionScroll);
        SimpleFramebuffer[] simpleFramebufferArray2 =
            this.primarySimpleFramebuffers.get(commandSuggestionScroll);
        int intValue4 = Math.max(intValue, 1);
        int intValue5 = Math.max(intValue2, 1);
        for (int index = 0; index < intValue3; index++) {
          SimpleFramebuffer simpleFramebuffer = simpleFramebufferArray[index];
          String text = "waterclient_blur_down_" + commandSuggestionScroll + "_" + index;
          BatchedBlurRenderer batchedBlurRenderer = this;
          simpleFramebufferArray[index] =
              this.computeSimpleFramebuffer(simpleFramebuffer, text, intValue4, intValue5);
          if (index < intValue3 - 1) {
            simpleFramebuffer = simpleFramebufferArray2[index];
            text = "waterclient_blur_up_" + commandSuggestionScroll + "_" + index;
            batchedBlurRenderer = this;
            simpleFramebufferArray2[index] =
                this.computeSimpleFramebuffer(simpleFramebuffer, text, intValue4, intValue5);
          }
          intValue4 = Math.max(intValue4 / 2, 1);
          intValue5 = Math.max(intValue5 / 2, 1);
        }
        return;
      }
      this.simpleFramebuffersList.add(new SimpleFramebuffer[4]);
      this.primarySimpleFramebuffers.add(new SimpleFramebuffer[4]);
    }
  }

  private void resetSecondaryGpuBuffer() {
    if (this.secondaryGpuBuffer != null) {
      this.secondaryGpuBuffer.close();
      Object value = null;
      this.secondaryGpuBuffer = (GpuBuffer) value;
    }
  }

  private void getColorAttachmentView(
      int commandSuggestionScroll,
      Framebuffer framebuffer,
      SimpleFramebuffer simpleFramebuffer,
      BatchedBlurRenderer.CaptureBounds captureBounds2,
      float floatValue) {
    if (simpleFramebuffer != null && captureBounds2 != null) {
      int intValue;
      if (this.count > 0) {
        intValue = this.count;
      } else {
        intValue = this.getCount();
      }
      int intValue2 = intValue;
      int textureHeight = simpleFramebuffer.textureHeight;
      int textureWidth = simpleFramebuffer.textureWidth;
      this.computeSimpleFramebuffer(commandSuggestionScroll, textureWidth, textureHeight, intValue);
      SimpleFramebuffer[] simpleFramebufferArray =
          this.simpleFramebuffersList.get(commandSuggestionScroll);
      SimpleFramebuffer[] simpleFramebufferArray2 =
          this.primarySimpleFramebuffers.get(commandSuggestionScroll);
      float floatValue2 = floatValue / 18.0F;
      float floatValue3 = max(floatValue2, 0.15F, 3.0F);
      GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
      GpuTextureView colorAttachmentView = framebuffer.getColorAttachmentView();
      int textureWidth2 = framebuffer.textureWidth;
      int textureHeight2 = framebuffer.textureHeight;
      float floatValue4 = (float) captureBounds2.x() / Math.max(framebuffer.textureWidth, 1);
      float floatValue5 = (float) captureBounds2.y() / Math.max(framebuffer.textureHeight, 1);
      float floatValue6 = (float) captureBounds2.width() / Math.max(framebuffer.textureWidth, 1);
      float floatValue7 = (float) captureBounds2.height() / Math.max(framebuffer.textureHeight, 1);
      for (int index = 0; index < intValue2; index++) {
        SimpleFramebuffer simpleFramebuffer2 = simpleFramebufferArray[index];
        RenderPipeline renderPipeline = pipelineKawaseDownRenderPipeline;
        this.renderKawasePass(
            renderPipeline,
            colorAttachmentView,
            textureWidth2,
            textureHeight2,
            simpleFramebuffer2,
            floatValue3,
            floatValue4,
            floatValue5,
            floatValue6,
            floatValue7,
            sampler);
        colorAttachmentView = simpleFramebuffer2.getColorAttachmentView();
        textureWidth2 = simpleFramebuffer2.textureWidth;
        textureHeight2 = simpleFramebuffer2.textureHeight;
        floatValue4 = 0.0F;
        floatValue5 = 0.0F;
        floatValue6 = 1.0F;
        floatValue7 = 1.0F;
      }
      for (int index2 = intValue2 - 2; index2 >= 0; index2--) {
        SimpleFramebuffer simpleFramebuffer3 = simpleFramebufferArray2[index2];
        RenderPipeline renderPipeline2 = pipelineKawaseUpRenderPipeline;
        this.renderKawasePass(
            renderPipeline2,
            colorAttachmentView,
            textureWidth2,
            textureHeight2,
            simpleFramebuffer3,
            floatValue3,
            0.0F,
            0.0F,
            1.0F,
            1.0F,
            sampler);
        colorAttachmentView = simpleFramebuffer3.getColorAttachmentView();
        textureWidth2 = simpleFramebuffer3.textureWidth;
        textureHeight2 = simpleFramebuffer3.textureHeight;
      }
      RenderPipeline renderPipeline3 = pipelineKawaseUpRenderPipeline;
      this.renderKawasePass(
          renderPipeline3,
          colorAttachmentView,
          textureWidth2,
          textureHeight2,
          simpleFramebuffer,
          floatValue3,
          0.0F,
          0.0F,
          1.0F,
          1.0F,
          sampler);
    }
  }

  private void resetPrimaryGpuBuffer() {
    if (this.primaryGpuBuffer != null) {
      this.primaryGpuBuffer.close();
      Object value = null;
      this.primaryGpuBuffer = (GpuBuffer) value;
    }
  }

  private ByteBuffer calloc(MemoryStack memoryStack, List list) {
    int size = Math.max(1, list.size()) * 3 * 4 * 4;
    ByteBuffer byteBuffer = memoryStack.calloc(size);
    for (int index = 0; index < list.size(); index++) {
      BatchedBlurRenderer.BlurCapture blurCapture =
          (BatchedBlurRenderer.BlurCapture) list.get(index);
      BlurCommand blurCommand2 = blurCapture.blur();
      BlurVertexLayout blurVertexLayout2 = blurCapture.capture();
      int intValue = index * 3 * 4 * 4;
      byteBuffer.putFloat(intValue, blurCommand2.radiusTopLeft());
      byteBuffer.putFloat(intValue + 4, blurCommand2.radiusTopRight());
      byteBuffer.putFloat(intValue + 8, blurCommand2.radiusBottomRight());
      byteBuffer.putFloat(intValue + 12, blurCommand2.radiusBottomLeft());
      byteBuffer.putFloat(intValue + 16, blurCommand2.width());
      byteBuffer.putFloat(intValue + 20, blurCommand2.height());
      byteBuffer.putFloat(intValue + 24, blurCommand2.smoothness());
      byteBuffer.putFloat(intValue + 28, blurCommand2.blurRadius());
      byteBuffer.putFloat(intValue + 32, blurVertexLayout2.intensity);
      byteBuffer.putFloat(intValue + 36, blurVertexLayout2.intensityAmount);
      byteBuffer.putFloat(intValue + 40, blurVertexLayout2.primaryIntensity);
      byteBuffer.putFloat(intValue + 44, blurVertexLayout2.secondaryIntensity);
    }
    byteBuffer.position(0);
    return byteBuffer;
  }

  private BatchedBlurRenderer.CaptureBounds getWindow(
      BatchedBlurRenderer.QueuedBlur queuedBlur,
      MinecraftClient minecraftClient,
      Framebuffer framebuffer) {
    Window window = minecraftClient.getWindow();
    int intValue = Math.max(window.getScaledWidth(), 1);
    int intValue2 = Math.max(window.getScaledHeight(), 1);
    float floatValue = (float) framebuffer.textureWidth / intValue;
    float floatValue2 = (float) framebuffer.textureHeight / intValue2;
    BlurCommand blurCommand2 = queuedBlur.getBlurCommand();
    float window2 = GuiTransforms.getWindow(Math.max(16.0F, blurCommand2.blurRadius() * 2.0F));
    ScreenRect other =
        new ScreenRect(
                Math.round(blurCommand2.x()),
                Math.round(blurCommand2.y()),
                Math.round(blurCommand2.width()),
                Math.round(blurCommand2.height()))
            .transformEachVertex(queuedBlur.getMatrix3X2F());
    if (queuedBlur.getScreenRect() != null
        && (other = queuedBlur.getScreenRect().intersection(other)) == null) {
      return null;
    }
    float floatValue3 = other.getLeft() - window2;
    float floatValue4 = intValue;
    float floatValue6 = max(floatValue3, 0.0F, floatValue4);
    floatValue3 = other.getTop() - window2;
    float floatValue7 = intValue2;
    float floatValue9 = max(floatValue3, 0.0F, floatValue7);
    floatValue3 = other.getRight() + window2;
    float floatValue10 = floatValue6 + 1.0F;
    float floatValue11 = intValue;
    float floatValue13 = max(floatValue3, floatValue10, floatValue11);
    floatValue3 = other.getBottom() + window2;
    floatValue10 = floatValue9 + 1.0F;
    float floatValue14 = intValue2;
    float floatValue16 = max(floatValue3, floatValue10, floatValue14);
    int intValue3 = (int) Math.floor(floatValue6 * floatValue);
    int intValue4 = computeCount(intValue3);
    int intValue5 = framebuffer.textureWidth - 1;
    int x2 = max(intValue4, 0, intValue5);
    int intValue6 = (int) Math.ceil(floatValue13 * floatValue);
    int intValue7 = computeCountWithCount(intValue6);
    int textureWidth = framebuffer.textureWidth;
    int intValue8 = max(intValue7, (x2 + 1), textureWidth);
    int intValue9 = (int) Math.floor((intValue2 - floatValue16) * floatValue2);
    int intValue10 = computeCount(intValue9);
    int intValue11 = framebuffer.textureHeight - 1;
    int y2 = max(intValue10, 0, intValue11);
    int intValue12 = (int) Math.ceil((intValue2 - floatValue9) * floatValue2);
    int intValue13 = computeCountWithCount(intValue12);
    int textureHeight = framebuffer.textureHeight;
    int intValue14 = max(intValue13, (y2 + 1), textureHeight);
    int width2 = Math.max(intValue8 - x2, 1);
    int height2 = Math.max(intValue14 - y2, 1);
    return new BatchedBlurRenderer.CaptureBounds(x2, y2, width2, height2);
  }

  private SimpleFramebuffer getSet(int commandSuggestionScroll, int width2, int height2) {
    if (width2 > 0 && height2 > 0) {
      while (true) {
        if (this.simpleFramebuffers.size() > commandSuggestionScroll) {
          SimpleFramebuffer simpleFramebuffer =
              this.simpleFramebuffers.get(commandSuggestionScroll);
          String name = "waterclient_blur_result_" + commandSuggestionScroll;
          simpleFramebuffer =
              this.computeSimpleFramebuffer(simpleFramebuffer, name, width2, height2);
          this.simpleFramebuffers.set(commandSuggestionScroll, simpleFramebuffer);
          return simpleFramebuffer;
        }
        this.simpleFramebuffers.add(null);
      }
    } else {
      return null;
    }
  }

  private GpuBuffer ensureParamsBuffer() {
    if (this.quaternaryEnabled) {
      this.prepareBuffers();
    }
    if (!this.quaternaryEnabled) {
      if (this.primaryGpuBuffer != null) {
        return this.primaryGpuBuffer;
      }
    }
    if (this.quaternaryEnabled) {
      this.resetPrimaryGpuBuffer();
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        var blurCaptures2 = this.blurCaptures;
        MemoryStack memoryStack2 = memoryStack;
        ByteBuffer data = this.calloc(memoryStack2, blurCaptures2);
        this.primaryGpuBuffer =
            RenderSystem.getDevice().createBuffer(() -> "waterclient_blur_params", 136, data);
      }
      this.quaternaryEnabled = false;
      return this.primaryGpuBuffer;
    } else {
      label46:
      {
        if (this.primaryGpuBuffer != null) {
          if (!this.primaryGpuBuffer.isClosed()) {
            if (this.primaryGpuBuffer.size() >= 24576L) {
              break label46;
            }
          }
        }
        this.resetPrimaryGpuBuffer();
        this.primaryGpuBuffer =
            RenderSystem.getDevice().createBuffer(() -> "waterclient_blur_params", 136, 24576L);
      }
      return this.primaryGpuBuffer;
    }
  }

  private SimpleFramebuffer computeSimpleFramebuffer(
      SimpleFramebuffer simpleFramebuffer, String name, int width2, int height2) {
    if (simpleFramebuffer == null) {
      return new SimpleFramebuffer(name, width2, height2, false);
    }
    if (simpleFramebuffer.textureWidth != width2 || simpleFramebuffer.textureHeight != height2) {
      simpleFramebuffer.resize(width2, height2);
    }
    return simpleFramebuffer;
  }

  private GpuBuffer ensureFullscreenQuadBuffer() {
    if (this.gpuBuffer != null) {
      return this.gpuBuffer;
    }
    try (BufferAllocator bufferAllocator =
        new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize())) {
      BufferAllocator allocator = bufferAllocator;
      BuiltBuffer builtBuffer = this.end(allocator);
      GpuBuffer gpuBuffer2;
      try {
        GpuBuffer gpuBuffer3;
        GpuBuffer gpuBuffer4 =
            gpuBuffer3 =
                RenderSystem.getDevice()
                    .createBuffer(
                        () -> "waterclient_blur_fullscreen_quad", 32, builtBuffer.getBuffer());
        this.gpuBuffer = gpuBuffer3;
        gpuBuffer2 = gpuBuffer4;
        if (builtBuffer == null) {
          return gpuBuffer2;
        }
      } catch (Throwable failure) {
        if (builtBuffer != null) {
          try {
            builtBuffer.close();
          } catch (Throwable failure2) {
            failure.addSuppressed(failure2);
          }
        }
        throw failure;
      }
      builtBuffer.close();
      return gpuBuffer2;
    }
  }

  private void renderKawasePass(
      RenderPipeline pipeline2,
      GpuTextureView gpuTextureView,
      int intValue,
      int intValue2,
      SimpleFramebuffer simpleFramebuffer,
      float floatValue,
      float intensity2,
      float intensity3,
      float intensity4,
      float intensity5,
      GpuSampler sampler) {
    if (gpuTextureView != null && simpleFramebuffer != null) {
      GpuBuffer buffer = this.ensureFullscreenQuadBuffer();
      if (buffer != null) {
        CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
        ShapeIndexBuffer sequentialBuffer = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
        GpuBuffer indexBuffer = sequentialBuffer.getIndexBuffer(6);
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          ByteBuffer source = memoryStack.calloc(48);
          source.putFloat(0, intensity2);
          source.putFloat(4, intensity3);
          source.putFloat(8, intensity4);
          source.putFloat(12, intensity5);
          source.putFloat(16, floatValue / Math.max(intValue, 1));
          source.putFloat(20, floatValue / Math.max(intValue2, 1));
          source.putFloat(32, intensity);
          source.putFloat(36, intensityAmount);
          source.putFloat(40, primaryIntensity);
          source.putFloat(44, 1.0F);
          source.position(0);
          GpuBuffer buffer2 = this.ensureKawaseParamsBuffer();
          if (buffer2 == null) {
            return;
          }
          commandEncoder.writeToBuffer(buffer2.slice(0L, 48L), source);
          try (RenderPass renderPass =
              commandEncoder.createRenderPass(
                  () -> "waterclient_kawase_blur",
                  simpleFramebuffer.getColorAttachmentView(),
                  OptionalInt.of(0),
                  null,
                  OptionalDouble.empty())) {
            renderPass.setPipeline(pipeline2);
            renderPass.bindTexture("Sampler0", gpuTextureView, sampler);
            renderPass.setUniform("KawaseParams", buffer2);
            renderPass.setVertexBuffer(0, buffer);
            renderPass.setIndexBuffer(indexBuffer, sequentialBuffer.getIndexType());
            renderPass.drawIndexed(0, 0, 6, 1);
          }
        }
      }
    }
  }

  private static void clear(List list) {
    for (SimpleFramebuffer[] simpleFramebufferArray :
        (java.lang.Iterable<SimpleFramebuffer[]>) (java.lang.Iterable<?>) list) {
      for (int index = 0; index < simpleFramebufferArray.length; index++) {
        if (simpleFramebufferArray[index] != null) {
          simpleFramebufferArray[index].delete();
          simpleFramebufferArray[index] = null;
        }
      }
    }
    list.clear();
  }

  public static void resetEnabled() {
    enabled = false;
  }

  public static void resetEnabledForBatchedBlurRenderer() {
    enabled = true;
  }

  private static int max(int intValue, int intValue2, int intValue3) {
    return Math.max(intValue2, Math.min(intValue3, intValue));
  }

  private static int computeCount(int intValue) {
    return Math.floorDiv(intValue, 8) * 8;
  }

  private static int computeCountWithCount(int intValue) {
    return -Math.floorDiv(-intValue, 8) * 8;
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/batched_blur"));
    builder = builder.withVertexShader(of("ui/batched_blur/batched_blur"));
    pipeline =
        builder
            .withFragmentShader(of("ui/batched_blur/batched_blur"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("BlurParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/kawase_down"));
    builder = builder.withVertexShader(of("ui/kawase/down"));
    pipelineKawaseDownRenderPipeline =
        builder
            .withFragmentShader(of("ui/kawase/down"))
            .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/kawase_up"));
    builder = builder.withVertexShader(of("ui/kawase/down"));
    pipelineKawaseUpRenderPipeline =
        builder
            .withFragmentShader(of("ui/kawase/up"))
            .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}

  public record BlurCapture(BlurCommand blur, BlurVertexLayout capture) {
    public BlurCommand blur() {
      return this.blur;
    }

    public BlurVertexLayout capture() {
      return this.capture;
    }
  }

  public record CaptureBounds(int x, int y, int width, int height) {
    public int x() {
      return this.x;
    }

    public int y() {
      return this.y;
    }

    public int width() {
      return this.width;
    }

    public int height() {
      return this.height;
    }
  }

  public static final class QueuedBlur {
    private final BlurCommand blurCommand;
    private final Matrix3x2f matrix3X2F;
    private final ScreenRect screenRect;
    private final BlurVertexLayout blurVertexLayout;
    private final boolean enabled;
    private final boolean primaryEnabled;
    private BatchedBlurRenderer.CaptureBounds captureBounds;

    private QueuedBlur(
        BlurCommand blurCommand2,
        Matrix3x2f matrix3X2F2,
        ScreenRect screenRect2,
        BlurVertexLayout blurVertexLayout2,
        boolean enabled2,
        boolean primaryEnabled2) {
      this.blurCommand = blurCommand2;
      this.matrix3X2F = matrix3X2F2;
      this.screenRect = screenRect2;
      this.blurVertexLayout = blurVertexLayout2;
      this.enabled = enabled2;
      this.primaryEnabled = primaryEnabled2;
    }

    BatchedBlurRenderer.CaptureBounds getCaptureBounds() {
      return this.captureBounds;
    }

    Matrix3x2f getMatrix3X2F() {
      return this.matrix3X2F;
    }

    ScreenRect getScreenRect() {
      return this.screenRect;
    }

    BlurCommand getBlurCommand() {
      return this.blurCommand;
    }

    void setCaptureBounds(BatchedBlurRenderer.CaptureBounds captureBounds2) {
      this.captureBounds = captureBounds2;
    }

    BlurVertexLayout getBlurVertexLayout() {
      return this.blurVertexLayout;
    }

    boolean isEnabled() {
      return this.enabled;
    }

    boolean isPrimaryEnabled() {
      return this.primaryEnabled;
    }
  }
}
