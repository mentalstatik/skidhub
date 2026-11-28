package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.ModelWithHead;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.RotationAxis;
import water.client.legacy.module.CustomizationModule;

public class CosmeticFeatureRenderer<S extends PlayerEntityRenderState, M extends EntityModel<S>>
    extends FeatureRenderer<S, M> {
  public CosmeticFeatureRenderer(FeatureRendererContext<S, M> context) {
    super(context);
  }

  public void render(
      MatrixStack matrices,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      S value,
      float floatValue,
      float floatValue2) {
    CustomizationModule instanceForINSTANCE = CustomizationModule.getINSTANCEForINSTANCE();
    if (instanceForINSTANCE != null
        && instanceForINSTANCE.isEnabled()
        && !value.invisible
        && !value.baby) {
      MinecraftClient instance = MinecraftClient.getInstance();
      Entity entity;
      if (instance.world != null
          && (entity = instance.world.getEntityById(value.id))
              instanceof AbstractClientPlayerEntity) {
        AbstractClientPlayerEntity abstractClientPlayerEntity = (AbstractClientPlayerEntity) entity;
        boolean headAccessory = instanceForINSTANCE.isHeadAccessory(abstractClientPlayerEntity);
        boolean headAccessoryForHeadAccessorySetting =
            instanceForINSTANCE.isHeadAccessoryForHeadAccessorySetting(abstractClientPlayerEntity);
        boolean wings = instanceForINSTANCE.isWings(abstractClientPlayerEntity);
        boolean enabledForGoatSetting =
            instanceForINSTANCE.isEnabledForGoatSetting(abstractClientPlayerEntity);
        if (headAccessory
            || headAccessoryForHeadAccessorySetting
            || wings
            || enabledForGoatSetting) {
          EntityModel contextModel = this.getContextModel();
          if (headAccessory || headAccessoryForHeadAccessorySetting) {
            matrices.push();
            contextModel.getRootPart().applyTransform(matrices);
            ((ModelWithHead) contextModel).applyTransform(matrices);
            if (headAccessoryForHeadAccessorySetting) {}
            if (headAccessory) {
              matrices.push();
              matrices.multiply(RotationAxis.NEGATIVE_Z.rotationDegrees(180.0F));
              matrices.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(90.0F));
              instanceForINSTANCE.getAbilities(abstractClientPlayerEntity);
              matrices.pop();
            }
            matrices.pop();
          }
          if ((wings || enabledForGoatSetting)
              && contextModel instanceof BipedEntityModel bipedEntityModel) {
            matrices.push();
            contextModel.getRootPart().applyTransform(matrices);
            bipedEntityModel.body.applyTransform(matrices);
            if (wings) {
              boolean isGliding = value.isGliding;
              instanceForINSTANCE.getAbilities(abstractClientPlayerEntity, isGliding);
            }
            if (enabledForGoatSetting) {
              instanceForINSTANCE.initialize();
            }
            matrices.pop();
          }
        }
      }
    }
  }
}
