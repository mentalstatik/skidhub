package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;

public final class SectorMaskRenderer implements AutoCloseable {
  private static volatile SectorMaskRenderer INSTANCE;
  public static final RenderPipeline pipeline;
  private final List<SectorMaskCommand> sectorMaskCommands = new ArrayList<>(8);
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private SectorMaskRenderer() {
    this.enabled = true;
  }

  public static SectorMaskRenderer getSectorMaskRenderer() {
    SectorMaskRenderer sectorMaskRenderer = INSTANCE;
    if (sectorMaskRenderer != null) {
      return sectorMaskRenderer;
    }
    synchronized (SectorMaskRenderer.class) {
      sectorMaskRenderer = INSTANCE;
      if (sectorMaskRenderer != null) {
        return sectorMaskRenderer;
      }
      INSTANCE = (sectorMaskRenderer = new SectorMaskRenderer());
      return sectorMaskRenderer;
    }
  }

  @Override
  public void close() {
    this.sectorMaskCommands.clear();
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void submit(DrawContext drawContext, SectorMaskCommand sectorMaskCommand) {
    if (drawContext != null && sectorMaskCommand != null && sectorMaskCommand.visible()) {
      try {
        Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext);
        ((DrawContextMixin) drawContext)
            .waterclient_getGuiRenderState()
            .addSimpleElement(
                new SectorMaskRenderState(matrices, sectorMaskCommand, ScissorStack.peek()));
      } catch (RuntimeException failure) {
      }
    }
  }

  public void submit(
      GuiRenderState guiRenderState,
      Matrix3x2f mat,
      SectorMaskCommand sectorMaskCommand,
      ScreenRect scissorArea) {
    if (guiRenderState != null && sectorMaskCommand != null && sectorMaskCommand.visible()) {
      try {
        guiRenderState.addSimpleElement(
            new SectorMaskRenderState(mat, sectorMaskCommand, scissorArea));
      } catch (RuntimeException failure) {
      }
    }
  }

  int reserve(SectorMaskCommand sectorMaskCommand) {
    int size = this.sectorMaskCommands.size();
    if (size == 8) {
      return -1;
    }
    this.sectorMaskCommands.add(sectorMaskCommand);
    this.enabled = true;
    return size;
  }

  public static void resetINSTANCE() {
    SectorMaskRenderer sectorMaskRenderer = INSTANCE;
    if (sectorMaskRenderer != null) {
      sectorMaskRenderer.close();
      Object value = null;
      INSTANCE = (SectorMaskRenderer) value;
    }
  }

  public void beginGuiFrame() {
    this.sectorMaskCommands.clear();
    this.enabled = false;
  }

  public boolean isSectorMaskPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void prepareBuffers() {
    if (!this.sectorMaskCommands.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          var sectorMaskCommands2 = this.sectorMaskCommands;
          MemoryStack memoryStack2 = memoryStack;
          ByteBuffer source = this.calloc(memoryStack2, sectorMaskCommands2);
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

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.sectorMaskCommands.isEmpty()) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          waterclient_currentRenderPass.setUniform("SectorMaskParamsArray", buffer);
        }
        return;
      }
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 640L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_sector_mask_params", 136, 640L);
      return this.gpuBuffer;
    } catch (RuntimeException failure) {
      return null;
    }
  }

  private void resetGpuBuffer() {
    if (this.gpuBuffer != null) {
      this.gpuBuffer.close();
      Object value = null;
      this.gpuBuffer = (GpuBuffer) value;
    }
  }

  private ByteBuffer calloc(MemoryStack memoryStack, List list) {
    ByteBuffer byteBuffer = memoryStack.calloc(640);
    for (int index = 0; index < list.size(); index++) {
      SectorMaskCommand sectorMaskCommand = (SectorMaskCommand) list.get(index);
      int intValue = index * 5 * 4 * 4;
      byteBuffer.putFloat(intValue, sectorMaskCommand.outerRadius());
      byteBuffer.putFloat(intValue + 4, sectorMaskCommand.innerRadius());
      byteBuffer.putFloat(intValue + 8, sectorMaskCommand.sectorCount());
      byteBuffer.putFloat(intValue + 12, sectorMaskCommand.gapRadians());
      byteBuffer.putFloat(intValue + 16, sectorMaskCommand.corner());
      byteBuffer.putFloat(intValue + 20, Math.max(sectorMaskCommand.feather(), 0.2F));
      byteBuffer.putFloat(intValue + 24, sectorMaskCommand.size() * 0.5F);
      byteBuffer.putFloat(intValue + 28, sectorMaskCommand.alpha());
      byteBuffer.putFloat(intValue + 32, sectorMaskCommand.hoverIndex());
      byteBuffer.putFloat(intValue + 36, sectorMaskCommand.hoverGrow());
      byteBuffer.putFloat(intValue + 40, sectorMaskCommand.hoverShrink());
      byteBuffer.putFloat(intValue + 44, sectorMaskCommand.ringRadius());
      byteBuffer.putFloat(intValue + 48, sectorMaskCommand.cellWidth());
      byteBuffer.putFloat(intValue + 52, sectorMaskCommand.cellHeight());
      byteBuffer.putFloat(intValue + 56, sectorMaskCommand.columns());
      byteBuffer.putFloat(intValue + 60, sectorMaskCommand.rows());
      byteBuffer.putFloat(intValue + 64, Math.max(sectorMaskCommand.hoverZoom(), 0.05F));
      byteBuffer.putFloat(intValue + 68, 0.0F);
      byteBuffer.putFloat(intValue + 72, 0.0F);
      byteBuffer.putFloat(intValue + 76, 0.0F);
    }
    byteBuffer.position(0);
    return byteBuffer;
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
      var sectorMaskCommands2 = this.sectorMaskCommands;
      MemoryStack memoryStack2 = memoryStack;
      ByteBuffer data = this.calloc(memoryStack2, sectorMaskCommands2);
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_sector_mask_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/sector_mask"));
    builder = builder.withVertexShader(of("ui/sectormask/sectormask"));
    pipeline =
        builder
            .withFragmentShader(of("ui/sectormask/sectormask"))
            .withVertexFormat(VertexFormats.POSITION_COLOR_LINE_WIDTH, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("SectorMaskParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}
}
