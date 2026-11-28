package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import water.client.mixin.DrawContextMixin;

public final class ImageRenderer implements AutoCloseable {
  private static volatile ImageRenderer INSTANCE;
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("Color", VertexFormatElement.COLOR)
          .add("LineWidth", VertexFormatElement.LINE_WIDTH)
          .build();
  public static final RenderPipeline pipelineImageRenderPipeline;
  public static final RenderPipeline pipelineImageAdditiveRenderPipeline;
  private static boolean additive;
  private final Map<Identifier, ImageRenderer.CachedTexture> cachedTexturesByIdentifier =
      new HashMap<>();
  private final Map<ImageRenderer.BatchKey, ImageRenderState> imageRenderStatesByBatchKey =
      new LinkedHashMap<>(32);
  private final List<ImageVertexLayout> imageVertexLayouts = new ArrayList<>(128);
  private final ByteBuffer byteBuffer =
      ByteBuffer.allocateDirect(49152).order(ByteOrder.nativeOrder());
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private ImageRenderer() {}

  public void flush() {
    Object value2 = null;
    this.drawContext = (DrawContext) value2;
    this.imageRenderStatesByBatchKey.clear();
  }

  private static float max(float floatValue, float floatValue2) {
    return Math.max(0.0F, Math.min(floatValue2, floatValue));
  }

  public static ImageRenderer getImageRenderer() {
    ImageRenderer imageRenderer = INSTANCE;
    if (imageRenderer != null) {
      return imageRenderer;
    }
    synchronized (ImageRenderer.class) {
      imageRenderer = INSTANCE;
      if (imageRenderer != null) {
        return imageRenderer;
      }
      INSTANCE = (imageRenderer = new ImageRenderer());
      return imageRenderer;
    }
  }

  @Override
  public void close() {
    this.imageRenderStatesByBatchKey.clear();
    this.imageVertexLayouts.clear();
    this.cachedTexturesByIdentifier.clear();
    Object value2 = null;
    this.drawContext = (DrawContext) value2;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(ImageCommand imageCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.isFinite(drawContext2, imageCommand);
  }

  private void isFinite(DrawContext drawContext2, ImageCommand imageCommand) {
    if (drawContext2 != null && imageCommand != null && imageCommand.visible()) {
      String text = imageCommand.texture();
      ImageTexture glTextureView = this.getGlTextureView(text);
      if (glTextureView != null) {
        float intensity =
            imageCommand.explicitWidth() > 0.0F
                ? imageCommand.explicitWidth()
                : glTextureView.drawWidth(imageCommand.size());
        float intensity2 =
            imageCommand.explicitHeight() > 0.0F
                ? imageCommand.explicitHeight()
                : glTextureView.drawHeight(imageCommand.size());
        if (!(intensity <= 0.0F) && !(intensity2 <= 0.0F)) {
          float floatValue = Math.max(0.0F, Math.min(intensity, intensity2) * 0.5F);
          float floatValue2 = imageCommand.x();
          float floatValue3 = imageCommand.y();
          float intensity3 = imageCommand.radiusTL();
          intensity3 = max(intensity3, floatValue);
          float intensity4 = imageCommand.radiusTR();
          intensity4 = max(intensity4, floatValue);
          float intensity5 = imageCommand.radiusBR();
          intensity5 = max(intensity5, floatValue);
          float intensity6 = imageCommand.radiusBL();
          intensity6 = max(intensity6, floatValue);
          float floatValue8 = imageCommand.smoothness();
          float intensity7 = isFinite(floatValue8);
          int intValue = imageCommand.colorTopLeft();
          int intValue2 = imageCommand.colorTopRight();
          int intValue3 = imageCommand.colorBottomRight();
          int intValue4 = imageCommand.colorBottomLeft();
          float floatValue9 = imageCommand.u0();
          float u = max(floatValue9, 1.0F);
          float floatValue10 = imageCommand.v0();
          float v = max(floatValue10, 1.0F);
          float floatValue11 = imageCommand.u1();
          float u2 = max(floatValue11, 1.0F);
          float floatValue12 = imageCommand.v1();
          ImageVertexLayout imageVertexLayout =
              new ImageVertexLayout(
                  floatValue2,
                  floatValue3,
                  intensity,
                  intensity2,
                  intensity3,
                  intensity4,
                  intensity5,
                  intensity6,
                  intensity7,
                  intValue,
                  intValue2,
                  intValue3,
                  intValue4,
                  u,
                  v,
                  u2,
                  max(floatValue12, 1.0F),
                  Float.isFinite(imageCommand.rotationDegrees())
                      ? imageCommand.rotationDegrees()
                      : 0.0F,
                  Float.isFinite(imageCommand.rotationOriginX())
                      ? imageCommand.rotationOriginX()
                      : 0.0F,
                  Float.isFinite(imageCommand.rotationOriginY())
                      ? imageCommand.rotationOriginY()
                      : 0.0F);
          try {
            GuiRenderState state2 =
                ((DrawContextMixin) drawContext2).waterclient_getGuiRenderState();
            int layerSerial2 = ((GuiLayerSerialAccess) state2).waterclient_getLayerSerial();
            Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
            ScreenRect scissorArea2 = ScissorStack.peek();
            ImageRenderer.BatchKey batchKey =
                new ImageRenderer.BatchKey(
                    state2,
                    layerSerial2,
                    glTextureView.id(),
                    imageCommand.nearest(),
                    ImageRenderer.PoseKey.computePoseKey(matrices),
                    scissorArea2,
                    additive);
            ImageRenderState state3 = this.imageRenderStatesByBatchKey.get(batchKey);
            if (state3 == null) {
              state3 =
                  new ImageRenderState(
                      matrices, glTextureView, scissorArea2, imageCommand.nearest(), additive);
              state3.add(imageVertexLayout);
              this.imageRenderStatesByBatchKey.put(batchKey, state3);
              state2.addSimpleElement(state3);
            } else {
              state3.add(imageVertexLayout);
            }
          } catch (RuntimeException failure) {
            ClientLog.logger.warn(
                "[ImageRenderer] Failed to submit image: {}", imageCommand.texture(), failure);
          }
        }
      }
    }
  }

  int reserve(ImageVertexLayout imageVertexLayout) {
    int size = this.imageVertexLayouts.size();
    if (size == 512) {
      return -1;
    }
    this.imageVertexLayouts.add(imageVertexLayout);
    this.enabled = true;
    return size;
  }

  public static void setAdditive(boolean additive2) {
    additive = additive2;
  }

  private static void applyImageRenderer(ByteBuffer byteBuffer2, int intValue, int intValue2) {
    byteBuffer2.putFloat(intValue, (intValue2 >>> 16 & 0xFF) / 255.0F);
    byteBuffer2.putFloat(intValue + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
    byteBuffer2.putFloat(intValue + 8, (intValue2 & 0xFF) / 255.0F);
    byteBuffer2.putFloat(intValue + 12, (intValue2 >>> 24 & 0xFF) / 255.0F);
  }

  public static void resetINSTANCE() {
    ImageRenderer imageRenderer = INSTANCE;
    if (imageRenderer != null) {
      imageRenderer.close();
      Object value2 = null;
      INSTANCE = (ImageRenderer) value2;
    }
  }

  public boolean isTextureResolvable(String text) {
    return this.getGlTextureView(text) != null;
  }

  public void beginGuiFrame() {
    this.imageVertexLayouts.clear();
    this.enabled = false;
  }

  public void prepareBuffers() {
    if (!this.imageVertexLayouts.isEmpty()) {
      if (this.enabled) {
        GpuBuffer gpuBuffer2 = this.ensureWritableParamsBuffer();
        if (gpuBuffer2 == null) {
          return;
        }
        try {
          ByteBuffer applyImageRenderer2 = this.getApplyImageRenderer();
          RenderSystem.getDevice()
              .createCommandEncoder()
              .writeToBuffer(
                  gpuBuffer2.slice(0L, applyImageRenderer2.remaining()), applyImageRenderer2);
          this.enabled = false;
        } catch (RuntimeException failure) {
          this.enabled = true;
        }
        return;
      }
    }
  }

  public boolean isImagePipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipelineImageRenderPipeline
        || renderPipeline == pipelineImageAdditiveRenderPipeline;
  }

  public void beginFrame(DrawContext drawContext2) {
    if (this.drawContext != drawContext2) {
      this.imageRenderStatesByBatchKey.clear();
    }
    this.drawContext = drawContext2;
  }

  public void bindParams(RenderPass waterclient_currentRenderPass) {
    if (waterclient_currentRenderPass != null) {
      if (!this.imageVertexLayouts.isEmpty()) {
        GpuBuffer gpuBuffer2 = this.getGpuBuffer();
        if (gpuBuffer2 != null) {
          waterclient_currentRenderPass.setUniform("ImageParamsArray", gpuBuffer2);
        }
        return;
      }
    }
  }

  public void barrier() {
    this.imageRenderStatesByBatchKey.clear();
  }

  private ImageTexture getGlTextureView(String text) {
    Identifier startsWith = this.getStartsWith(text);
    if (startsWith == null) {
      return null;
    }
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance == null) {
      return null;
    }
    TextureManager textureManager = instance.getTextureManager();
    if (textureManager == null) {
      return null;
    }
    AbstractTexture texture2 = textureManager.getTexture(startsWith);
    if (texture2 != null
        && texture2.getGlTextureView() != null
        && texture2.getGlTexture() != null) {
      ImageRenderer.CachedTexture cachedTexture = this.cachedTexturesByIdentifier.get(startsWith);
      if (cachedTexture != null && cachedTexture.texture() == texture2) {
        return cachedTexture.value();
      }
      int width = Math.max(1, texture2.getGlTexture().getWidth(0));
      int height = Math.max(1, texture2.getGlTexture().getHeight(0));
      TextureSetup linearSetup =
          TextureSetup.of(
              texture2.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
      TextureSetup nearestSetup =
          TextureSetup.of(
              texture2.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
      ImageTexture value2 = new ImageTexture(startsWith, linearSetup, nearestSetup, width, height);
      this.cachedTexturesByIdentifier.put(
          startsWith, new ImageRenderer.CachedTexture(texture2, value2));
      return value2;
    } else {
      return null;
    }
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 49152L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_image_params", 136, 49152L);
      return this.gpuBuffer;
    } catch (RuntimeException failure) {
      return null;
    }
  }

  private void resetGpuBuffer() {
    if (this.gpuBuffer != null) {
      this.gpuBuffer.close();
      Object value2 = null;
      this.gpuBuffer = (GpuBuffer) value2;
    }
  }

  private ByteBuffer getApplyImageRenderer() {
    ByteBuffer byteBuffer2 = this.byteBuffer;
    byteBuffer2.clear();
    int index = 0;
    while (true) {
      if (index >= this.imageVertexLayouts.size()) {
        byteBuffer2.limit(this.getCount());
        byteBuffer2.position(0);
        return byteBuffer2;
      }
      ImageVertexLayout imageVertexLayout = this.imageVertexLayouts.get(index);
      int intValue = index * 6 * 4 * 4;
      byteBuffer2.putFloat(intValue, imageVertexLayout.primaryIntensity);
      byteBuffer2.putFloat(intValue + 4, imageVertexLayout.secondaryIntensity);
      byteBuffer2.putFloat(intValue + 8, imageVertexLayout.tertiaryIntensity);
      byteBuffer2.putFloat(intValue + 12, imageVertexLayout.quaternaryIntensity);
      byteBuffer2.putFloat(intValue + 16, imageVertexLayout.intensity);
      byteBuffer2.putFloat(intValue + 20, imageVertexLayout.intensityAmount);
      byteBuffer2.putFloat(intValue + 24, imageVertexLayout.quinaryIntensity);
      byteBuffer2.putFloat(intValue + 28, 0.0F);
      int intValue2 = intValue + 32;
      int count = imageVertexLayout.count;
      ByteBuffer byteBuffer3 = byteBuffer2;
      applyImageRenderer(byteBuffer2, intValue2, count);
      intValue2 = intValue + 48;
      int primaryCount = imageVertexLayout.primaryCount;
      byteBuffer3 = byteBuffer2;
      applyImageRenderer(byteBuffer2, intValue2, primaryCount);
      intValue2 = intValue + 64;
      int secondaryCount = imageVertexLayout.secondaryCount;
      byteBuffer3 = byteBuffer2;
      applyImageRenderer(byteBuffer2, intValue2, secondaryCount);
      intValue2 = intValue + 80;
      int tertiaryCount = imageVertexLayout.tertiaryCount;
      byteBuffer3 = byteBuffer2;
      applyImageRenderer(byteBuffer2, intValue2, tertiaryCount);
      index++;
    }
  }

  private GpuBuffer getGpuBuffer() {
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
    return null;
  }

  private Identifier getStartsWith(String text) {
    if (text != null && !text.isBlank()) {
      String id = text.trim().replace('\\', '/');
      if (id.startsWith("/")) {
        id = id.substring(1);
      }
      int intValue;
      if (id.startsWith("assets/")
          && (intValue = (id = id.substring("assets/".length())).indexOf(47)) >= 0) {
        String namespace = id.substring(0, intValue);
        String path = id.substring(intValue + 1);
        return Identifier.of(namespace, path);
      }
      if (id.indexOf(58) >= 0) {
        return Identifier.tryParse(id);
      }
      if (!id.startsWith("images/")) {
        id = "images/" + id;
      }
      if (!id.contains(".")) {
        id = id + ".png";
      }
      return Identifier.of("waterclient", id);
    } else {
      return null;
    }
  }

  private int getCount() {
    return this.imageVertexLayouts.size() * 6 * 4 * 4;
  }

  private static float isFinite(float floatValue) {
    return !Float.isFinite(floatValue) ? 0.0F : Math.max(0.001F, floatValue);
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/image"));
    builder = builder.withVertexShader(of("core/image"));
    pipelineImageRenderPipeline =
        builder
            .withFragmentShader(of("core/image"))
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("ImageParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
    builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/image_additive"));
    builder = builder.withVertexShader(of("core/image"));
    pipelineImageAdditiveRenderPipeline =
        builder
            .withFragmentShader(of("core/image"))
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .withBlend(BlendFunction.LIGHTNING)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("ImageParamsArray", UniformType.UNIFORM_BUFFER)
            .build();
  }

  public static void ensureInitialized() {}

  public record BatchKey(
      GuiRenderState state,
      int layerSerial,
      Identifier texture,
      boolean nearest,
      ImageRenderer.PoseKey pose,
      ScreenRect scissorArea,
      boolean additive) {
    public GuiRenderState state() {
      return this.state;
    }

    public int layerSerial() {
      return this.layerSerial;
    }

    public Identifier texture() {
      return this.texture;
    }

    public boolean nearest() {
      return this.nearest;
    }

    public ImageRenderer.PoseKey pose() {
      return this.pose;
    }

    public ScreenRect scissorArea() {
      return this.scissorArea;
    }

    public boolean additive() {
      return this.additive;
    }
  }

  public record CachedTexture(AbstractTexture texture, ImageTexture value) {
    public AbstractTexture texture() {
      return this.texture;
    }

    public ImageTexture value() {
      return this.value;
    }
  }

  public record PoseKey(float m00, float m01, float m10, float m11, float m20, float m21) {
    static ImageRenderer.PoseKey computePoseKey(Matrix3x2f matrix3x2f) {
      return new ImageRenderer.PoseKey(
          matrix3x2f.m00(),
          matrix3x2f.m01(),
          matrix3x2f.m10(),
          matrix3x2f.m11(),
          matrix3x2f.m20(),
          matrix3x2f.m21());
    }

    public float m00() {
      return this.m00;
    }

    public float m01() {
      return this.m01;
    }

    public float m10() {
      return this.m10;
    }

    public float m11() {
      return this.m11;
    }

    public float m20() {
      return this.m20;
    }

    public float m21() {
      return this.m21;
    }
  }
}
