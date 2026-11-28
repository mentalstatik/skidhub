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
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;
import water.client.module.FeatureModule;

public final class GlowRenderer implements AutoCloseable {
  private static volatile GlowRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private static final RenderPipeline pipelineGlowShapeRenderPipeline;
  private static final RenderPipeline pipelineGlowSourceRenderPipeline;
  private static final RenderPipeline pipelineGlowBlurDownRenderPipeline;
  private static final RenderPipeline pipelineGlowBlurUpRenderPipeline;
  private static final RenderPipeline pipelineGlowCutoutRenderPipeline;
  private final List<SimpleFramebuffer[]> simpleFramebuffers = new ArrayList<>(224);
  private final List<SimpleFramebuffer[]> simpleFramebuffersList = new ArrayList<>(224);
  private final List<SimpleFramebuffer> primarySimpleFramebuffers = new ArrayList<>(224);
  private final List<SimpleFramebuffer> secondarySimpleFramebuffers = new ArrayList<>(224);
  private final List<SimpleFramebuffer> tertiarySimpleFramebuffers = new ArrayList<>(224);
  private final List<GlowRenderer.GlowCapture> glowCaptures = new ArrayList<>(32);
  private final List<GlowCommand> glowCommands = new ArrayList<>(32);
  private final List<GlowVertexLayout> glowVertexLayouts = new ArrayList<>(32);
  private int[] countArray;
  private int[] primaryCountArray;
  private int[] secondaryCountArray;
  private int[] tertiaryCountArray;
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private GpuBuffer primaryGpuBuffer;
  private GpuBuffer secondaryGpuBuffer;
  private boolean enabled;
  private boolean primaryEnabled;
  private final GlowVertexLayout glowVertexLayout;

  private GlowRenderer() {
    this.countArray = (new int[224]);
    this.primaryCountArray = (new int[224]);
    this.secondaryCountArray = (new int[224]);
    this.tertiaryCountArray = (new int[224]);
    this.enabled = true;
    this.glowVertexLayout = new GlowVertexLayout();
  }

  public void flush() {
    Object value = null;
    this.drawContext = (DrawContext) value;
  }

  private static float max(float floatValue) {
    return Math.max(0.5F, Math.min(4.0F, floatValue));
  }

  public static GlowRenderer getGlowRenderer() {
    GlowRenderer glowRenderer = INSTANCE;
    if (glowRenderer != null) {
      return glowRenderer;
    }
    synchronized (GlowRenderer.class) {
      glowRenderer = INSTANCE;
      if (glowRenderer != null) {
        return glowRenderer;
      }
      INSTANCE = (glowRenderer = new GlowRenderer());
      return glowRenderer;
    }
  }

  @Override
  public void close() {
    this.glowCommands.clear();
    Object value = null;
    this.drawContext = (DrawContext) value;
    this.resetGpuBuffer();
    this.resetPrimaryGpuBuffer();
    if (this.secondaryGpuBuffer != null) {
      this.secondaryGpuBuffer.close();
      Object value2 = null;
      this.secondaryGpuBuffer = (GpuBuffer) value2;
    }
    for (SimpleFramebuffer simpleFramebuffer : this.primarySimpleFramebuffers) {
      if (simpleFramebuffer != null) {
        simpleFramebuffer.delete();
      }
    }
    for (SimpleFramebuffer simpleFramebuffer2 : this.secondarySimpleFramebuffers) {
      if (simpleFramebuffer2 != null) {
        simpleFramebuffer2.delete();
      }
    }
    for (SimpleFramebuffer simpleFramebuffer3 : this.tertiarySimpleFramebuffers) {
      if (simpleFramebuffer3 != null) {
        simpleFramebuffer3.delete();
      }
    }
    this.primarySimpleFramebuffers.clear();
    this.secondarySimpleFramebuffers.clear();
    this.tertiarySimpleFramebuffers.clear();
    var simpleFramebuffers2 = this.simpleFramebuffers;
    clear(simpleFramebuffers2);
    var simpleFramebuffersList2 = this.simpleFramebuffersList;
    clear(simpleFramebuffersList2);
    FeatureModule.ensureInitialized();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(GlowCommand glow2) {
    DrawContext drawContext2 = this.drawContext;
    this.getMatrices(drawContext2, glow2);
  }

  private void getMatrices(DrawContext drawContext2, GlowCommand glow2) {
    if (drawContext2 != null && glow2 != null && glow2.visible()) {
      try {
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
        GlowVertexLayout capture2 = new GlowVertexLayout();
        if (this.glowCaptures.size() < 224) {
          capture2.count = this.glowCaptures.size();
          this.glowCaptures.add(new GlowRenderer.GlowCapture(glow2, capture2, matrices));
        }
        ((DrawContextMixin) drawContext2)
            .waterclient_getGuiRenderState()
            .addSimpleElement(new GlowRenderState(matrices, glow2, ScissorStack.peek(), capture2));
      } catch (RuntimeException failure) {
      }
    }
  }

  int reserve(GlowCommand glowCommand, GlowVertexLayout glowVertexLayout2) {
    int size = this.glowCommands.size();
    if (size >= 224) {
      return -1;
    }
    this.glowCommands.add(glowCommand);
    this.glowVertexLayouts.add(glowVertexLayout2);
    this.enabled = true;
    return size;
  }

  public static void resetINSTANCE() {
    GlowRenderer glowRenderer = INSTANCE;
    if (glowRenderer != null) {
      glowRenderer.close();
      Object value = null;
      INSTANCE = (GlowRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.glowCommands.clear();
    this.glowVertexLayouts.clear();
    this.enabled = false;
    this.primaryEnabled = false;
  }

  public void preparePending() {
    if (!this.glowCaptures.isEmpty()) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.getWindow() != null) {
        int count = this.getCount();
        int height = Math.max(256, Math.min(2048, (count + 256 - 1) / 256 * 256));
        GlowRenderer glowRenderer = this;
        SimpleFramebuffer simpleFramebufferForPrimarySimpleFramebuffers =
            this.computeSimpleFramebufferForPrimarySimpleFramebuffers(height);
        glowRenderer = this;
        SimpleFramebuffer simpleFramebufferForSecondarySimpleFramebuffers =
            this.computeSimpleFramebufferForSecondarySimpleFramebuffers(height);
        glowRenderer = this;
        SimpleFramebuffer simpleFramebuffer = this.computeSimpleFramebuffer(height);
        if (simpleFramebufferForPrimarySimpleFramebuffers != null
            && simpleFramebufferForSecondarySimpleFramebuffers != null
            && simpleFramebuffer != null) {
          GpuSampler sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
          glowRenderer = this;
          this.clearTarget(simpleFramebufferForPrimarySimpleFramebuffers);
          float floatValue = 0.0F;
          int index = 0;
          while (true) {
            if (index >= this.glowCaptures.size()) {
              float floatValue2 = floatValue / 20.0F;
              float floatValue3 = max(floatValue2) * 1.0F;
              glowRenderer = this;
              this.computeSimpleFramebufferForSimpleFramebuffers(height);
              SimpleFramebuffer[] simpleFramebufferArray = this.simpleFramebuffers.get(0);
              SimpleFramebuffer[] simpleFramebufferArray2 = this.simpleFramebuffersList.get(0);
              GpuTextureView colorAttachmentView =
                  simpleFramebufferForPrimarySimpleFramebuffers.getColorAttachmentView();
              int textureWidth = simpleFramebufferForPrimarySimpleFramebuffers.textureWidth;
              int textureHeight = simpleFramebufferForPrimarySimpleFramebuffers.textureHeight;
              for (int index2 = 0; index2 < 3; index2++) {
                SimpleFramebuffer simpleFramebuffer2 = simpleFramebufferArray[index2];
                RenderPipeline renderPipeline = pipelineGlowBlurDownRenderPipeline;
                glowRenderer = this;
                this.renderKawasePass(
                    renderPipeline,
                    colorAttachmentView,
                    textureWidth,
                    textureHeight,
                    simpleFramebuffer2,
                    floatValue3,
                    sampler);
                colorAttachmentView = simpleFramebufferArray[index2].getColorAttachmentView();
                textureWidth = simpleFramebufferArray[index2].textureWidth;
                textureHeight = simpleFramebufferArray[index2].textureHeight;
              }
              for (int index3 = 1; index3 >= 0; index3--) {
                SimpleFramebuffer simpleFramebuffer5 = simpleFramebufferArray2[index3];
                RenderPipeline renderPipeline2 = pipelineGlowBlurUpRenderPipeline;
                glowRenderer = this;
                this.renderKawasePass(
                    renderPipeline2,
                    colorAttachmentView,
                    textureWidth,
                    textureHeight,
                    simpleFramebuffer5,
                    floatValue3,
                    sampler);
                colorAttachmentView = simpleFramebufferArray2[index3].getColorAttachmentView();
                textureWidth = simpleFramebufferArray2[index3].textureWidth;
                textureHeight = simpleFramebufferArray2[index3].textureHeight;
              }
              RenderPipeline renderPipeline3 = pipelineGlowBlurUpRenderPipeline;
              glowRenderer = this;
              this.renderKawasePass(
                  renderPipeline3,
                  colorAttachmentView,
                  textureWidth,
                  textureHeight,
                  simpleFramebufferForSecondarySimpleFramebuffers,
                  floatValue3,
                  sampler);
              glowRenderer = this;
              this.renderCutoutPass(
                  simpleFramebufferForSecondarySimpleFramebuffers,
                  simpleFramebufferForPrimarySimpleFramebuffers,
                  simpleFramebuffer,
                  sampler);
              TextureSetup textureSetup =
                  TextureSetup.of(simpleFramebuffer.getColorAttachmentView(), sampler);
              int index4 = 0;
              while (true) {
                if (index4 >= this.glowCaptures.size()) {
                  this.glowCaptures.clear();
                  return;
                }
                this.glowCaptures.get(index4).capture().textureSetup = textureSetup;
                index4++;
              }
            }
            GlowRenderer.GlowCapture glowCapture;
            label54:
            {
              glowCapture = this.glowCaptures.get(index);
              if (this.secondaryCountArray[index] > 0) {
                if (this.tertiaryCountArray[index] > 0) {
                  GlowCommand glowCommand = glowCapture.glow();
                  GlowVertexLayout glowVertexLayout2 = glowCapture.capture();
                  int intValue7 = this.countArray[index];
                  int intValue8 = this.primaryCountArray[index];
                  int intValue9 = this.secondaryCountArray[index];
                  int intValue10 = this.tertiaryCountArray[index];
                  glowRenderer = this;
                  this.renderSourceShape(
                      index,
                      glowCommand,
                      glowVertexLayout2,
                      simpleFramebufferForPrimarySimpleFramebuffers,
                      intValue7,
                      intValue8,
                      intValue9,
                      intValue10,
                      height);
                  break label54;
                }
              }
              glowCapture.capture().intensity = 0.0F;
              glowCapture.capture().intensityAmount = 0.0F;
              glowCapture.capture().primaryIntensity = 0.0F;
              glowCapture.capture().secondaryIntensity = 0.0F;
            }
            floatValue = Math.max(floatValue, glowCapture.glow().radius());
            index++;
          }
        } else {
          this.glowCaptures.clear();
        }
      } else {
        this.glowCaptures.clear();
      }
    }
  }

  public boolean isGlowPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.glowCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2);
          RenderSystem.getDevice()
              .createCommandEncoder()
              .writeToBuffer(gpuBuffer2.slice(0L, source.remaining()), source);
          this.enabled = false;
        } catch (RuntimeException failure) {
          this.enabled = true;
        }
        return;
      }
    }
  }

  public void beginFrame(DrawContext drawContext2) {
    this.drawContext = drawContext2;
  }

  public void draw(DrawContext drawContext2, GlowCommand glow2) {
    this.beginFrame(drawContext2);
    this.enqueue(glow2);
    this.flush();
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.glowCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("GlowParamsArray", buffer);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 17920L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_glow_params", 136, 17920L);
      return this.gpuBuffer;
    } catch (RuntimeException failure) {
      return null;
    }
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
    if (this.primaryGpuBuffer != null) {
      if (!this.primaryGpuBuffer.isClosed()) {
        if (this.primaryGpuBuffer.size() >= 48L) {
          return this.primaryGpuBuffer;
        }
      }
    }
    this.resetPrimaryGpuBuffer();
    try {
      this.primaryGpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_glow_kawase_params", 136, 48L);
      return this.primaryGpuBuffer;
    } catch (RuntimeException failure) {
      return null;
    }
  }

  private void computeSimpleFramebufferForSimpleFramebuffers(int intValue) {
    while (true) {
      if (this.simpleFramebuffers.size() > 0) {
        SimpleFramebuffer[] simpleFramebufferArray = this.simpleFramebuffers.get(0);
        SimpleFramebuffer[] simpleFramebufferArray2 = this.simpleFramebuffersList.get(0);
        int intValue2 = Math.max(2048, 1);
        int intValue3 = Math.max(intValue, 1);
        for (int index = 0; index < 3; index++) {
          SimpleFramebuffer simpleFramebuffer = simpleFramebufferArray[index];
          String text = "waterclient_glow_down_0_" + index;
          GlowRenderer glowRenderer = this;
          simpleFramebufferArray[index] =
              this.computeSimpleFramebuffer(simpleFramebuffer, text, intValue2, intValue3);
          if (index < 2) {
            simpleFramebuffer = simpleFramebufferArray2[index];
            text = "waterclient_glow_up_0_" + index;
            glowRenderer = this;
            simpleFramebufferArray2[index] =
                this.computeSimpleFramebuffer(simpleFramebuffer, text, intValue2, intValue3);
          }
          intValue2 = Math.max(intValue2 / 2, 1);
          intValue3 = Math.max(intValue3 / 2, 1);
        }
        return;
      }
      this.simpleFramebuffers.add(new SimpleFramebuffer[4]);
      this.simpleFramebuffersList.add(new SimpleFramebuffer[4]);
    }
  }

  private void resetPrimaryGpuBuffer() {
    if (this.primaryGpuBuffer != null) {
      this.primaryGpuBuffer.close();
      Object value = null;
      this.primaryGpuBuffer = (GpuBuffer) value;
    }
  }

  private void resetGpuBuffer() {
    if (this.gpuBuffer != null) {
      this.gpuBuffer.close();
      Object value = null;
      this.gpuBuffer = (GpuBuffer) value;
    }
  }

  private ByteBuffer calloc(MemoryStack memoryStack) {
    int intValue = Math.max(1, this.glowCommands.size());
    ByteBuffer byteBuffer = memoryStack.calloc((intValue * 5 * 4 * 4));
    int index = 0;
    while (true) {
      if (index >= this.glowCommands.size()) {
        byteBuffer.position(0);
        return byteBuffer;
      }
      GlowCommand glowCommand = this.glowCommands.get(index);
      GlowVertexLayout glowVertexLayout2;
      if (index < this.glowVertexLayouts.size()) {
        glowVertexLayout2 = this.glowVertexLayouts.get(index);
      } else {
        glowVertexLayout2 = null;
      }
      float intensity = glowVertexLayout2 != null ? glowVertexLayout2.intensity : 0.0F;
      float intensity2 = glowVertexLayout2 != null ? glowVertexLayout2.intensityAmount : 0.0F;
      float intensity3 = glowVertexLayout2 != null ? glowVertexLayout2.primaryIntensity : 1.0F;
      float intensity4 = glowVertexLayout2 != null ? glowVertexLayout2.secondaryIntensity : 1.0F;
      applyGlowRenderer(
          byteBuffer, index, glowCommand, intensity, intensity2, intensity3, intensity4);
      index++;
    }
  }

  private SimpleFramebuffer computeSimpleFramebuffer(int height) {
    while (true) {
      if (this.tertiarySimpleFramebuffers.size() > 0) {
        SimpleFramebuffer simpleFramebuffer = this.tertiarySimpleFramebuffers.get(0);
        String text = "waterclient_glow_result_0";
        SimpleFramebuffer simpleFramebuffer4 =
            this.computeSimpleFramebuffer(simpleFramebuffer, text, 2048, height);
        this.tertiarySimpleFramebuffers.set(0, simpleFramebuffer4);
        return simpleFramebuffer4;
      }
      this.tertiarySimpleFramebuffers.add(null);
    }
  }

  private GpuBuffer ensureParamsBuffer() {
    if (!this.enabled) {
      if (this.gpuBuffer != null) {
        return this.gpuBuffer;
      }
    }
    this.prepareBuffers();
    if (!this.enabled) {
      if (this.gpuBuffer != null) {
        return this.gpuBuffer;
      }
    }
    this.resetGpuBuffer();
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_glow_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  private SimpleFramebuffer computeSimpleFramebuffer(
      SimpleFramebuffer simpleFramebuffer, String name, int width, int height) {
    if (simpleFramebuffer == null) {
      return new SimpleFramebuffer(name, width, height, false);
    }
    if (simpleFramebuffer.textureWidth != width || simpleFramebuffer.textureHeight != height) {
      simpleFramebuffer.resize(width, height);
    }
    return simpleFramebuffer;
  }

  private GpuBuffer ensureFullscreenQuadBuffer() {
    if (this.secondaryGpuBuffer != null) {
      return this.secondaryGpuBuffer;
    }
    try (BufferAllocator bufferAllocator =
        new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize())) {
      BufferAllocator allocator = bufferAllocator;
      try (BuiltBuffer builtBuffer = this.end(allocator)) {
        this.secondaryGpuBuffer =
            RenderSystem.getDevice()
                .createBuffer(
                    () -> "waterclient_glow_fullscreen_quad", 32, builtBuffer.getBuffer());
      }
    }
    return this.secondaryGpuBuffer;
  }

  private void renderKawasePass(
      RenderPipeline pipeline2,
      GpuTextureView gpuTextureView,
      int intValue,
      int intValue2,
      SimpleFramebuffer simpleFramebuffer,
      float floatValue,
      GpuSampler sampler) {
    if (gpuTextureView != null && simpleFramebuffer != null) {
      GpuBuffer buffer = this.ensureFullscreenQuadBuffer();
      if (buffer != null) {
        GpuBuffer buffer2 = this.ensureKawaseParamsBuffer();
        if (buffer2 != null) {
          CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
          ShapeIndexBuffer sequentialBuffer = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
          GpuBuffer indexBuffer = sequentialBuffer.getIndexBuffer(6);
          try (MemoryStack memoryStack = MemoryStack.stackPush()) {
            ByteBuffer source = memoryStack.calloc(48);
            source.putFloat(0, 0.0F);
            source.putFloat(4, 0.0F);
            source.putFloat(8, 1.0F);
            source.putFloat(12, 1.0F);
            source.putFloat(16, floatValue / Math.max(intValue, 1));
            source.putFloat(20, floatValue / Math.max(intValue2, 1));
            source.putFloat(32, 0.0F);
            source.putFloat(36, 0.0F);
            source.putFloat(40, 0.0F);
            source.putFloat(44, 0.0F);
            source.position(0);
            commandEncoder.writeToBuffer(buffer2.slice(0L, 48L), source);
          }
          try (RenderPass renderPass =
              commandEncoder.createRenderPass(
                  () -> "waterclient_glow_kawase",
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

  private static void applyGlowRenderer(ByteBuffer byteBuffer, GlowCommand glowCommand) {
    float[] floatValues = glowCommand.spans();
    int intValue = glowCommand.spanCount();
    if (floatValues != null && intValue > 0) {
      float floatValue = glowCommand.effectivePad();
      float floatValue2 =
          Math.min(
              Math.min(glowCommand.radii()[0], glowCommand.radii()[1]),
              Math.min(glowCommand.radii()[2], glowCommand.radii()[3]));
      byteBuffer.putFloat(80, Math.min(intValue, 64));
      byteBuffer.putFloat(84, floatValue2);
      byteBuffer.putFloat(88, glowCommand.leftAligned() ? 1.0F : 0.0F);
      byteBuffer.putFloat(92, glowCommand.bottomAnchored() ? 0.0F : 1.0F);
      int intValue2 = Math.min(intValue, 64);
      float floatValue3 = glowCommand.height() + floatValue * 2.0F;
      for (int index = 0; index < intValue2; index++) {
        int index2 = index * 4;
        float floatValue4 = floatValues[index2] + floatValue;
        float floatValue5 = floatValues[index2 + 1] + floatValue;
        float floatValue6 = floatValues[index2 + 2] + floatValue;
        float floatValue7 = floatValues[index2 + 3] + floatValue;
        int intValue3 = 96 + index * 4 * 4;
        byteBuffer.putFloat(intValue3, floatValue4);
        byteBuffer.putFloat(intValue3 + 4, floatValue5);
        byteBuffer.putFloat(intValue3 + 8, (floatValue3 - floatValue7));
        byteBuffer.putFloat(intValue3 + 12, (floatValue3 - floatValue6));
      }
    }
  }

  private SimpleFramebuffer computeSimpleFramebufferForSecondarySimpleFramebuffers(int height) {
    while (true) {
      if (this.secondarySimpleFramebuffers.size() > 0) {
        SimpleFramebuffer simpleFramebuffer = this.secondarySimpleFramebuffers.get(0);
        String text = "waterclient_glow_blur_0";
        SimpleFramebuffer simpleFramebuffer4 =
            this.computeSimpleFramebuffer(simpleFramebuffer, text, 2048, height);
        this.secondarySimpleFramebuffers.set(0, simpleFramebuffer4);
        return simpleFramebuffer4;
      }
      this.secondarySimpleFramebuffers.add(null);
    }
  }

  private void renderSourceShape(
      int intValue,
      GlowCommand glowCommand,
      GlowVertexLayout glowVertexLayout2,
      SimpleFramebuffer simpleFramebuffer,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      int intValue6) {
    if (simpleFramebuffer != null) {
      float floatValue = glowCommand.effectivePad();
      float floatValue2 = Math.min((glowCommand.width() + floatValue * 2.0F) * 1.0F, intValue4);
      float floatValue3 = Math.min((glowCommand.height() + floatValue * 2.0F) * 1.0F, intValue5);
      glowVertexLayout2.intensity = intValue2 / 2048.0F;
      glowVertexLayout2.intensityAmount = (float) intValue3 / intValue6;
      glowVertexLayout2.primaryIntensity = Math.max(floatValue2 / 2048.0F, 1.0E-6F);
      glowVertexLayout2.secondaryIntensity = Math.max(floatValue3 / intValue6, 1.0E-6F);
      float x = intValue2 / 2048.0F * 2.0F - 1.0F;
      float y = (float) intValue3 / intValue6 * 2.0F - 1.0F;
      float x2 = (intValue2 + floatValue2) / 2048.0F * 2.0F - 1.0F;
      float y2 = (intValue3 + floatValue3) / intValue6 * 2.0F - 1.0F;
      GpuBuffer buffer;
      try (BufferAllocator allocator =
          new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize())) {
        BufferBuilder bufferBuilder =
            new BufferBuilder(allocator, DrawMode.QUADS, VertexFormats.POSITION);
        bufferBuilder.vertex(x, y, 0.0F);
        bufferBuilder.vertex(x, y2, 0.0F);
        bufferBuilder.vertex(x2, y2, 0.0F);
        bufferBuilder.vertex(x2, y, 0.0F);
        try (BuiltBuffer builtBuffer = bufferBuilder.end()) {
          GpuDevice device = RenderSystem.getDevice();
          int intValue7 = intValue;
          buffer =
              device.createBuffer(
                  () -> "waterclient_glow_src_quad_" + intValue7, 32, builtBuffer.getBuffer());
        }
      } catch (RuntimeException failure) {
        return;
      }
      if (buffer != null) {
        GpuBuffer buffer2;
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          ByteBuffer data = memoryStack.calloc(1248);
          ByteBuffer byteBuffer = data;
          applyGlowRenderer(data, 0, glowCommand, 0.0F, 0.0F, 1.0F, 1.0F);
          data.putFloat(48, glowCommand.splitIndex());
          byteBuffer = data;
          applyGlowRenderer(data, glowCommand);
          getCount(data);
          data.position(0);
          GpuDevice device2 = RenderSystem.getDevice();
          int intValue8 = intValue;
          buffer2 =
              device2.createBuffer(() -> "waterclient_glow_src_params_" + intValue8, 136, data);
        } catch (RuntimeException failure2) {
          buffer.close();
          return;
        }
        try {
          CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
          ShapeIndexBuffer sequentialBuffer = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
          GpuBuffer indexBuffer = sequentialBuffer.getIndexBuffer(6);
          int intValue9 = intValue;
          try (RenderPass renderPass =
              commandEncoder.createRenderPass(
                  () -> "waterclient_glow_source_" + intValue9,
                  simpleFramebuffer.getColorAttachmentView(),
                  OptionalInt.empty(),
                  null,
                  OptionalDouble.empty())) {
            renderPass.setPipeline(pipelineGlowSourceRenderPipeline);
            renderPass.setUniform("GlowParamsArray", buffer2);
            GpuBuffer buffer3 = ClientSplitBuffer.ensureBufferForClientSplitBuffer();
            if (buffer3 != null) {
              renderPass.setUniform("SplitParams", buffer3);
            }
            renderPass.setVertexBuffer(0, buffer);
            renderPass.setIndexBuffer(indexBuffer, sequentialBuffer.getIndexType());
            renderPass.drawIndexed(0, 0, 6, 1);
          }
        } finally {
          if (buffer2 != null) {
            buffer2.close();
          }
          buffer.close();
        }
      }
    }
  }

  private void clearTarget(SimpleFramebuffer simpleFramebuffer) {
    if (simpleFramebuffer != null) {
      CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
      RenderPass renderPass =
          commandEncoder.createRenderPass(
              () -> "waterclient_glow_clear",
              simpleFramebuffer.getColorAttachmentView(),
              OptionalInt.of(0),
              null,
              OptionalDouble.empty());
      if (renderPass != null) {
        renderPass.close();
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

  private void renderCutoutPass(
      SimpleFramebuffer simpleFramebuffer,
      SimpleFramebuffer simpleFramebuffer2,
      SimpleFramebuffer simpleFramebuffer3,
      GpuSampler sampler) {
    if (simpleFramebuffer != null && simpleFramebuffer2 != null && simpleFramebuffer3 != null) {
      GpuBuffer buffer = this.ensureFullscreenQuadBuffer();
      GpuBuffer buffer2 = this.ensureKawaseParamsBuffer();
      if (buffer != null && buffer2 != null) {
        CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
        ShapeIndexBuffer sequentialBuffer = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
        GpuBuffer indexBuffer = sequentialBuffer.getIndexBuffer(6);
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          ByteBuffer source = memoryStack.calloc(48);
          source.putFloat(0, 0.0F);
          source.putFloat(4, 0.0F);
          source.putFloat(8, 1.0F);
          source.putFloat(12, 1.0F);
          source.position(0);
          commandEncoder.writeToBuffer(buffer2.slice(0L, 48L), source);
        }
        try (RenderPass renderPass =
            commandEncoder.createRenderPass(
                () -> "waterclient_glow_cutout",
                simpleFramebuffer3.getColorAttachmentView(),
                OptionalInt.of(0),
                null,
                OptionalDouble.empty())) {
          renderPass.setPipeline(pipelineGlowCutoutRenderPipeline);
          renderPass.bindTexture("Sampler0", simpleFramebuffer.getColorAttachmentView(), sampler);
          renderPass.bindTexture("Sampler1", simpleFramebuffer2.getColorAttachmentView(), sampler);
          renderPass.setUniform("KawaseParams", buffer2);
          renderPass.setVertexBuffer(0, buffer);
          renderPass.setIndexBuffer(indexBuffer, sequentialBuffer.getIndexType());
          renderPass.drawIndexed(0, 0, 6, 1);
        }
      }
    }
  }

  private static void applyGlowRenderer(
      ByteBuffer byteBuffer,
      int intValue,
      GlowCommand glowCommand,
      float intensity,
      float intensity2,
      float intensity3,
      float intensity4) {
    int intValue2 = intValue * 5 * 4 * 4;
    byteBuffer.putFloat(intValue2, glowCommand.radii()[0]);
    byteBuffer.putFloat(intValue2 + 4, glowCommand.radii()[1]);
    byteBuffer.putFloat(intValue2 + 8, glowCommand.radii()[2]);
    byteBuffer.putFloat(intValue2 + 12, glowCommand.radii()[3]);
    byteBuffer.putFloat(intValue2 + 16, glowCommand.width());
    byteBuffer.putFloat(intValue2 + 20, glowCommand.height());
    byteBuffer.putFloat(intValue2 + 24, glowCommand.effectivePad());
    byteBuffer.putFloat(intValue2 + 28, 2.0F);
    int intValue3 = glowCommand.color();
    byteBuffer.putFloat(intValue2 + 32, (intValue3 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue2 + 36, (intValue3 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue2 + 40, (intValue3 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue2 + 44, glowCommand.intensity() * glowCommand.alpha());
    byteBuffer.putFloat(intValue2 + 48, intensity);
    byteBuffer.putFloat(intValue2 + 52, intensity2);
    byteBuffer.putFloat(intValue2 + 56, intensity3);
    byteBuffer.putFloat(intValue2 + 60, intensity4);
    int intValue4 = glowCommand.secondColor();
    byteBuffer.putFloat(intValue2 + 64, (intValue4 >>> 16 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue2 + 68, (intValue4 >>> 8 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue2 + 72, (intValue4 & 0xFF) / 255.0F);
    byteBuffer.putFloat(intValue2 + 76, glowCommand.colorOffset());
  }

  private SimpleFramebuffer computeSimpleFramebufferForPrimarySimpleFramebuffers(int height) {
    while (true) {
      if (this.primarySimpleFramebuffers.size() > 0) {
        SimpleFramebuffer simpleFramebuffer = this.primarySimpleFramebuffers.get(0);
        String text = "waterclient_glow_shape_0";
        SimpleFramebuffer simpleFramebuffer4 =
            this.computeSimpleFramebuffer(simpleFramebuffer, text, 2048, height);
        this.primarySimpleFramebuffers.set(0, simpleFramebuffer4);
        return simpleFramebuffer4;
      }
      this.primarySimpleFramebuffers.add(null);
    }
  }

  private static void getCount(ByteBuffer byteBuffer) {
    int intValue = Math.max(1, Math.min(ClientPaletteBuffer.getCount(), 6));
    int[] counT_ARRAY = ClientPaletteBuffer.getCOUNT_ARRAY();
    byteBuffer.putFloat(1120, intValue);
    byteBuffer.putFloat(1124, ClientPaletteBuffer.getIntensity());
    byteBuffer.putFloat(1128, ClientPaletteBuffer.getIntensityAmount());
    byteBuffer.putFloat(1132, PaletteFrameTiming.getAmount());
    byteBuffer.putFloat(1232, ClientPaletteBuffer.getPrimaryIntensity());
    byteBuffer.putFloat(1236, ClientPaletteBuffer.getSecondaryIntensity());
    for (int index = 0; index < intValue && index < counT_ARRAY.length; index++) {
      int intValue2 = counT_ARRAY[index] & 16777215;
      int intValue3 = 1120 + (1 + index) * 4 * 4;
      byteBuffer.putFloat(intValue3, (intValue2 >>> 16 & 0xFF) / 255.0F);
      byteBuffer.putFloat(intValue3 + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
      byteBuffer.putFloat(intValue3 + 8, (intValue2 & 0xFF) / 255.0F);
      byteBuffer.putFloat(intValue3 + 12, 1.0F);
    }
  }

  private int getCount() {
    int size = this.glowCaptures.size();
    if (this.countArray.length < size) {
      this.countArray = (new int[size]);
      this.primaryCountArray = (new int[size]);
      this.secondaryCountArray = (new int[size]);
      this.tertiaryCountArray = (new int[size]);
    }
    float floatValue = 8.0F;
    for (int index = 0; index < size; index++) {
      floatValue = Math.max(floatValue, this.glowCaptures.get(index).glow().effectivePad());
    }
    int intValue;
    int intValue2 = intValue = Math.max(8, Math.round(floatValue * 1.0F));
    int intValue3 = intValue;
    int intValue4 = 0;
    for (int index2 = 0; index2 < size; index2++) {
      GlowCommand glowCommand = this.glowCaptures.get(index2).glow();
      float floatValue2 = glowCommand.effectivePad();
      int intValue5 = Math.max(Math.round((glowCommand.width() + floatValue2 * 2.0F) * 1.0F), 1);
      int intValue6 = Math.max(Math.round((glowCommand.height() + floatValue2 * 2.0F) * 1.0F), 1);
      if (intValue2 + intValue5 + intValue > 2048) {
        intValue2 = intValue;
        intValue3 += intValue4 + intValue;
        intValue4 = 0;
      }
      if (intValue5 + intValue * 2 <= 2048 && intValue3 + intValue6 + intValue <= 2048) {
        this.countArray[index2] = intValue2;
        this.primaryCountArray[index2] = intValue3;
        this.secondaryCountArray[index2] = intValue5;
        this.tertiaryCountArray[index2] = intValue6;
        intValue2 += intValue5 + intValue;
        intValue4 = Math.max(intValue4, intValue6);
      } else {
        this.secondaryCountArray[index2] = 0;
        this.tertiaryCountArray[index2] = 0;
      }
    }
    return intValue3 + intValue4 + intValue;
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/glow_composite"));
    builder = builder.withVertexShader(of("ui/glow/glow_composite"));
    pipeline =
        builder
            .withFragmentShader(of("ui/glow/glow_composite"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(
                new BlendFunction(
                    SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE))
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("GlowParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/glow_shape"));
    builder = builder.withVertexShader(of("ui/glow/glow_shape"));
    pipelineGlowShapeRenderPipeline =
        builder
            .withFragmentShader(of("ui/glow/glow_shape"))
            .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("GlowParamsArray", UniformType.UNIFORM_BUFFER)
            .withUniform("SplitParams", UniformType.UNIFORM_BUFFER)
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/glow_source"));
    builder = builder.withVertexShader(of("ui/glow/glow_source"));
    pipelineGlowSourceRenderPipeline =
        builder
            .withFragmentShader(of("ui/glow/glow_shape"))
            .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("GlowParamsArray", UniformType.UNIFORM_BUFFER)
            .withUniform("SplitParams", UniformType.UNIFORM_BUFFER)
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/glow_blur_down"));
    builder = builder.withVertexShader(of("ui/glow/glow_blur"));
    pipelineGlowBlurDownRenderPipeline =
        builder
            .withFragmentShader(of("ui/glow/glow_blur_down"))
            .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/glow_blur_up"));
    builder = builder.withVertexShader(of("ui/glow/glow_blur"));
    pipelineGlowBlurUpRenderPipeline =
        builder
            .withFragmentShader(of("ui/glow/glow_blur_up"))
            .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/glow_cutout"));
    builder = builder.withVertexShader(of("ui/glow/glow_blur"));
    pipelineGlowCutoutRenderPipeline =
        builder
            .withFragmentShader(of("ui/glow/glow_cutout"))
            .withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withSampler("Sampler1")
            .withUniform("KawaseParams", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}

  public record GlowCapture(GlowCommand glow, GlowVertexLayout capture, Matrix3x2f pose) {
    public GlowCommand glow() {
      return this.glow;
    }

    public GlowVertexLayout capture() {
      return this.capture;
    }

    public Matrix3x2f pose() {
      return this.pose;
    }
  }
}
