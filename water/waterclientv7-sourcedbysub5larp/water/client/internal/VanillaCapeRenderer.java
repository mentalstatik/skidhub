package water.client.internal;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class VanillaCapeRenderer implements CapeRenderer {
  @Override
  public RenderLayer getRenderType(CapeMath capeMath) {
    WaveyCapesClient.ensureInitialized();
    Identifier identifier = capeMath.getIdentifier();
    return identifier != null ? RenderLayers.entityTranslucent(identifier) : null;
  }

  @Override
  public boolean vanillaUvValues() {
    return true;
  }

  @Override
  public void render(
      CapeMath capeMath,
      int intValue,
      ModelPart modelPart,
      MatrixStack matrices,
      VertexConsumer vertices,
      int light,
      int overlay) {
    WaveyCapesClient.ensureInitialized();
    if (capeMath.isPrimaryEnabled()) {
      CapeTexture.getCount();
    } else {
    }
    modelPart.render(matrices, vertices, light, overlay, -1);
  }
}
