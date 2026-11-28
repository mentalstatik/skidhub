package water.client.module.features;

import java.awt.Color;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.joml.Vector3fc;
import water.client.internal.SettingValue;
import water.client.internal.WorldPipelines;
import water.client.mixin.ItemRenderStateGetLayerCountMixin;
import water.client.mixin.ItemRenderStateLayerRenderStateGetRenderLayerMixin;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class TotemGlowModule extends FeatureModule {
  public static TotemGlowModule INSTANCE;
  private final SettingValue<Color> colorSetting =
      new SettingValue<>("Color", new Color(255, 70, 255, 255));
  private final SettingValue<Integer> alphaSetting = new SettingValue<>("Alpha", 230, 0, 255);
  private final SettingValue<Float> sizeSetting = new SettingValue<>("Size", 1.07F, 1.01F, 1.18F);
  private final SettingValue<Boolean> pulseSetting = new SettingValue<>("Pulse", true);

  public TotemGlowModule() {
    super("Totem Glow", FeatureCategory.RENDER);
    this.addSetting(this.colorSetting);
    this.addSetting(this.alphaSetting);
    this.addSetting(this.sizeSetting);
    this.addSetting(this.pulseSetting);
    INSTANCE = this;
  }

  public static void renderModelGlowPass(
      LivingEntity entity,
      ItemStack stack,
      ItemDisplayContext displayContext,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue) {
    TotemGlowModule totemGlowModule = INSTANCE;
    MinecraftClient instance = MinecraftClient.getInstance();
    if (totemGlowModule != null
        && totemGlowModule.isEnabled()
        && entity != null
        && stack != null
        && stack.isOf(Items.TOTEM_OF_UNDYING)
        && displayContext != null
        && displayContext.isFirstPerson()
        && matrixStack != null
        && orderedRenderCommandQueue != null
        && instance != null) {
      Color value = totemGlowModule.colorSetting.getValue();
      int value2 = totemGlowModule.alphaSetting.getValue();
      float floatValue = 1.0F;
      if (totemGlowModule.pulseSetting.getValue()) {
        floatValue = 0.82F + 0.18F * (float) Math.sin(System.currentTimeMillis() / 170.0);
      }
      int red = value.getRed();
      int green = value.getGreen();
      int blue = value.getBlue();
      int intValue = Math.max(0, Math.min(255, Math.round(value2 * floatValue)));
      float value3 = totemGlowModule.sizeSetting.getValue();
      ItemRenderState renderState = new ItemRenderState();
      instance
          .getItemModelManager()
          .updateForLivingEntity(renderState, stack, displayContext, entity);
      float floatValue2 = value3 + 0.075F;
      int intValue2 = Math.round(intValue * 0.22F);
      renderModelGlowPass(
          renderState,
          displayContext,
          matrixStack,
          orderedRenderCommandQueue,
          floatValue2,
          red,
          green,
          blue,
          intValue2);
      floatValue2 = value3 + 0.04F;
      int intValue3 = Math.round(intValue * 0.42F);
      renderModelGlowPass(
          renderState,
          displayContext,
          matrixStack,
          orderedRenderCommandQueue,
          floatValue2,
          red,
          green,
          blue,
          intValue3);
      int intValue4 = Math.round(intValue * 0.88F);
      renderModelGlowPass(
          renderState,
          displayContext,
          matrixStack,
          orderedRenderCommandQueue,
          value3,
          red,
          green,
          blue,
          intValue4);
    }
  }

  private static void renderModelGlowPass(
      ItemRenderState itemRenderState,
      ItemDisplayContext itemDisplayContext,
      MatrixStack matrices,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      float x,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    if (intValue4 > 0) {
      ItemRenderStateGetLayerCountMixin itemRenderStateGetLayerCountMixin =
          (ItemRenderStateGetLayerCountMixin) itemRenderState;
      LayerRenderState[] layerRenderStateArray =
          itemRenderStateGetLayerCountMixin.water$getLayers();
      int intValue5 = itemRenderStateGetLayerCountMixin.water$getLayerCount();
      for (int index = 0; index < intValue5 && index < layerRenderStateArray.length; index++) {
        LayerRenderState layerRenderState = layerRenderStateArray[index];
        ItemRenderStateLayerRenderStateGetRenderLayerMixin
            itemRenderStateLayerRenderStateGetRenderLayerMixin =
                (ItemRenderStateLayerRenderStateGetRenderLayerMixin) layerRenderState;
        var quads = layerRenderState.getQuads();
        if (quads != null && !quads.isEmpty()) {
          matrices.push();
          Transformation transformation =
              itemRenderStateLayerRenderStateGetRenderLayerMixin.water$getTransform();
          transformation.apply(itemDisplayContext.isLeftHand(), matrices.peek());
          matrices.translate(0.5F, 0.5F, 0.5F);
          matrices.scale(x, x, x);
          matrices.translate(-0.5F, -0.5F, -0.5F);
          matrices.translate(0.0F, 0.0F, -0.004F);
          RenderLayer primaryRENDER_LAYER = WorldPipelines.getPrimaryRENDER_LAYER();
          int alpha = intValue4;
          int blue = intValue3;
          int green = intValue2;
          int red = intValue;
          orderedRenderCommandQueue.submitCustom(
              matrices,
              primaryRENDER_LAYER,
              (entry, vertexConsumer) -> {
                getPosition(entry, vertexConsumer, quads, red, green, blue, alpha);
              });
          matrices.pop();
        }
      }
    }
  }

  private static void getPosition(
      Entry entry,
      VertexConsumer vertexConsumer,
      List list,
      int red,
      int green,
      int blue,
      int alpha) {
    for (BakedQuad bakedQuad : (java.lang.Iterable<BakedQuad>) (java.lang.Iterable<?>) list) {
      getPositionMatrix(vertexConsumer, entry, bakedQuad.getPosition(0), red, green, blue, alpha);
      getPositionMatrix(vertexConsumer, entry, bakedQuad.getPosition(1), red, green, blue, alpha);
      getPositionMatrix(vertexConsumer, entry, bakedQuad.getPosition(2), red, green, blue, alpha);
      getPositionMatrix(vertexConsumer, entry, bakedQuad.getPosition(3), red, green, blue, alpha);
    }
  }

  private static void getPositionMatrix(
      VertexConsumer vertexConsumer,
      Entry entry,
      Vector3fc vector3fc,
      int red,
      int green,
      int blue,
      int alpha) {
    vertexConsumer
        .vertex(entry.getPositionMatrix(), vector3fc.x(), vector3fc.y(), vector3fc.z())
        .color(red, green, blue, alpha);
  }
}
