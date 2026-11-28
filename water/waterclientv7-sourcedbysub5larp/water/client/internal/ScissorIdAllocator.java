package water.client.internal;

import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.MathHelper;

public class ScissorIdAllocator {
  private static final long e = 100000L;

  public static void computeCount(
      MatrixStack matrixStack,
      Immediate immediate,
      TargetRenderState targetRenderState,
      ScissorIdProvider scissorIdProvider) {
    if (immediate != null && matrixStack != null && !(targetRenderState.alpha() <= 0.001F)) {
      Entry matrix = matrixStack.peek();
      VertexConsumer buffer = immediate.getBuffer(RenderLayers.lightning());
      float floatValue = Math.max(0.4F, targetRenderState.target().getWidth() * 0.5F + 0.2F);
      float floatValue2 = targetRenderState.circleHeight();
      float floatValue3 = targetRenderState.alpha();
      float floatValue4 = (float) (System.currentTimeMillis() % e / 1000.0);
      for (int index = 0; index < 48; index++) {
        float floatValue5 = index / 48.0F;
        float floatValue6 = (index + 1) / 48.0F;
        float value = floatValue5 * 6.2831855F;
        float value2 = floatValue6 * 6.2831855F;
        float floatValue7 = MathHelper.sin(value);
        float floatValue8 = MathHelper.cos(value);
        float floatValue9 = MathHelper.sin(value2);
        float floatValue10 = MathHelper.cos(value2);
        float y = (MathHelper.sin(value * 3.0F + floatValue4 * 3.0F) * 0.5F + 0.5F) * floatValue2;
        float y2 = (MathHelper.sin(value2 * 3.0F + floatValue4 * 3.0F) * 0.5F + 0.5F) * floatValue2;
        int argb =
            scissorIdProvider != null
                ? scissorIdProvider.computeCount((int) (floatValue5 * 360.0F), floatValue3 * 0.6F)
                : -1;
        int argb2 =
            scissorIdProvider != null
                ? scissorIdProvider.computeCount((int) (floatValue6 * 360.0F), floatValue3 * 0.6F)
                : -1;
        int argb3 =
            scissorIdProvider != null
                ? scissorIdProvider.computeCount((int) (floatValue5 * 360.0F), 0.0F)
                : 16777215;
        int argb4 =
            scissorIdProvider != null
                ? scissorIdProvider.computeCount((int) (floatValue6 * 360.0F), 0.0F)
                : 16777215;
        buffer.vertex(matrix, floatValue8 * floatValue, 0.0F, floatValue7 * floatValue).color(argb);
        buffer.vertex(matrix, floatValue8 * floatValue, y, floatValue7 * floatValue).color(argb3);
        buffer.vertex(matrix, floatValue10 * floatValue, y2, floatValue9 * floatValue).color(argb4);
        buffer
            .vertex(matrix, floatValue10 * floatValue, 0.0F, floatValue9 * floatValue)
            .color(argb2);
      }
    }
  }

  public static void draw(Immediate immediate) {
    if (immediate != null) {
      immediate.draw(RenderLayers.lightning());
    }
  }
}
