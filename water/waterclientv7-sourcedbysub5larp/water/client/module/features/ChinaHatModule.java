package water.client.module.features;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class ChinaHatModule extends FeatureModule {
  private static final RenderPipeline chinaHatFillRenderPipeline;
  private static final RenderPipeline chinaHatLineRenderPipeline =
      RenderPipelines.register(
          RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
              .withLocation(Identifier.of("waterclient", "china_hat_line"))
              .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
              .withCull(false)
              .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
              .withDepthWrite(false)
              .withBlend(BlendFunction.LIGHTNING)
              .build());
  private final ModeSetting modeSetting =
      new ModeSetting("Mode", "China Hat", "China Hat", "Nimbus");
  private final SettingValue<Boolean> headAnchorSetting = new SettingValue<>("Head Anchor", true);
  private final SettingValue<Color> colorSetting =
      new SettingValue<>("Color", new Color(32, 116, 255, 255));
  private final SettingValue<Double> radiusSetting = new SettingValue<>("Radius", 0.62, 0.35, 1.0);

  public ChinaHatModule() {
    super("China Hat", FeatureCategory.RENDER);
    this.addSetting(this.modeSetting);
    this.addSetting(this.headAnchorSetting);
    this.addSetting(this.colorSetting);
    this.addSetting(this.radiusSetting);
  }

  @Override
  public void onRender(MatrixStack matrixStack, float tickProgress) {
    if (instance.world != null && instance.player != null) {
      if (instance.options.getPerspective() != Perspective.FIRST_PERSON) {
        Vec3d methods = StorageRenderer.getMethods(StorageRenderer.getCamera());
        double doubleValue =
            instance.player.lastRenderX
                + (instance.player.getX() - instance.player.lastRenderX) * tickProgress;
        double doubleValue2 =
            instance.player.lastRenderY
                + (instance.player.getY() - instance.player.lastRenderY) * tickProgress;
        double doubleValue3 =
            instance.player.lastRenderZ
                + (instance.player.getZ() - instance.player.lastRenderZ) * tickProgress;
        double doubleValue4 =
            doubleValue2
                + instance.player.getHeight()
                - (instance.player.isSneaking() ? 0.25 : 0.05);
        matrixStack.push();
        matrixStack.translate(
            doubleValue - methods.x, doubleValue4 - methods.y, doubleValue3 - methods.z);
        if (this.headAnchorSetting.getValue()) {
          float pitch = instance.player.getPitch(tickProgress);
          matrixStack.multiply(
              RotationAxis.POSITIVE_Y.rotationDegrees(-instance.player.getYaw(tickProgress)));
          matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(pitch));
          matrixStack.translate(0.0, Math.abs(pitch) / 90.0 * 0.3, 0.05);
        }
        try (BufferAllocator buffer = new BufferAllocator(65536)) {
          Immediate immediate = VertexConsumerProvider.immediate(buffer);
          Matrix4f positionMatrix = matrixStack.peek().getPositionMatrix();
          if (this.modeSetting.equalsIgnoreCase("Nimbus")) {
            this.getBufferForColorSetting(immediate, positionMatrix);
          } else {
            this.getBuffer(immediate, positionMatrix);
          }
          immediate.draw();
        }
        matrixStack.pop();
      }
    }
  }

  private void getBuffer(Immediate immediate, Matrix4f matrix) {
    float floatValue = this.radiusSetting.getValue().floatValue();
    Color value = this.colorSetting.getValue();
    VertexConsumer buffer = immediate.getBuffer(of());
    for (int index = 0; index < 48; index++) {
      float floatValue2 = (float) (6.283185307179586 * index / 48.0);
      float floatValue3 = (float) (6.283185307179586 * (index + 1) / 48.0);
      int argb = getAlpha(value, floatValue2, 1.0F);
      int argb2 = getAlpha(value, floatValue3, 1.0F);
      buffer.vertex(matrix, 0.0F, 0.38F, 0.0F).color(argb);
      buffer
          .vertex(
              matrix,
              (float) Math.cos(floatValue2) * floatValue,
              0.035F,
              (float) Math.sin(floatValue2) * floatValue)
          .color(argb);
      buffer
          .vertex(
              matrix,
              (float) Math.cos(floatValue3) * floatValue,
              0.035F,
              (float) Math.sin(floatValue3) * floatValue)
          .color(argb2);
      int argb3 = getAlpha(value, floatValue2, 0.62F);
      buffer.vertex(matrix, 0.0F, 0.023F, 0.0F).color(argb3);
      buffer
          .vertex(
              matrix,
              (float) Math.cos(floatValue3) * floatValue,
              0.023F,
              (float) Math.sin(floatValue3) * floatValue)
          .color(argb3);
      buffer
          .vertex(
              matrix,
              (float) Math.cos(floatValue2) * floatValue,
              0.023F,
              (float) Math.sin(floatValue2) * floatValue)
          .color(argb3);
    }
    VertexConsumer buffer2 = immediate.getBuffer(ofAndBuilder());
    Color color = new Color(value.getRed(), value.getGreen(), value.getBlue(), 255);
    int argb4 = getAlpha(color);
    for (int index2 = 0; index2 < 48; index2++) {
      float floatValue4 = (float) (6.283185307179586 * index2 / 48.0);
      float floatValue5 = (float) (6.283185307179586 * (index2 + 1) / 48.0);
      buffer2
          .vertex(
              matrix,
              (float) Math.cos(floatValue4) * floatValue,
              0.035F,
              (float) Math.sin(floatValue4) * floatValue)
          .color(argb4);
      buffer2
          .vertex(
              matrix,
              (float) Math.cos(floatValue5) * floatValue,
              0.035F,
              (float) Math.sin(floatValue5) * floatValue)
          .color(argb4);
    }
  }

  private void getBufferForColorSetting(Immediate immediate, Matrix4f matrix) {
    VertexConsumer buffer = immediate.getBuffer(ofAndBuilder());
    Color value = this.colorSetting.getValue();
    Color color = new Color(value.getRed(), value.getGreen(), value.getBlue(), 255);
    int argb = getAlpha(color);
    float floatValue = Math.min(0.55F, this.radiusSetting.getValue().floatValue());
    for (int index = 0; index < 120; index++) {
      float floatValue2 = (float) (6.283185307179586 * index / 120.0);
      float floatValue3 = (float) (6.283185307179586 * (index + 1) / 120.0);
      buffer
          .vertex(
              matrix,
              (float) Math.cos(floatValue2) * floatValue,
              0.1F,
              (float) Math.sin(floatValue2) * floatValue)
          .color(argb);
      buffer
          .vertex(
              matrix,
              (float) Math.cos(floatValue3) * floatValue,
              0.1F,
              (float) Math.sin(floatValue3) * floatValue)
          .color(argb);
    }
  }

  private static int getAlpha(Color color, float floatValue, float floatValue2) {
    float floatValue3 = 0.72F + Math.max(0.0F, (float) Math.cos(floatValue - 0.65F)) * 0.28F;
    float floatValue4 = floatValue3 * floatValue2;
    Color color2 =
        new Color(
            Math.min(255, Math.round(color.getRed() * floatValue4)),
            Math.min(255, Math.round(color.getGreen() * floatValue4)),
            Math.min(255, Math.round(color.getBlue() * floatValue4)),
            255);
    return getAlpha(color2);
  }

  private static int getAlpha(Color color) {
    return color.getAlpha() << 24 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
  }

  private static RenderLayer of() {
    return RenderLayer.of(
        "water_china_hat_fill",
        RenderSetup.builder(chinaHatFillRenderPipeline)
            .expectedBufferSize(65536)
            .translucent()
            .build());
  }

  private static RenderLayer ofAndBuilder() {
    return RenderLayer.of(
        "water_china_hat_line",
        RenderSetup.builder(chinaHatLineRenderPipeline)
            .expectedBufferSize(65536)
            .translucent()
            .build());
  }

  static {
    Snippet[] snippetArray;
    Snippet[] snippets = snippetArray = new Snippet[1];
    snippetArray[0] = RenderPipelines.POSITION_COLOR_SNIPPET;
    chinaHatFillRenderPipeline =
        RenderPipelines.register(
            RenderPipeline.builder(snippets)
                .withLocation(Identifier.of("waterclient", "china_hat_fill"))
                .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLES)
                .withCull(false)
                .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                .withDepthWrite(true)
                .withBlend(BlendFunction.TRANSLUCENT)
                .build());
  }
}
