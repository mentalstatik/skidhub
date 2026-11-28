package water.client.internal;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Atlases;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;
import water.client.mixin.DrawContextMixin;

public final class EffectIconRenderer implements AutoCloseable {
  private static volatile EffectIconRenderer INSTANCE;
  private static final VertexFormat vertexFormat =
      VertexFormat.builder()
          .add("Position", VertexFormatElement.POSITION)
          .add("UV0", VertexFormatElement.UV0)
          .add("Color", VertexFormatElement.COLOR)
          .build();
  public static final RenderPipeline pipeline;
  private final Map<Identifier, EffectIconRenderer.CachedTexture> cachedTexturesByIdentifier =
      new HashMap<>();
  private final Map<EffectIconRenderer.BatchKey, EffectIconRenderState>
      effectIconRenderStatesByBatchKey = new LinkedHashMap<>(16);
  private DrawContext drawContext;

  private EffectIconRenderer() {}

  public void flush() {
    Object value2 = null;
    this.drawContext = (DrawContext) value2;
    this.effectIconRenderStatesByBatchKey.clear();
  }

  public static EffectIconRenderer getEffectIconRenderer() {
    EffectIconRenderer effectIconRenderer = INSTANCE;
    if (effectIconRenderer != null) {
      return effectIconRenderer;
    }
    synchronized (EffectIconRenderer.class) {
      effectIconRenderer = INSTANCE;
      if (effectIconRenderer != null) {
        return effectIconRenderer;
      }
      INSTANCE = (effectIconRenderer = new EffectIconRenderer());
      return effectIconRenderer;
    }
  }

  @Override
  public void close() {
    this.effectIconRenderStatesByBatchKey.clear();
    this.cachedTexturesByIdentifier.clear();
    Object value2 = null;
    this.drawContext = (DrawContext) value2;
  }

  private static Identifier of(String path) {
    return Identifier.of("waterclient", path);
  }

  public void enqueue(EffectIconBuilder effectIconBuilder) {
    DrawContext drawContext2 = this.drawContext;
    this.hasKeyAndValue(drawContext2, effectIconBuilder);
  }

  private void hasKeyAndValue(DrawContext drawContext2, EffectIconBuilder effectIconBuilder) {
    if (drawContext2 != null
        && effectIconBuilder != null
        && effectIconBuilder.effect != null
        && effectIconBuilder.effect.hasKeyAndValue()
        && !(effectIconBuilder.amount <= 0.0F)
        && ((effectIconBuilder.count >>> 24 & 0xFF) != 0
            || (effectIconBuilder.count & 16777215) != 0)) {
      EffectIconRenderer effectIconRenderer = this;
      Sprite atlasManager = this.getAtlasManager(effectIconBuilder);
      if (atlasManager != null) {
        Identifier atlasId = atlasManager.getAtlasId();
        effectIconRenderer = this;
        EffectIconTexture textureManager = this.getTextureManager(atlasId);
        if (textureManager != null) {
          float x = effectIconBuilder.x;
          float y = effectIconBuilder.y;
          float amount = effectIconBuilder.amount;
          float minU = atlasManager.getMinU();
          float minV = atlasManager.getMinV();
          float maxU = atlasManager.getMaxU();
          float maxV = atlasManager.getMaxV();
          int count = effectIconBuilder.count;
          EffectIconCommand effectIconCommand =
              new EffectIconCommand(x, y, amount, minU, minV, maxU, maxV, computeCount(count));
          try {
            GuiRenderState renderState2 =
                ((DrawContextMixin) drawContext2).waterclient_getGuiRenderState();
            int layerSerial2 = ((GuiLayerSerialAccess) renderState2).waterclient_getLayerSerial();
            Matrix3x2f matrices = GuiTransforms.getMatrices(drawContext2);
            EffectIconRenderer.BatchKey batchKey =
                new EffectIconRenderer.BatchKey(
                    renderState2,
                    layerSerial2,
                    textureManager.id(),
                    AffineTransform2D.computeAffineTransform2D(matrices));
            EffectIconRenderState state = this.effectIconRenderStatesByBatchKey.get(batchKey);
            if (state == null) {
              state = new EffectIconRenderState(matrices, textureManager);
              state.add(effectIconCommand);
              this.effectIconRenderStatesByBatchKey.put(batchKey, state);
              renderState2.addSimpleElement(state);
            } else {
              state.add(effectIconCommand);
            }
          } catch (RuntimeException failure) {
            ClientLog.logger.warn("[EffectIconRenderer] Failed to submit effect icon", failure);
          }
        }
      }
    }
  }

  private static int computeCount(int intValue) {
    return (intValue & 0xFF000000) == 0 && (intValue & 16777215) != 0
        ? intValue | 0xFF000000
        : intValue;
  }

  public static void resetINSTANCE() {
    EffectIconRenderer effectIconRenderer = INSTANCE;
    if (effectIconRenderer != null) {
      effectIconRenderer.close();
      Object value2 = null;
      INSTANCE = (EffectIconRenderer) value2;
    }
  }

  public void beginFrame(DrawContext drawContext2) {
    if (this.drawContext != drawContext2) {
      this.effectIconRenderStatesByBatchKey.clear();
    }
    this.drawContext = drawContext2;
  }

  private Sprite getAtlasManager(EffectIconBuilder effectIconBuilder) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && effectIconBuilder.effect != null) {
      SpriteAtlasTexture atlasTexture = instance.getAtlasManager().getAtlasTexture(Atlases.GUI);
      Identifier effectTexture = InGameHud.getEffectTexture(effectIconBuilder.effect);
      return atlasTexture.getSprite(effectTexture);
    } else {
      return null;
    }
  }

  public void barrier() {
    this.effectIconRenderStatesByBatchKey.clear();
  }

  private EffectIconTexture getTextureManager(Identifier id) {
    if (id == null) {
      return null;
    }
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.getTextureManager() != null) {
      AbstractTexture texture2 = instance.getTextureManager().getTexture(id);
      if (texture2 != null && texture2.getGlTextureView() != null) {
        EffectIconRenderer.CachedTexture cachedTexture = this.cachedTexturesByIdentifier.get(id);
        if (cachedTexture != null) {
          if (cachedTexture.texture == texture2) {
            return cachedTexture.value;
          }
        }
        TextureSetup textureSetup =
            TextureSetup.of(
                texture2.getGlTextureView(),
                RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
        EffectIconTexture value2 = new EffectIconTexture(id, textureSetup);
        this.cachedTexturesByIdentifier.put(
            id, new EffectIconRenderer.CachedTexture(texture2, value2));
        return value2;
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  public void draw(DrawContext drawContext2, EffectIconBuilder effectIconBuilder) {
    this.hasKeyAndValue(drawContext2, effectIconBuilder);
  }

  static {
    Builder builder = RenderPipeline.builder();
    builder = builder.withLocation(of("pipeline/effect_icon"));
    builder = builder.withVertexShader(of("core/effect_icon"));
    pipeline =
        builder
            .withFragmentShader(of("core/effect_icon"))
            .withVertexFormat(vertexFormat, DrawMode.QUADS)
            .withBlend(BlendFunction.TRANSLUCENT)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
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

  public record CachedTexture(AbstractTexture texture, EffectIconTexture value) {
    public AbstractTexture texture() {
      return this.texture;
    }

    public EffectIconTexture value() {
      return this.value;
    }
  }
}
