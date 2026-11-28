package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.ShapeIndexBuffer;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.ProjectionMatrix2;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Vector3f;
import org.joml.Vector4f;
import water.client.module.FeatureModule;

public final class UnderHand2D {
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("UV1", VertexFormatElement.UV1)
          .add("Color", VertexFormatElement.COLOR)
          .build();
  private static final RenderPipeline pipelineUnderhandRectRenderPipeline;
  private static final UnderHand2D INSTANCE = new UnderHand2D();
  private final ProjectionMatrix2 projectionMatrix2 =
      new ProjectionMatrix2("waterclient_underhand", 1000.0F, 11000.0F, true);
  private final BufferAllocator allocator = new BufferAllocator(65536);
  private final Map<String, BufferAllocator> bufferAllocatorsByString = new HashMap<>();
  private final Map<String, BufferBuilder> bufferBuildersByString = new LinkedHashMap<>();
  private final Map<String, GpuBuffer> gpuBuffersByString = new HashMap<>();
  private BufferBuilder bufferBuilder;
  private boolean enabled;
  private Framebuffer framebuffer;
  private final BufferAllocator buffer = new BufferAllocator(65536);

  private UnderHand2D() {}

  private void clear() {
    this.clearForBufferBuildersByString();
    this.enabled = false;
    Object value = null;
    this.framebuffer = (Framebuffer) value;
  }

  private void clear(Framebuffer framebuffer2) {
    this.enabled = true;
    this.framebuffer = framebuffer2;
    Object value = null;
    this.bufferBuilder = (BufferBuilder) value;
    this.bufferBuildersByString.clear();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void applyUnderHand2D(
      String msdfFont,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int argb) {
    this.msdfText(msdfFont, text, floatValue, floatValue2, floatValue3, argb, argb, argb, argb);
    FeatureModule.ensureInitialized();
  }

  public void msdfText(
      String text,
      String text2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int argb,
      int argb2,
      int argb3,
      int argb4) {
    if (this.enabled
        && text2 != null
        && !text2.isEmpty()
        && (argb | argb2 | argb3 | argb4) >>> 24 != 0) {
      MsdfFontData blank = MsdfFonts.isBlank(text);
      if (blank != null) {
        BufferBuilder ifAbsent =
            this.bufferBuildersByString.computeIfAbsent(
                text,
                text3 -> {
                  return new BufferBuilder(
                      this.bufferAllocatorsByString.computeIfAbsent(
                          text3, text4 -> new BufferAllocator(65536)),
                      DrawMode.QUADS,
                      VertexFormats.POSITION_TEXTURE_COLOR);
                });
        MsdfVertexLayout.computeAmount(
            blank,
            text2,
            floatValue,
            floatValue2,
            floatValue3,
            argb,
            argb2,
            argb3,
            argb4,
            ifAbsent);
      }
    }
  }

  public float width(String id, String text, float floatValue) {
    return Render2D.width(id, text, floatValue);
  }

  public void updateBufferBuilder(float x, float y, float u, float v, float floatValue, int argb) {
    if (this.enabled && !(u <= 0.0F) && !(v <= 0.0F) && argb >>> 24 != 0) {
      if (this.bufferBuilder == null) {
        this.bufferBuilder = new BufferBuilder(this.allocator, DrawMode.QUADS, vertexFormat);
      }
      float z = Math.min(floatValue, Math.min(u, v) * 0.5F);
      int u2 = Math.min(32767, Math.round(u * 8.0F));
      int v2 = Math.min(32767, Math.round(v * 8.0F));
      this.bufferBuilder.vertex(x, y, z).texture(0.0F, 0.0F).overlay(u2, v2).color(argb);
      this.bufferBuilder.vertex(x, y + v, z).texture(0.0F, v).overlay(u2, v2).color(argb);
      this.bufferBuilder.vertex(x + u, y + v, z).texture(u, v).overlay(u2, v2).color(argb);
      this.bufferBuilder.vertex(x + u, y, z).texture(u, 0.0F).overlay(u2, v2).color(argb);
    }
  }

  public void getWindow(Text text, float x, float y, float x2, int color) {
    if (this.enabled && text != null && color >>> 24 != 0) {
      MinecraftClient instance = MinecraftClient.getInstance();
      float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
      float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
      if (!(windowAndFramebufferWidth < 1.0F) && !(windowAndFramebufferHeight < 1.0F)) {
        this.clearForBufferBuildersByString();
        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        modelViewStack.pushMatrix();
        modelViewStack.identity();
        try {
          RenderSystem.backupProjectionMatrix();
          RenderSystem.setProjectionMatrix(
              this.projectionMatrix2.set(windowAndFramebufferWidth, windowAndFramebufferHeight),
              ProjectionType.ORTHOGRAPHIC);
          Matrix4f matrix = new Matrix4f().translation(x, y, -2000.0F).scale(x2, x2, 1.0F);
          Immediate vertexConsumers = VertexConsumerProvider.immediate(this.buffer);
          instance.textRenderer.draw(
              text,
              0.0F,
              0.0F,
              color,
              false,
              matrix,
              vertexConsumers,
              TextLayerType.SEE_THROUGH,
              0,
              15728880);
          vertexConsumers.draw();
        } catch (Throwable failure) {
          ClientLog.logger.error("[UnderHand2D] nativeText failed", failure);
        } finally {
          RenderSystem.restoreProjectionMatrix();
          modelViewStack.popMatrix();
        }
      }
    }
  }

  public void clearForUnderHand2D() {
    if (this.enabled) {
      this.clearForBufferBuildersByString();
    }
  }

  public static void resetEnabled() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null
        && instance.player != null
        && instance.world != null
        && !instance.options.hudHidden) {
      Framebuffer framebuffer2 = instance.getFramebuffer();
      if (framebuffer2 != null && framebuffer2.getColorAttachmentView() != null) {
        UnderHand2D INSTANCE2 = INSTANCE;
        INSTANCE2.clear(framebuffer2);
        try {
          EventBus.getINSTANCE().isEnabled(new UnderHandRenderEvent(INSTANCE2));
        } finally {
          INSTANCE2.clear();
        }
      }
    }
  }

  private void clearForBufferBuilder() {
    if (this.bufferBuilder != null) {
      BuiltBuffer builtBuffer = this.bufferBuilder.endNullable();
      if (builtBuffer != null) {
        builtBuffer.close();
      }
      Object value = null;
      this.bufferBuilder = (BufferBuilder) value;
    }
    for (BufferBuilder bufferBuilder2 : this.bufferBuildersByString.values()) {
      BuiltBuffer builtBuffer2 = bufferBuilder2.endNullable();
      if (builtBuffer2 != null) {
        builtBuffer2.close();
      }
    }
    this.bufferBuildersByString.clear();
  }

  private GpuTextureView isBlank(String text) {
    MsdfFontData blank = MsdfFonts.isBlank(text);
    if (blank == null) {
      return null;
    }
    MinecraftClient instance = MinecraftClient.getInstance();
    AbstractTexture texture = instance.getTextureManager().getTexture(blank.getIdentifier());
    return texture != null ? texture.getGlTextureView() : null;
  }

  private GpuBuffer ensureVertexBuffer(String val$block, int intValue) {
    GpuBuffer gpuBuffer = this.gpuBuffersByString.get(val$block);
    if (gpuBuffer != null && !gpuBuffer.isClosed() && gpuBuffer.size() >= intValue) {
      return gpuBuffer;
    }
    if (gpuBuffer != null) {
      gpuBuffer.close();
    }
    int size = Math.max(intValue, 4096);
    GpuDevice device = RenderSystem.getDevice();
    String text = val$block;
    GpuBuffer buffer2 = device.createBuffer(() -> "waterclient:underhand_vb_" + text, 40, size);
    this.gpuBuffersByString.put(val$block, buffer2);
    return buffer2;
  }

  private void clearForBufferBuildersByString() {
    Framebuffer framebuffer2 = this.framebuffer;
    if (framebuffer2 != null) {
      if (this.bufferBuilder == null) {
        if (this.bufferBuildersByString.isEmpty()) {
          return;
        }
      }
      float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
      float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
      if (!(windowAndFramebufferWidth < 1.0F) && !(windowAndFramebufferHeight < 1.0F)) {
        try {
          GpuBufferSlice slice =
              this.projectionMatrix2.set(windowAndFramebufferWidth, windowAndFramebufferHeight);
          GpuBufferSlice slice2 =
              RenderSystem.getDynamicUniforms()
                  .write(
                      new Matrix4f().translation(0.0F, 0.0F, -11000.0F),
                      new Vector4f(1.0F, 1.0F, 1.0F, 1.0F),
                      new Vector3f(),
                      new Matrix4f());
          CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
          if (this.bufferBuilder != null) {
            BuiltBuffer builtBuffer = this.bufferBuilder.endNullable();
            Object value = null;
            RenderPipeline renderPipeline = pipelineUnderhandRectRenderPipeline;
            GpuTextureView gpuTextureView = (GpuTextureView) value;
            this.drawMesh(
                commandEncoder,
                framebuffer2,
                "rect",
                builtBuffer,
                renderPipeline,
                gpuTextureView,
                slice,
                slice2);
            Object value2 = null;
            this.bufferBuilder = (BufferBuilder) value2;
          }
          for (Entry entry : this.bufferBuildersByString.entrySet()) {
            BuiltBuffer builtBuffer4 = ((BufferBuilder) entry.getValue()).endNullable();
            Object key = entry.getKey();
            String text = (String) key;
            UnderHand2D underHand2D = this;
            GpuTextureView blank = this.isBlank(text);
            if (blank == null) {
              if (builtBuffer4 != null) {
                builtBuffer4.close();
              }
            } else {
              String text2 = "text_" + (String) entry.getKey();
              RenderPipeline pipelineMsdfTextRenderPipeline =
                  MsdfTextRenderer.pipelineMsdfTextRenderPipeline;
              underHand2D = this;
              this.drawMesh(
                  commandEncoder,
                  framebuffer2,
                  text2,
                  builtBuffer4,
                  pipelineMsdfTextRenderPipeline,
                  blank,
                  slice,
                  slice2);
            }
          }
          this.bufferBuildersByString.clear();
        } catch (Throwable failure) {
          ClientLog.logger.error("[UnderHand2D] flush failed", failure);
          this.clearForBufferBuilder();
        }
      } else {
        this.clearForBufferBuilder();
      }
    }
  }

  private void drawMesh(
      CommandEncoder commandEncoder,
      Framebuffer framebuffer2,
      String val$block,
      BuiltBuffer builtBuffer,
      RenderPipeline pipeline,
      GpuTextureView gpuTextureView,
      GpuBufferSlice slice,
      GpuBufferSlice slice2) {
    if (builtBuffer != null) {
      try {
        int requiredSize = builtBuffer.getDrawParameters().indexCount();
        ByteBuffer buffer2 = builtBuffer.getBuffer();
        int intValue = buffer2.remaining();
        GpuBuffer buffer3 = this.ensureVertexBuffer(val$block, intValue);
        if (buffer3 != null) {
          commandEncoder.writeToBuffer(buffer3.slice(0L, buffer2.remaining()), buffer2);
          ShapeIndexBuffer sequentialBuffer = RenderSystem.getSequentialBuffer(DrawMode.QUADS);
          GpuBuffer indexBuffer = sequentialBuffer.getIndexBuffer(requiredSize);
          String text = val$block;
          try (RenderPass renderPass =
              commandEncoder.createRenderPass(
                  () -> "waterclient:underhand_" + text,
                  framebuffer2.getColorAttachmentView(),
                  OptionalInt.empty())) {
            renderPass.setPipeline(pipeline);
            renderPass.setVertexBuffer(0, buffer3);
            renderPass.setIndexBuffer(indexBuffer, sequentialBuffer.getIndexType());
            renderPass.setUniform("Projection", slice);
            renderPass.setUniform("DynamicTransforms", slice2);
            if (gpuTextureView != null) {
              renderPass.bindTexture(
                  "Sampler0", gpuTextureView, GuiSamplers.getDeviceForGpuSampler());
            }
            renderPass.drawIndexed(0, 0, requiredSize, 1);
            return;
          }
        }
      } finally {
        builtBuffer.close();
      }
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/underhand_rect"));
    builder = builder.withVertexShader(of("core/underhand_rect"));
    pipelineUnderhandRectRenderPipeline =
        builder
            .withFragmentShader(of("core/underhand_rect"))
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .build();
  }
}
