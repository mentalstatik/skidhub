package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.awt.Color;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.injection.At;
import water.client.internal.LowFireRenderer;
import water.client.module.features.LowFireModule;

@org.spongepowered.asm.mixin.Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererLowFireMixin {
  @WrapMethod(method = "renderFireOverlay")
  private static void water$lowFire(
      MatrixStack matrixStack,
      VertexConsumerProvider vertexConsumerProvider,
      Sprite sprite,
      Operation<Void> operation) {
    if (!LowFireModule.isEnabledForINSTANCE()) {
      operation.call(matrixStack, vertexConsumerProvider, sprite);
    } else {
      float enabledForFireHeightSetting = LowFireModule.isEnabledForFireHeightSetting();
      if (!(enabledForFireHeightSetting <= 0.0F)
          && !(LowFireModule.isEnabledForFireOpacitySetting() <= 0.0F)) {
        matrixStack.push();
        try {
          matrixStack.translate(0.0F, -0.8F * (1.0F - enabledForFireHeightSetting), 0.0F);
          matrixStack.scale(1.0F, enabledForFireHeightSetting, 1.0F);
          operation.call(matrixStack, vertexConsumerProvider, sprite);
        } finally {
          matrixStack.pop();
        }
      }
    }
  }

  @WrapOperation(
      method = "renderFireOverlay",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/RenderLayers;fireScreenEffect(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/render/RenderLayer;"))
  private static RenderLayer water$fireLayer(
      Identifier identifier, Operation<RenderLayer> operation) {
    return LowFireModule.isEnabledForCustomColorSetting()
        ? LowFireRenderer.get(identifier)
        : operation.call(identifier);
  }

  @WrapOperation(
      method = "renderFireOverlay",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/VertexConsumer;color(FFFF)Lnet/minecraft/client/render/VertexConsumer;"))
  private static VertexConsumer water$fireColor(
      VertexConsumer vertexConsumer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      Operation<VertexConsumer> operation) {
    if (!LowFireModule.isEnabledForINSTANCE()) {
      return operation.call(vertexConsumer, floatValue, floatValue2, floatValue3, floatValue4);
    }
    Color enabledForColor = LowFireModule.isEnabledForColor();
    return operation.call(
        vertexConsumer,
        enabledForColor.getRed() / 255.0F,
        enabledForColor.getGreen() / 255.0F,
        enabledForColor.getBlue() / 255.0F,
        LowFireModule.isEnabledForFireOpacitySetting() * enabledForColor.getAlpha() / 255.0F);
  }
}
