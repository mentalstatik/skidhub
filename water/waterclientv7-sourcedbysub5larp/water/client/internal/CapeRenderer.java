package water.client.internal;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;

public interface CapeRenderer {
  RenderLayer getRenderType(CapeMath capeMath);

  default boolean vanillaUvValues() {
    return true;
  }

  default void render(
      CapeMath capeMath,
      int intValue,
      ModelPart modelPart,
      MatrixStack matrices,
      VertexConsumer vertices,
      int light,
      int intValue2) {
    modelPart.render(matrices, vertices, light, OverlayTexture.DEFAULT_UV);
  }
}
