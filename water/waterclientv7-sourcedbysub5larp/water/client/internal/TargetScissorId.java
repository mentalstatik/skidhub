package water.client.internal;

import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class TargetScissorId {
  public static void computeCount(
      Immediate immediate,
      MatrixStack matrixStack,
      float floatValue,
      float y,
      float rad,
      float rad2,
      float floatValue2,
      float floatValue3,
      ScissorIdProvider scissorIdProvider) {
    if (immediate != null && matrixStack != null && !(floatValue3 <= 0.001F)) {
      matrixStack.push();
      matrixStack.translate(0.0F, y, 0.0F);
      matrixStack.multiply(RotationAxis.POSITIVE_X.rotation(rad));
      matrixStack.multiply(RotationAxis.POSITIVE_Y.rotation(rad2));
      Entry matrix = matrixStack.peek();
      VertexConsumer buffer = immediate.getBuffer(RenderLayers.lightning());
      float floatValue4 = Math.max(0.1F, floatValue - floatValue2 * 0.5F);
      float floatValue5 = floatValue + floatValue2 * 0.5F;
      for (int index = 0; index < 2; index++) {
        float floatValue6 = index * 3.1415927F;
        for (int index2 = 0; index2 < 64; index2++) {
          float floatValue7 = index2 / 64.0F;
          float floatValue8 = (index2 + 1) / 64.0F;
          float value = floatValue6 + floatValue7 * 2.3561945F;
          float value2 = floatValue6 + floatValue8 * 2.3561945F;
          float floatValue9 = MathHelper.sin(value);
          float floatValue10 = MathHelper.cos(value);
          float floatValue11 = MathHelper.sin(value2);
          float floatValue12 = MathHelper.cos(value2);
          float floatValue13 = (float) Math.sin(floatValue7 * Math.PI) * floatValue3;
          float floatValue14 = (float) Math.sin(floatValue8 * Math.PI) * floatValue3;
          int argb =
              scissorIdProvider != null
                  ? scissorIdProvider.computeCount((int) (floatValue7 * 360.0F), floatValue13)
                  : -1;
          int argb2 =
              scissorIdProvider != null
                  ? scissorIdProvider.computeCount((int) (floatValue8 * 360.0F), floatValue14)
                  : -1;
          buffer
              .vertex(matrix, floatValue10 * floatValue4, 0.0F, floatValue9 * floatValue4)
              .color(argb);
          buffer
              .vertex(matrix, floatValue10 * floatValue5, 0.0F, floatValue9 * floatValue5)
              .color(argb);
          buffer
              .vertex(matrix, floatValue12 * floatValue5, 0.0F, floatValue11 * floatValue5)
              .color(argb2);
          buffer
              .vertex(matrix, floatValue12 * floatValue4, 0.0F, floatValue11 * floatValue4)
              .color(argb2);
        }
      }
      matrixStack.pop();
    }
  }
}
