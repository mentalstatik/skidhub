package water.client.module.features;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import water.client.internal.BooleanValueSetting;
import water.client.internal.ClickGuiScreen;
import water.client.internal.HatGeometry;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.internal.WingGeometry;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class CosmeticsModule extends FeatureModule {
  public static CosmeticsModule INSTANCE;
  private static final RenderPipeline hatsRenderPipeline;
  private static final RenderLayer layer;
  private static final RenderPipeline cosmeticWingsRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
              .withLocation(Identifier.of("waterclient", "cosmetic_wings"))
              .withVertexShader(Identifier.of("waterclient", "cosmetic_wings"))
              .withFragmentShader(Identifier.of("waterclient", "cosmetic_wings"))
              .withSampler("Sampler0")
              .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
              .withBlend(BlendFunction.TRANSLUCENT)
              .withCull(false)
              .withDepthWrite(true)
              .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
              .build());
  private static final RenderLayer layerRenderLayer =
      RenderLayer.of(
          "water_cosmetic_wings",
          RenderSetup.builder(cosmeticWingsRenderPipeline)
              .texture(
                  "Sampler0", Identifier.of("waterclient", "textures/cosmetics/angel_wings.png"))
              .expectedBufferSize(65536)
              .build());
  private static final RenderPipeline crystalWingsRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
              .withLocation(Identifier.of("waterclient", "crystal_wings"))
              .withVertexShader(Identifier.of("waterclient", "cosmetic_wings"))
              .withFragmentShader(Identifier.of("waterclient", "crystal_wings"))
              .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
              .withCull(false)
              .withDepthWrite(true)
              .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
              .build());
  private static final RenderLayer primaryLayer =
      RenderLayer.of(
          "water_crystal_wings",
          RenderSetup.builder(crystalWingsRenderPipeline).expectedBufferSize(65536).build());
  private final SettingValue<Boolean> hatsSetting = new SettingValue<>("Hats", true);
  private final SettingValue<Boolean> angelWingsSetting = new SettingValue<>("Angel Wings", false);
  private final SettingValue<Double> wingSizeSetting =
      new SettingValue<>("Wing Size", 1.0, 0.5, 1.5);
  private final SettingValue<Double> wingDistanceSetting =
      new SettingValue<>("Wing Distance", 0.34, 0.0, 1.5);
  private final SettingValue<Boolean> wingMovementSetting =
      new SettingValue<>("Wing Movement", true);
  private final SettingValue<Color> wingColorSetting =
      new SettingValue<>("Wing Color", new Color(245, 245, 248));
  private final ModeSetting wingStyleSetting =
      new ModeSetting("Wing Style", "Angel", WingGeometry.STRING_ARRAY);
  private List<WingGeometry.Vertex> vertexs = List.of();
  private int[] countArray = new int[0];
  private int rGB;
  private String value = "";
  private final Map<Integer, CosmeticsModule.PlayerTransform> playerTransformsByInteger =
      new HashMap<>();
  private final ModeSetting styleSetting =
      new ModeSetting("Style", "Classic", HatGeometry.STRING_ARRAY);
  private final ModeSetting playersSetting = new ModeSetting("Players", "Self", "Self", "All");
  private final SettingValue<Color> hatColorSetting =
      new SettingValue<>("Hat Color", new Color(83, 85, 94));
  private final SettingValue<Color> bandColorSetting =
      new SettingValue<>("Band Color", new Color(29, 20, 22));
  private final SettingValue<Double> sizeSetting = new SettingValue<>("Size", 1.0, 0.7, 1.4);
  private final SettingValue<Double> heightOffsetSetting =
      new SettingValue<>("Height Offset", 0.0, -0.1, 0.3);
  private final Map<Integer, CosmeticsModule.PlayerTransform> playerTransformsByIntegerMap =
      new HashMap<>();
  private BufferAllocator buffer;
  private Immediate immediate;
  private List<HatGeometry.Vertex> vertexsList = List.of();
  private String valueString = "";
  private ClientWorld clientWorld;

  public CosmeticsModule() {
    super("Cosmetics", FeatureCategory.RENDER);
    INSTANCE = this;
    this.addSetting(
        new BooleanValueSetting(
            "Wardrobe",
            "Open previews",
            () -> {
              if (instance.currentScreen instanceof ClickGuiScreen clickGuiScreen) {
                clickGuiScreen.openCosmetics();
              }
            }));
    this.addSetting(this.hatsSetting);
    this.addSetting(this.angelWingsSetting);
    this.styleSetting.visibleWhen(() -> this.hatsSetting.getValue());
    this.hatColorSetting.visibleWhen(() -> this.hatsSetting.getValue());
    this.bandColorSetting.visibleWhen(() -> this.hatsSetting.getValue());
    this.sizeSetting.visibleWhen(() -> this.hatsSetting.getValue());
    this.heightOffsetSetting.visibleWhen(() -> this.hatsSetting.getValue());
    this.addSetting(this.wingStyleSetting.visibleWhen(() -> this.angelWingsSetting.getValue()));
    this.addSetting(this.wingDistanceSetting.visibleWhen(() -> this.angelWingsSetting.getValue()));
    this.addSetting(this.wingSizeSetting.visibleWhen(() -> this.angelWingsSetting.getValue()));
    this.addSetting(this.wingMovementSetting.visibleWhen(() -> this.angelWingsSetting.getValue()));
    this.addSetting(this.wingColorSetting.visibleWhen(() -> this.angelWingsSetting.getValue()));
    this.addSetting(this.styleSetting);
    this.addSetting(this.playersSetting);
    this.addSetting(this.hatColorSetting);
    this.addSetting(this.bandColorSetting);
    this.addSetting(this.sizeSetting);
    this.addSetting(this.heightOffsetSetting);
    for (SettingValue settingValue : this.getSettings()) {
      if (!(settingValue instanceof BooleanValueSetting)) {
        settingValue.visibleWhen(() -> false);
      }
    }
  }

  public boolean isEnabled(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    return this.isEnabled()
        && instance.player != null
        && !abstractClientPlayerEntity.isInvisible()
        && !abstractClientPlayerEntity.isSpectator()
        && (this.playersSetting.equalsIgnoreCase("All")
            || abstractClientPlayerEntity == instance.player)
        && (abstractClientPlayerEntity != instance.player
            || !instance.options.getPerspective().isFirstPerson())
        && abstractClientPlayerEntity.squaredDistanceTo(instance.player) <= 2304.0;
  }

  public void clear(AbstractClientPlayerEntity abstractClientPlayerEntity, Matrix4f mat) {
    if (this.clientWorld != instance.world) {
      this.clientWorld = instance.world;
      this.playerTransformsByIntegerMap.clear();
      this.playerTransformsByInteger.clear();
    }
    this.playerTransformsByInteger.put(
        abstractClientPlayerEntity.getId(),
        new CosmeticsModule.PlayerTransform(new Matrix4f(mat), System.nanoTime()));
  }

  public void clearForPlayerTransformsByIntegerMap(
      AbstractClientPlayerEntity abstractClientPlayerEntity, Matrix4f mat) {
    if (this.clientWorld != instance.world) {
      this.clientWorld = instance.world;
      this.playerTransformsByIntegerMap.clear();
      this.playerTransformsByInteger.clear();
    }
    this.playerTransformsByIntegerMap.put(
        abstractClientPlayerEntity.getId(),
        new CosmeticsModule.PlayerTransform(new Matrix4f(mat), System.nanoTime()));
  }

  @Override
  public void onEnable() {
    this.playerTransformsByIntegerMap.clear();
    this.playerTransformsByInteger.clear();
    this.clientWorld = instance.world;
  }

  @Override
  public void onDisable() {
    this.playerTransformsByIntegerMap.clear();
    this.playerTransformsByInteger.clear();
    this.clientWorld = null;
    if (this.buffer != null) {
      this.buffer.close();
      this.buffer = null;
      this.immediate = null;
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (this.clientWorld != instance.world) {
      this.clientWorld = instance.world;
      this.playerTransformsByIntegerMap.clear();
      this.playerTransformsByInteger.clear();
    }
    if (instance.world != null && instance.player != null) {
      long longValue = System.nanoTime();
      Set<java.util.Map.Entry<Integer, PlayerTransform>> set =
          this.playerTransformsByIntegerMap.entrySet();
      set.removeIf(entry -> longValue - entry.getValue().time > 250000000L);
      set = this.playerTransformsByInteger.entrySet();
      set.removeIf(entry2 -> longValue - entry2.getValue().time > 250000000L);
      if (!this.playerTransformsByIntegerMap.isEmpty()
          || !this.playerTransformsByInteger.isEmpty()) {
        Camera camera = StorageRenderer.getCamera();
        if (camera != null) {
          Vec3d methods = StorageRenderer.getMethods(camera);
          if (!this.valueString.equals(this.styleSetting.getValue())) {
            this.valueString = this.styleSetting.getValue();
            this.vertexsList = HatGeometry.copyOf(this.valueString);
          }
          if (this.angelWingsSetting.getValue()
              && !this.value.equals(this.wingStyleSetting.getValue())) {
            this.value = this.wingStyleSetting.getValue();
            this.vertexs = WingGeometry.computeIfAbsent(this.value);
            this.countArray = new int[0];
          }
          if (this.angelWingsSetting.getValue()
              && (this.countArray.length != this.vertexs.size()
                  || this.rGB != this.wingColorSetting.getValue().getRGB())) {
            this.rGB = this.wingColorSetting.getValue().getRGB();
            this.countArray = new int[this.vertexs.size()];
            for (int index = 0; index < this.vertexs.size(); index++) {
              WingGeometry.Vertex vertex = this.vertexs.get(index);
              this.countArray[index] =
                  WingGeometry.clamp(
                      this.value, this.wingColorSetting.getValue(), vertex.v(), vertex.shade());
            }
          }
          if (this.buffer == null) {
            this.buffer = new BufferAllocator(262144);
            this.immediate = VertexConsumerProvider.immediate(this.buffer);
          }
          VertexConsumer buffer2 = this.immediate.getBuffer(layer);
          for (AbstractClientPlayerEntity abstractClientPlayerEntity :
              instance.world.getPlayers()) {
            CosmeticsModule.PlayerTransform playerTransform =
                this.playerTransformsByIntegerMap.get(abstractClientPlayerEntity.getId());
            if (this.isEnabled(abstractClientPlayerEntity)
                && this.hatsSetting.getValue()
                && playerTransform != null) {
              matrixStack.push();
              try {
                double doubleValue =
                    abstractClientPlayerEntity.lastRenderX
                        + (abstractClientPlayerEntity.getX()
                                - abstractClientPlayerEntity.lastRenderX)
                            * floatValue;
                double doubleValue2 =
                    abstractClientPlayerEntity.lastRenderY
                        + (abstractClientPlayerEntity.getY()
                                - abstractClientPlayerEntity.lastRenderY)
                            * floatValue;
                double doubleValue3 =
                    abstractClientPlayerEntity.lastRenderZ
                        + (abstractClientPlayerEntity.getZ()
                                - abstractClientPlayerEntity.lastRenderZ)
                            * floatValue;
                matrixStack.translate(
                    doubleValue - methods.x, doubleValue2 - methods.y, doubleValue3 - methods.z);
                matrixStack.multiplyPositionMatrix(playerTransform.matrix);
                matrixStack.translate(
                    0.0,
                    0.48
                        + this.heightOffsetSetting.getValue()
                        + (abstractClientPlayerEntity.getEquippedStack(EquipmentSlot.HEAD).isEmpty()
                            ? 0.0
                            : 0.06),
                    0.0);
                float x = this.sizeSetting.getValue().floatValue();
                matrixStack.scale(x, x, x);
                Matrix4f positionMatrix = matrixStack.peek().getPositionMatrix();
                for (HatGeometry.Vertex vertex2 : this.vertexsList) {
                  Color color =
                      vertex2.band()
                          ? this.bandColorSetting.getValue()
                          : this.hatColorSetting.getValue();
                  int argb =
                      0xFF000000
                          | Math.round(color.getRed() * vertex2.shade()) << 16
                          | Math.round(color.getGreen() * vertex2.shade()) << 8
                          | Math.round(color.getBlue() * vertex2.shade());
                  buffer2.vertex(positionMatrix, vertex2.x(), vertex2.y(), vertex2.z()).color(argb);
                }
              } finally {
                matrixStack.pop();
              }
            }
          }
          this.immediate.draw();
          if (this.angelWingsSetting.getValue()) {
            VertexConsumer buffer3 =
                this.immediate.getBuffer(
                    WingGeometry.matchesStringForSTRINGSSet(this.wingStyleSetting.getValue())
                        ? primaryLayer
                        : (WingGeometry.matchesString(this.wingStyleSetting.getValue())
                            ? layerRenderLayer
                            : layer));
            for (AbstractClientPlayerEntity abstractClientPlayerEntity2 :
                instance.world.getPlayers()) {
              if (this.isEnabled(abstractClientPlayerEntity2)) {
                this.matchesString(
                    matrixStack, buffer3, abstractClientPlayerEntity2, methods, floatValue);
              }
            }
            this.immediate.draw();
          }
        }
      }
    }
  }

  private void matchesString(
      MatrixStack matrixStack,
      VertexConsumer vertexConsumer,
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      Vec3d vec3d,
      float floatValue) {
    String value2 = this.wingStyleSetting.getValue();
    boolean flag = WingGeometry.matchesString(value2);
    boolean flag2 = WingGeometry.matchesStringForSTRINGSSet(value2);
    float floatValue2 = abstractClientPlayerEntity.age % 2400 * 4.0F;
    CosmeticsModule.PlayerTransform playerTransform =
        this.playerTransformsByInteger.get(abstractClientPlayerEntity.getId());
    if (playerTransform != null) {
      matrixStack.push();
      try {
        matrixStack.translate(
            abstractClientPlayerEntity.lastRenderX
                + (abstractClientPlayerEntity.getX() - abstractClientPlayerEntity.lastRenderX)
                    * floatValue
                - vec3d.x,
            abstractClientPlayerEntity.lastRenderY
                + (abstractClientPlayerEntity.getY() - abstractClientPlayerEntity.lastRenderY)
                    * floatValue
                - vec3d.y,
            abstractClientPlayerEntity.lastRenderZ
                + (abstractClientPlayerEntity.getZ() - abstractClientPlayerEntity.lastRenderZ)
                    * floatValue
                - vec3d.z);
        matrixStack.multiplyPositionMatrix(playerTransform.matrix);
        matrixStack.translate(0.0, -0.2, this.wingDistanceSetting.getValue());
        float x = this.wingSizeSetting.getValue().floatValue();
        matrixStack.scale(x, x, x);
        double doubleValue =
            (abstractClientPlayerEntity.age + floatValue) * 0.16
                + abstractClientPlayerEntity.getId() * 0.37;
        double doubleValue2 =
            Math.min(1.0, abstractClientPlayerEntity.getVelocity().horizontalLength() * 3.0);
        double doubleValue3 =
            this.wingMovementSetting.getValue()
                ? Math.sin(doubleValue) * (9.0 + doubleValue2 * 9.0)
                : 0.0;
        double doubleValue4 =
            this.wingMovementSetting.getValue() ? Math.sin(doubleValue - 0.7) * 0.055 : 0.0;
        for (byte x2 = -1; x2 <= 1; x2 += 2) {
          matrixStack.push();
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees((float) (-x2 * (12.0 + doubleValue3))));
          matrixStack.multiply(
              RotationAxis.POSITIVE_Z.rotationDegrees((float) (x2 * doubleValue3 * 0.18)));
          matrixStack.scale(x2, 1.0F, 1.0F);
          Matrix4f positionMatrix = matrixStack.peek().getPositionMatrix();
          for (int index = 0; index < this.vertexs.size(); index++) {
            WingGeometry.Vertex vertex = this.vertexs.get(index);
            VertexConsumer vertexConsumer2 =
                vertexConsumer.vertex(
                    positionMatrix,
                    vertex.x(),
                    vertex.y(),
                    (float) (vertex.z() + doubleValue4 * vertex.x() * vertex.x()));
            if (flag) {
              vertexConsumer2.texture(vertex.u(), vertex.v());
            } else if (flag2) {
              vertexConsumer2.texture(vertex.u() + floatValue2, vertex.v());
            }
            vertexConsumer2.color(this.countArray[index]);
          }
          matrixStack.pop();
        }
      } finally {
        matrixStack.pop();
      }
    }
  }

  static {
    Snippet[] snippetArray;
    Snippet[] snippets = snippetArray = new Snippet[1];
    snippetArray[0] = RenderPipelines.POSITION_COLOR_SNIPPET;
    hatsRenderPipeline =
        RenderPipelines.register(
            RenderPipeline.builder(snippets)
                .withLocation(Identifier.of("waterclient", "hats"))
                .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLES)
                .withCull(false)
                .withDepthWrite(true)
                .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                .build());
    layer =
        RenderLayer.of(
            "water_hats",
            RenderSetup.builder(hatsRenderPipeline).expectedBufferSize(262144).build());
  }

  private record PlayerTransform(Matrix4f matrix, long time) {}
}
