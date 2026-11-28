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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.math.Vector2f;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Direction;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryStack;
import water.client.mixin.DrawContextMixin;
import water.client.mixin.ItemRenderStateLayerRenderStateMixin;
import water.client.mixin.ItemRenderStateMixin;

public final class ItemRenderer implements AutoCloseable {
  private static final int[] COUNT_ARRAY = new int[0];
  private static volatile ItemRenderer INSTANCE;
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("Color", VertexFormatElement.COLOR)
          .add("LineWidth", VertexFormatElement.LINE_WIDTH)
          .build();
  public static final RenderPipeline pipeline;
  private final Map<Identifier, ItemRenderer.CachedTexture> cachedTexturesByIdentifier =
      new HashMap<>();
  private final Map<ItemRenderer.ItemKey, ItemMesh> itemMeshsByItemKey;
  private final Map<ItemRenderer.BatchKey, ItemRenderState> itemRenderStatesByBatchKey;
  private final float[] amountArray;
  private int count;
  private DrawContext drawContext;
  private GpuBuffer gpuBuffer;
  private boolean enabled;

  private ItemRenderer() {
    this.itemMeshsByItemKey =
        new LinkedHashMap<ItemRenderer.ItemKey, ItemMesh>() {
          @Override
          protected boolean removeEldestEntry(Entry<ItemRenderer.ItemKey, ItemMesh> entry) {
            ItemRenderer.ensureInitialized();
            return this.size() > 512;
          }
        };
    this.itemRenderStatesByBatchKey = new LinkedHashMap<>(32);
    this.amountArray = new float[4096];
  }

  public void flush() {
    Object value2 = null;
    this.drawContext = (DrawContext) value2;
    this.itemRenderStatesByBatchKey.clear();
  }

  public static ItemRenderer getItemRenderer() {
    ItemRenderer itemRenderer = INSTANCE;
    if (itemRenderer != null) {
      return itemRenderer;
    }
    synchronized (ItemRenderer.class) {
      itemRenderer = INSTANCE;
      if (itemRenderer != null) {
        return itemRenderer;
      }
      INSTANCE = (itemRenderer = new ItemRenderer());
      return itemRenderer;
    }
  }

  @Override
  public void close() {
    this.itemRenderStatesByBatchKey.clear();
    this.count = 0;
    this.itemMeshsByItemKey.clear();
    this.cachedTexturesByIdentifier.clear();
    Object value2 = null;
    this.drawContext = (DrawContext) value2;
    this.resetGpuBuffer();
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(ItemCommand itemCommand) {
    DrawContext drawContext2 = this.drawContext;
    this.getItemModelManager(drawContext2, itemCommand);
  }

  private void getItemModelManager(DrawContext drawContext2, ItemCommand itemCommand) {
    if (drawContext2 != null && itemCommand != null && itemCommand.visible()) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.getItemModelManager() != null) {
        try {
          GuiRenderState renderState2 =
              ((DrawContextMixin) drawContext2).waterclient_getGuiRenderState();
          int layerSerial2 = ((GuiLayerSerialAccess) renderState2).waterclient_getLayerSerial();
          Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
          AffineTransform2D affineTransform2D =
              AffineTransform2D.computeAffineTransform2D(matrices);
          ItemRenderer itemRenderer = this;
          ItemMesh animated = this.isAnimated(instance, itemCommand);
          if (animated.specialRenderer() != null) {
            itemRenderer = this;
            this.getMatrices(drawContext2, itemCommand);
            return;
          }
          for (ItemQuad quad : animated.quads()) {
            Identifier id = quad.atlas();
            itemRenderer = this;
            ItemTexture glTextureView = this.getGlTextureView(id);
            if (glTextureView != null) {
              float glintAlpha =
                  itemCommand.options().glintMode().enabled(itemCommand.stack(), quad.foil())
                      ? itemCommand.options().glintStrength()
                      : 0.0F;
              int intValue = itemCommand.options().color();
              int intValue2 = quad.tint();
              float floatValue = itemCommand.options().alpha();
              int color = computeCount(intValue, intValue2, floatValue);
              float x = itemCommand.x();
              float y = itemCommand.y();
              float size = itemCommand.size();
              itemRenderer = this;
              this.addSimpleElement(
                  renderState2,
                  layerSerial2,
                  matrices,
                  affineTransform2D,
                  glTextureView,
                  quad,
                  x,
                  y,
                  size,
                  color,
                  glintAlpha);
            }
          }
        } catch (RuntimeException failure) {
          ClientLog.logger.warn(
              "[RenderItem] Failed to submit item: {}",
              itemCommand.stack().getName().getString(),
              failure);
        }
      }
    }
  }

  int reserve(float floatValue) {
    int count2 = this.count;
    this.count = (this.count + 1);
    if (count2 == 4096) {
      return -1;
    }
    this.amountArray[count2] = floatValue;
    this.enabled = true;
    return count2;
  }

  private static int computeCount(int intValue) {
    return (intValue & 0xFF000000) == 0 && (intValue & 16777215) != 0
        ? intValue | 0xFF000000
        : intValue;
  }

  public static void resetINSTANCE() {
    ItemRenderer itemRenderer = INSTANCE;
    if (itemRenderer != null) {
      itemRenderer.close();
      Object value2 = null;
      INSTANCE = (ItemRenderer) value2;
    }
  }

  public void beginGuiFrame() {
    this.count = 0;
    this.enabled = false;
  }

  public void prepareBuffers() {
    if (this.count != 0) {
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

  public boolean isItemPipeline(RenderPipeline renderPipeline) {
    return renderPipeline == pipeline;
  }

  public void beginFrame(DrawContext drawContext2) {
    if (this.drawContext != drawContext2) {
      this.itemRenderStatesByBatchKey.clear();
    }
    this.drawContext = drawContext2;
  }

  private static float computeAmount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    return floatValue * floatValue4 - floatValue3 * floatValue2;
  }

  public void bindParams(RenderPass renderPass) {
    if (renderPass != null) {
      if (this.count != 0) {
        GpuBuffer buffer = this.ensureParamsBuffer();
        if (buffer != null) {
          renderPass.setUniform("ItemParamsArray", buffer);
        }
        return;
      }
    }
  }

  public void clearCaches() {
    this.itemMeshsByItemKey.clear();
    this.cachedTexturesByIdentifier.clear();
  }

  private ItemTexture getGlTextureView(Identifier id) {
    if (id == null) {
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
    AbstractTexture texture2 = textureManager.getTexture(id);
    if (texture2 != null && texture2.getGlTextureView() != null) {
      ItemRenderer.CachedTexture cachedTexture = this.cachedTexturesByIdentifier.get(id);
      if (cachedTexture != null && cachedTexture.texture() == texture2) {
        return cachedTexture.value();
      }
      TextureSetup textureSetup =
          TextureSetup.of(
              texture2.getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
      ItemTexture value2 = new ItemTexture(id, textureSetup);
      this.cachedTexturesByIdentifier.put(id, new ItemRenderer.CachedTexture(texture2, value2));
      return value2;
    } else {
      return null;
    }
  }

  private static Vector3f mulPosition(Vector3fc v, Matrix4f mat) {
    return new Vector3f(v).mulPosition(mat);
  }

  private GpuBuffer ensureWritableParamsBuffer() {
    if (this.gpuBuffer != null) {
      if (!this.gpuBuffer.isClosed()) {
        if (this.gpuBuffer.size() >= 65536L) {
          return this.gpuBuffer;
        }
      }
    }
    this.resetGpuBuffer();
    try {
      this.gpuBuffer =
          RenderSystem.getDevice().createBuffer(() -> "waterclient_item_params", 136, 65536L);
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

  private ByteBuffer calloc(MemoryStack memoryStack) {
    ByteBuffer byteBuffer = memoryStack.calloc(65536);
    float floatValue = (float) (System.nanoTime() % 30000000000L) / 1.0E9F;
    int index = 0;
    while (true) {
      if (index >= this.count) {
        byteBuffer.position(0);
        return byteBuffer;
      }
      int intValue = index * 4 * 4;
      byteBuffer.putFloat(intValue, this.amountArray[index]);
      byteBuffer.putFloat(intValue + 4, floatValue);
      byteBuffer.putFloat(intValue + 8, 0.0F);
      byteBuffer.putFloat(intValue + 12, 0.0F);
      index++;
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
          RenderSystem.getDevice().createBuffer(() -> "waterclient_item_params", 128, data);
      this.enabled = false;
      return this.gpuBuffer;
    }
  }

  private static int computeCount(int intValue, float floatValue) {
    intValue = computeCount(intValue);
    int intValue3 = intValue >>> 24 & 0xFF;
    int intValue4 = Math.round((intValue >>> 16 & 0xFF) * floatValue);
    int intValue5 = max(intValue4);
    int intValue6 = Math.round((intValue >>> 8 & 0xFF) * floatValue);
    int intValue7 = max(intValue6);
    int intValue8 = Math.round((intValue & 0xFF) * floatValue);
    int intValue9 = max(intValue8);
    return intValue3 << 24 | intValue5 << 16 | intValue7 << 8 | intValue9;
  }

  private void addSimpleElement(
      GuiRenderState renderState2,
      int layerSerial2,
      Matrix3x2f mat,
      AffineTransform2D poseKey2,
      ItemTexture itemTexture,
      ItemQuad quad,
      float x,
      float y,
      float floatValue,
      int color,
      float glintAlpha) {
    ItemRenderer.BatchKey batchKey =
        new ItemRenderer.BatchKey(renderState2, layerSerial2, itemTexture.id(), poseKey2);
    ItemRenderState state = this.itemRenderStatesByBatchKey.get(batchKey);
    if (state == null) {
      state = new ItemRenderState(mat, itemTexture);
      state.add(quad, x, y, floatValue, color, glintAlpha);
      this.itemRenderStatesByBatchKey.put(batchKey, state);
      renderState2.addSimpleElement(state);
    } else {
      state.add(quad, x, y, floatValue, color, glintAlpha);
    }
  }

  private static float computeAmount(Direction direction) {
    if (direction == null) {
      return 0.84F;
    }
    float floatValue;
    switch (direction) {
      case UP:
        floatValue = 0.98F;
        break;
      case DOWN:
        floatValue = 0.72F;
        break;
      case NORTH:
        floatValue = 0.9F;
        break;
      case SOUTH:
        floatValue = 0.84F;
        break;
      case EAST:
      case WEST:
        floatValue = 0.78F;
        break;
      default:
        throw new MatchException(null, null);
    }
    return floatValue;
  }

  private static int hasTint(BakedQuad bakedQuad, int[] intValues) {
    int intValue = -1;
    int index;
    if (bakedQuad.hasTint() && (index = bakedQuad.tintIndex()) >= 0 && index < intValues.length) {
      int intValue2 = intValues[index];
      intValue = computeCount(intValue2);
    }
    return intValue;
  }

  private static int max(int intValue) {
    return Math.max(0, Math.min(255, intValue));
  }

  private ItemMesh isAnimated(MinecraftClient minecraftClient, ItemStack stack2, int seed2) {
    net.minecraft.client.render.item.ItemRenderState renderState2 =
        new net.minecraft.client.render.item.ItemRenderState();
    minecraftClient
        .getItemModelManager()
        .clearAndUpdate(
            renderState2,
            stack2,
            ItemDisplayContext.GUI,
            minecraftClient.world,
            minecraftClient.player,
            seed2);
    ItemRenderStateMixin itemRenderStateMixin = (ItemRenderStateMixin) renderState2;
    LayerRenderState[] layerRenderStateArray = itemRenderStateMixin.waterclient_getLayers();
    int intValue =
        Math.min(
            itemRenderStateMixin.waterclient_getActiveLayerCount(), layerRenderStateArray.length);
    for (int index = 0; index < intValue; index++) {
      LayerRenderState layerRenderState = layerRenderStateArray[index];
      if (this.matchesLayerRenderState(layerRenderState)) {
        return new ItemMesh(List.of(), renderState2.isAnimated(), true);
      }
    }
    ArrayList arrayList = new ArrayList(Math.max(8, intValue * 8));
    ItemRenderer.Bounds bounds = new ItemRenderer.Bounds();
    for (int index2 = 0; index2 < intValue; index2++) {
      LayerRenderState layerRenderState2 = layerRenderStateArray[index2];
      List list = arrayList;
      this.getQuads(list, bounds, layerRenderState2);
    }
    arrayList.sort(Comparator.comparingDouble(ItemRenderer.ProjectedQuad::depth));
    ItemRenderer.ProjectedBounds projectedBounds =
        ItemRenderer.ProjectedBounds.computeProjectedBounds(bounds);
    ArrayList arrayList2 = new ArrayList(arrayList.size());
    for (ItemRenderer.ProjectedQuad projectedQuad :
        (java.lang.Iterable<ItemRenderer.ProjectedQuad>) (java.lang.Iterable<?>) arrayList) {
      arrayList2.add(this.computeAmount(projectedQuad, projectedBounds));
    }
    return new ItemMesh(List.copyOf(arrayList2), renderState2.isAnimated(), false);
  }

  private ItemMesh isAnimated(MinecraftClient minecraftClient, ItemCommand itemCommand) {
    ItemRenderer.ItemKey itemKey =
        ItemRenderer.ItemKey.computeItemKey(itemCommand.stack(), itemCommand.seed());
    ItemMesh itemMesh = this.itemMeshsByItemKey.get(itemKey);
    if (itemMesh != null) {
      return itemMesh;
    }
    ItemStack stack2 = itemCommand.stack();
    int seed2 = itemCommand.seed();
    ItemMesh animated = this.isAnimated(minecraftClient, stack2, seed2);
    if (!animated.animated()) {
      this.itemMeshsByItemKey.put(itemKey, animated);
    }
    return animated;
  }

  private static float computeAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8) {
    float floatValue9 = computeAmount(floatValue, floatValue2, floatValue3, floatValue4);
    floatValue9 += computeAmount(floatValue3, floatValue4, floatValue5, floatValue6);
    floatValue9 += computeAmount(floatValue5, floatValue6, floatValue7, floatValue8);
    return Math.abs(floatValue9 + computeAmount(floatValue7, floatValue8, floatValue, floatValue2))
        * 0.5F;
  }

  private Matrix4f getPositionMatrix(
      ItemRenderStateLayerRenderStateMixin itemRenderStateLayerRenderStateMixin) {
    net.minecraft.client.util.math.MatrixStack.Entry entry =
        new net.minecraft.client.util.math.MatrixStack.Entry();
    Transformation transformation =
        itemRenderStateLayerRenderStateMixin.waterclient_getItemTransform();
    if (transformation == null) {
      transformation = Transformation.IDENTITY;
    }
    transformation.apply(false, entry);
    return new Matrix4f(entry.getPositionMatrix());
  }

  private ItemRenderer.ProjectedQuad getX(
      BakedQuad bakedQuad, Matrix4f mat, int tint2, boolean foil2, boolean flag) {
    Vector3fc v = bakedQuad.position0();
    Vector3fc v4 = bakedQuad.position1();
    Vector3fc v5 = bakedQuad.position2();
    Vector3fc v6 = bakedQuad.position3();
    Vector3f vector3f = mulPosition(v, mat);
    Vector3f vector3f2 = mulPosition(v4, mat);
    Vector3f vector3f3 = mulPosition(v5, mat);
    Vector3f vector3f4 = mulPosition(v6, mat);
    long x = bakedQuad.packedUV0();
    long x4 = bakedQuad.packedUV1();
    long x5 = bakedQuad.packedUV2();
    long x6 = bakedQuad.packedUV3();
    float depth2 = (vector3f.z + vector3f2.z + vector3f3.z + vector3f4.z) * 0.25F;
    int intValue;
    if (flag) {
      Direction direction = bakedQuad.face();
      float floatValue = computeAmount(direction);
      intValue = computeCount(tint2, floatValue);
    } else {
      intValue = tint2;
    }
    Identifier atlasId = bakedQuad.sprite().getAtlasId();
    float x7 = vector3f.x;
    float y = vector3f.y;
    float x8 = Vector2f.getX(x);
    float y4 = Vector2f.getY(x);
    float x9 = vector3f2.x;
    float y5 = vector3f2.y;
    float x10 = Vector2f.getX(x4);
    float y6 = Vector2f.getY(x4);
    float x11 = vector3f3.x;
    float y7 = vector3f3.y;
    float x12 = Vector2f.getX(x5);
    float y8 = Vector2f.getY(x5);
    float x13 = vector3f4.x;
    float y9 = vector3f4.y;
    float x14 = Vector2f.getX(x6);
    float y10 = Vector2f.getY(x6);
    float y11 = vector3f4.y;
    float x15 = vector3f4.x;
    float y12 = vector3f3.y;
    float x16 = vector3f3.x;
    float y13 = vector3f2.y;
    float x17 = vector3f2.x;
    float y14 = vector3f.y;
    float x18 = vector3f.x;
    return new ItemRenderer.ProjectedQuad(
        atlasId,
        x7,
        y,
        x8,
        y4,
        x9,
        y5,
        x10,
        y6,
        x11,
        y7,
        x12,
        y8,
        x13,
        y9,
        x14,
        y10,
        intValue,
        foil2,
        depth2,
        computeAmount(x18, y14, x17, y13, x16, y12, x15, y11),
        vector3f.z,
        vector3f2.z,
        vector3f3.z,
        vector3f4.z);
  }

  private static int computeCount(int intValue, int intValue2, float floatValue) {
    intValue = computeCount(intValue);
    intValue2 = computeCount(intValue2);
    int intValue5 =
        Math.round((intValue >>> 24 & 0xFF) * ((intValue2 >>> 24 & 0xFF) / 255.0F) * floatValue);
    int intValue6 = (intValue >>> 16 & 0xFF) * (intValue2 >>> 16 & 0xFF) / 255;
    int intValue7 = (intValue >>> 8 & 0xFF) * (intValue2 >>> 8 & 0xFF) / 255;
    int intValue8 = (intValue & 0xFF) * (intValue2 & 0xFF) / 255;
    return max(intValue5) << 24 | intValue6 << 16 | intValue7 << 8 | intValue8;
  }

  private void getQuads(List list, ItemRenderer.Bounds bounds, LayerRenderState layerRenderState) {
    if (layerRenderState != null) {
      var quads = layerRenderState.getQuads();
      if (!quads.isEmpty()) {
        ItemRenderStateLayerRenderStateMixin itemRenderStateLayerRenderStateMixin =
            (ItemRenderStateLayerRenderStateMixin) layerRenderState;
        Glint glint = itemRenderStateLayerRenderStateMixin.waterclient_getFoilType();
        boolean foil2 = glint != Glint.NONE;
        int[] intValues = itemRenderStateLayerRenderStateMixin.waterclient_getTintLayers();
        if (intValues == null) {
          intValues = COUNT_ARRAY;
        }
        ItemRenderer itemRenderer = this;
        Matrix4f positionMatrix = this.getPositionMatrix(itemRenderStateLayerRenderStateMixin);
        boolean flag = itemRenderStateLayerRenderStateMixin.waterclient_getUsesBlockLight();
        if (flag) {
          bounds.resetEnabled();
        }
        for (BakedQuad bakedQuad : (java.lang.Iterable<BakedQuad>) (java.lang.Iterable<?>) quads) {
          int tint2 = hasTint(bakedQuad, intValues);
          itemRenderer = this;
          ItemRenderer.ProjectedQuad x = this.getX(bakedQuad, positionMatrix, tint2, foil2, flag);
          if (!(x.area() < 2.0E-6F)) {
            bounds.updateAmount(x.x0(), x.y0(), x.z0());
            bounds.updateAmount(x.x1(), x.y1(), x.z1());
            bounds.updateAmount(x.x2(), x.y2(), x.z2());
            bounds.updateAmount(x.x3(), x.y3(), x.z3());
            list.add(x);
          }
        }
      }
    }
  }

  private boolean matchesLayerRenderState(LayerRenderState layerRenderState) {
    return layerRenderState != null
        && ((ItemRenderStateLayerRenderStateMixin) layerRenderState)
                .waterclient_getSpecialRenderer()
            != null;
  }

  private ItemQuad computeAmount(
      ItemRenderer.ProjectedQuad projectedQuad, ItemRenderer.ProjectedBounds projectedBounds) {
    return new ItemQuad(
        projectedQuad.atlas(),
        projectedBounds.computeAmount(projectedQuad.x0()),
        projectedBounds.computeAmountWithAmount(projectedQuad.y0()),
        projectedQuad.u0(),
        projectedQuad.v0(),
        projectedBounds.computeAmount(projectedQuad.x1()),
        projectedBounds.computeAmountWithAmount(projectedQuad.y1()),
        projectedQuad.u1(),
        projectedQuad.v1(),
        projectedBounds.computeAmount(projectedQuad.x2()),
        projectedBounds.computeAmountWithAmount(projectedQuad.y2()),
        projectedQuad.u2(),
        projectedQuad.v2(),
        projectedBounds.computeAmount(projectedQuad.x3()),
        projectedBounds.computeAmountWithAmount(projectedQuad.y3()),
        projectedQuad.u3(),
        projectedQuad.v3(),
        projectedQuad.tint(),
        projectedQuad.foil());
  }

  private void getMatrices(DrawContext drawContext2, ItemCommand itemCommand) {
    float xy = itemCommand.size() / 16.0F;
    if (!(xy <= 0.0F)) {
      drawContext2.getMatrices().pushMatrix();
      try {
        GuiTransforms.getWindow(drawContext2.getMatrices());
        drawContext2.getMatrices().translate(itemCommand.x(), itemCommand.y());
        drawContext2.getMatrices().scale(xy);
        drawContext2.drawItem(itemCommand.stack(), 0, 0, itemCommand.seed());
      } finally {
        drawContext2.getMatrices().popMatrix();
      }
    }
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/item"));
    builder = builder.withVertexShader(of("core/item"));
    pipeline =
        builder
            .withFragmentShader(of("core/item"))
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("ItemParamsArray", UniformType.UNIFORM_BUFFER)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .build();
  }

  public static void ensureInitialized() {}

  public record BatchKey(
      GuiRenderState renderState,
      int layerSerial,
      Identifier textureId,
      AffineTransform2D poseKey) {
    public GuiRenderState renderState() {
      return this.renderState;
    }

    public int layerSerial() {
      return this.layerSerial;
    }

    public Identifier textureId() {
      return this.textureId;
    }

    public AffineTransform2D poseKey() {
      return this.poseKey;
    }
  }

  private static class Bounds {
    float amount = Float.MAX_VALUE;
    float primaryAmount = Float.MAX_VALUE;
    float secondaryAmount = Float.MAX_VALUE;
    float rainGradient = -3.4028235E38F;
    float rainGradientAmount = -3.4028235E38F;
    float primaryRainGradient = -3.4028235E38F;
    boolean enabled = false;

    void updateAmount(float floatValue, float floatValue2, float floatValue3) {
      this.amount = Math.min(this.amount, floatValue);
      this.primaryAmount = Math.min(this.primaryAmount, floatValue2);
      this.secondaryAmount = Math.min(this.secondaryAmount, floatValue3);
      this.rainGradient = Math.max(this.rainGradient, floatValue);
      this.rainGradientAmount = Math.max(this.rainGradientAmount, floatValue2);
      this.primaryRainGradient = Math.max(this.primaryRainGradient, floatValue3);
    }

    void resetEnabled() {
      this.enabled = true;
    }
  }

  public record CachedTexture(AbstractTexture texture, ItemTexture value) {
    public AbstractTexture texture() {
      return this.texture;
    }

    public ItemTexture value() {
      return this.value;
    }
  }

  public record ItemKey(ItemStack stack, int seed) {
    public static ItemRenderer.ItemKey computeItemKey(ItemStack stack2, int seed2) {
      return new ItemRenderer.ItemKey(stack2, seed2);
    }

    public ItemStack stack() {
      return this.stack;
    }

    public int seed() {
      return this.seed;
    }
  }

  private static class ProjectedBounds {
    final float amount;
    final float primaryAmount;
    final float secondaryAmount;
    final float tertiaryAmount;

    ProjectedBounds(
        float amount2, float primaryAmount2, float secondaryAmount2, float tertiaryAmount2) {
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
      this.secondaryAmount = secondaryAmount2;
      this.tertiaryAmount = tertiaryAmount2;
    }

    static ItemRenderer.ProjectedBounds computeProjectedBounds(ItemRenderer.Bounds bounds) {
      float floatValue = Math.max(1.0E-4F, bounds.rainGradient - bounds.amount);
      float floatValue2 = Math.max(1.0E-4F, bounds.rainGradientAmount - bounds.primaryAmount);
      return new ItemRenderer.ProjectedBounds(
          bounds.amount, bounds.primaryAmount, floatValue, floatValue2);
    }

    float computeAmount(float floatValue) {
      return (floatValue - this.amount) / this.secondaryAmount;
    }

    float computeAmountWithAmount(float floatValue) {
      return (floatValue - this.primaryAmount) / this.tertiaryAmount;
    }
  }

  public record ProjectedQuad(
      Identifier atlas,
      float x0,
      float y0,
      float u0,
      float v0,
      float x1,
      float y1,
      float u1,
      float v1,
      float x2,
      float y2,
      float u2,
      float v2,
      float x3,
      float y3,
      float u3,
      float v3,
      int tint,
      boolean foil,
      float depth,
      float area,
      float z0,
      float z1,
      float z2,
      float z3) {
    public ProjectedQuad(
        Identifier atlas,
        float x0,
        float y0,
        float u0,
        float v0,
        float x1,
        float y1,
        float u1,
        float v1,
        float x2,
        float y2,
        float u2,
        float v2,
        float x3,
        float y3,
        float u3,
        float v3,
        int tint,
        boolean foil,
        float depth,
        float area,
        float z0,
        float z1,
        float z2,
        float z3) {
      this.atlas = atlas;
      this.x0 = x0;
      this.y0 = y0;
      this.u0 = u0;
      this.v0 = v0;
      this.x1 = x1;
      this.y1 = y1;
      this.u1 = u1;
      ItemRenderer.ensureInitialized();
      this.v1 = v1;
      this.x2 = x2;
      this.y2 = y2;
      this.u2 = u2;
      this.v2 = v2;
      this.x3 = x3;
      this.y3 = y3;
      this.u3 = u3;
      this.v3 = v3;
      this.tint = tint;
      this.foil = foil;
      this.depth = depth;
      this.area = area;
      this.z0 = z0;
      this.z1 = z1;
      this.z2 = z2;
      this.z3 = z3;
    }

    public Identifier atlas() {
      return this.atlas;
    }

    public float x0() {
      return this.x0;
    }

    public float y0() {
      return this.y0;
    }

    public float u0() {
      return this.u0;
    }

    public float v0() {
      return this.v0;
    }

    public float x1() {
      return this.x1;
    }

    public float y1() {
      return this.y1;
    }

    public float u1() {
      return this.u1;
    }

    public float v1() {
      return this.v1;
    }

    public float x2() {
      return this.x2;
    }

    public float y2() {
      return this.y2;
    }

    public float u2() {
      return this.u2;
    }

    public float v2() {
      return this.v2;
    }

    public float x3() {
      return this.x3;
    }

    public float y3() {
      return this.y3;
    }

    public float u3() {
      return this.u3;
    }

    public float v3() {
      return this.v3;
    }

    public int tint() {
      return this.tint;
    }

    public boolean foil() {
      return this.foil;
    }

    public float depth() {
      return this.depth;
    }

    public float area() {
      return this.area;
    }

    public float z0() {
      return this.z0;
    }

    public float z1() {
      return this.z1;
    }

    public float z2() {
      return this.z2;
    }

    public float z3() {
      return this.z3;
    }
  }
}
