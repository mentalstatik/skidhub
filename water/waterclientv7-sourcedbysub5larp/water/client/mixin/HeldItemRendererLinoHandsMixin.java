package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import water.client.module.features.LinoZoomModule;

@org.spongepowered.asm.mixin.Mixin(HeldItemRenderer.class)
public class HeldItemRendererLinoHandsMixin {
  @WrapMethod(method = "renderFirstPersonItem")
  private void water$linoHands(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float floatValue,
      float floatValue2,
      Hand hand,
      float floatValue3,
      ItemStack itemStack,
      float floatValue4,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      Operation<Void> operation) {
    matrixStack.push();
    try {
      LinoZoomModule.getWindow(matrixStack);
      operation.call(
          abstractClientPlayerEntity,
          floatValue,
          floatValue2,
          hand,
          floatValue3,
          itemStack,
          floatValue4,
          matrixStack,
          orderedRenderCommandQueue,
          intValue);
    } finally {
      matrixStack.pop();
    }
  }
}
